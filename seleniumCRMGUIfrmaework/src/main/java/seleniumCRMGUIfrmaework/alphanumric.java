package seleniumCRMGUIfrmaework;

public class alphanumric {
	public static void main(String[] args) {
		int n=20;
		String a="ABCDEFGHIJKLMNOPQRSTUVWXYZ12345677889abcdefghtyuoilpmncsdwzq";
         StringBuilder b=new StringBuilder();
         for(int i=0;i<=n;i++)
        		 {
        	 int in=(int)(a.length()*Math.random());
        	 b.append(a.charAt(in));
        	 
        	 
        	 
        		 }
        System.out.println(b);
	}

}
 