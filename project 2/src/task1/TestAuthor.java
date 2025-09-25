package task1;

class TestAuthor{
    public static void main(String[] args){
        Author a1 = new Author("Александр", "sanekaks2222@mail.ru", 'm');
        System.out.println("Имя " + a1.getName());
        System.out.println("Email " + a1.getEmail());
        System.out.println("Пол " + a1.getGender());

        a1.setEmail("qwerty@mail.ru");
        System.out.println("Новый email " + a1.getEmail());

        System.out.println(a1); // вызовет toString()
    }
}