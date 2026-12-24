public class Box<T> {
    private T item;
    private final Class<T> type;

    public Box(Class<T> type) {
        this.type = type;
    }

    public Box(Class<T> type, T item) {
        this.item = item;
        this.type = type;
    }

    public void put(T item) {
        if (isFull()) {
            throw new IllegalStateException("Ошибка! Коробка не пуста");
        }
        this.item = item;
    }

    public T get() {
        T temp = this.item;
        this.item = null;
        return temp;
    }

    public Class<T> getType() {
        return this.type;
    }

    public boolean isFull() {
        return this.item != null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Тип: ");
        if (getType() == Float.class) sb.append("нецелое число");
        else if (getType() == Integer.class) sb.append("целое число");
        else if (getType() == String.class) sb.append("строка");
        else if (getType() == Point3D.class) sb.append("точка");
        else sb.append("неизвестно");
        sb.append("; Значение: ").append(get().toString());
        return sb.toString();
    }
}