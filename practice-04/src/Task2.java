// Демонстрирует наследование и переопределение методов файлов.
public class Task2 {
    // Запускает программу и выполняет основной сценарий.
    public static void main(String[] args) {
        // Общий тип File позволяет работать со всеми тремя наследниками.
        File text = new TextFile("text.txt", 1200, 30);
        File image = new ImageFile("image.png", 8000, 640, 480);
        File archive = new ArchiveFile("archive.zip", 5000, 4);

        System.out.println(text.getDescription());
        System.out.println(image.getDescription());
        System.out.println(archive.getDescription());

        System.out.println(text);
        File sameText = new TextFile("text.txt", 1200, 30);
        System.out.println("equals: " + text.equals(sameText));
        System.out.println("hashCode совпадает: " + (text.hashCode() == sameText.hashCode()));
    }
}
