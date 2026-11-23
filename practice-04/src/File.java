public class File {
    private final String name;
    private final long size;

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

    public String getName() {
        return name;
    }

    public long getSize() {
        return size;
    }

    public String getDescription() {
        return "Файл " + name + ", размер: " + size + " байт";
    }

    @Override
    public String toString() {
        return "File{name='" + name + "', size=" + size + "}";
    }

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

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + Long.hashCode(size);
        return result;
    }
}
