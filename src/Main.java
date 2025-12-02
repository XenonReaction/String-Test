import utils.StringUtils;

void main() {
    testLoop();
}

private static void testLoop() {
    Scanner scanner = new Scanner(System.in);

    while(true) {

        System.out.print("Enter number of tests to run: ");

        int number = -1;

        while (true) {
            System.out.print("Enter a positive integer: ");

            if (scanner.hasNextInt()) {
                number = scanner.nextInt();
                if (number > 0) {
                    break; // valid input → exit loop
                } else {
                    System.out.println("Number must be positive.");
                }
            } else {
                System.out.println("That's not an integer.");
                scanner.next(); // consume invalid token
            }
        }

        StringUtils.runAllTests(number);

        boolean repeat = true;

        while(true) {
            System.out.print("\nRun another test? Y/N: ");
            String input = scanner.next();

            if(input.equals("Y")) {
                break;
            }
            else if(input.equals("N")) {
                repeat = false;
                break;
            }
            else {
                System.out.println("Enter 'Y' or 'N'");
            }
        }

        if(!repeat)
            break;

    }
}

