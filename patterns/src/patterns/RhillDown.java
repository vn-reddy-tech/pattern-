package patterns;

public class RhillDown {
	
	 public static void main(String[] args) {
	        for(int k=5;k>=1;k--){
	            for(int j=4;j>=k;j--){
	                System.out.print(" ");
	            }
	            for(int i=1;i<=k;i++){
	                System.out.print("*");
	            }

	            System.out.println();
	        }
	        
	    }
}
