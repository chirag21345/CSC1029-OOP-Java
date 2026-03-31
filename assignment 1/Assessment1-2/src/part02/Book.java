package part02;

public class Book {

	
		
			private String title;
			private String author;
			private int isbn;
			private BookType type;
			private int edition;
			private String summary;
			private double price;
		
	public Book(String title,String author,int isbn,BookType type,int edition,String summary,double price) {
		
		this.title=title;
		this.author=author;
		this.isbn=isbn;
		this.type=type;
		this.edition=edition;
		this.summary=summary;
		this.price=price;
		

		
	}
	public String getTitle() {
		return this.title;
	}
	public String getAuthor() {
		return this.author;
	}
	public int getIsbn() {
		return this.isbn;
	}
	public BookType getType() {
		return this.type;
	}
	public int getEdition() {
		return this.edition;
	}
	public String getSummary() {
		return this.summary;
	}
	public double getPrice() {
		return this.price;
	}


	public String toString() {
		String result="";
		result+=title+"by"+author+"\n";
		result+="ISBN: "+ isbn+"\n";
		result+="Type: "+ type+ "\n";
		result+= "Edition: "+ edition + "\n";
		result+= "Summary: " + summary + "\n";
		result+= "Price: £"+ price+ "\n";
		return result;
	}




	}
		




}
