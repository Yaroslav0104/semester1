package semester1.practice10.homework;

public class Task3NumericalCalculusAndRootPolymorphism {
    public static void main(String[] args) {
        double[] rawCoeffs = {-5.0, -2.0, 0.0, 1.0};
        PolynomialFunction poly = new PolynomialFunction(rawCoeffs);
        rawCoeffs[0] = 999.0;

        DampedHarmonyFunction damped = new DampedHarmonyFunction(4.0, 0.5, 2.0);
        StepHeavisideFunction step = new StepHeavisideFunction(1.5, 2.0, 5.0);

        AbstractMathFunction[] functions = {poly, damped, step};
        System.out.println("Дослідження поліморфного масиву AbstractMathFunction[3] на відрізку [0.00; 3.00]:\n");

        for (int i = 0; i < functions.length; i++) {
            AbstractMathFunction fn = functions[i];
            System.out.printf("%d. Функція: %s [%s]%n", i + 1, fn.getFormulaTitle(), fn.getClass().getSimpleName());

            int steps = (fn instanceof StepHeavisideFunction) ? 1000 : 100;
            double integral = fn.integrateSimpson(0.0, 3.0, steps);
            System.out.printf("   -> Інтеграл Сімпсона на [0.0; 3.0] (N=%d): %.6f%n", steps, integral);

            if (fn instanceof NewtonRootFindable rf) {
                double testX = (fn instanceof PolynomialFunction) ? 2.0 : 1.0;
                double x0 = (fn instanceof PolynomialFunction) ? 2.0 : 0.7;
                double root = rf.findRootNewton(x0, 100);

                System.out.printf("   -> [Differentiable1D] Похідна f'(%.1f): аналітична = %.6f | чисельна = %.6f%n",
                        testX, rf.derivative(testX), rf.numericalDerivative(testX));
                System.out.printf("   -> [NewtonRootFindable] Корінь f(x) = 0 (старт x0=%.1f): x* = %.7f (Перевірка f(x*) = %.2e)%n",
                        x0, root, rf.evaluate(root));
            } else {
                System.out.println("   -> [Info] Функція розривна (не реалізує Differentiable1D / NewtonRootFindable) — пошук дотичних пропущено.");
            }
            System.out.println();
        }

        System.out.println("==============================================================================");
    }
}