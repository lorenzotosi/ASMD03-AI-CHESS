package model.ai;

import model.piece.utils.Side;

import java.util.Optional;

public record Prompt(String cb, Side side, Optional<String> errormove) {

    private static final String TEMPLATE = """
            %s
            You are a chess master.
            You are playing as %s player.
            Given this chessboard in fen notation %s, make the best legal move.
            
            Remember the movement rules for each piece:
            - King: One square in any direction.
            - Queen: Any number of squares diagonally, horizontally, or vertically.
            - Rook: Any number of squares horizontally or vertically.
            - Bishop: Any number of squares diagonally.
            - Knight: In an 'L' shape: two squares in one cardinal direction (horizontal or vertical) and then one square perpendicular to that. Jump over other pieces.
            - Pawn: Vertically forward one square, with the option to move two squares if they have not yet moved. Pawns capture one square diagonally in a forward direction.
            
            Check that the move you want to do is legal according to these rules.
            Check the legality of the move 5 times. if it is not legal, change it!! it MUST BE LEGAL!!!
            Check the move can be done and it is not overlapping with another piece of the same color!!!!
            Return ONLY one valid JSON object (no markdown, no code fences, no extra text)
            
            with exactly these fields:
            - from: the starting square of the move in algebraic notation (example: e2)
            - to: the ending square of the move in algebraic notation (example: e4)
            - fenAfterTheMove: the chessboard in fen notation after the move you choose to do
            
            Example format:
            
            {
                "from": "...",
                "to": "...",
                "fenAfterTheMove": "..."
            }
            """;

    public String toPromptString() {
        return TEMPLATE.formatted(
                errormove.orElse(""),
                side.toString(),
                cb
        );
    }

}
