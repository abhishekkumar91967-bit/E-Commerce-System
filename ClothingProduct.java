
public class ClothingProduct extends Product {

    private String size;
    private String color;
    private String material;

    public ClothingProduct(String id,
            String name,
            double price,
            String description,
            int stockQuantity,
            String size,
            String color,
            String material) {

        super(id,
                name,
                price,
                description,
                stockQuantity);

        this.size = size;
        this.color = color;
        this.material = material;
    }

    @Override
    public double calculateDiscount() {

        return price * 0.15;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println("Category   : Clothing");
        System.out.println("Size       : " + size);
        System.out.println("Color      : " + color);
        System.out.println("Material   : " + material);
        System.out.println("--------------------------------------");
    }

    public String getSize() {

        return size;
    }

    public String getColor() {

        return color;
    }

    public String getMaterial() {

        return material;
    }

}