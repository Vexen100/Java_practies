// текстовый файл с количеством строк
public class TextFile extends File {
    private final int lineCount;

    // создание текстового файла и проверка количества строк
    public TextFile(String name, long size, int lineCount) {
        super(name, size);
        if (lineCount < 0) {
            throw new IllegalArgumentException("Количество строк не может быть отрицательным.");
        }
        this.lineCount = lineCount;
    }

    // получение текстового описания объекта
    @Override
    public String getDescription() {
        return "Текстовый файл " + getName() + ", размер: " + getSize()
                + " байт, строк: " + lineCount;
    }

    // формирование строкового описания объекта
    @Override
    public String toString() {
        return "TextFile{name='" + getName() + "', size=" + getSize()
                + ", lineCount=" + lineCount + "}";
    }

    // сравнение объектов по типу и параметрам
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        TextFile other = (TextFile) obj;
        return lineCount == other.lineCount;
    }

    // вычисление хеш-кода по тем же параметрам, что и equals()
    @Override
    public int hashCode() {
        return 31 * super.hashCode() + lineCount;
    }
}
