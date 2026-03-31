package part02;

import part01.BookStatus;
import part01.BookType;
import part01.Library;
import part01.LibraryBook;

public class TestApp {
	public static void main(String[] args) {
		testBorrowBook();

		testreturnBook();

		testList();

		testList_with_status();
		testMostPopular();
		testSearch();
		testAdd();
	}

	public static void testBorrowBook() {

		// Test data ...

		boolean expected;
		boolean actual;

		Library object1 = new Library();
		LibraryBook object2 = new LibraryBook("Game of thrones", "George R Martin", "1234567889", BookType.FICTION, 2,
				"It is the best selling novel", 2.34);
		object2.setImage("images\\b9.jpg");
		object1.add(object2);

		System.out.println("TC1 - testing borrowing available books");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");

		expected = true;
		actual = object1.borrowBook(object2.getId());
		System.out.println("Expected Result: " + expected + ", Actual Result: " + actual);
		if (actual == expected) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC1\n");

		System.out.println("TC2 - testing borrowing withdrawn books'");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");

		object2.setStatus(BookStatus.WITHDRAWN);
		expected = false;
		actual = object1.borrowBook(object2.getId());
		System.out.println("Expected Result: " + expected + ", Actual Result: " + actual);
		if (actual == expected) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC2\n");

		System.out.println("TC3 - testing borrowing on loan books'");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
		object1.borrowBook(object2.getId());

		expected = false;
		actual = object1.borrowBook(object2.getId());
		System.out.println("Expected Result: " + expected + ", Actual Result: " + actual);
		if (actual == expected) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC3\n");

	}

	public static void testreturnBook() {

		boolean expected;
		boolean actual;

		Library object1 = new Library();
		LibraryBook object2 = new LibraryBook("Game of thrones", "George R Martin", "1234567889", BookType.FICTION, 2,
				"It is the best selling novel", 2.34);
		object2.setImage("images\\b9.jpg");
		object1.add(object2);

		System.out.println("TC4 - testing returning available books ");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");

		expected = false;
		actual = object1.returnBook(object2.getId());
		System.out.println("Expected Result: " + expected + ", Actual Result: " + actual);
		if (actual == expected) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC4\n");

		System.out.println("TC5 - testing returning withdrawn books'");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
		object2.setStatus(BookStatus.WITHDRAWN);
		expected = false;
		actual = object1.returnBook(object2.getId());
		System.out.println("Expected Result: " + expected + ", Actual Result: " + actual);
		if (actual == expected) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC5\n");

		System.out.println("TC6 - testing returning on loan books");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
		object2.setStatus(BookStatus.ON_LOAN);
		expected = true;
		actual = object1.returnBook(object2.getId());
		System.out.println("Expected Result: " + expected + ", Actual Result: " + actual);
		if (actual == expected) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC6\n");

	}

	public static void testList() {
		System.out.println("TC7 - testing list with books ");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
		boolean x = true;
		LibraryBook[] actual;
		Library object1 = new Library();
		LibraryBook object2 = new LibraryBook("Game of thrones", "George R Martin", "1234567889", BookType.FICTION, 2,
				"It is the best selling novel", 2.34);
		object2.setImage("images\\b9.jpg");
		object1.add(object2);
		LibraryBook object4 = new LibraryBook("It ends with us", "Colin Grover", "1222333333", BookType.REFERENCE, 6,
				"It is a romantic novel", 10.6);
		object4.setImage("images\\b6.jpg");
		object1.add(object4);
		LibraryBook[] expected = { object2, object4 };
		actual = object1.list();

		System.out.println("Expected result: ");
		for (int i = 0; i < expected.length; i++) {
			System.out.println(expected[i]);
		}
		System.out.print("Actual result: ");
		System.out.println();
		for (int j = 0; j < actual.length; j++) {
			System.out.println(actual[j]);
		}
		for (int i = 0; i < actual.length; i++) {
			if (actual[i] != expected[i]) {
				x = false;
			}
		}

		if (x == true) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC7\n");

	}

