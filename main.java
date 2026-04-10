class main {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;

        int sum = a + b;
        int difference = a - b;
        int product = a * b;
        int quotient = a / b;

        String magic = "=========================magic=========================";
        System.out.println("Method 1: ");
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);

        System.out.println("method 2: ");
        System.out.println(magic);
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);

        System.out.println(magic);

        System.out.println(
            "Addition: " + (a + b) +
            "Subtraction: " + (a - b) +
            "Multiplication: " + (a * b) +
            "Division: " + (a / b)
        );
    }
}