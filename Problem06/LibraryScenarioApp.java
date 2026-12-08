import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Books {
    public int BookId;
    public String BookName;
    public String BookAuthor;
    public String YearofPub;
    public float Price;
    public String Status;

    public Books(int bookId, String bookName, String bookAuthor, String yearofPub, float price, String status) {
        this.BookId = bookId;
        this.BookName = bookName;
        this.BookAuthor = bookAuthor;
        this.YearofPub = yearofPub;
        this.Price = price;
        this.Status = status;
    }

    public void AddNewBooks(List<Books> catalog) {
        if (!catalog.contains(this)) {
            catalog.add(this);
        }
        System.out.println("Added book: " + BookName + " (ID: " + BookId + ")");
    }

    public void DeleteBooks(List<Books> catalog) {
        if (catalog.remove(this)) {
            System.out.println("Deleted book: " + BookName + " (ID: " + BookId + ")");
        } else {
            System.out.println("Book not found in catalog: " + BookName);
        }
    }

    public void DisplayBookDetails() {
        System.out.println("Book ID: " + BookId
                + " | Name: " + BookName
                + " | Author: " + BookAuthor
                + " | Year: " + YearofPub
                + " | Price: " + Price
                + " | Status: " + Status);
    }

    public void InquiryBook() {
        System.out.println("Inquiry -> \"" + BookName + "\" by " + BookAuthor + " is currently [" + Status + "] at price " + Price);
    }
}

class User {
    public int UserID;
    public String UserName;
    public String UserAddress;
    public int PhoneNo;

    public User(int userID, String userName, String userAddress, int phoneNo) {
        this.UserID = userID;
        this.UserName = userName;
        this.UserAddress = userAddress;
        this.PhoneNo = phoneNo;
    }

    public void ReturnBooks(Books book) {
        book.Status = "Available";
        System.out.println(UserName + " returned \"" + book.BookName + "\".");
    }

    public int PayFine(LocalDate dueDate) {
        LocalDate today = LocalDate.now();
        int fine = 0;
        if (today.isAfter(dueDate)) {
            long daysLate = java.time.temporal.ChronoUnit.DAYS.between(dueDate, today);
            fine = (int) daysLate * 10;
        }
        System.out.println(UserName + " paid fine: " + fine);
        return fine;
    }

    public void AddNewUser(List<User> users) {
        if (!users.contains(this)) {
            users.add(this);
        }
        System.out.println("Registered new user: " + UserName + " (ID: " + UserID + ")");
    }

    public void DeleteUser(List<User> users) {
        if (users.remove(this)) {
            System.out.println("Removed user: " + UserName + " (ID: " + UserID + ")");
        } else {
            System.out.println("User not found: " + UserName);
        }
    }

    public void UpdateDetails(String newAddress, int newPhoneNo) {
        this.UserAddress = newAddress;
        this.PhoneNo = newPhoneNo;
        System.out.println("Updated details for " + UserName + " -> Address: " + UserAddress + ", Phone: " + PhoneNo);
    }

    public void BookPurchase(Books book) {
        if ("Available".equalsIgnoreCase(book.Status)) {
            book.Status = "Sold";
            System.out.println(UserName + " purchased \"" + book.BookName + "\" for " + book.Price);
        } else {
            System.out.println("\"" + book.BookName + "\" is not available for purchase.");
        }
    }
}

class Librarian {
    public int Id;
    public String Name;

    public Librarian(int id, String name) {
        this.Id = id;
        this.Name = name;
    }

    public Books SearchBook(String name, List<Books> catalog) {
        for (Books b : catalog) {
            if (b.BookName.equalsIgnoreCase(name)) {
                System.out.println("Librarian " + Name + " found book: " + b.BookName);
                return b;
            }
        }
        System.out.println("Librarian " + Name + " could not find book: " + name);
        return null;
    }

    public Boolean VerifyMember(int id, List<User> users) {
        for (User u : users) {
            if (u.UserID == id) {
                System.out.println("Member ID " + id + " verified (" + u.UserName + ").");
                return true;
            }
        }
        System.out.println("Member ID " + id + " not found.");
        return false;
    }

    public void OrderBooks(Books book, Publisher publisher, List<Books> catalog) {
        System.out.println("Librarian " + Name + " ordered \"" + book.BookName + "\" from publisher " + publisher.Name + ".");
        book.AddNewBooks(catalog);
    }

    public void SellBooks(Books book, User buyer) {
        buyer.BookPurchase(book);
    }
}

class Publisher {
    public int Id;
    public String Name;
    public String Adress;
    public int PhoneNo;

    public Publisher(int id, String name, String adress, int phoneNo) {
        this.Id = id;
        this.Name = name;
        this.Adress = adress;
        this.PhoneNo = phoneNo;
    }

    public void AddPub(List<Publisher> publishers) {
        if (!publishers.contains(this)) {
            publishers.add(this);
        }
        System.out.println("Added publisher: " + Name + " (ID: " + Id + ")");
    }

    public void ModifyPub(String newAdress, int newPhoneNo) {
        this.Adress = newAdress;
        this.PhoneNo = newPhoneNo;
        System.out.println("Modified publisher " + Name + " -> Address: " + Adress + ", Phone: " + PhoneNo);
    }

    public void DeletePub(List<Publisher> publishers) {
        if (publishers.remove(this)) {
            System.out.println("Deleted publisher: " + Name + " (ID: " + Id + ")");
        } else {
            System.out.println("Publisher not found: " + Name);
        }
    }

    public void OrderStatus(String bookName) {
        System.out.println("Publisher " + Name + " status for \"" + bookName + "\": Dispatched.");
    }
}

public class LibraryScenarioApp {

    public static void main(String[] args) {
        List<Books> catalog = new ArrayList<>();
        List<User> users = new ArrayList<>();
        List<Publisher> publishers = new ArrayList<>();

        Publisher pub = new Publisher(10, "O'Reilly Media", "Sebastopol, CA", 123456789);
        pub.AddPub(publishers);

        Librarian librarian = new Librarian(1, "Nadia");

        Books book1 = new Books(101, "Java Fundamentals", "Herbert Schildt", "2024", 45.50f, "Available");
        librarian.OrderBooks(book1, pub, catalog);
        pub.OrderStatus(book1.BookName);

        User member = new User(201, "Tariq", "Sylhet", 171100000);
        member.AddNewUser(users);

        if (librarian.VerifyMember(201, users)) {
            Books found = librarian.SearchBook("Java Fundamentals", catalog);
            if (found != null) {
                found.InquiryBook();
                found.DisplayBookDetails();
                librarian.SellBooks(found, member);
                member.ReturnBooks(found);
                member.PayFine(LocalDate.now().minusDays(2));
            }
        }
    }
}