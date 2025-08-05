package dp.imerator;

import java.util.Iterator;

public class MainBook {

	public static void main(String[] args) {
		BookShelf bookshelf = new BookShelf(4);
		bookshelf.appendBook(new Book("1984"));
		bookshelf.appendBook(new Book("멋진 신세계"));
		bookshelf.appendBook(new Book("코스모스"));
		bookshelf.appendBook(new Book("동물농장"));
		
		Iterator<Book> it = bookshelf.iterator();
		while (it.hasNext()) {
			Book book = it.next();
			System.out.println(book.getName());
		}
		System.out.println();
		
//		for(Book book : bookshelf) {
//			System.out.println(book.getName());
//		}
	}

}
