package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
    public static int num;
	public A2 getA(int num){
        B2.num = num;
        return (A2) new B2();
    }

    @Override
    public String foo(String str) {
        return str.substring(0, str.length() / (B2.num + 1));
    }
}
