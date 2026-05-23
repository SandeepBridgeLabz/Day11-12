import java.util.ArrayList;
import java.util.Scanner;

class Stock {
    String stockName;
    int numberOfShares;
    double sharePrice;

    Stock(String stockName, int numberOfShares, double sharePrice) {
        this.stockName = stockName;
        this.numberOfShares = numberOfShares;
        this.sharePrice = sharePrice;
    }

    double calculateStockValue() {
        return numberOfShares * sharePrice;
    }

    void displayStock() {
        System.out.println("Stock Name : " + stockName);
        System.out.println("Shares     : " + numberOfShares);
        System.out.println("Share Price: " + sharePrice);
        System.out.println("Total Value: " + calculateStockValue());
        System.out.println();
    }
}

class StockPortfolio {
    ArrayList<Stock> stocks = new ArrayList<>();

    void addStock(Stock stock) {
        stocks.add(stock);
    }

    double calculateTotalValue() {
        double total = 0;
        for (Stock stock : stocks) {
            total += stock.calculateStockValue();
        }
        return total;
    }

    void displayReport() {
        System.out.println("----- STOCK REPORT -----");
        for (Stock stock : stocks) {
            stock.displayStock();
        }
        System.out.println("Total Stock Value = " + calculateTotalValue());
    }
}

public class StockManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StockPortfolio portfolio = new StockPortfolio();

        System.out.print("Enter number of stocks: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.println("Enter details for Stock " + (i + 1));

            System.out.print("Stock Name: ");
            String name = sc.next();

            System.out.print("Number of Shares: ");
            int shares = sc.nextInt();

            System.out.print("Share Price: ");
            double price = sc.nextDouble();

            portfolio.addStock(new Stock(name, shares, price));
        }

        portfolio.displayReport();
    }
}