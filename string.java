import java.util.*;

class Prac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter gender : ");
        String direction = sc.nextLine(); // take user input

        if (direction.equals("boy")) {     // compare string correctly
            System.out.println("left");
        } else {
            System.out.println("right");
        }
    }
}
