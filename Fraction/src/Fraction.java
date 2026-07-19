/*Sameer Taticherla's chapter 7 project. 1/28/2025
 This project's function is to simulate fractions, and their opperators.*/
public class Fraction {
	// Numerator
	private int num;
	//Denominator
	private int denom;
	
	public Fraction(int n, int d) {
		//This is a consructor which takes some input, and initializes the value of the numerator and denominator.
		if (d==0) {
			throw new IllegalArgumentException("This number doesn't work as a fraction");
		}

		this.num = n;
		this.denom = d;
		simplify();
		
	}
	
	public Fraction(int whole) {
		//This is a consructor which takes some input, and initializes the value of the numerator and denominator.
		this.num = whole;
		this.denom = 1;
	}
	
	public Fraction(String fraction) {
		//This is a consructor which takes some input, and initializes the value of the numerator and denominator.
		if (fraction.length() ==4) {
			char sign = fraction.charAt(0);
			char n = fraction.charAt(1);
			char d = fraction.charAt(3);
			if (sign == '+') {
				if (d-48<=0) {
					throw new IllegalArgumentException("This number doesn't work as a fraction");
				}
				
				this.num = n-48;
				this.denom = d-48;
			}
			
			else if (sign == '-') {
				if (d-48==0) {
					throw new IllegalArgumentException("This number doesn't work as a fraction");
				}
				
				this.num = (n-48)*-1;
				this.denom = d-48;
			}
			
		}
		
		else {
			char n = fraction.charAt(0);
			char d = fraction.charAt(2);
			if (d-48==0) {
				throw new IllegalArgumentException("This number doesn't work as a fraction");
			}
			
			this.num = n-48;
			this.denom = d-48;
			simplify();
		}
		
	}
	
	public void simplify() {
		/* This method simplifies a fraction as much is it 
		can and does it by repeatedly finding the gcd of the numerator and denominator.*/
		boolean simplified = false;
		while(!simplified) {
			int c =0;
			int g = Math.max(this.num,this.denom);
			for (int i = 2; i<= g; i++) {
				if (this.num % i == 0 && this.denom % i == 0){
					this.num/=i;
					this.denom/=i;
				}
				
				else {
					c++;
				}
								
			}
			
			if (c==g-1) {
				simplified = true;
			}
			
		}
		
		if (this.num < 0 && this.denom < 0) {
			this.num *= -1;
			this.denom *= -1;
		}
		
	}
	
	public int getNumerator() {
		//This method returns the numerator of the fraction.
		return this.num;
	}
	
	public int getDenominator() {
		//This method returns the denominator of the fraction.
		return this.denom;
	}
	
	public Fraction add(Fraction other) {
		// This method takes this fraction and another fraction and returns a new fraction of their sum.
		int num1 = this.num*other.getDenominator();
		int num2 = other.getNumerator()*this.denom;
		int denomin = this.denom*other.getDenominator();
		Fraction total = new Fraction(num1+num2, denomin);
		return total;
		
	}

	public Fraction subtract(Fraction other) {
		// This method takes this fraction and another fraction and returns a new fraction of their difference.
		int num1 = this.num*other.getDenominator();
		int num2 = other.getNumerator()*this.denom;
		int denomin = this.denom*other.getDenominator();
		Fraction total = new Fraction(num1-num2, denomin);
		return total;
		
	}
	
	public Fraction multiply(Fraction other) {
		// This method takes this fraction and another fraction and returns a new fraction of their product.
		Fraction multi = new Fraction (this.num*other.getNumerator(), this.denom*other.getDenominator());
		return multi;
		
	}
	
	public Fraction divide(Fraction other) {
		// This method takes this fraction and another fraction and returns a new fraction of their quotient.
		int n = other.getNumerator();
		int d = other.getDenominator();
		Fraction divi = new Fraction (d, n);
		return this.multiply(divi);
	}
	
	public String toString() {
		// This method returns the string version of this fraction.
		return (this.num+"/"+this.denom);
	}
	
	public String toMixedNumberString() {
		// This method returns the string version of this fraction in mixed form.
		int n = this.num;
		int d = this.denom;
		int other = 0;
		boolean isNegative = false;
		if(n<0) {
			n*=-1;
			isNegative = true;
		}
		
		while(n>d) {
			n-=d;
			other++;
		}
		
		if(isNegative) {
			return("-"+other+"_"+n+"/"+d);
		}
		
		else {
			return(other+"_"+n+"/"+d);
		}
		
	}
	
	public int compareTo(Fraction other) {
		// This method checks another fraction and this one to check which is bigger.
		int thisNum = this.num*other.getDenominator();
		int otherNum = other.getNumerator()*this.denom;
		return thisNum - otherNum;
	}
	
}
