import java.util.*;

public class literal {
    class Literal {
        String value;
        int address;

        Literal(String value) {
            this.value = value;
            this.address = -1; // assigned later
        }
    }

    private List<Literal> literals = new ArrayList<>();

    public void addLiteral(String value) {
        literals.add(new Literal(value));
    }

    public void assignAddresses(int start) {
        for (Literal l : literals) {
            if (l.address == -1) l.address = start++;
        }
    }

    public void display() {
        System.out.println("---- LITERAL TABLE ----");
        System.out.println("Value\tAddress");
        for (Literal l : literals)
            System.out.println(l.value + "\t" + l.address);
    }

    public int getAddress(String value) {
        for (Literal l : literals) {
            if (l.value.equals(value)) {
                return l.address;
            }
        }
        return -1;  // Return -1 if literal not found
    }
}
