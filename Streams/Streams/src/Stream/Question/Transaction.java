package Stream.Question;

public class Transaction {

     String Food;
     Integer price;

    public Transaction(String food, Integer price) {
        Food = food;
        this.price = price;
    }

    public String getFood() {
        return Food;
    }

    public void setFood(String food) {
        Food = food;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }
}
