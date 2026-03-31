package part03;

import java.awt.Color;

import java.awt.Font;
import java.util.Scanner;

import javax.swing.ImageIcon;

import console.Console;
import part01.BookStatus;
import part01.BookType;
import part01.Library;
import part01.LibraryBook;

public class QUBLibrary_updated {
	static Library QueensLibrary = new Library();
	static Console con = new Console(true);

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		con.setSize(500, 300);
		con.setVisible(true);
		con.setFont(new Font("Courier", Font.BOLD, 30));
		con.setColour(Color.black);

		do {
			con.setFont(new Font("Courier", Font.BOLD, 40));
			con.setColour(Color.green);
			con.println("QUBLIBRARY");
			con.setFont(new Font("Courier", Font.BOLD, 30));
			con.setColour(Color.black);
			con.println("1. List all books:");
			con.println("2. List books by Status :");
			con.println("3. Add a Book:");
			con.println("4. Remove a book: ");
			con.println("5. Borrow a book: ");
			con.println("6. Return a Book: ");
			con.println("7. Display Ranked List: ");
			con.println("Exit");
			con.println("Enter your choice: ");
			int select = Integer.parseInt(con.readLn());
			processUserChoice(select);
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
		}
	}

	public static void listAllBooks() {
		con.println("All Books:");
		LibraryBook[] QUBbook = QueensLibrary.list();
		for (LibraryBook book : QUBbook) {

			con.println(book.getImage());
			con.println(book);
		}

	}

	public static void listAllBooksByStatus() {

		con.println("Please select a status:");
		con.println("1. Available");
		con.println("2. On Loan");
		int option = Integer.parseInt(con.readLn());
		LibraryBook[] QUBBooks;
		if (option == 1) {
			QUBBooks = QueensLibrary.list(BookStatus.AVAILABLE);
			con.println("List of available books:");
		} else if (option == 2) {
			QUBBooks = QueensLibrary.list(BookStatus.ON_LOAN);
			con.println("List of books on loan:");
		} else {
			con.println("List of withdrawn books");
			QUBBooks = QueensLibrary.list(BookStatus.WITHDRAWN);
			return;
		}
		for (LibraryBook book : QUBBooks) {
			con.println(book);
		}
	}

	public static void addBook() {
		con.println("Enter the Title of the Book:");
		String title = con.readLn();
		con.println();
		con.println("Enter author name:");
		String author = con.readLn();
		con.println();
		con.println("Enter isbn:");
		String isbn = con.readLn();
		con.println();
		con.println();
		con.println("Enter the summary :");
		String summary = con.readLn();
		con.println();
		con.println();
		con.println("Enter the ImageIcon(1 - 10)");
		String it = con.readLn();
		String path = "images\\" + it + ".jpg";
		con.println();
		con.println("Enter Book type:1.FICTION , 2.NON-FICTION , 3.REFERENCE");
		int bte = Integer.parseInt(con.readLn());
		BookType booktype = BookType.values()[bte - 1];
		System.out.println();
		con.println("Enter the Book edition:");
		int edition = Integer.parseInt(con.readLn());
		con.println();
		con.println("Enter price of the Book:");
		double price = Double.parseDouble(con.readLn());
		con.println();
		LibraryBook lb = new LibraryBook(title, author, isbn, booktype, edition, summary, price);
		lb.setImage(path);
		QueensLibrary.add(lb);
		con.println("Book added successfully.");

	}

	public static void removeBook() {
		LibraryBook[] books = QueensLibrary.list(BookStatus.AVAILABLE);
		for (int i = 0; i < books.length; i++) {
			if (books[i] != null) {
				con.println(books[i]);
			}

		}

		con.println(" please enter ID of the book");
		int bookID = Integer.parseInt(con.readLn());
		con.readLn();
		LibraryBook withdraw = QueensLibrary.Search(bookID);
		if (withdraw != null) {
			withdraw.setStatus(BookStatus.WITHDRAWN);
		} else {
			con.println("book cannot be withdrawn");
		}

	}

	public static void borrowBook() {
		LibraryBook[] QUBbooks = QueensLibrary.list(BookStatus.AVAILABLE);
		if (QUBbooks.length != 0) {
			for (int i = 0; i < QUBbooks.length; i++) {
				if (QUBbooks[i] != null) {
					con.println(QUBbooks[i]);
				}

			}

			con.println(" please enter ID of the book");
			int ID = Integer.parseInt(con.readLn());
			con.readLn();
			con.println();
			if (QueensLibrary.borrowBook(ID) == true) {
				con.println("Book borrowed");

			} else {
				con.println("Book not borrowed");
			}
		} else {
			con.println("no books");
		}

	}

	public static void returnBook() {
		LibraryBook[] books = QueensLibrary.list(BookStatus.ON_LOAN);
		for (int i = 0; i < books.length; i++) {
			if (books[i] != null) {
				con.println(books[i]);
			}

		}

		con.println(" please enter ID of the book");
		int ID = Integer.parseInt(con.readLn());
		con.readLn();
		con.println();
		if (QueensLibrary.borrowBook(ID) == true) {
			con.println("Book returned");

		} else {
			con.println("Book not returned");
		}
	}

	public static void displayRankedList() {
		LibraryBook[] QUBbooks = QueensLibrary.mostPopular();

		if (QUBbooks != null) {
			for (LibraryBook b1 : QUBbooks) {
				if (b1 != null) {
					con.println("Title:" + b1.getTitle() + " Author:" + b1.getAuthor() + " Loan Count:"
							+ b1.getLoanCount());
				}
			}
		}

	}
}