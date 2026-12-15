package ru.edu.pr16;

public class Document {
    private final String id;
    private final String content;

    public Document(String id, String content) {
        this.id = id;
        this.content = content;
    }
    public String getId() { return id; }
    public String getContent() { return content; }
    public int getLength() { return content == null ? 0 : content.length(); }
}