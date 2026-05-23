package search;

import model.FileSystemNode;

public class NameFilter implements SearchFilter {

    private String targetName;

    public NameFilter(String targetName) {
        this.targetName = targetName;
    }

    @Override
    public boolean matches(FileSystemNode node) {
        return node.getName().equals(targetName);
    }
}