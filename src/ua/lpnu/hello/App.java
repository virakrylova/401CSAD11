package ua.lpnu.hello;

public class App {
    public String greeting() {
        return "Hello, World!";
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(new App().greeting());
    }
}
