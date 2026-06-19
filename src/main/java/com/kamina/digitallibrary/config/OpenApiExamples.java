package com.kamina.digitallibrary.config;

public final class OpenApiExamples {

    public static final String LOGIN_REQUEST = """
            {"username":"admin","password":"admin"}
            """;

    public static final String LOGIN_RESPONSE = """
            {"token":"eyJhbGciOiJIUzI1NiJ9...","tokenType":"Bearer","expiresInMinutes":60}
            """;

    public static final String USER_REQUEST = """
            {"nombre":"Ana Gomez","email":"ana.gomez@example.com"}
            """;

    public static final String USER_RESPONSE = """
            {"id":1,"nombre":"Ana Gomez","email":"ana.gomez@example.com","fechaRegistro":"2026-06-19T10:30:00"}
            """;

    public static final String AUTHOR_REQUEST = """
            {"nombre":"Gabriel Garcia Marquez","fechaNacimiento":"06/03/1927"}
            """;

    public static final String AUTHOR_RESPONSE = """
            {"id":1,"nombre":"Gabriel Garcia Marquez","fechaNacimiento":"06/03/1927"}
            """;

    public static final String BOOK_REQUEST = """
            {"titulo":"Cien anos de soledad","anioPublicacion":1967,"autorId":1,"usuarioPrestadoId":null}
            """;

    public static final String BOOK_RESPONSE = """
            {"id":1,"titulo":"Cien anos de soledad","anioPublicacion":1967,"autorId":1,"autorNombre":"Gabriel Garcia Marquez","usuarioPrestadoId":null,"usuarioPrestadoNombre":null,"disponible":true}
            """;

    public static final String BORROW_REQUEST = """
            {"userId":1}
            """;

    public static final String BORROW_RESPONSE = """
            {"id":2,"titulo":"El amor en los tiempos del colera","anioPublicacion":1985,"autorId":1,"autorNombre":"Gabriel Garcia Marquez","usuarioPrestadoId":1,"usuarioPrestadoNombre":"Ana Gomez","disponible":false}
            """;

    public static final String BAD_REQUEST = """
            {"timestamp":"2026-06-19T10:30:00","status":400,"error":"Bad Request","message":"titulo: must not be blank","path":"/api/v1/books"}
            """;

    public static final String NOT_FOUND = """
            {"timestamp":"2026-06-19T10:30:00","status":404,"error":"Not Found","message":"Book not found with id 99","path":"/api/v1/books/99"}
            """;

    public static final String CONFLICT = """
            {"timestamp":"2026-06-19T10:30:00","status":409,"error":"Conflict","message":"Book already borrowed with id 2","path":"/api/v1/books/2/borrow"}
            """;

    private OpenApiExamples() {
    }
}
