public class HelloWorld {
    public static void main(String[] args) {
        greet();
        displayCourseName();
    }

    private static void greet() {
        System.out.println("Hello World! Welcome to the course.");
    }

    // Submethod 2
    private static void displayCourseName() {
        System.out.println("This is the 'Full Stack Development' practice project.");
    }
}