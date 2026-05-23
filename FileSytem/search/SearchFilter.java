package search;

import model.FileSystemNode;

public interface SearchFilter{
    boolean matches(FileSystemNode node);
}