import java.time.LocalDateTime;
import java.util.ArrayList;

class CompanyShares {

    String stockSymbol;
    int numberOfShares;
    LocalDateTime transactionDate;

    CompanyShares(String stockSymbol, int numberOfShares) {
        this.stockSymbol = stockSymbol;
        this.numberOfShares = numberOfShares;
        this.transactionDate = LocalDateTime.now();
    }

    void display() {
        System.out.println(stockSymbol + " | Shares: " +
                numberOfShares + " | Date: " + transactionDate);
    }
}

class StockAccount {

    ArrayList<CompanyShares> list = new ArrayList<>();

    void buy(String symbol, int shares) {

        CompanyShares cs = new CompanyShares(symbol, shares);
        list.add(cs);

        System.out.println("Bought " + shares + " shares of " + symbol);
    }

    void sell(String symbol, int shares) {

        for (CompanyShares cs : list) {

            if (cs.stockSymbol.equals(symbol)) {

                if (cs.numberOfShares >= shares) {

                    cs.numberOfShares -= shares;
                    cs.transactionDate = LocalDateTime.now();

                    System.out.println("Sold " + shares +
                            " shares of " + symbol);

                    return;
                } else {
                    System.out.println("Not enough shares to sell.");
                    return;
                }
            }
        }

        System.out.println("Stock not found.");
    }

    void printReport() {

        System.out.println("\n---- STOCK ACCOUNT REPORT ----");

        for (CompanyShares cs : list) {
            cs.display();
        }
    }
}

public class CommercialDataProcessing {

    public static void main(String[] args) {

        StockAccount account = new StockAccount();

        account.buy("TCS", 50);
        account.buy("INFY", 30);

        account.sell("TCS", 20);

        account.printReport();
    }
}