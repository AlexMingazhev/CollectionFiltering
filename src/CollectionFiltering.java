import java.util.Objects;
import java.lang.reflect.Array;

public class CollectionFiltering {
    public static void main(String[] args) {

        String[] strings = {"hello", "world", "java"};

        Filter<String> toUpperCaseFilter = new ToUpperCaseFilter();

        String[] upperCaseStrings = filter(strings, toUpperCaseFilter);

        System.out.println("Строки в верхнем регистре:");
        for (String s : upperCaseStrings) {
            System.out.println(s);
        }


    }

    public static <T> T[] filter(T[] array, Filter<T> filter){

        Objects.requireNonNull(array, "Массив не может быть null");
        Objects.requireNonNull(filter, "Фильтр не может быть null");

        @SuppressWarnings("unchecked")
        T[] result = (T[]) Array.newInstance(
                array.getClass().getComponentType(),
                array.length
        );

        for (int i = 0; i < array.length; i++) {
            result[i] = filter.apply(array[i]);
        }

        return result;
    }
}