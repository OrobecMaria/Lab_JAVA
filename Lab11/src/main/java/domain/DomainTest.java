package domain;

public class DomainTest {
    public static void main(String[] args) {
        // 1. Создаем область
        Area novosibirsk = new Area(1L, "Новосибирская область", 177.7, "Новосибирск", "А. Травников");
        System.out.println(novosibirsk.toString());

        // 2. Создаем район
        District akadem = new District(1L, "Академический район", 15.2, "Академгородок", "И. Петров", 1L, novosibirsk);
        System.out.println(akadem.toString());

        // 3. ПРОВЕРКА (ИСПРАВЛЕНО)
        // Нельзя писать getArea().getName(), так как getArea() возвращает Double.
        // Нужно писать getParentArea().getName() или getParentAreaName()
        String areaName = akadem.getParentArea() != null
                ? akadem.getParentArea().getName()
                : "Не указана";

        System.out.println("Название области у района: " + areaName);
    }
}