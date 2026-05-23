package model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Directory extends FileSystemNode {

    private Map<String, FileSystemNode> children;

    public Directory(String name) {
        super(name);
        children = new HashMap<>();
    }

    public void addChild(FileSystemNode child) {
        children.put(child.getName(), child);
        child.setParent(this);
    }

    public FileSystemNode getChild(String name) {
        return children.get(name);
    }

    public Collection<FileSystemNode> list() {
        return children.values();
    }

}