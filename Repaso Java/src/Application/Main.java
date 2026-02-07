package Application;

public class Main {
    public static void main(String[] args) {
      System.out.println("Hello World!");
      String name;
      int age;
      boolean male;
      name = "simon";
        age =20;
        male = true;
        System.out.println("My name is " + name);
        System.out.println("I am " + age + " years old");
        System.out.println("Am I male? " + male);

        int añoNacimiento = 2005;
        int añoActual = 2026;
        int edad = añoActual - añoNacimiento;
        System.out.println("I was born in " + añoNacimiento);
        System.out.println("I am " + edad + " years old");

        for (int i = 1; i <= 10; i++) {
            System.out.println("numeros" + i);
        }
    }

}
