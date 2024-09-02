package bronze5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main3003 {

	public static void main(String[] args) throws IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		StringBuilder sb = new StringBuilder();
		
		for (int i = 0; i < 6; i++) {
			int a = Integer.parseInt(st.nextToken());
			switch (i) {
			case 0:
				sb.append(1-a).append(" ");
				break;
				
			case 1:
				sb.append(1-a).append(" ");
				break;
				
			case 2:
				sb.append(2-a).append(" ");
				break;
				
			case 3:
				sb.append(2-a).append(" ");
				break;
				
			case 4:
				sb.append(2-a).append(" ");
				break;
				
			case 5:
				sb.append(8-a);
				break;
			}
			
		}
		System.out.println(sb);

	}

}
