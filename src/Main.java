void main() {
    System.out.println("=====================");
    zad1();
    System.out.println("=====================");
    zad2();
    System.out.println("=====================");
    zad3();
    System.out.println("=====================");
}

void zad1() {
    List<String> students = new ArrayList<>();

    students.add("marek");
    students.add("wacek");
    students.add("tomek");

    System.out.println(students);
}

void zad2() {
    Biblioteka.main();
}

void zad3() {
    List<Product> products = new ArrayList<>();

    products.add(new Product("ajfon pro max", 2000));
    products.add(new Product("maslo", 3.50));
    products.add(new Product("paliwo", 5.19));

    System.out.println(products);
}
