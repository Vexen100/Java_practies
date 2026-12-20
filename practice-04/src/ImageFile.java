// Файл изображения с шириной и высотой в пикселях.
public class ImageFile extends File {
    private final int width;
    private final int height;

    // Создаёт изображение и проверяет его размеры.
    public ImageFile(String name, long size, int width, int height) {
        super(name, size);
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры изображения должны быть положительными.");
        }
        this.width = width;
        this.height = height;
    }

    // Возвращает понятное текстовое описание объекта.
    @Override
    public String getDescription() {
        return "Изображение " + getName() + ", размер: " + getSize()
                + " байт, разрешение: " + width + "x" + height;
    }

    // Формирует строковое описание объекта.
    @Override
    public String toString() {
        return "ImageFile{name='" + getName() + "', size=" + getSize()
                + ", width=" + width + ", height=" + height + "}";
    }

    // Сравнивает объекты по типу и их параметрам.
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ImageFile other = (ImageFile) obj;
        return width == other.width && height == other.height;
    }

    // Вычисляет хеш-код по тем же параметрам, что и equals().
    @Override
    public int hashCode() {
        int result = 31 * super.hashCode() + width;
        return 31 * result + height;
    }
}
