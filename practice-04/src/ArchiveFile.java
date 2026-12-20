// архив с количеством содержащихся в нём файлов
public class ArchiveFile extends File {
    private final int fileCount;

    // создание архива и проверка количества файлов
    public ArchiveFile(String name, long size, int fileCount) {
        super(name, size);
        if (fileCount < 0) {
            throw new IllegalArgumentException("Количество файлов не может быть отрицательным.");
        }
        this.fileCount = fileCount;
    }

    // получение текстового описания объекта
    @Override
    public String getDescription() {
        return "Архив " + getName() + ", размер: " + getSize()
                + " байт, файлов: " + fileCount;
    }

    // формирование строкового описания объекта
    @Override
    public String toString() {
        return "ArchiveFile{name='" + getName() + "', size=" + getSize()
                + ", fileCount=" + fileCount + "}";
    }

    // сравнение объектов по типу и параметрам
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ArchiveFile other = (ArchiveFile) obj;
        return fileCount == other.fileCount;
    }

    // вычисление хеш-кода по тем же параметрам, что и equals()
    @Override
    public int hashCode() {
        return 31 * super.hashCode() + fileCount;
    }
}
