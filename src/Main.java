
import java.util.*;

public class Main {
    static void main(String[] args) {
        BinarySearch bs = new BinarySearch();

        int[] data = {50, 30, 70, 20, 40, 60, 80, 35, 45, 65};

       /* for (int i : data){
            bs.insert(i);
        }
        System.out.println("Initial List: " );
        bs.inOrder(bs.root);
        Scanner input = new Scanner(System.in);
        System.out.println("Enter an element to insert: ");
        int x = input.nextInt();
        bs.insert(x);
        bs.inOrder(bs.root);

        */System.out.println("Search 45: " + (bs.search(45) ? "Found" : "Not found"));
    }
}
