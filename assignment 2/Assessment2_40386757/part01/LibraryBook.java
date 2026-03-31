package part01;

import javax.swing.ImageIcon;

public class LibraryBook extends Book implements Lendable {
	private int id;
	private static int nextId = 1;
	private BookStatus status;
	private ImageIcon image;
	private int LoanCount;

	public LibraryBook(String title, String author, String isbn, BookType type, int edition, String summary,
			double price) {
		super(title, author, isbn, type, edition, summary, price);
		this.id = nextId;
		nextId++;
		this.status = BookStatus.AVAILABLE;
		this.LoanCount = 0;
	}

	public String toString() {
		String result = "";
		result += this.getTitle() + " by " + this.getAuthor() + "  ";
		result += "ISBN: " + this.getIsbn() + "  ";
		result += "Type: " + this.getType() + "  ";
		result += "Edition: " + this.getEdition() + "  ";
		result += "Summary: " + this.getSummary() + "  ";
		result += "Price: £" + this.getPrice() + "  ";
		result += "ID: " + id + "  ";
		result += "BookStatus: " + status + "  ";
		result += "LoanCount: " + LoanCount + "  ";

		return result;

	}

	public BookStatus getStatus() {
		return this.status;
	}

	public int getId() {
		return this.id;
	}

	public int getLoanCount() {
		return this.LoanCount;
	}

	public void setLoanCount(int lc) {
		this.LoanCount = lc;
	}

	public void setStatus(BookStatus st) {
		this.status = st;
	}

	public boolean checkout() {

		if (this.getStatus() == BookStatus.AVAILABLE) {
			this.setStatus(BookStatus.ON_LOAN);
			LoanCount++;
			return true;
		}
		return false;

	}

	public boolean checkIn() {
		if (this.getStatus() == BookStatus.ON_LOAN) {
			this.setStatus(BookStatus.AVAILABLE);
			return true;
		}
		return false;
	}

	public ImageIcon getImage() {
		return this.image;
	}

	public void setImage(String path) {
		this.image = new ImageIcon(path);
	}

}