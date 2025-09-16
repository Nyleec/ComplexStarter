public class ComplexStarter {
	private double re;
	private double im;
	public ComplexStarter()
	{
		re = 0;im = 0;
	}
	public ComplexStarter(double a, double b)
	{
		re = a;im = b;
	}
	public ComplexStarter(ComplexStarter c)
	{
		this.re = c.getReal();
		this.im = c.getImaginary();
	}
	public String toString()
	{
		String result = "";
		result += re+ " + " + im + "i";
		return result;
	}
	public void add(ComplexStarter c)
	{
		this.re+= c.getReal();
		this.im+=c.getImaginary();

	}
	public static ComplexStarter add(ComplexStarter c1,ComplexStarter c2)
	{
		double a= c1.getReal() + c2.getReal(); double b= c1.getImaginary() +c2.getImaginary();	
		return new ComplexStarter(a,b);
	}
	
	public void multiply(ComplexStarter c)
	{
		
	}
	public static ComplexStarter multiply(ComplexStarter c1,ComplexStarter c2)
	{
		return new ComplexStarter();
	}
	public double squareDistance()
	{
		return 0;
	}
	public double getReal()
	{
		return re;
	}
	public double getImaginary()
	{
		return im;
	}
	public static void main(String[] args)
	{
		ComplexStarter z1 = new ComplexStarter(12, -5);
		ComplexStarter z2 = new ComplexStarter(5, -5);
		ComplexStarter z3;
		z3 = ComplexStarter.add(z1,z2);
		System.out.println(z1);
		System.out.println(z3);
	}
}