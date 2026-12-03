package build.jenesis.plugin.openjavaformat;

import module java.base;

public final class OpenJavaFormatDriver {

    private OpenJavaFormatDriver() {
    }

    public static int main(String[] arguments) throws Exception {
        Class<?> main = Class.forName("com.palantir.javaformat.java.Main");
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out, StandardCharsets.UTF_8)),
                err = new PrintWriter(new OutputStreamWriter(System.err, StandardCharsets.UTF_8));
        Method format = main.getDeclaredMethod("format", String[].class);
        format.setAccessible(true);
        try {
            return (int) format.invoke(main.getConstructor(PrintWriter.class, PrintWriter.class, InputStream.class)
                    .newInstance(out, err, System.in), (Object) arguments);
        } catch (InvocationTargetException e) {
            if (e.getCause() instanceof Error error) {
                throw error;
            }
            throw (Exception) e.getCause();
        } finally {
            out.flush();
            err.flush();
        }
    }
}
