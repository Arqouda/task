public class ClassesAndObjects {
    public static void main(String[] args) {
        Person person1 = new Person();
        person1.name = "Roman";
        person1.age = 50;

        Person person2 = new Person();
        person2.name = "Boba";
        person2.age = 20;

        System.out.println("my name is " + person1.name + " and " + person1.age + " years old");
        System.out.println("my name is " + person2.name + " and " + person2.age + " years old");
    }
}
class Person {
    // у класса могут быть:
    // 1. данные (поля)
    // 2. действия, которые он может содержать (методы)
    String name;
    int age;
}
