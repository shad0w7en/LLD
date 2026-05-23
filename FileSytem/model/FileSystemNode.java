package model;

public abstract class FileSystemNode {
    protected String name;
    protected Directory parent;

    public FileSystemNode(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setParent(Directory parent) {
        this.parent = parent;
    }

    public String getPath(){
        if(parent == null){
            return name;
        }
        return parent.getPath() + "/" + name;
    }

}