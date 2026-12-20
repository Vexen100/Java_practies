// Архив с количеством содержащихся в нём файлов.
public class ArchiveFile extends File {
    private final int fileCount;

    // Создаёт архив и проверяет количество файлов.
    public ArchiveFile(String name, long size, int fileCount) {
        super(name, size);
        if (fileCount < 0) {
            throw new IllegalArgumentException("Количество файлов не может быть отрицательным.");
        }
        this.fileCount = fileCount;
    }

    // Возвращает понятное текстовое описание объекта.
    @Override
    public String getDescription() {
        return "Архив " + getName() + ", размер: " + getSize()
                + " байт, файлов: " + fileCount;
    }

    // Формирует строковое описание объекта.
    @Override
    public String toString() {
        return "ArchiveFile{name='" + getName() + "', size=" + getSize()
                + ", fileCount=" + fileCount + "}";
    }

    // Сравнивает объекты по типу и их параметрам.
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ArchiveFile other = (ArchiveFile) obj;
        return fileCount == other.fileCount;
    }

    // Вычисляет хеш-код по тем же параметрам, что и equals().
    @Override
    public int hashCode() {
        return 31 * super.hashCode() + fileCount;
    }
}
