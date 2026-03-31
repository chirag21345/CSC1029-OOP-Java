package part01;

import java.util.ArrayList;

public class Library {
// Create An Arraylist of objects of Library Book
	ArrayList<LibraryBook> Books;
	String x[];

	public Library() {
		// Initializing the arraylist so that we can add data
		Books = new ArrayList<LibraryBook>();
	}

	public boolean borrowBook(int id) {
		boolean checkedOut = false;
		for (int book = 0; book < Books.size(); book++) {
			if (Books.get(book).getId() == id) {
				checkedOut = Books.get(book).checkout();
			}
		}
		if (checkedOut == true) {
			return true;
		}
		return false;
	}

	public boolean returnBook(int id) {
		boolean returned = false;
		for (int book = 0; book < Books.size(); book++) {
			if (Books.get(book).getId() == id) {
				returned = Books.get(book).checkIn();
			}
		}
		if (returned == true) {
			return true;
		}
		return false;
	}

	public LibraryBook[] list() {
		LibraryBook[] libraryBooks = Books.toArray(new LibraryBook[Books.size()]);

		return libraryBooks;
	}

	public LibraryBook[] list(BookStatus stat) {
		ArrayList<LibraryBook> filteredBooks = new ArrayList<LibraryBook>();
		for (LibraryBook book : Books) {
			if (book.getStatus() == stat) {
				filteredBooks.add(book);
			}
		}
		LibraryBook[] libraryBooks = filteredBooks.toArray(new LibraryBook[filteredBooks.size()]);
		return libraryBooks;
	}

	public LibraryBook[] mostPopular() {
		int size = Books.size();
		LibraryBook[] sortedBooks = new LibraryBook[size];
		Books.toArray(sortedBooks);
		LibraryBook temp;

		for (int i = 0; i < size - 1; i++) {
			for (int j = 0; j < size - i - 1; j++) {
				if (sortedBooks[j].getLoanCount() < sortedBooks[j + 1].getLoanCount()) {
					temp = sortedBooks[j];
					sortedBooks[j] = sortedBooks[j + 1];
					sortedBooks[j + 1] = temp;
				}
			}
		}
		return sortedBooks;
	}

	public LibraryBook Search(int id) {
		for (int book = 0; book < Books.size(); book++) {
			if (Books.get(book).getId() == id) {
				return Books.get(book);
			}
		}
		return null;
	}

	public boolean add(LibraryBook bk) {

		if (bk.getImage() == null) {
			return false;
		}

		if (bk.getTitle().length() < 10 || bk.getTitle().length() > 100 || bk.getAuthor().length() < 10
				|| bk.getAuthor().length() > 100) {
			return false;
		}

		if (bk.getIsbn().length() != 10) {
			return false;
		}

		if (bk.getEdition() < 1) {
			return false;
		}

		if (bk.getSummary().length() < 20 || bk.getSummary().length() > 150) {
			return false;
		}

		if (bk.getPrice() <= 0) {
			return false;
		}

		Books.add(bk);
		return true;
	}
}