class A { 
    int bal = 100;

    synchronized void w() {
        bal -= 50;
        System.out.println("Widraw " + bal);
        System.out.println("remaining " + bal);
    }
}

class Main2 {
    public static void main(String[] a) {
        A x = new A();
        new Thread(x::w).start();
        new Thread(x::w).start();
    }
}
