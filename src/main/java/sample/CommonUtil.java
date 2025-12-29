package sample;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class CommonUtil {
	public static LocalDateTime getExpectedPaymentDate(LocalDate deliveryDate, int noOfDays, String daysString) {
		LocalDate futureDate = deliveryDate.plusDays(noOfDays);
		String[] days = daysString.split(",");
		List<Integer> daysOfWeeks = new ArrayList<Integer>();
		for (String day : days) {
			switch (day) {
			case "Monday":
				daysOfWeeks.add(1);
				break;
			case "Tuesday":
				daysOfWeeks.add(2);
				break;
			case "Wednesday":
				daysOfWeeks.add(3);
				break;
			case "Thursday":
				daysOfWeeks.add(4);
				break;
			case "Friday":
				daysOfWeeks.add(5);
			default:
				break;
			}
		}
		DayOfWeek nextDay = DayOfWeek.of(daysOfWeeks.get(0));
		for (int dayOfWeek : daysOfWeeks) {
			if (dayOfWeek > futureDate.getDayOfWeek().getValue()) {
				nextDay = DayOfWeek.of(dayOfWeek);
				break;
			}
		}
		LocalDateTime paymentDate = futureDate.with(TemporalAdjusters.next(nextDay)).atStartOfDay();
		return paymentDate;
	}
}
