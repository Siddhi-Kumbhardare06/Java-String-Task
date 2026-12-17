package dec17practice;
import java.util.*;
public class A {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String: ");
		String s = sc.nextLine();
		A r = new A();
		r.reverword(s);
		System.out.println();
		r.reverse(s);
		System.out.println();
		r.lowercase(s);
		System.out.println();
		System.out.println("Enter String: ");
		String s1 = sc.nextLine();
		r.removespace(s1);
		sc.close();
	}
		
		public void reverse(String str) {
			System.out.println("Reverse Sentense : ");
			String rev="";
			String word = "";
			for (int i = 0; i < str.length(); i++) {
				if(str.charAt(i) != ' ') {
					word = word + str.charAt(i);
				}
				else {
					rev = word + " " + rev;
					word = "";
				}
			}
			rev = word + " " + rev;
			System.out.println(rev);
		}
		
		public void reverword(String s) {
			System.out.println("Reverse Word : ");
			String result = "";
			String word = "";
			for (int i = 0; i < s.length(); i++) {
				if(s.charAt(i) != ' ') {
					word = s.charAt(i) + word;
				}
				else {
					result = result + word + " ";
					word = "";
				}
			}
			result = result + word;
			System.out.println(result);
		}
		
		public void lowercase(String str) {
			String s = new String ("ORANge is A Fruit or a cOlor");
			StringBuffer stringBuffer2 = new StringBuffer(s);

			stringBuffer2.replace(1, 4, "ran");
			stringBuffer2.setCharAt(23, 'C');
			stringBuffer2.setCharAt(24, 'o');
			System.out.println(stringBuffer2);
		}
		
		public void removespace(String s1) {
				if (s1.contains(" ")) 
				{
					String str = s1.replaceAll(" ", "");
					System.out.println(str);
				}
		}
	}
