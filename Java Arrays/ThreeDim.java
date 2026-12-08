import java.util.Scanner;

public class ThreeDim {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char choice;
        do {
            int threeDim[][][] = new int[2][2][2];
            int total = 0;

            for (int l = 0; l < threeDim.length; l++) {
                System.out.println("Layer[" + l + "]:");
                for (int r = 0; r < threeDim[l].length; r++) {
                    for (int c = 0; c < threeDim[l][r].length; c++) {
                        System.out.print("Element[" + l + "][" + r + "][" + c + "]: ");
                        threeDim[l][r][c] = input.nextInt();
                        total += threeDim[l][r][c];
                    }
                }
            }
            System.out.println("\nArray has 8 number of elements");
            System.out.println("The total is: " + total);

            System.out.print("\nDo you want to exit? [Y/N]: ");
            choice = input.next().charAt(0);

        } while (choice != 'Y' && choice != 'y');
        System.out.println("Program ended.");
        input.close();
    }
}