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

    public List<Menu> getAvailableMenuItems() {
        return menuRepository.getAllMenuItems().stream()
                .filter(Menu::isAvailable)
                .collect(Collectors.toList());
    }
}