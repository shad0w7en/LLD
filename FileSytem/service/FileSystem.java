package service;

import java.util.ArrayList;
import java.util.List;

import model.Directory;
import model.FileSystemNode;
import search.SearchFilter;

public class FileSystem {
    private Directory root;

    public FileSystem(Directory root) {
        this.root = root;
    }

    public List<String> searchFile(SearchFilter filter) {
        List<String> results = new ArrayList<>();
        dfs(root, filter, results);
        return results;
    }

    private void dfs(FileSystemNode node , SearchFilter filter, List<String> results){
        if(filter.matches(node)){
            results.add(node.getPath());
        }

        if(node instanceof Directory){
            for(FileSystemNode child : ((Directory) node).list()){
                dfs(child, filter, results);
            }
        }
    }

    
}
