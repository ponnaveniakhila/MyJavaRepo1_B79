package mypractice;

public class FindCount {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4,1,2,1,3,1,};
		
		for(int i=0; i<arr.length;i++) {
			boolean duplicate=false;
			boolean alreadyprinted=false;
			
			
			for (int j=0; j<i;j++) {
				if (arr[i]==arr[j]) {
					alreadyprinted =true;
					break;
				}
			}
			
			for (int j=i+1; j<arr.length;j++) {
				if (arr[i]==arr[j]) {
					duplicate=true;
					break;
				}
			}
			if (duplicate && !alreadyprinted) {
				System.out.println(arr[i]);
			}
		}

	}

}
