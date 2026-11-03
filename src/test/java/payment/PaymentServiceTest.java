
package payment;
import domain.Menu;
import domain.Order;
import domain.OrderItem;
import domain.Restaurant;
import org.junit.jupiter.api.Test;
import payment.PaymentResult;
import payment.PaymentService;
import payment.PaymentStatus;
import static org.mockito.Mockito.times;

import static org.junit.jupiter.api.Assertions.*;

class PaymentServiceTest {

    @Test
    void paymentExactAmountShouldSucceed() {
        // Arrange
        Restaurant restaurant =
                new Restaurant("Pizza House", true, "nablus");

        Order order =
                new Order("customer@example.com", restaurant, "Ramallah");

        Menu menu = new Menu("Pizza", 25, true, "Pizza House");
        OrderItem r=new OrderItem(menu,3);
        order.additems(r);
        order.setDeliveryFee(5);
        PaymentService paymentService = new PaymentService();


        PaymentResult result = paymentService.processPayment(order, 80.0,80);


       assertTrue(result.getSuccess());
        assertEquals(0, result.getChange());
        assertEquals(PaymentStatus.PAID, order.getpaymentStatus());
    }



    @Test
    void paymentExtraAmountShouldReturnChange() {
        // Arrange
        Restaurant restaurant =
                new Restaurant("Pizza House", true, "nablus");

        Order order =
                new Order("customer@example.com", restaurant, "Ramallah");

        Menu menu = new Menu("Pizza", 25, true, "Pizza House");
        OrderItem r=new OrderItem(menu,3);
        order.additems(r);
        order.setDeliveryFee(5);
        PaymentService paymentService = new PaymentService();


        PaymentResult result = paymentService.processPayment(order, 80.0,125);


        assertTrue(result.getSuccess());
        assertEquals(45, result.getChange());
        assertEquals(PaymentStatus.PAID, order.getpaymentStatus());
    }






    @Test
    void insufficientAmountShouldFail() {
        // Arrange
        Restaurant restaurant =
                new Restaurant("Pizza House", true, "nablus");

        Order order =
                new Order("customer@example.com", restaurant, "Ramallah");

        Menu menu = new Menu("Pizza", 25, true, "Pizza House");
        OrderItem r=new OrderItem(menu,3);
        order.additems(r);
        order.setDeliveryFee(5);
        PaymentService paymentService = new PaymentService();


        PaymentResult result = paymentService.processPayment(order, 80.0,70);


        assertFalse(result.getSuccess());
        assertEquals(0, result.getChange());
        assertEquals(PaymentStatus.FAILED, order.getpaymentStatus());
    }

    @Test
    void testPaymentServiceWithMockito() {
        // 1. Create Mock
        PaymentService mockPaymentService = org.mockito.Mockito.mock(PaymentService.class);

        // 2. Prepare Data
        Restaurant restaurant = new Restaurant("Pizza House", true, "Nablus");
        Order order = new Order("customer@example.com", restaurant, "Ramallah");
        PaymentResult expectedResult = new PaymentResult(true, 0.0);

        // 3. Stub Behavior
        org.mockito.Mockito.when(mockPaymentService.processPayment(order, 80.0, 80.0))
                .thenReturn(expectedResult);

        // 4. Act
        PaymentResult result = mockPaymentService.processPayment(order, 80.0, 80.0);

        // 5. Verify & Assert
        assertTrue(result.getSuccess());
        org.mockito.Mockito.verify(mockPaymentService, org.mockito.Mockito.times(1))
                .processPayment(order, 80.0, 80.0);
    }

}

