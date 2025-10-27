package br.com.fiap.ideaslib.ideas;

public record IdeaRequest(String title, String description) {

    public Ideas toModel() {
        return Ideas.builder()
                .title(this.title)
                .description(this.description)
                .build();
    }
}
