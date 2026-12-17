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
		r.reverseSentence(s);
		System.out.println();
		System.out.println("Enter a String: ");
		String s3 = sc.nextLine();
		r.lowercase(s3);
		System.out.println();
		System.out.println("Enter String: ");
		String s1 = sc.nextLine();
		r.removespace(s1);
		sc.close();
	}
		
		public void reverseSentence(String str) {
			System.out.println("Reverse Word : ");
			String[] words=str.split(" ");
			String res="";
			for(int i=words.length-1; i>=0; i--) {
				if(!words[i].equals("")) {
					res=res+words[i]+ " ";
				}
			}
			System.out.println(res.trim());
		}
		
		public void reverword(String s) {
			System.out.println("Reverse Word : ");
			String[]words = s.split(" "); 
			String result = "";
			for (int i = 0; i < words.length; i++) {
				if(!words[i].equals("")) {
					String rev="";
				for(int j=words[i].length()-1; j>=0; j--) {
					rev = rev+words[i].charAt(j);
				}
				result = result + rev+ " ";
				}
			}
			System.out.println(result.trim());
		}
		
		public void lowercase(String str) {
			String s2 ="";
			for(int i = 0; i < str.length(); i++) {
				char ch1 = str.charAt(i);
				if(i==0 || str.charAt(i-1)==' ') {
					if(ch1>='a' && ch1<='z') {
						ch1=(char)(ch1-32);
					}
				}
				else {
					if(ch1>='A' && ch1<='Z') {
						ch1=(char)(ch1+32);
					}
				}

				s2=s2+ch1;
			}
			System.out.println(s2);
		}	
	
		public void removespace(String s1) {
				if (s1.contains(" ")) 
				{
					String str = s1.replaceAll(" ", "");
					System.out.println(str);
				}
				else
					System.out.println(s1);
		}
	}
