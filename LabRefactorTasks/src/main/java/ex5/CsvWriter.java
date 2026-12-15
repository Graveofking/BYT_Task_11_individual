package ex5;
//Divergent changeformatting rules (quoting,
//escaping quotes, comma joining) and output writing (printing to System.out) are mixed together,
//so changing how CSV lines are formatted or where output goes forces changes in the same class.
//Duplicated / nested loop scanning writeField() scanned the string with indexOf() for ',' and '"',
//and then writeQuoted() looped over every character again to escape '"'.
//Extract method & decompose conditional
//Replace loop with clean helper logic
public class CsvWriter {
	private static final char FIELD_SEPARATOR = ',';
	private static final char QUOTE_CHAR = '\"';
	private static final String ESCAPED_QUOTE = "\"\"";

	//Extract method / Separate query from output (write).
	public void write(String[][] lines) {
		for (int i = 0; i < lines.length; i++) {
			System.out.println(formatLine(lines[i]));
		}
	}

	//Extract method (formatLine).
	private String formatLine(String[] fields) {
		if (fields.length == 0) {
			return "";
		}

		StringBuilder line = new StringBuilder();
		line.append(formatField(fields[0]));

		for (int i = 1; i < fields.length; i++) {
			line.append(FIELD_SEPARATOR);
			line.append(formatField(fields[i]));
		}

		return line.toString();
	}

	//Extract method (formatField).
	private String formatField(String field) {
		if (needsQuoting(field)) {
			return QUOTE_CHAR + escapeQuotes(field) + QUOTE_CHAR;
		}
		return field;
	}

	// Extract method (needsQuoting).
	private boolean needsQuoting(String field) {
		return field.indexOf(FIELD_SEPARATOR) != -1 || field.indexOf(QUOTE_CHAR) != -1;
	}

	// Extract method (escapeQuotes).
	private String escapeQuotes(String field) {
		StringBuilder escaped = new StringBuilder(field.length());
		for (int i = 0; i < field.length(); i++) {
			char current = field.charAt(i);
			if (current == QUOTE_CHAR) {
				escaped.append(ESCAPED_QUOTE);
			} else {
				escaped.append(current);
			}
		}
		return escaped.toString();
	}
}