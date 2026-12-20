// Датчик температуры с заданным помещением и допустимым диапазоном.
public class TemperatureSensor {
    private final String name;
    private final String room;
    private final double minTemperature;
    private final double maxTemperature;
    private double temperature;

    // Проверяет параметры датчика и задаёт начальную температуру.
    public TemperatureSensor(String name, String room, double minTemperature,
                             double maxTemperature, double temperature) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название датчика не задано.");
        }
        if (room == null || room.trim().isEmpty()) {
            throw new IllegalArgumentException("Помещение не задано.");
        }
        if (!Double.isFinite(minTemperature) || !Double.isFinite(maxTemperature)
                || minTemperature > maxTemperature) {
            throw new IllegalArgumentException("Неверный диапазон температур.");
        }

        this.name = name.trim();
        this.room = room.trim();
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        updateTemperature(temperature);
    }

    // Проверяет допустимый диапазон и обновляет температуру.
    public final void updateTemperature(double newTemperature) {
        if (!Double.isFinite(newTemperature)
                || newTemperature < minTemperature || newTemperature > maxTemperature) {
            throw new IllegalArgumentException("Температура вне диапазона.");
        }
        temperature = newTemperature;
    }

    // Возвращает понятное текстовое описание объекта.
    public String getDescription() {
        return "Датчик: " + name + ", помещение: " + room
                + ", температура: " + temperature
                + ", диапазон: [" + minTemperature + "; " + maxTemperature + "]";
    }
}
