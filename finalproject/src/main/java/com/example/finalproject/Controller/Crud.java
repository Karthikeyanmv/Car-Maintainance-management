package com.example.finalproject.Controller;

import com.example.finalproject.Model.Book;
import com.example.finalproject.Service.customersService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/booking")
public class Crud {

    private final customersService customerservice;

    public Crud(customersService customerservice) {
        this.customerservice = customerservice;
    }

    // 🔹 VIEW ALL
    @GetMapping
    public String viewData(Model model){
        model.addAttribute("bookings", customerservice.getAllcustomers());
        return "view";
    }

    // 🔹 ADD PAGE
    @GetMapping("/add")
    public String addBooking(Model model) {
        model.addAttribute("book", new Book());
        return "add";
    }

    // 🔹 SAVE
    @PostMapping("/save")
    public String saveData(@ModelAttribute Book book) {
        customerservice.save(book);
        return "redirect:/booking";
    }

    // 🔹 EDIT PAGE
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model){
        customerservice.getcustomerbyid(id)
                .ifPresent(b -> model.addAttribute("book", b));
        return "update";
    }

    // 🔹 UPDATE
    @PostMapping("/update/{id}")
    public String update(@PathVariable int id, @ModelAttribute Book updatedBook){
        updatedBook.setBookingId(id);
        customerservice.save(updatedBook);
        return "redirect:/booking";
    }

    // 🔹 DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        customerservice.delete(id);
        return "redirect:/booking";
    }
}