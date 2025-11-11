package com.example.vacations.controller;

import com.example.vacations.model.MenuItem;
import com.example.vacations.repository.MenuItemRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class MenuController {

    private final MenuItemRepository menuItemRepository;

    public MenuController(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    @GetMapping("/")
    public String index() {
        return "index"; // landing page
    }

    @GetMapping("/menu")
    public String menu(Model model) {
        model.addAttribute("menuItems", menuItemRepository.findAll());
        model.addAttribute("menuItem", new MenuItem());
        return "menu";
    }
    
    @PostMapping("/guest-login")
    public String guestLogin(HttpServletRequest request) {
        // Завершаем любую существующую сессию
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/menu";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("menuItem") MenuItem menuItem,
                      BindingResult bindingResult,
                      Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("menuItems", menuItemRepository.findAll());
            return "menu";
        }
        
        // Назначаем следующий последовательный ID
        Long nextId = menuItemRepository.count() + 1;
        menuItem.setId(nextId);
        menuItemRepository.save(menuItem);
        
        return "redirect:/menu";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        MenuItem item = menuItemRepository.findById(id).orElseThrow();
        model.addAttribute("menuItem", item);
        return "edit";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("menuItem") MenuItem menuItem,
                         BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "edit";
        }
        menuItem.setId(id);
        menuItemRepository.save(menuItem);
        return "redirect:/menu";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        menuItemRepository.deleteById(id);
        
        // Пересчитываем ID всех записей, чтобы они шли подряд
        reorderIds();
        
        return "redirect:/menu";
    }
    
    private void reorderIds() {
        // Получаем все записи
        var allItems = menuItemRepository.findAll();
        
        // Удаляем все записи
        menuItemRepository.deleteAll();
        
        // Создаем заново с правильными ID
        for (int i = 0; i < allItems.size(); i++) {
            MenuItem item = allItems.get(i);
            item.setId((long) (i + 1));
            menuItemRepository.save(item);
        }
    }
}
