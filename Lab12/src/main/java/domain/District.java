package domain;

public class District {
    private Long id;
    private String name;
    private Double area; // Площадь района (число)
    private String adminCenter;
    private String head;

    private Long idArea;      // Внешний ключ
    private Area parentArea;  // Навигационное свойство (объект)

    public District() {}

    public District(Long id, String name, Double area, String adminCenter,
                    String head, Long idArea, Area parentArea) {
        this.id = id;
        this.name = name;
        this.area = area;
        this.adminCenter = adminCenter;
        this.head = head;
        this.idArea = idArea;
        this.parentArea = parentArea;
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getArea() { return area; } // Возвращает число!
    public void setArea(Double area) { this.area = area; }

    public String getAdminCenter() { return adminCenter; }
    public void setAdminCenter(String adminCenter) { this.adminCenter = adminCenter; }

    public String getHead() { return head; }
    public void setHead(String head) { this.head = head; }

    public Long getIdArea() { return idArea; }
    public void setIdArea(Long idArea) { this.idArea = idArea; }

    public Area getParentArea() { return parentArea; } // Возвращает объект Area!
    public void setParentArea(Area parentArea) { this.parentArea = parentArea; }

    // Вспомогательный метод для безопасного получения имени области
    public String getParentAreaName() {
        return parentArea != null ? parentArea.getName() : null;
    }

    @Override
    public String toString() {
        return "District{id=" + id + ", name='" + name + "', area=" + area +
                ", adminCenter='" + adminCenter + "', head='" + head +
                "', parentAreaName='" + getParentAreaName() + "'}";
    }
}