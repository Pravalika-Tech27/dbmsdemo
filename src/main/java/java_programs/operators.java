package java_programs;

public class operators {

        public static void main(String[] args) {

            int a = 10, b = 5;

            System.out.println("Arithmetic Operators:");
            System.out.println("Addition: " + (a + b));
            System.out.println("Subtraction: " + (a - b));
            System.out.println("Multiplication: " + (a * b));
            System.out.println("Division: " + (a / b));
            System.out.println("Modulus: " + (a % b));

            System.out.println("\nRelational Operators:");
            System.out.println("Equal: " + (a == b));
            System.out.println("Not Equal: " + (a != b));
            System.out.println("Greater: " + (a > b));
            System.out.println("Less: " + (a < b));
            System.out.println("Greater or Equal: " + (a >= b));
            System.out.println("Less or Equal: " + (a <= b));

            System.out.println("\nLogical Operators:");
            System.out.println("AND: " + (a > 5 && b < 10));
            System.out.println("OR: " + (a > 15 || b < 10));
            System.out.println("NOT: " + !(a > b));

            System.out.println("\nAssignment Operators:");
            int c = 10;
            System.out.println("Initial value: " + c);
            c += 5;
            System.out.println("Add and Assign: " + c);
            c -= 3;
            System.out.println("Subtract and Assign: " + c);
            c *= 2;
            System.out.println("Multiply and Assign: " + c);
            c /= 4;
            System.out.println("Divide and Assign: " + c);
            c %= 3;
            System.out.println("Modulus and Assign: " + c);

            System.out.println("\nUnary Operators:");
            int x = 5;
            System.out.println("Unary Plus: " + (+x));
            System.out.println("Unary Minus: " + (-x));
            System.out.println("Increment: " + (++x));
            System.out.println("Decrement: " + (--x));

            System.out.println("\nBitwise Operators:");
            System.out.println("AND: " + (a & b));
            System.out.println("OR: " + (a | b));
            System.out.println("XOR: " + (a ^ b));
            System.out.println("Complement: " + (~a));

            System.out.println("\nShift Operators:");
            System.out.println("Left Shift: " + (a << 1));
            System.out.println("Right Shift: " + (a >> 1));
            System.out.println("Unsigned Right Shift: " + (a >>> 1));

            System.out.println("\nTernary Operator:");
            int max = (a > b) ? a : b;
            System.out.println("Maximum: " + max);

            System.out.println("\nInstanceof Operator:");
            String name = "Java";
            System.out.println(name instanceof String);
        }
    }


