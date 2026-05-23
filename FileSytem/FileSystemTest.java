import model.Directory;
import model.FileNode;
import service.FileSystem;
import search.NameFilter;
import search.SearchFilter;

import java.util.List;

public class FileSystemTest {
    public static void main(String[] args) {
        // Create root directory
        Directory root = new Directory("root");
        
        // Create subdirectories
        Directory documents = new Directory("documents");
        Directory images = new Directory("images");
        Directory videos = new Directory("videos");
        
        // Add directories to root
        root.addChild(documents);
        root.addChild(images);
        root.addChild(videos);
        
        // Create files
        FileNode doc1 = new FileNode("resume.pdf", "Resume content");
        FileNode doc2 = new FileNode("letter.pdf", "Letter content");
        FileNode doc3 = new FileNode("notes.txt", "Notes content");
        
        FileNode img1 = new FileNode("photo.jpg", "Photo data");
        FileNode img2 = new FileNode("screenshot.png", "Screenshot data");
        
        FileNode video1 = new FileNode("tutorial.mp4", "Video data");
        FileNode video2 = new FileNode("movie.mp4", "Movie data");
        
        // Add files to directories
        documents.addChild(doc1);
        documents.addChild(doc2);
        documents.addChild(doc3);
        images.addChild(img1);
        images.addChild(img2);
        videos.addChild(video1);
        videos.addChild(video2);
        
        // Create FileSystem and search
        FileSystem fileSystem = new FileSystem(root);
        
        // Test 1: Search for PDF files
        System.out.println("=== Search for files named 'resume.pdf' ===");
        SearchFilter pdfFilter = new NameFilter("resume.pdf");
        List<String> results = fileSystem.searchFile(pdfFilter);
        results.forEach(System.out::println);
        
        // Test 2: Search for MP4 files
        System.out.println("\n=== Search for files named 'tutorial.mp4' ===");
        SearchFilter videoFilter = new NameFilter("tutorial.mp4");
        results = fileSystem.searchFile(videoFilter);
        results.forEach(System.out::println);
        
        // Test 3: Search for PNG files
        System.out.println("\n=== Search for files named 'screenshot.png' ===");
        SearchFilter pngFilter = new NameFilter("screenshot.png");
        results = fileSystem.searchFile(pngFilter);
        results.forEach(System.out::println);
        
        // Test 4: Search for non-existent file
        System.out.println("\n=== Search for non-existent file 'readme.txt' ===");
        SearchFilter notFoundFilter = new NameFilter("readme.txt");
        results = fileSystem.searchFile(notFoundFilter);
        if (results.isEmpty()) {
            System.out.println("No files found");
        } else {
            results.forEach(System.out::println);
        }
    }
}
