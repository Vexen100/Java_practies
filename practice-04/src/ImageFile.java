// файл изображения с шириной и высотой в пикселях
public class ImageFile extends File {
    private final int width;
    private final int height;

    // создание изображения и проверка его размеров
    public ImageFile(String name, long size, int width, int height) {
        super(name, size);
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры изображения должны быть положительными.");
        }
        this.width = width;
        this.height = height;
    }

    // получение текстового описания объекта
    @Override
    public String getDescription() {
        return "Изображение " + getName() + ", размер: " + getSize()
                + " байт, разрешение: " + width + "x" + height;
    }

    // формирование строкового описания объекта
    @Override
    public String toString() {
        return "ImageFile{name='" + getName() + "', size=" + getSize()
                + ", width=" + width + ", height=" + height + "}";
    }

    // сравнение объектов по типу и параметрам
    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ImageFile other = (ImageFile) obj;
        return width == other.width && height == other.height;
    }

    // вычисление хеш-кода по тем же параметрам, что и equals()
    @Override
    public int hashCode() {
        int result = 31 * super.hashCode() + width;
        return 31 * result + height;
    }
}
