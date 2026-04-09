package ezroomr.ezroomr.util;

public class Constants {

    // Mensajes de error - Usuario
    public static final String USER_NOT_FOUND_BY_ID = "No se encontró el usuario con ID: ";
    public static final String USER_NOT_FOUND_BY_USERNAME =
            "No se encontró el usuario con username: ";
    public static final String USER_ALREADY_EXISTS = "El nombre de usuario ya está en uso";

    // Mensajes de error - Email
    public static final String EMAIL_NOT_FOUND = "No se encontró el usuario con email: ";
    public static final String EMAIL_ALREADY_EXISTS = "El correo electrónico ya está registrado";

    // Mensajes de error - Base de datos
    public static final String DATABASE_INTEGRITY_ERROR = "Error de integridad en la base de datos";

    // Mensajes de error - Genéricos
    public static final String INTERNAL_SERVER_ERROR =
            "Ha ocurrido un error interno en el servidor";

    // Formatos de fecha
    public static final String DATE_FORMAT = "dd/MM/yyyy HH:mm:ss";

    // Configuración de contraseñas
    public static final int MIN_PASSWORD_LENGTH = 6;
    public static final int MAX_PASSWORD_LENGTH = 20;

    // Configuración de nombres de usuario
    public static final int MIN_USERNAME_LENGTH = 3;
    public static final int MAX_USERNAME_LENGTH = 20;

    // Configuración de nombres
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 50;

    // Regex de validación
    public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    private Constants() {
        // Constructor privado para evitar instanciación
        throw new IllegalStateException("Utility class");
    }
}
