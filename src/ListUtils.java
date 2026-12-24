import java.util.ArrayList;
import java.util.List;

public class ListUtils {

    public static <T, P> List<P> map(List<T> list, Function<T, P> function) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }

    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public static <T> T reduce(List<T> list, T identity, BinaryOperator<T> operator) {
        T result = identity;
        for (T item : list) {
            result = operator.apply(result, item);
        }
        return result;
    }

    public static <T, P> P collect(
            List<T> list,
            Supplier<P> collectionFactory,
            BiConsumer<P, T> accumulator) {
        P result = collectionFactory.get();
        for (T item : list) {
            accumulator.accept(result, item);
        }
        return result;
    }
}