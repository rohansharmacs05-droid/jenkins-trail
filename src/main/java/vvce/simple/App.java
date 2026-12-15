package vvce.simple;

public class App {

    int add(int a, int b) {
        return a + b;
    }

    int sub(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {

        App app = new App();

        app.add(10, 5);
        app.sub(10, 5);
    }
}