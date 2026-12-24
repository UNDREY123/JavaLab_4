@FunctionalInterface
public interface BiConsumer<P, T> {
    void accept(P collection, T element);
}