import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String highestBidder, int currentBid);
    String getName();
}

interface Subject {
    void registerObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers();
}

class Auctioneer implements Subject {
  private List<Observer> bidders = new ArrayList<>();
  private String itemName;
  private int currentBid = 0;
  private String currentBidder = "Ніхто";

  public Auctioneer(String itemName) {
      this.itemName = itemName;
      System.out.println("Ведучий: Починаємо аукціон! Наш лот - " + itemName);
  }

  @Override
  public void registerObserver(Observer o) {
      bidders.add(o);
      System.out.println("Зареєстровано нового учасника: " + o.getName());
  }

  @Override
  public void removeObserver(Observer o) {
      bidders.remove(o);
      System.out.println("Учасник " + o.getName() + " покинув аукціон.");
  }

  @Override
  public void notifyObservers() {
      for (Observer bidder : bidders) {
          bidder.update(currentBidder, currentBid);
      }
  }

  public void acceptBid(Observer bidder, int newBid) {
      System.out.println("\n[" + bidder.getName() + "] піднімає картку з ціною " + newBid + " грн!");
      
      if (newBid > currentBid) {
          this.currentBid = newBid;
          this.currentBidder = bidder.getName();
          System.out.println("Ведучий: Ставку від " + bidder.getName() + " прийнято! Сповіщаю зал...");
          notifyObservers(); 
      } else {
          System.out.println("Ведучий: Ставка відхилена! " + newBid + " грн — це замало. Поточна ціна: " + currentBid + " грн.");
      }
  }
}

class Bidder implements Observer {
  private String name;

  public Bidder(String name) {
      this.name = name;
  }

  @Override
  public String getName() {
      return name;
  }

  @Override
  public void update(String highestBidder, int currentBid) {
      if (highestBidder.equals(this.name)) {
          System.out.println("   -> Учасник [" + name + "] радіє: Моя ставка лідирує!");
      } else {
          System.out.println("   -> Учасник [" + name + "] почув: Лідер зараз " + highestBidder + " із ціною " + currentBid + " грн.");
      }
  }
}

public class project9 {
  public static void main(String[] args) {
      Auctioneer auctioneer = new Auctioneer("Старовинна картина 'Мона Ліза'");

      Observer bidder1 = new Bidder("Олег");
      Observer bidder2 = new Bidder("Анна");
      Observer bidder3 = new Bidder("Максим");

      System.out.println("--- Реєстрація учасників ---");
      auctioneer.registerObserver(bidder1);
      auctioneer.registerObserver(bidder2);
      auctioneer.registerObserver(bidder3);

      System.out.println("\n--- Початок торгів ---");
      
      auctioneer.acceptBid(bidder1, 1000);

      auctioneer.acceptBid(bidder2, 1500);

      auctioneer.acceptBid(bidder3, 1200);

      auctioneer.acceptBid(bidder3, 2000);
  }
}