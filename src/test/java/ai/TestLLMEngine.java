package ai;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import model.ai.LLMEngine;
import model.ai.Prompt;
import model.board.Chessboard;
import model.board.ChessboardFactoryImpl;
import model.parsers.*;
import model.piece.utils.Position;
import model.piece.utils.Side;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestLLMEngine {

    private final ChatModel model = OpenAiChatModel.builder()
            .apiKey(System.getenv("MIOPC_API_KEY"))
            .baseUrl("http://192.168.0.192:47832/v1/")
            .modelName("qwen4-35b-a3b-gsq-rco-q4_k_s")
            .build();
    private final LLMEngine llm = new LLMEngine(model);
    private Chessboard chessboard;
    private final Fen fenBuilder = new FenBuilder();
    private final FenConverter fenConverter = new FenConverterImpl();


    @Test
    public void testFenFromResponseIsCorrect(){
        chessboard = new ChessboardFactoryImpl().createNormalCB();
        var side = Side.BLACK;
        var fenChessboard = fenBuilder.activeColor(side).build(chessboard);
        var response = llm.askLLM(new Prompt(fenChessboard, side, Optional.empty()));
        var from = response.from();
        var to = response.to();
        var chessboardFromResponse = response.fenAfterTheMove();

        chessboard.move(Position.createNewPosition(from), Position.createNewPosition(to));
        assertEquals(chessboard, fenConverter.getBoard(chessboardFromResponse));
    }

}
