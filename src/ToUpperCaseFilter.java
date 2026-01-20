public class ToUpperCaseFilter implements Filter<String> {
    @Override
    public String apply(String o) {
        return o != null ? o.toUpperCase() : null;
    }
}
