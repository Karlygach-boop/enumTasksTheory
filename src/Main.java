import enumTasks.HttpStatus;

void main(String[] args) {
    HttpStatus status = HttpStatus.findByCode (404);
    if (status != null) {
    System.out.println(status.getInfo());}
    else {
        System.out.println("Неправильный код! ");
    }


}