	public static void testList_with_status() {
		boolean x = true;
		LibraryBook[] actual;
		System.out.println("TC8 - testing list with books status ");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
		Library object1 = new Library();
		LibraryBook object2 = new LibraryBook("Game of thrones", "George R Martin", "1234567889", BookType.FICTION, 2,
				"It is the best selling novel", 2.34);
		object2.setImage("images\\b9.jpg");
		object1.add(object2);
		LibraryBook object4 = new LibraryBook("It ends with us", "Colin Grover", "1222333333", BookType.REFERENCE, 6,
				"It is a romantic novel", 10.6);
		object4.setImage("images\\b6.jpg");
		object1.add(object4);

		LibraryBook object3 = new LibraryBook("Fault in our stars", "michael jackson", "2223334445",
				BookType.NON_FICTION, 1, "It is a inspiring novel", 5.7);
		object3.setImage("images\\b4.jpg");
		object1.add(object3);

		object2.setStatus(BookStatus.WITHDRAWN);
		object3.setStatus(BookStatus.AVAILABLE);
		object4.setStatus(BookStatus.WITHDRAWN);
		LibraryBook[] expected = { object2, object4 };
		actual = object1.list(BookStatus.WITHDRAWN);
		System.out.println("Expected result: ");
		for (int i = 0; i < expected.length; i++) {
			System.out.println(expected[i]);
		}
		System.out.print("Actual result: ");
		System.out.println();
		for (int j = 0; j < actual.length; j++) {
			System.out.println(actual[j]);
		}
		for (int i = 0; i < actual.length; i++) {
			if (actual[i] != expected[i]) {
				x = false;
			}
		}
		if (x == true) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC8\n");

		System.out.println("TC9 - testing list with books status ");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
		actual = object1.list(BookStatus.AVAILABLE);
		LibraryBook[] expected2 = { object3 };
		System.out.println("Expected result: ");
		for (int i = 0; i < expected2.length; i++) {
			System.out.println(expected2[i]);
		}
		System.out.print("Actual result: ");
		System.out.println();
		for (int j = 0; j < actual.length; j++) {
			System.out.println(actual[j]);
		}
		for (int i = 0; i < actual.length; i++) {
			if (actual[i] != expected2[i]) {
				x = false;
			}
		}
		if (x == true) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC9\n");
	}

	public static void testMostPopular() {
		boolean x = true;
		System.out.println("TC10 - testing ordering books by most popular  ");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");
		Library object1 = new Library();
		LibraryBook object2 = new LibraryBook("Game of thrones", "George R Martin", "1234567889", BookType.FICTION, 2,
				"It is the best selling novel", 2.34);
		object2.setImage("images\\b9.jpg");
		object1.add(object2);
		LibraryBook object4 = new LibraryBook("It ends with us", "Colin Grover", "1222333333", BookType.REFERENCE, 6,
				"It is a romantic novel", 10.6);
		object4.setImage("images\\b6.jpg");
		object1.add(object4);

		LibraryBook object3 = new LibraryBook("Fault in our stars", "michael jackson", "2223334445",
				BookType.NON_FICTION, 1, "It is a inspiring novel", 5.7);
		object3.setImage("images\\b4.jpg");
		object1.add(object3);
		object2.setLoanCount(4);
		object3.setLoanCount(7);
		object4.setLoanCount(18);
		LibraryBook[] expected3 = { object4, object3, object2 };
		LibraryBook[] actual = object1.mostPopular();
		System.out.println("Expected result: ");
		for (int i = 0; i < expected3.length; i++) {
			System.out.println(expected3[i]);
		}
		System.out.print("Actual result: ");
		System.out.println();
		for (int j = 0; j < actual.length; j++) {
			System.out.println(actual[j]);
		}
		for (int i = 0; i < actual.length; i++) {
			if (actual[i] != expected3[i]) {
				x = false;
			}
		}
		if (x == true) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC10\n");

	}

	public static void testSearch() {
		System.out.println("TC11 - testing searching book by ID  ");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");

		Library object1 = new Library();
		LibraryBook object2 = new LibraryBook("Game of thrones", "George R Martin", "1234567889", BookType.FICTION, 2,
				"It is the best selling novel", 2.34);
		object2.setImage("images\\b9.jpg");
		object1.add(object2);
		LibraryBook object4 = new LibraryBook("It ends with us", "Colin Grover", "1222333333", BookType.REFERENCE, 6,
				"It is a romantic novel", 10.6);
		object4.setImage("images\\b6.jpg");
		object1.add(object4);

		LibraryBook object3 = new LibraryBook("Fault in our stars", "michael jackson", "2223334445",
				BookType.NON_FICTION, 1, "It is a inspiring novel", 5.7);
		object3.setImage("images\\b4.jpg");
		object1.add(object3);

		LibraryBook expected3 = object4;
		LibraryBook actual = object1.Search(object4.getId());
		System.out.println("Expected Result: " + expected3 + "\nActual Result: " + actual);
		if (expected3 == actual) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}
		System.out.println("End TC11\n");
	}

	public static void testAdd() {
		System.out.println("TC12 - testing add books");
		System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~");

		Library object1 = new Library();
		LibraryBook object2 = new LibraryBook("Game of thrones", "George R Martin", "1234567889", BookType.FICTION, 2,
				"It is the best selling novel", 2.34);
		object2.setImage("images\\b9.jpg");
		object1.add(object2);
		LibraryBook object4 = new LibraryBook("It ends with us", "Colin Grover", "1222333333", BookType.REFERENCE, 6,
				"It is a romantic novel", 10.6);
		object4.setImage("images\\b6.jpg");
		object1.add(object4);
		boolean actual = object1.add(object4);
		boolean expected = true;
		System.out.println("Expected Result: " + expected + ", Actual Result: " + actual);
		if (actual == expected) {
			System.out.println("This test has PASSED.");
		} else {
			System.out.println("This test has FAILED.");
		}

		System.out.println("End TC12\n");
	}
}
