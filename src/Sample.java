
public class Sample {
	
	String instanceField = "インスタンスフィールド";
	static String classField = "クラスフィールド";
	
	void  instanceMethod(){
		System.out.println("どうも" + instanceField + "です");
		
	}
	
	static void classMethod(){
		System.out.println("どうも" + instanceField  + "です");//エラーになる仕様
	}

}
