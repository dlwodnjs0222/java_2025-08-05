package dp.imerator;

import java.util.Iterator;

public class BookShelf implements Iterator<Book>{
	private Book[] books;
	private int last = 0;
	
	public BookShelf(int maxsize) {
		this.books = new Book[maxsize];
	}
	
	public Book getBookAT(int index) {
		return books[index];
	}
	
	public void appendBook(Book book) {
		this.books[last] = book;
		last++;
	}
	
	public int getLangth() {
		return last;
	}
	
	public Iterator<Book> iterator() {
		return new BookShelfIterator(this);
	}

	@Override
	public boolean hasNext() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Book next() {
		// TODO Auto-generated method stub
		return null;
	}

	
}
