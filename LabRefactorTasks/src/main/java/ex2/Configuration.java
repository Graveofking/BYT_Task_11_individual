package ex2;

import java.util.*;

public class Configuration {
	public int interval;

	public int duration;

	public int departure;

	// Refactored element: Duplicated code & long method:
	public void load(Properties props) throws ConfigurationException {
		interval = parsePositiveInt(props, "interval", "monitor interval", "monitor interval > 0");
		duration = parseMultipleOfInterval(
				props, "duration", "duration", "duration > 0", "duration % interval", interval);
		departure = parseMultipleOfInterval(
				props, "departure", "departure offset", "departure > 0", "departure % interval", interval);
	}

	// Extract method: introduced parsePositiveInt() and parseMultipleOfInterval()
	// Replace exception / guard clauses
	// Unchecked parse failure (bug)
	private int parsePositiveInt(
			Properties props, String key, String missingMessage, String nonPositiveMessage)
			throws ConfigurationException {
		String rawValue = props.getProperty(key);
		if (rawValue == null) {
			throw new ConfigurationException(missingMessage);
		}

		final int value;
		try {
			value = Integer.parseInt(rawValue.trim());
		} catch (NumberFormatException ex) {
			throw new ConfigurationException(nonPositiveMessage, ex);
		}

		if (value <= 0) {
			throw new ConfigurationException(nonPositiveMessage);
		}

		return value;
	}
	private int parseMultipleOfInterval(
			Properties props,
			String key,
			String missingMessage,
			String nonPositiveMessage,
			String moduloMessage,
			int intervalValue)
			throws ConfigurationException {
		int value = parsePositiveInt(props, key, missingMessage, nonPositiveMessage);
		if ((value % intervalValue) != 0) {
			throw new ConfigurationException(moduloMessage);
		}
		return value;
	}
}
