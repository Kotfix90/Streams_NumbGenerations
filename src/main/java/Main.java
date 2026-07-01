import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Arrays.stream;

public class Main {
    public static void main(String[] args) {

        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0),
                new Order("Cap", 20.0),
                new Order("BearToy", 43.0),
                new Order("Guitar", 1300.0),
                new Order("Cap", 25.0),
                new Order("Guitar", 1500.0),
                new Order("Cap", 15.0)
        );

        Map<String, Double> groupedOrder = orders.stream().
                collect(Collectors.groupingBy(Order::getProduct,
                        Collectors.summingDouble(Order::getCost)));

        System.out.println("Сгруппированные заказы\n"+groupedOrder+"\n");

        Set<Map.Entry<String, Double>> result = groupedOrder.entrySet().stream().
                sorted((val1, val2) ->
                        Double.compare(val2.getValue(), val1.getValue())).
                collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println("Отсортированные заказы\n"+result+"\n");

        System.out.println("топ-3 дорогих заказов:");
        result.stream().
                limit(3).
                forEach(System.out::println);
    }
}
