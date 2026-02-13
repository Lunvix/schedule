import java.util.ArrayList;

public class CanAttend {

	public static boolean canAttend(ArrayList<MeetingInterval> meetings) {

		for (int i = 0; i < meetings.size(); i++) {
			for (int j = i + 1; j < meetings.size(); j++) {

				MeetingInterval a = meetings.get(i);
				MeetingInterval b = meetings.get(j);

				if (a.getStart() < b.getEnd() && b.getStart() < a.getEnd()) {
					return false;
				}
			}
		}
		return true;
	}

	public static void main(String[] args) {

		ArrayList<MeetingInterval> meet = new ArrayList<>();
		for (int i = 0; i < 10; i++) {
			int start = (int) (Math.random() * 2399);
			int end = start + (int) (Math.random() * (2399 - start));
			meet.add(new MeetingInterval(start, end));
		}

		System.out.println(meet);
		System.out.println(
			canAttend(meet)
			? "No conflicts detected"
			: "Conflicting meetings detected"
		);

		ArrayList<MeetingInterval> test1 = new ArrayList<>();
		test1.add(new MeetingInterval(900, 1000));
		test1.add(new MeetingInterval(1030, 1130));
		test1.add(new MeetingInterval(1200, 1300));
		System.out.println("Test 1 (should be true): " + canAttend(test1));

		ArrayList<MeetingInterval> test2 = new ArrayList<>();
		test2.add(new MeetingInterval(900, 1100));
		test2.add(new MeetingInterval(1000, 1200));
		System.out.println("Test 2 (should be false): " + canAttend(test2));

		ArrayList<MeetingInterval> test3 = new ArrayList<>();
		test3.add(new MeetingInterval(800, 900));
		test3.add(new MeetingInterval(900, 1000));
		System.out.println("Test 3 (should be true): " + canAttend(test3));
	}
}
