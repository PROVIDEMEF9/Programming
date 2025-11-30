class Complex {
    private double real;
    private double imag;
    public Complex() {
        this(0.0, 0.0);
    }
    public Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }
    public Complex(Complex other) {
        this.real = other.real;
        this.imag = other.imag;
    }
    public void showComplex() {
        System.out.println("Complex number: " + real + " + " + imag + "i");
    }
    public Complex addComplex(Complex other) {
        return new Complex(this.real + other.real, this.imag + other.imag);
    }
    public Complex subtractComplex(Complex other) {
        return new Complex(this.real - other.real, this.imag - other.imag);
    }
    public Complex multiplyComplex(Complex other) {
        double newReal = this.real * other.real - this.imag * other.imag;
        double newImag = this.real * other.imag + this.imag * other.real;
        return new Complex(newReal, newImag);
    }
}
public class ComplexDemo {
    public static void main(String[] args) {
        Complex c1 = new Complex(3, 2);
        c1.showComplex();
        Complex c2 = new Complex(9, 5);
        c2.showComplex();
        Complex sum = c1.addComplex(c2);
        System.out.print("Sum of ");
        sum.showComplex();
        Complex difference = c1.subtractComplex(c2);
        System.out.print("Difference of ");
        difference.showComplex();
        Complex product = c1.multiplyComplex(c2);
        System.out.print("Product of ");
        product.showComplex();
    }
}