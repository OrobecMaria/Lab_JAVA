package domain;

/**
 * Класс данных об областях
 */
public class Area {
    // Идентификатор области
    private Long id;
    // Название области
    private String name;
    // Площадь (в тыс. кв. км)
    private Double area;
    // Административный центр
    private String adminCenter;
    // Глава области
    private String head;

    // Конструктор по умолчанию (обязателен для фреймворков)
    public Area() {
    }

    // Конструктор без id (для новых записей)
    public Area(String name, Double area, String adminCenter, String head) {
        this.name = name;
        this.area = area;
        this.adminCenter = adminCenter;
        this.head = head;
    }

    // Полный конструктор
    public Area(Long id, String name, Double area, String adminCenter, String head) {
        this.id = id;
        this.name = name;
        this.area = area;
        this.adminCenter = adminCenter;
        this.head = head;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getArea() { return area; }
    public void setArea(Double area) { this.area = area; }

    public String getAdminCenter() { return adminCenter; }
    public void setAdminCenter(String adminCenter) { this.adminCenter = adminCenter; }

    public String getHead() { return head; }
    public void setHead(String head) { this.head = head; }

    @Override
    public String toString() {
        return "Region{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", area=" + area +
                ", adminCenter='" + adminCenter + '\'' +
                ", head='" + head + '\'' +
                '}';
    }
}