
class Product{
    Product(){
        System.out.println("Product details not available");
    }

    Product(String name){
        System.out.println("Product Name: " + name);
    }

    Product(String name, int price){
        System.out.println("Product Name: " + name);
        System.out.println("Price: " + price);
    }
}

class Main{
    public static void main(String[] args){
        Product p1 = new Product();
        Product p2 = new Product("Laptop");
        Product p3 = new Product("Mobile", 25000);
    }
}
