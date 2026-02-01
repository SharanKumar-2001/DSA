package recursion.com;

public class Skip_A_word_From_String {

	public static void main(String[] args) {

		String name = "bcdefappleds";
		System.out.println(skipapple(name));

	}

	static String skipapple(String name) {

		if (name.isEmpty()) {
			return "";
		}
		if (name.startsWith("apple")) {
			return skipapple(name.substring(5));
		} else {
			return name.charAt(0) + skipapple(name.substring(1));
		}

	}

	static String skipAppleNotApp(String name) {

		if (name.isEmpty()) {
			return "";
		}
		if (name.startsWith("apple") && !name.startsWith("app")) {
			return skipapple(name.substring(5));
		} else {
			return name.charAt(0) + skipapple(name.substring(1));
		}

	}

}
