  class Cal {
    public static void main(String args[]) {
        int x = 50, y = 6, r = 0;
        String s = "+";   // operator

        switch (s) {
            case "+":
                r = x + y;
                System.out.println(r);
                break;

            case "-":
                r = x - y;
                System.out.println(r);
                break;

            case "%":
                r = x % y;
                System.out.println(r);
                break;
                

            case "*":
                r = x * y;
                System.out.println(r);
                break;

            default:
                System.out.println("Invalid operator");
        }
    }
}

