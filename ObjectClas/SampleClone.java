package ObjectClas;

public class SampleClone implements Cloneable {
	
	int a=10;
	
	{
		System.out.println("Non Static Block Running");
	}
	SampleClone(){
		System.out.println("Constructor Block Running");
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
	
	public static void main(String[] args) throws Exception {
		
		SampleClone s=new SampleClone();
		
		
		System.out.println(s.a);
		
		SampleClone s1=(SampleClone)s.clone();
		System.out.println(s1);
		SampleClone s2=(SampleClone)s.clone();
		System.out.println(s2);
	}
	
}
