package enumTasks;

public enum HttpStatus {
    OK(200, "Успешно!"),
    NOT_FOUND(404, "Страница не найдена!"),
    BAD_REQUEST(400, "Неверный запрос!"),
    INTERNAL_SERVER_ERROR(500, "Ошибка сервера!");

    private final int code;
    private  final String description;

    HttpStatus(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
    public String getInfo () {
        return getCode() + " - "+getDescription();
    }
    public static HttpStatus findByCode (int code) {
        for (HttpStatus status: values()) {
            if (status.code == code ) {
                return status;
            }
        } return null;
    }


}
