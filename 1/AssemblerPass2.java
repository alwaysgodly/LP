import java.util.*;

public class AssemblerPass2 {
    private Map<String, String> opcodeTable = new HashMap<>();
    private Map<String, String> registerTable = new HashMap<>();

    public AssemblerPass2() {
        // Imperative Statements
        opcodeTable.put("MOVR", "01");
        opcodeTable.put("MOVER", "02");
        opcodeTable.put("ADD", "03");
        opcodeTable.put("MOVEM", "04");

        // Declarative Statements
        opcodeTable.put("DS", "DL,01");
        opcodeTable.put("DC", "DL,02");

        // Register Table
        registerTable.put("AX", "01");
        registerTable.put("BX", "02");
    }

    public void generateMachineCode(List<instruction> code,
                                    symbol symtab,
                                    literal littab) {
        System.out.println("\n---- MACHINE CODE ----");
        for (instruction inst : code) {

            if (opcodeTable.containsKey(inst.opcode)) {
                String opcode = opcodeTable.get(inst.opcode);
                String reg = (inst.operand1 != null && registerTable.containsKey(inst.operand1))
                        ? registerTable.get(inst.operand1) : "00";

                String addr = "000";

                // Check symbol
                if (inst.operand2 != null) {
                    if (inst.operand2.startsWith("'")) {
                        addr = String.valueOf(littab.getAddress(inst.operand2));
                    } else {
                        addr = String.valueOf(symtab.getAddress(inst.operand2));
                    }
                }

                System.out.println("(" + opcode + ") (" + reg + ") (" + addr + ")");
            }
        }
    }
}
