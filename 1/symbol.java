import java.util.*;

public class symbol {
    class Symbol {
        String name;
        int address;

        Symbol(String name, int address) {
            this.name = name;
            this.address = address;
        }
    }

    private List<Symbol> symbols = new ArrayList<>();

    public void addSymbol(String name, int address) {
        symbols.add(new Symbol(name, address));
    }

    public void display() {
        System.out.println("---- SYMBOL TABLE ----");
        System.out.println("Name\tAddress");
        for (Symbol s : symbols)
            System.out.println(s.name + "\t" + s.address);
    }

    public int getAddress(String name) {
        for (Symbol s : symbols) {
            if (s.name.equals(name)) {
                return s.address;
            }
        }
        return -1;  // Return -1 if symbol not found
    }
}
