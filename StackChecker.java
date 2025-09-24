import java.util.*;
public class StackChecker {
static Scanner sc=new Scanner(System.in);
static Stack<Character> s= new Stack<>();
static String statement;
public static void main(String[] args) {
	System.out.println("To Check Where Your Equation is Balanced or Not ?");
	System.out.print("Enter Your Equation or Statement Here :");
	statement =sc.nextLine();
	if (checker(statement)) {
		System.out.println("The Equation is Balanced");
	} else {
		System.out.println("The Equation is Not Balanced");
	}
}
public static boolean checker(String statement){
	for (int i = 0; i < statement.length(); i++) {
		char ch=statement.charAt(i);
		if (ch=='{'||ch=='['||ch=='(') {
			s.push(ch);
		}
		else if (ch=='}'||ch==']'||ch==')') {
			if (s.isEmpty()) {
				return false;
			}
				if (ch==')' && s.peek()=='(') {
					s.pop();
				}
				else if (ch==']' && s.peek()=='[') {
					s.pop();
					
				}
				else if (ch=='}' && s.peek()=='{') {
					s.pop();
				}
				else {
					return false;
				}
			}
		
		}
	return s.isEmpty();
	}
}
