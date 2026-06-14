import Model.Products;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        System.out.println("Enter the path: ");
        String path = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            List<Products> products = new ArrayList<>();

            String line = br.readLine();
            while (line != null) {
                String[] fields = line.split(",");
                products.add(new Products(fields[0], Double.parseDouble(fields[1])));
                line = br.readLine();
            }

            double avg = products.stream()
                    .map(Products::getPrice)
                    .reduce(0.0, (x, y) -> x + y) / products.size();

            System.out.printf("Media of products: " + String.format("%.2f", avg));
            System.out.println();

            Comparator<String> comp = (s1, s2) -> s1.toUpperCase().compareTo(s2.toUpperCase());

            List<String> names = products.stream()
                    .filter(p -> p.getPrice() < avg)
                    .map(Products::getName)
                    .sorted(comp.reversed())
                    .toList();

            names.forEach(System.out::println);

        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        sc.close();
    }
}