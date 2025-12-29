package sample;

public class ComplexNumber {
    private int r;
    private int i;

    public ComplexNumber() {
    }

    public ComplexNumber(int r, int i) {
        this.r = r;
        this.i = i;
    }

    public void plus(ComplexNumber c2) {
        this.r += c2.getR();
        this.i += c2.getI();
    }

    public void multiply(ComplexNumber c2) {
        this.r = (this.r * c2.getR()) - (this.i * c2.getI());
        this.i = (this.r * c2.getI()) + (this.i * c2.getR());
    }

    public void print() {
        System.out.printf(this.r + " + " + "i" + this.i);
    }

    public int getR() {
        return r;
    }

    public void setR(int r) {
        this.r = r;
    }

    public int getI() {
        return i;
    }

    public void setI(int i) {
        this.i = i;
    }
}
