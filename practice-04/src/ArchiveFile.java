public class ArchiveFile extends File {
    private final int fileCount;

    public ArchiveFile(String name, long size, int fileCount) {
        super(name, size);
        if (fileCount < 0) {
            throw new IllegalArgumentException("Количество файлов не может быть отрицательным.");
        }
        this.fileCount = fileCount;
    }

    @Override
    public String getDescription() {
        return "Архив " + getName() + ", размер: " + getSize()
                + " байт, файлов: " + fileCount;
    }

    @Override
    public String toString() {
        return "ArchiveFile{name='" + getName() + "', size=" + getSize()
                + ", fileCount=" + fileCount + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ArchiveFile other = (ArchiveFile) obj;
        return fileCount == other.fileCount;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + fileCount;
    }
}
