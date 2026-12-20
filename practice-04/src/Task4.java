// демонстрация полиморфизма на массиве из шести файлов
public class Task4 {
    // запуск программы и выполнение основного сценария
    public static void main(String[] args) {
        // массив из двух объектов каждого вида файла по условию задания
        File[] files = {
                new TextFile("text1.txt", 1200, 30),
                new TextFile("text2.txt", 900, 18),
                new ImageFile("image1.png", 8000, 640, 480),
                new ImageFile("image2.png", 6000, 320, 240),
                new ArchiveFile("archive1.zip", 5000, 4),
                new ArchiveFile("archive2.zip", 7000, 6)
        };

        long totalSize = 0;
        for (File file : files) {
            System.out.println(file.getDescription());
            System.out.println(file.toString());
            totalSize += file.getSize();
        }
        System.out.println("Общий размер: " + totalSize + " байт");
    }
}
