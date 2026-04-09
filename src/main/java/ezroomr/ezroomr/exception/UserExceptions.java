package ezroomr.ezroomr.exception;

public class UserExceptions {
    
    // Comprobamos que el usuario ya existe
    public static class UserAlready extends RuntimeException {
        public UserAlready(String message) {
            super(message);
        }
    }

    // Comprobamos que el usuario no existe
    public static class UserNotFound extends RuntimeException {
        public UserNotFound(String message) {
            super(message);
        }
    }

    // Comprobamos que el email ya existe
    public static class EmailAlready extends RuntimeException {
        public EmailAlready(String message) {
            super(message);
        }
    }
    // Comprobamos que el email no existe
    public static class EmailNotFound extends RuntimeException {
        public EmailNotFound(String message) {
            super(message);
        }
    }
}
