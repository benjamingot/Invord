/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package invord;

/**
 *
 * @author Student
 */
public class Order {

    private String orderNumber;        // Номер заказа (вместо инвентарного номера)
    private String clientName;         // Название клиента (вместо модели)
    private String productType;        // Тип продукции: "Щит", "Баннер", "Буклет", "Продвижение в соцсетях"
    private String deadline;            // Срок выполнения заказа (вместо процессора)
    private int qualityControl;         // Контроль качества: 0 - не пройден, 1 - пройден (вместо накопителя в ГБ)
    private String status;              // Статус: "Заявка на рассмотрении", "Заказ в обработке", "Подготовка к выпуску", "Выпуск продукции", "На контроле качества", "Завершен", "Отменен"

    // Конструктор
    public Order(String orderNumber, String clientName, String productType,
            String deadline, int qualityControl, String status) {
        this.orderNumber = orderNumber;
        this.clientName = clientName;
        this.productType = productType;
        this.deadline = deadline;
        this.qualityControl = qualityControl;
        this.status = status;
    }

    

    // Геттеры и сеттеры
    public String getOrderNumber() {
        return orderNumber;
    }

    public String getClientName() {
        return clientName;
    }

    public String getProductType() {
        return productType;
    }

    public String getDeadline() {
        return deadline;
    }

    public int getQualityControl() {
        return qualityControl;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setQualityControl(int qualityControl) {
        this.qualityControl = qualityControl;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    // Метод для вывода информации
    @Override
    public String toString() {
        return "Номер заказа: " + orderNumber
                + ", Клиент: " + clientName
                + ", Тип продукции: " + productType
                + ", Срок выполнения: " + deadline
                + ", Контроль качества: " + (qualityControl == 1 ? "Пройден" : "Не пройден")
                + ", Статус: " + status;
    }
}
