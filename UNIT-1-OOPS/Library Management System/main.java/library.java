class Library {

    int bookId;
    String bookName;
    String author;
    String category;
    

    Library(int a,String b,String c,String d){
    this.bookId =a;
    this.bookName = b;
    this.author = c;
    this.category = d;
    
    }
    void display(){
    System.out.println("Book ID : "+bookId);
    System.out.println("Book Name : "+bookName);
    System.out.println("Book's Author : "+author);
    System.out.println("Book's Category : "+category);
    }
}
