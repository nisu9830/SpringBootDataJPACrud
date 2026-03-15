package in.ashokit.runner;

import in.ashokit.entiy.Order;
import in.ashokit.entiy.OrderStatus;
import in.ashokit.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
public class MyRunner implements ApplicationRunner {

    @Autowired
    OrderService orderService;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        // call save(order)

        Order order = orderService.save(new Order(19001151L, 1011L, LocalDate.of(2025, 9, 16), OrderStatus.PROCESSED));
        System.out.println("order persisted : " + order);

        Order order2 = orderService.save(new Order(19001150L, 1011L, LocalDate.of(2025, 9, 15), OrderStatus.DELIVERED));
        System.out.println("order persisted : " + order2);


        // call findById(id)
        /*
        Order order = orderService.findById(19001150L);
        System.out.println("order: " + order);
        */

        // call findAll()
        /*
        List<Order> orders = orderService.findAll();
        orders.forEach(System.out::println);
        */

        // call findByCustomerId()
        /*
        List<Order> orders = orderService.findByCustomerId(1011L);
        orders.forEach(System.out::println);
        */

        // call fetchAllOrders()
        /*
        List<Object[]> lst =  orderService.fetchAllOrders();
        lst.forEach(obj -> System.out.println(Arrays.toString(obj)));

         */

        // call fetchOrdersByOrderStatus()
        /*
        List<Order> lstOrders = orderService.fetchOrdersByOrderStatus(OrderStatus.PROCESSED.getValue());
        lstOrders.forEach(System.out::println);
        */

        // call fetchAllByDatePurchased()
//        List<Order> ordersList = orderService.fetchAllByDatePurchased(LocalDate.of(2025,9,16));
//        ordersList.forEach(System.out::println);
//
//        // call getAll()
//        List<Order> listOrders = orderService.getAll(1011L);
//        listOrders.forEach(System.out::println);

    }


}