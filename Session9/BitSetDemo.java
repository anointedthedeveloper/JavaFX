package Session9;
import java.util.BitSet;
public class BitSetDemo {
    public static void main(String[] args) {
        BitSet b1 = new BitSet(8);
        BitSet b2 = new BitSet(8);
        b1.set(1);
        b1.set(3);
        b1.set(5);
        b2.set(2);
        b2.set(3);
        b2.set(5);
        BitSet and = (BitSet) b1.clone();
        and.and(b2);
        BitSet or = (BitSet) b1.clone();
        or.or(b2);
        BitSet xor = (BitSet) b1.clone();
        xor.xor(b2);
        System.out.println("First BitSet: " + b1);
        System.out.println("Second BitSet: " + b2);
        System.out.println("AND: " + and);
        System.out.println("OR: " + or);
        System.out.println("XOR: " + xor);
    }
}
