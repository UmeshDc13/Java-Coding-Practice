package com.Logical.operators;

public class WeatherCheck {

	public static void main(String[] args) {
		// Check that arguments are provided in pairs (temp + humidity per day)
		if (args.length == 0 || args.length % 2 != 0) {
			System.out.println("Please pass pairs of temperature and humidity values.");
			System.out.println("Example: java WeatherCheck 32 45 28 60 35 40");
			return;
		}

		int day = 1;
		boolean found = false;

		// Step by 2 (i += 2) because each day uses two arguments: args[i] and args[i + 1]
		for (int i = 0; i < args.length; i += 2) {
			double temperature = Double.parseDouble(args[i]);
			double humidity = Double.parseDouble(args[i + 1]);

			// Relational (> and <) + Logical AND (&&)
			if (temperature > 30 && humidity < 50) {
				System.out.println("Day " + day + ": Temp = " + temperature + "°C, Humidity = " + humidity + "%");
				found = true;
			}

			day++;
		}

		if (!found) {
			System.out.println("No days matched both conditions (Temp > 30°C and Humidity < 50%).");
		}
	}
}
