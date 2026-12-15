package ex4;

public class Person {
	public String last;
	public String first;
	public String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	// Move method
	public String formatFirstMiddleLast() {
		StringBuilder sb = new StringBuilder(first).append(" ");
		appendMiddleWithTrailingSpace(sb);
		return sb.append(last).toString();
	}

	//Move method
	public String formatLastFirstMiddle() {
		StringBuilder sb = new StringBuilder(last).append(", ").append(first);
		appendLeadingSpaceAndMiddle(sb);
		return sb.toString();
	}

	// Extract method
	private void appendMiddleWithTrailingSpace(StringBuilder sb) {
		if (middle != null) {
			sb.append(middle).append(" ");
		}
	}

	// Extract method
	private void appendLeadingSpaceAndMiddle(StringBuilder sb) {
		if (middle != null) {
			sb.append(" ").append(middle);
		}
	}
}