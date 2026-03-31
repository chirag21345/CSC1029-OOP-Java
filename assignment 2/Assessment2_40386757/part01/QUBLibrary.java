package part01;

import java.util.*;

public class QUBLibrary {
	static Library qubLibrary = new Library();

	public static void main(String[] args) {

		String[] list = { "List All Books", "List Books by Status:", "Add a Book:", "Remove a Book:", "Borrow a Book:",
				"Return a Book:", "Display Ranked List:", "Exit:" };
		Menu men = new Menu("Queen's Library", list);

		do {
			int choice = men.getUserChoice();
			processUserChoice(choice);
		} while (true);

	}

	public static void processUserChoice(int value) {
		switch (value) {

		case 1:
			listAllBooks();
			break;

		case 2:
			listAllBooksByStatus();
			break;

		case 3:
			addBook();
			break;

		case 4:
			removeBook();
			break;

		case 5:
			borrowBook();
			break;

		case 6:
			returnBook();
			break;

		case 7:
			displayRankedList();
			break;

		case 8:
			System.exit(1);
			break;

		default:
			System.out.println("Error!");
		}
	}

	public static void addBook() {
		Scanner sc = new Scanner(System.in);
		System.out.println();
		System.out.println("Type Book Tile: ");
		String title = sc.nextLine();
		System.out.println();
		System.out.println("Type the author's name: ");
		String author = sc.nextLine();
		System.out.println();
		System.out.println("Type ISBN: ");
		String ISBN = sc.nextLine();
		System.out.println();
		System.out.println();
		System.out.println("Type Book's Summary: ");
		String Summary = sc.nextLine();
		System.out.println();
		System.out.println();
		System.out.println("Type the ImageIcon for the book(from b1 to b10): ");
		String ImageIcon = sc.nextLine();
		String path = "images\\" + ImageIcon + ".jpg";
		System.out.println();

		System.out.println("Type Book type: ");
		System.out.println("1.FICTION");
		System.out.println("2.NON FICTION");
		System.out.println("3.REFERENCE");
		int b = sc.nextInt();
		BookType book = BookType.values()[b - 1];
		System.out.println();

		System.out.println("Type Book edition: ");
		int edition = sc.nextInt();
		System.out.println();
		System.out.println("Type Book price: ");
		double price = sc.nextDouble();
		System.out.println();
		LibraryBook LibBook = new LibraryBook(title, author, ISBN, book, edition, Summary, price);
		LibBook.setImage(path);
		qubLibrary.add(LibBook);
		System.out.println("Book added successfully.");
		System.out.println();

	}

	public static void listAllBooksByStatus() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please select a status:");
		System.out.println("1. Available");
		System.out.println("2. On Loan");
		int option = sc.nextInt();
		LibraryBook[] books;
		if (option == 1) {
			books = qubLibrary.list(BookStatus.AVAILABLE);
			System.out.println("List of books available :");
		} else if (option == 2) {
			books = qubLibrary.list(BookStatus.ON_LOAN);
			System.out.println("List of books on loan:");
		} else {
			System.out.println("List of books withdrawn ");
			books = qubLibrary.list(BookStatus.WITHDRAWN);
			return;
		}
		for (LibraryBook book : books) {
			System.out.println(book);
			System.out.println();
		}
	}

	public static void listAllBooks() {
		System.out.println("All Books:");
		LibraryBook[] books = qubLibrary.list();
		for (LibraryBook book : books) {
			System.out.println(book);
			System.out.println();
		}

	}

	public static void removeBook() {
		LibraryBook[] books = qubLibrary.list(BookStatus.AVAILABLE);
		for (int i = 0; i < books.length; i++) {
			if (books[i] != null) {
				System.out.println(books[i]);
				System.out.println();
			}

		}
		Scanner sc = new Scanner(System.in);
		System.out.println(" please enter ID of the book");
		int bookID = sc.nextInt();
		sc.nextLine();
		LibraryBook withdraw = qubLibrary.Search(bookID);
		if (withdraw != null) {
			withdraw.setStatus(BookStatus.WITHDRAWN);
		} else {
			System.out.println("book cannot be withdrawn");
			System.out.println();
		}

	}

	public static void borrowBook() {
		LibraryBook[] books = qubLibrary.list(BookStatus.AVAILABLE);
		if (books.length != 0) {
			for (int i = 0; i < books.length; i++) {
				if (books[i] != null) {
					System.out.println(books[i]);
					System.out.println();
				}

			}
			Scanner sc = new Scanner(System.in);
			System.out.println(" please enter ID of the book");
			int bookID = sc.nextInt();
			sc.nextLine();
			System.out.println();
			if (qubLibrary.borrowBook(bookID) == true) {
				System.out.println("Book borrowed");

			} else {
				System.out.println("Book not borrowed");
			}
		} else {
			System.out.println("no books");
			System.out.println();
		}

	}

	public static void returnBook() {
		LibraryBook[] books = qubLibrary.list(BookStatus.ON_LOAN);
		for (int i = 0; i < books.length; i++) {
			if (books[i] != null) {
				System.out.println(books[i]);
				System.out.println();
			}

		}
		Scanner sc = new Scanner(System.in);
		System.out.println(" please enter ID of the book");
		int bookID = sc.nextInt();
		sc.nextLine();
		System.out.println();
		if (qubLibrary.borrowBook(bookID) == true) {
			System.out.println("Book returned");

		} else {
			System.out.println("Book not returned");
		}
	}

	public static void displayRankedList() {
		LibraryBook[] books = qubLibrary.mostPopular();
		if (books != null) {
			for (LibraryBook book1 : books) {
				System.out.println("Title:" + book1.getTitle() + " Author:" + book1.getAuthor() + " Loan Count:"
						+ book1.getLoanCount());
			}
		}
	}
}