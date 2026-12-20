// базовый класс файла с именем и размером в байтах
public class File {
    private final String name;
    private final long size;

    // проверка и сохранение общих параметров файла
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

    // получение имени файла
    public String getName() {
        return name;
    }

    // получение размера файла в байтах
    public long getSize() {
        return size;
    }

    // получение текстового описания объекта
    public String getDescription() {
        return "Файл " + name + ", размер: " + size + " байт";
    }

    // формирование строкового описания объекта
    @Override
    public String toString() {
        return "File{name='" + name + "', size=" + size + "}";
    }

    // сравнение объектов по типу и параметрам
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

    // вычисление хеш-кода по тем же параметрам, что и equals()
    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + Long.hashCode(size);
        return result;
    }
}
