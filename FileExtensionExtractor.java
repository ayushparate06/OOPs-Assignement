public class FileExtensionExtractor {
    public static void main(String[] args) {
        String file = "document.txt";
        int dotIndex = file.lastIndexOf('.');
        String extension = file.substring(dotIndex + 1);
        System.out.println("Extension: " + extension);
    }
}