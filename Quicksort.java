import java.util.*;

class Quicksort{

	public void quick(int[] A,int l,int r){
		if(l<r){
			int s=Partition(A,l,r);
			quick(A,l,s);
			quick(A,s+1,r);
		}
	}

	public int Partition(int [] A,int l,int r){
		int p=A[l];   // pivot
		int i=l-1;
		int j=r+1;

		while(true){
			do{
				i++;
			}while(A[i]<p);

			do{
				j--;
			}while(A[j]>p);

			if(i>=j)
				return j;

			int temp=A[i];
			A[i]=A[j];
			A[j]=temp;
		}
	}

	public static void main(String[] args){

		Scanner in= new Scanner (System.in);
		Quicksort q = new Quicksort();

		int n=in.nextInt();
		int[] A=new int[n];

		for(int i=0;i<n;i++)
			A[i]=in.nextInt();

		q.quick(A,0,n-1);

		for(int X:A)
			System.out.print(X+" ");
	}
}
