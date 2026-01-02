package bf.mlk.ebnsp.users.util;

public class ExceptionUtils {
    public static String buildError(String entity, String id) {
        return entity + " non trouvé(e) avec id: " + id;
    }
}
