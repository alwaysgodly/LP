import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<instruction> code = new ArrayList<>();

        // Simulated input
        code.add(new instruction(null, "START", "100", null));
        code.add(new instruction(null, "MOVR", "AX", "05"));
        code.add(new instruction("UP", "ADD", "AX", "BX"));
        code.add(new instruction(null, "MOVEM", "A", "'5'"));
        code.add(new instruction(null, "ORIGIN", "UP", null));
        code.add(new instruction(null, "MOVER", "BX", "10"));
        code.add(new instruction(null, "LTORG", null, null));
        code.add(new instruction(null, "MOVEM", "B", "'7'"));
        code.add(new instruction(null, "DS", "A", "02"));
        code.add(new instruction(null, "DC", "B", "10"));
        code.add(new instruction(null, "END", null, null));

        // Process Pass 1
        assembler1 pass1 = new assembler1();
        pass1.process(code);
        pass1.displayTables();

        // Process Pass 2
        AssemblerPass2 pass2 = new AssemblerPass2();
        pass2.generateMachineCode(code, pass1.getSymbolTable(), pass1.getLiteralTable());
    }
}
