package in.ashokit.entiy;

import jakarta.persistence.*;
import jdk.jfr.DataAmount;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name =  "ORDERS")
@NamedQuery(name="Order.fetchAllByDatePurchased",
        query= "SELECT o FROM Order o WHERE o.datePurchased = ?1")
@NamedNativeQuery(name="Order.getAll",
        query="SELECT * FROM ORDERS WHERE CUSTOMER_ID = ?",
        resultClass = Order.class )
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @Column(name = "ORDER_ID")
    private Long orderId;

    @Column(name = "CUSTOMER_ID")
    private Long customerId;

    @Column(name = "DATE_PURCHASED")
    private LocalDate datePurchased;

    @Enumerated(EnumType.STRING)
    @Column(name = "ORDER_STATUS")
    private OrderStatus orderStatus;


}