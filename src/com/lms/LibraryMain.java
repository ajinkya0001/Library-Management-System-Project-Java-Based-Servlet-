package com.lms;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class LibraryMain {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		
		Scanner sc = new Scanner(System.in);
		BookDAO dao = new BookDAO();
//		boolean exit = false;
		
		while(true) {
			System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by ID or Title");
            System.out.println("4. Search Books by Author");
            System.out.println("5. Update Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Check Book Availability");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
	            case 1:{
	            	System.out.print("Title: "); String title = sc.nextLine();
                    System.out.print("Author: "); String author = sc.nextLine();
                    System.out.print("Publisher: "); String publisher = sc.nextLine();
                    System.out.print("Quantity: "); int qty = sc.nextInt();
                    dao.addBook(new Book(title, author, publisher, qty));
                    break;
	            }
	            case 2:{
	            	List<Book> books = dao.getAllBooks();
                    System.out.println("ID | Title | Author | Publisher | Quantity");
                    for (Book b : books) System.out.println(b);
                    break;
	            }
	            case 3:{
	            	System.out.print("Enter Book ID: "); int id = sc.nextInt();
                    Book b = dao.getBookById(id);
                    if (b != null) System.out.println(b);
                    else System.out.println("Book not found!");
                    break;
	            }
	            case 4 : {
                    System.out.print("Enter Author Name: "); String author = sc.nextLine();
                    List<Book> books = dao.getBooksByAuthor(author);
                    if (books.isEmpty()) System.out.println("No books found!");
                    else books.forEach(System.out::println);
                    break;
                }
                case 5:{
                    System.out.print("Enter Book ID to Update: "); int id = sc.nextInt(); sc.nextLine();
                    Book b = dao.getBookById(id);
                    if (b != null) {
                        System.out.print("New Title: "); b.setTitle(sc.nextLine());
                        System.out.print("New Author: "); b.setAuthor(sc.nextLine());
                        System.out.print("New Publisher: "); b.setPublisher(sc.nextLine());
                        System.out.print("New Quantity: "); b.setQuantity(sc.nextInt());
                        dao.updateBook(b);
                        break;
                    } else {System.out.println("Book not found!"); break;}
                }
                case 6: {
                    System.out.print("Enter Book ID to Delete: "); int id = sc.nextInt();
                    dao.deleteBook(id);
                    break;
                }
                case 7: {
                    System.out.print("Enter Book ID to Check Availability: "); int id = sc.nextInt();
                    boolean available = dao.checkAvailability(id);
                    System.out.println(available ? "Book is available!" : "Book is not available!");
                    break;
                }
                case 8:{
                	System.out.println("Thank You");
        			System.out.println("-------------------------------------------------------");
//        			exit = true;
        			System.exit(choice);
        			break;
                }
                default :
                	System.out.println("Invalid Choice");
            }
		}
	}

}
