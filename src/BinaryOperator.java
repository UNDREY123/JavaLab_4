@FunctionalInterface
public interface BinaryOperator<T> {
    T apply(T first, T second);
}