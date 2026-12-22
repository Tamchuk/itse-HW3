package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficients = new double[0];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * 
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			this.coefficients[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient
	 * is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int max = 0;

		for (int i = 0; i < coefficients.length; i++) {
			if (coefficients[i] != 0) {
				max = i;
			}
		}

		return max;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (isValidCoefficient(n)) {
			return coefficients[n];
		}

		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it
	 * is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (!isValidCoefficient(n)) {
			// Allocate sufficient array and copy old values
			double[] tmp = new double[n + 1];
			for (int i = 0; i < coefficients.length; i++) {
				tmp[i] = coefficients[i];
			}
			coefficients = tmp;
		}

		coefficients[n] = c;
	}

	/*
	 * Checks that the coefficient exists in the polynomial, i.e. that n is a valid
	 * index.
	 * 
	 * @pre n >= 0
	 */
	private boolean isValidCoefficient(int n) {
		return n < coefficients.length;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new
	 * polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		Polynomial result = new Polynomial(coefficients);
		for (int i = 0; i < polynomial.getDegree() + 1; i++) {
			result.setCoefficient(i, result.getCoefficient(i) + polynomial.getCoefficient(i));
		}

		return result;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new
	 * polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		Polynomial result = new Polynomial(coefficients);
		for (int i = 0; i < coefficients.length; i++) {
			result.setCoefficient(i, getCoefficient(i) * a);
		}

		return result;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0;
		for (int i = 0; i < coefficients.length; i++) {
			double term = getCoefficient(i);
			for (int j = 0; j < i; j++) {
				term *= x;
			}
			result += term;
		}

		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		Polynomial result = new Polynomial();

		for (int i = 1; i < coefficients.length; i++) {
			result.setCoefficient(i - 1, getCoefficient(i) * i);
		}

		return result;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a
	 * local maximum)
	 * of this polynomial, according to this test: the value of the first derivative
	 * at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = getFirstDerivation();
		return firstDerivative.computePolynomial(x) == 0
				&& firstDerivative.getFirstDerivation().computePolynomial(x) != 0;
	}
}
