// демонстрация наследования и переопределения методов файлов
public class Task2 {
    // запуск программы и выполнение основного сценария
    public static void main(String[] args) {
        // работа с тремя наследниками через общий тип File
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
