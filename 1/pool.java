import java.util.*;

public class pool {
    private List<Integer> pool = new ArrayList<>();

    public void add(int index) {
        pool.add(index);
    }

    public void display() {
        System.out.println("---- POOL TABLE ----");
        for (int i : pool)
            System.out.println("#" + i);
    }
}
