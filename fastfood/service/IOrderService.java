package fastfood.service;

import fastfood.exception.InvalidOrderIdException;
import fastfood.model.Order;
import fastfood.model.OrderStatus;

public interface IOrderService {
    void create(Order order);
    void updateStatus(String id, OrderStatus orderStatus) throws InvalidOrderIdException;
    void addItem(String orderId,String itemId, int quantity) throws InvalidOrderIdException;
    void displayOrder(String orderId) throws InvalidOrderIdException;
}
