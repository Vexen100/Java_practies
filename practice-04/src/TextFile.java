// Текстовый файл с количеством строк.
public class TextFile extends File {
    private final int lineCount;

    // Создаёт текстовый файл и проверяет количество строк.
    public TextFile(String name, long size, int lineCount) {
        super(name, size);
        if (lineCount < 0) {
            throw new IllegalArgumentException("Количество строк не может быть отрицательным.");
        }
        this.lineCount = lineCount;
    }

    // Возвращает понятное текстовое описание объекта.
    @Override
    public String getDescription() {
        return "Текстовый файл " + getName() + ", размер: " + getSize()
                + " байт, строк: " + lineCount;
    }

    // Формирует строковое описание объекта.
    @Override
    public String toString() {
        return "TextFile{name='" + getName() + "', size=" + getSize()
                + ", lineCount=" + lineCount + "}";
    }

    // Сравнивает объекты по типу и их параметрам.
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        TextFile other = (TextFile) obj;
        return lineCount == other.lineCount;
    }

    // Вычисляет хеш-код по тем же параметрам, что и equals().
    @Override
    public int hashCode() {
        return 31 * super.hashCode() + lineCount;
    }
}
