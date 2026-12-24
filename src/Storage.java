public final class Storage<T> {
    private final T value;
    private final Class<T> type;

    public Storage(Class<T> type, T value) {
        this.value = value;
        this.type = type;
    }

    public T get(T alternative) {
        return value != null ? value : alternative;
    }

    public Class<T> getType() {
        return this.type;
    }
}