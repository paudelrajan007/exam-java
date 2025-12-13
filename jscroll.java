import javax.swing.*;
class jscroll {
    public static void main(String[] args) {
        JTextArea ta = new JTextArea(10,20);
        JScrollPane sp = new JScrollPane(ta);
        JFrame f = new JFrame();
        f.add(sp);
        f.setSize(300,200);
        f.setVisible(true);
    }
}
