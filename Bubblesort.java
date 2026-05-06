import java.util.*;
public class Bubblesort{
	public void bubble(int [] A){
		int n=A.length;
		for(int i=0;i<n-1;i++){
			for(int j=0;j<n-1-i;j++){
				if (A[j]>A[j+1]){
					int temp=A[j];
					A[j]=A[j+1];
					A[j+1]=temp;
				}
			}
	System.out.print("Array pass"+(i+1)+":");
	for(int k=0;k<n;k++){
		System.out.print(A[k]+" ");
	}
	System.out.println();
   }
	System.out.print("Sorted Array: ");
        for (int x : A) {
            System.out.print(x + " ");
        }
    }
	
   public static void main(String[] args)
	{
		Bubblesort b=new Bubblesort();
		Scanner in=new Scanner(System.in);
		int n=in.nextInt();
		System.out.printf("Enter %d elements", n);
		int [] A=new int[n];		
		for(int i=0;i<n;i++){
			System.out.println("Element"+(i+1));
			A[i]=in.nextInt();
		}
		b.bubble(A);
	}
}