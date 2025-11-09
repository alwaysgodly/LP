public class instruction {
    String label, opcode, operand1, operand2;

    public instruction(String label, String opcode, String operand1, String operand2) {
        this.label = label;
        this.opcode = opcode;
        this.operand1 = operand1;
        this.operand2 = operand2;
    }
}
