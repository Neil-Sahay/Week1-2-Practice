import java.util.Scanner;

class CountDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = input.nextInt();

        int original = num;
        int count = 0;
        if (num == 0) count = 1;
        else {
            while (num != 0) {
                num /= 10;
                count++;
            }
        }
        System.out.println("The number " + original + " has " + count + " digits.");
        input.close();
    }
}
