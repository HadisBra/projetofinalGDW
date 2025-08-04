package com.example.demo.Controller;

        import com.example.demo.Model.Entity.Cliente;
        import com.example.demo.Model.Repository.ClienteRepository;
        import jakarta.transaction.Transactional;
        import org.springframework.beans.factory.annotation.Autowired;
        import org.springframework.stereotype.Controller;
        import org.springframework.ui.Model;
        import org.springframework.web.bind.annotation.GetMapping;
        import org.springframework.web.bind.annotation.PathVariable;
        import org.springframework.web.bind.annotation.ModelAttribute;
        import org.springframework.web.bind.annotation.PostMapping;

        @Controller
        @Transactional
        public class ClienteController {

            @Autowired
            private ClienteRepository clienteRepository;

            @GetMapping("/cliente/cadastrar")
            public String mostrarFormulario(Model model) {
                model.addAttribute("cliente", new Cliente());
                return "cadastrar-cliente";
            }

            @PostMapping("/cliente/cadastrar")
            public String cadastrarCliente(@ModelAttribute Cliente cliente) {
                clienteRepository.save(cliente);
                return "redirect:/consulta";
            }

            @GetMapping("/cliente/editar/{id}")
            public String editarCliente(@PathVariable Long id, Model model) {
                Cliente cliente = clienteRepository.findById(id);
                model.addAttribute("cliente", cliente);
                return "editar-cliente";
            }

            @PostMapping("/cliente/atualizar")
            public String atualizarCliente(@ModelAttribute Cliente cliente) {
                clienteRepository.update(cliente);
                return "redirect:/consulta";
            }

            @GetMapping("/cliente/deletar/{id}")
            public String deletarCliente(@PathVariable Long id) {
                clienteRepository.delete(id);
                return "redirect:/consulta";
            }

        }