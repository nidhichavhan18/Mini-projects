import java.util.*;

public class arraylists {
    public static void main(String[] args) {
        ArrayList<Integer> L1 = new ArrayList<>();
        L1.add(3);
        L1.add(2);
        L1.add(2);
        L1.add(6);
        for (int i = 0; i < L1.size(); i++) {
            System.out.println(L1.get(i));
        }
    }
}
