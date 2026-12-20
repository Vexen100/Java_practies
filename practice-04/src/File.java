// Базовый класс файла с именем и размером в байтах.
public class File {
    private final String name;
    private final long size;

    // Проверяет и сохраняет общие параметры файла.
    public File(String name, long size) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя файла не задано.");
        }
        if (size < 0) {
            throw new IllegalArgumentException("Размер файла не может быть отрицательным.");
        }
        this.name = name.trim();
        this.size = size;
    }

    // Возвращает имя файла.
    public String getName() {
        return name;
    }

    // Возвращает размер файла в байтах.
    public long getSize() {
        return size;
    }

    // Возвращает понятное текстовое описание объекта.
    public String getDescription() {
        return "Файл " + name + ", размер: " + size + " байт";
    }

    // Формирует строковое описание объекта.
    @Override
    public String toString() {
        return "File{name='" + name + "', size=" + size + "}";
    }

    // Сравнивает объекты по типу и их параметрам.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        File other = (File) obj;
        return size == other.size && name.equals(other.name);
    }

    // Вычисляет хеш-код по тем же параметрам, что и equals().
    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + Long.hashCode(size);
        return result;
    }
}
