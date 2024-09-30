package yoochan;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

	public static void main(String[] ags) throws IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();
		
		int n = st.countTokens();
		int a = n*2;
		int[] lim = new int[n];
		int[] nums = new int[n];
		
		int j =0;
		for (int i = 0; i < a; i++) {
			if (i%2==1) {
				lim[j]=i;
				j++;
			} 
		}
	
		for (int i = 0; i < n; i++) {
			int num = Integer.parseInt(st.nextToken());
			nums[i]=num;
		}
		System.out.println(Arrays.toString(lim));
		System.out.println(Arrays.toString(nums));
		
		int cha =0;
		for (int i = 0; i < nums.length; i++) {
			nums[i]=nums[i]+cha;
			cha = nums[i]-lim[i];
			if (cha>0) {
				sb.append(lim[i]+" ");
			}else {
				sb.append(nums[i]+" ");
			}
		}
		
		System.out.println(sb);
		
	}
}

