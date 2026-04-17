
public class Main {

	public static void main(String[] args) {
		
		
		System.out.println(Sample.classField);
		Sample.classMethod();
		
		Sample s1 = new Sample();
		System.out.println(s1.instanceField);
		s1.instanceMethod();

		System.out.println(s1.classField);
		s1.classMethod();
		
	}

}
