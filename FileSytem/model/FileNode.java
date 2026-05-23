package model;

public class FileNode extends FileSystemNode {
    private String content;

    public FileNode(String name, String content) {
        super(name);
        this.content = content;
    }

    public String read() {
        return content;
    }

    public void write(String newContent) {
        this.content = newContent;
    }
}