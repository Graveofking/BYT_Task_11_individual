package ex1;

public class Matcher {

	public Matcher() {
	}

	//Long method / mixed responsibilities
	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
		// Redundant comments & redundant default constructor:
		if (expected.length != actual.length) {
			return false;
		}

		for (int i = 0; i < actual.length; i++) {
			int clippedActual = clipToLimit(actual[i], clipLimit);
			if (!isWithinDelta(expected[i], clippedActual, delta)) {
				return false;
			}
		}

		return true;
	}

	//Extract method: isolated clipping
	private int clipToLimit(int value, int clipLimit) {
		return Math.min(value, clipLimit);
	}

	// Guard clauses / early return
	private boolean isWithinDelta(int expectedValue, int actualValue, int delta) {
		return Math.abs((long) expectedValue - actualValue) <= delta;
	}
}