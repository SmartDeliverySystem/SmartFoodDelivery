package service;

import domain.Menu;
import repository.MenuRepository;
import java.util.List;
import java.util.stream.Collectors;

public class MenuService {
    private final MenuRepository menuRepository;

    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    // 1. الدالة القديمة (التي تحل الخطأ المباشر وتسترجع كل الوجبات المتاحة)
    public List<Menu> getAvailableMenuItems() {
        return menuRepository.getAllMenuItems().stream()
                .filter(Menu::isAvailable)
                .collect(Collectors.toList());
    }

    // 2. الدالة الجديدة (لتصفية الوجبات حسب المطعم المختار)
    public List<Menu> getAvailableMenuForRestaurant(String restaurantName) {
        return menuRepository.getAllMenuItems().stream()
                .filter(Menu::isAvailable)
                .filter(item -> item.getRestaurantName() != null && item.getRestaurantName().equalsIgnoreCase(restaurantName))
                .collect(Collectors.toList());
    }
}