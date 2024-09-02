package bronze5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main2744 {

	public static void main(String[] args) throws IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		String word = br.readLine();
		char ch;

		for (int i = 0; i < word.length(); i++) {
			if (Character.isUpperCase(word.charAt(i)) == true) {
				ch = Character.toLowerCase(word.charAt(i));
				sb.append(ch);
			} else {
				ch = Character.toUpperCase(word.charAt(i));
				sb.append(ch);
			}
		}
		System.out.println(sb);
	}

}
