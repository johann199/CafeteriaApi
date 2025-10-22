package com.cafeteria.cafeteria.view;

import com.cafeteria.cafeteria.model.Clientes;
import com.cafeteria.cafeteria.model.Novedades;
import com.cafeteria.cafeteria.repository.ClientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ClientesView {
    @Autowired
    ClientesRepository clientesRepository;

    @GetMapping("/view/clientes")
    public String lista(Model model) {
        model.addAllAttributes(clientesRepository.findAll());
        return "clientes";
    }

    @GetMapping("/view/cliente/form")
    public String form(Model model) {
        model.addAttribute("cliente", new Clientes());
        return "clienteForm";
    }

    @PostMapping("/view/clientes/save")
    public String save(@ModelAttribute Clientes clientes, RedirectAttributes redirect) {
        clientesRepository.save(clientes);
        redirect.addFlashAttribute("message", "cliente saved");
        return "redirect:/view/clientes";

    }

    @GetMapping("/view/clientes/edit/{id}")
    public String edit(Model model, @PathVariable Long id) {
        Clientes clientes = clientesRepository.findById(id).orElse(null);
        model.addAttribute("cliente", clientes);
        return "clienteForm";
    }

    @PostMapping("/view/clientes/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {

        clientesRepository.deleteById(id);
        redirect.addFlashAttribute("message", "cliente eliminado");
        return "redirect:/view/clientes";
    }
}
