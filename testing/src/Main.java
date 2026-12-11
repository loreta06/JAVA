public class Hello {
    public static void main(String[] args) {
        // 1. სახელი, გვარი, ჯგუფი (ჩაწერეთ თქვენი მონაცემები)
        System.out.println("სახელი");
        System.out.println("გვარი");
        System.out.println("ჯგუფი");

        // 2. Java-ს ვერსია და ოპერაციული სისტემა
        System.out.println("Java: " + System.getProperty("java.version"));
        System.out.println("OS: " + System.getProperty("os.name"));

        // 3. ჯამს პროგრამა თავად ითვლის
        System.out.println("2 + 3 = " + (2 + 3));
    }
}

/*
 კითხვა: საქაღალდეში რა ახალი ფაილი გაჩნდა?
 პასუხი: Hello.class. ის შეიცავს ბაიტკოდს, რომელსაც ასრულებს JVM.

 კითხვა: რატომ ბეჭდავს "2 + 3 = " + 2 + 3 შედეგს 2 + 3 = 23?
 პასუხი: + სრულდება მარცხნიდან მარჯვნივ. ჯერ სტრიქონს ემატება 2
 (მიიღება "2 + 3 = 2"), შემდეგ 3 (მიიღება "2 + 3 = 23").
 გამოსწორება: ფრჩხილები, (2 + 3), რომ ჯერ რიცხვები შეიკრიბოს.
*/
