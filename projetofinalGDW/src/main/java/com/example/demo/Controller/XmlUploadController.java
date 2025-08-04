package com.example.demo.Controller;


import com.example.demo.Model.Entity.Cliente;
import com.example.demo.Model.Entity.Produto;
import com.example.demo.Model.Repository.ClienteRepository;
import com.example.demo.Model.Repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;


import javax.xml.parsers.DocumentBuilderFactory;
import java.util.ArrayList;
import java.util.List;

@Controller

public class XmlUploadController {

    private String sep = ("|||");

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    public static List<String> produtos = new ArrayList<>();
    public static List<String> clientes = new ArrayList<>();

    @GetMapping("/upload")
    public String mostrarUploadForm() {
        return "upload";
    }


    @PostMapping("/upload")
    @Transactional
    public String handleFileUpload(@RequestParam("file") MultipartFile file, Model model) {

        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file.getInputStream());

            // Validação das tags obrigatórias
            NodeList produtosNodes = doc.getElementsByTagName("Produto");
            NodeList clientesNodes = doc.getElementsByTagName("Cliente");
            if (produtosNodes.getLength() == 0 || clientesNodes.getLength() == 0) {
                model.addAttribute("message", "Erro: O arquivo XML não autorizado a importação. ");
                return "upload";
            }

            produtos.clear();
            clientes.clear();

            for (int i = 0; i < produtosNodes.getLength(); i++) {
                Element prod = (Element) produtosNodes.item(i);
                Long id = Long.parseLong(prod.getElementsByTagName("id").item(0).getTextContent());
                String nome = prod.getElementsByTagName("nome").item(0).getTextContent();
                // Antes de salvar o produto
                if (produtoRepository.existsByNome(nome)) {
                    model.addAttribute("message", "Arquivo já enviado anteriormente.");
                    model.addAttribute("consultaUrl", "/consulta");
                    return "upload";
                }
                String descricao = prod.getElementsByTagName("descricao").item(0).getTextContent();
                String categoria = prod.getElementsByTagName("categoria").item(0).getTextContent();
                Integer estoque = Integer.parseInt(prod.getElementsByTagName("estoque").item(0).getTextContent());
                Double preco = Double.parseDouble(prod.getElementsByTagName("preco").item(0).getTextContent());

                Produto produto = new Produto(null, nome, descricao, preco, categoria, estoque);
                produtoRepository.save(produto);

                produtos.add(id + sep + nome + sep + descricao + sep + categoria + sep + estoque + sep + preco);
            }

            for (int i = 0; i < clientesNodes.getLength(); i++) {
                Element cli = (Element) clientesNodes.item(i);
                Long id = Long.parseLong(cli.getElementsByTagName("id").item(0).getTextContent());
                String nome = cli.getElementsByTagName("nome").item(0).getTextContent();
                // Antes de salvar o cliente
                if (clienteRepository.existsByNome(nome)) {
                    model.addAttribute("message", "Arquivo já enviado anteriormente.");
                    return "upload";
                }
                String email = cli.getElementsByTagName("email").item(0).getTextContent();
                String endereco = cli.getElementsByTagName("endereco").item(0).getTextContent();
                String telefone = cli.getElementsByTagName("telefone").item(0).getTextContent();

                Cliente cliente = new Cliente(null, nome, email, endereco, telefone);
                clienteRepository.save(cliente);

                clientes.add(id + sep + nome + sep + email + sep + endereco + sep + telefone);
            }

            model.addAttribute("message", "Upload realizado e dados salvos no banco com sucesso!");
            model.addAttribute("consultaUrl", "/consulta");
            return "upload-success";
        } catch (Exception e) {
            model.addAttribute("message", "Erro ao processar o XML: o arquivo enviado não é um XML válido.");
            return "upload";
        }
    }
}
