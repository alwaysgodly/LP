import java.util.*;

public class assembler1 {
    private symbol symtab = new symbol();
    private literal littab = new literal();
    private pool pooltab = new pool();
    private int lc = 0; // location counter

    public void process(List<instruction> instructions) {
        for (instruction inst : instructions) {
            if (inst.opcode.equalsIgnoreCase("START")) {
                lc = Integer.parseInt(inst.operand1);
                System.out.println("(AD,01)\t(C," + lc + ")");
            }

            else if (inst.label != null && !inst.label.isEmpty()) {
                symtab.addSymbol(inst.label, lc);
            }

            else if (inst.opcode.equalsIgnoreCase("LTORG") || inst.opcode.equalsIgnoreCase("END")) {
                littab.assignAddresses(lc);
                pooltab.add(0); // simplified
                System.out.println("(AD," + inst.opcode + ")");
            }

            else if (inst.opcode.equalsIgnoreCase("DS")) {
                symtab.addSymbol(inst.operand1, lc);
                lc += Integer.parseInt(inst.operand2);
            }

            else if (inst.opcode.equalsIgnoreCase("DC")) {
                symtab.addSymbol(inst.operand1, lc);
                lc++;
            }

            else if (inst.operand2 != null && inst.operand2.startsWith("'")) {
                littab.addLiteral(inst.operand2);
                lc++;
            }

            else lc++;
        }
    }

    public void displayTables() {
        symtab.display();
        littab.display();
        pooltab.display();
    }

    public symbol getSymbolTable() {
        return symtab;
    }

    public literal getLiteralTable() {
        return littab;
    }
}
