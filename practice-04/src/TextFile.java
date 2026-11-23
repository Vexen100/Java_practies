public class TextFile extends File {
    private final int lineCount;

    public TextFile(String name, long size, int lineCount) {
        super(name, size);
        if (lineCount < 0) {
            throw new IllegalArgumentException("Количество строк не может быть отрицательным.");
        }
        this.lineCount = lineCount;
    }

    @Override
    public String getDescription() {
        return "Текстовый файл " + getName() + ", размер: " + getSize()
                + " байт, строк: " + lineCount;
    }

    @Override
    public String toString() {
        return "TextFile{name='" + getName() + "', size=" + getSize()
                + ", lineCount=" + lineCount + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        TextFile other = (TextFile) obj;
        return lineCount == other.lineCount;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + lineCount;
    }
}
