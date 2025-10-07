/* IMPORTANT: Multiple classes and nested static classes are supported */

import java.util.*;
// Warning: Printing unwanted or ill-formatted data to output will cause the test cases to fail

class TestClass {
    public static void main(String args[] ) throws Exception {
		Scanner sc = new Scanner(System.in);
        int T = sc.nextInt(); // number of test cases
       
        for (int t = 0; t < T; t++) {
            int n = sc.nextInt(); // length of the string (not actually needed in implementation)
            sc.nextLine(); // consume the newline character
           
            String s = sc.nextLine(); // the string
        // Write your code here
		Map<Character, Integer> mystrmap=new HashMap<>();
		for (char ch : s.toCharArray()) {
    		mystrmap.put(ch, mystrmap.getOrDefault(ch, 0) + 1);
		}
		 int result = mystrmap.values().stream()
                             .mapToInt(val -> val % 2)
                             .sum();
		if(result>0){
			System.out.println(result-1);
		}else
		System.out.println(0);
		}
		sc.close();
    }
}
