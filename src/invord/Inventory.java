/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package invord;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Student
 */
public class Inventory {
         private final List<Order> orders = new ArrayList<>();


    // Добавить технику
    public void addOrder(Order order) {
        orders.add(order);
        System.out.println("Добавлен заказ: " + order.getOrderNumber());
    }


    // Удалить по инвентарному номеру
    public boolean removeOrder(String orderNumber) {
        return orders.removeIf(c -> c.getOrderNumber().equals(orderNumber));
    }


    // Найти по инвентарному номеру
    public Order findOrder(String orderNumber) {
        for (Order c : orders) {
            if (c.getOrderNumber().equals(orderNumber)) {
                return c;
            }
        }
        return null;
    }


    // Вывести весь список
    public void printAll() {
        if (orders.isEmpty()) {
            System.out.println("Нет активных заказов.");
            return;
        }
        System.out.println("=== Заказы рекламного агенства ===");
        orders.forEach((c) -> {
            System.out.println(c);
             });
    }


    // Пример: изменить статус
    public void updateStatus(String orderNumber, String newStatus) {
        Order ord = findOrder(orderNumber);
        if (ord != null) {
            ord.setStatus(newStatus);
            System.out.println("Статус обновлен для " + orderNumber);
        } else {
            System.out.println("Заказ не найден.");
        }
    }
}
