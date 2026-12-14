package semester1.practice10;

class Matrix2x2 {
    protected final double a11, a12, a21, a22;

    public Matrix2x2(double a11, double a12, double a21, double a22) {
        this.a11 = a11; this.a12 = a12; this.a21 = a21; this.a22 = a22;
    }

    public double determinant() { return a11 * a22 - a12 * a21; }
}

interface InvertibleMatrix {
    Matrix2x2 inverse();
}

interface OrthogonalMatrix {
    boolean checkOrthogonality();
}

class RotationMatrix2x2 extends Matrix2x2 implements InvertibleMatrix, OrthogonalMatrix {
    public RotationMatrix2x2(double angle) {
        super(Math.cos(angle), -Math.sin(angle), Math.sin(angle), Math.cos(angle));
    }

    @Override
    public Matrix2x2 inverse() {
        double det = determinant();
        return new Matrix2x2(a22 / det, -a12 / det, -a21 / det, a11 / det);
    }

    @Override
    public boolean checkOrthogonality() { return Math.abs(Math.abs(determinant()) - 1.0) < 1e-6; }
}

class SingularMatrix2x2 extends Matrix2x2 {
    public SingularMatrix2x2(double a11, double a12, double a21, double a22) {
        super(a11, a12, a21, a22);
    }
}
