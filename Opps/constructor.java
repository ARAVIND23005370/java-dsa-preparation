package Opps;

class constructor
{
     String book_name;
     int pages_no;
     String author_name;

constructor(String name,int page,String author) /*  THIS IS THE PARAMTERIZE CONSTRUCTOR (By default the system will create default constructor
 after creating constructor your side that default constructor will delete , using your own constructor will use )*/
{
 this.book_name = name;
 this.pages_no = page;
 this.author_name = author;
}
constructor(String name , int page)/*  THIS IS CONSTRUCTOR OVERLOADING (if you don't know the author name system wil use this constructor)*/
{
    this.book_name = name ;
    this.pages_no = page;
    this.author_name = "UNKNOWN";
}



    public static void main(String[]args)
    {
        constructor dsa = new constructor("dsa_book",45,"Aravind");
        constructor math = new constructor("Math_book",90);
        System.out.print(dsa.author_name+" loves ");
        System.out.println(math.author_name);
    }

}