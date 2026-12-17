package model.ai;

import dev.langchain4j.model.chat.ChatModel;

public class LLMEngine {

    private final int maxRetries = 3;
    private final JsonCodec codec = new JsonCodec();
    private final ChatModel model;

    //forse aggiunger la lista di posizioni in modo tale da avere un fallback se tutto si spacca
    public LLMEngine(ChatModel chatModel) {
        this.model = chatModel;
    }

    public LLMResponse askLLM(final Prompt prompt) {
        final var promptString = prompt.toPromptString();
        for (int attempt = 1; attempt <= this.maxRetries; attempt++) {
            try {
                String raw = model.chat(promptString);
                LLMResponse response = codec.decode(raw, LLMResponse.class);
                // Gson restituisce null su risposta vuota: trattala come tentativi fallito, non propagarla
                if (response == null || response.from() == null || response.to() == null
                        || response.fenAfterTheMove() == null) {
                    throw new IllegalStateException("Risposta vuota o incompleta del modello");
                }
                return response;
            } catch (Exception e) {
                System.err.println("Attempt " + attempt + " failed: " + e.getMessage());
            }
        }
        throw new IllegalStateException(
                "Failed to get a valid response after " + maxRetries + " attempts"
        );
    }

}
