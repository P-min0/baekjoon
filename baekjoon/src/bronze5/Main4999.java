package bronze5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main4999 {

	public static void main(String[] args) throws IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String ah1 = br.readLine();
		String ah2 = br.readLine();
		
		if (ah1.length()<ah2.length()) {
			System.out.println("no");
		}else {
			System.out.println("go");
		}
	}

}
