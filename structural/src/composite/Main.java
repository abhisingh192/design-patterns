package composite;

public class Main {
    public static void main(String[] args) {
        FileSystem file1 = new File("file1.txt", 100);
        FileSystem file2 = new File("file2.txt", 200);
        Folder folder1 = new Folder("Documents");
        Folder folder2 = new Folder("Images");

        folder1.add(file1);
        folder1.add(file2);
        folder2.add(new File("image1.png", 500));
        folder2.add(new File("image2.jpg", 300));

        Folder root = new Folder("Root");
        root.add(folder1);
        root.add(folder2);

        root.showDetails();
    }
}
