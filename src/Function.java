@FunctionalInterface
public interface Function<T, P> {
    P apply(T value);
}