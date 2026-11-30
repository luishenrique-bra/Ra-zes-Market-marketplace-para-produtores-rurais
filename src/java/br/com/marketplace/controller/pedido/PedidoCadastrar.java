package br.com.marketplace.controller.pedido;

import br.com.marketplace.dao.PedidoDAO;
import br.com.marketplace.dao.ProdutoDAO;
import br.com.marketplace.model.ItemPedido;
import br.com.marketplace.model.Pedido;
import br.com.marketplace.model.Produto;
import java.io.IOException;
import java.math.BigDecimal;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PedidoCadastrar", urlPatterns = {"/PedidoCadastrar"})
public class PedidoCadastrar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/plain;charset=iso-8859-1");
        
        try {
            PedidoDAO dao = new PedidoDAO();
            ProdutoDAO produtoDao = new ProdutoDAO();
            
            // Trata o Consumidor da Sessão (se nulo, usa ID 1 como fallback para testes)
            String consumidorIdStr = request.getParameter("consumidorId");
            int consumidorId = (consumidorIdStr == null || consumidorIdStr.isBlank()) ? 0 : Integer.parseInt(consumidorIdStr.trim());
            if (consumidorId <= 0) {
                response.getWriter().write("2");
                return;
            }

            String[] produtos = request.getParameterValues("produtoId");
            String[] quantidades = request.getParameterValues("quantidade");

            if (produtos == null || quantidades == null || produtos.length == 0 || produtos.length != quantidades.length) {
                response.getWriter().write("3");
                return;
            }
            
            Pedido oPedido = new Pedido();
            String idStr = request.getParameter("id");
            oPedido.setId((idStr == null || idStr.isBlank()) ? 0 : Integer.parseInt(idStr.trim()));
            oPedido.setConsumidorId(consumidorId);

            // Preenchimento dos itens do pedido com consulta ao preço unitário
            for (int i = 0; i < produtos.length; i++) {
                int produtoId = produtos[i].isBlank() ? 0 : Integer.parseInt(produtos[i].trim());
                int quantidade = quantidades[i].isBlank() ? 0 : Integer.parseInt(quantidades[i].trim());
                if (produtoId <= 0 || quantidade <= 0) {
                    response.getWriter().write("4");
                    return;
                }
                
                ItemPedido oItem = new ItemPedido();
                oItem.setProdutoId(produtoId);
                oItem.setQuantidade(quantidade);
                
                // Busca o preço unitário cadastrado do produto
                Produto p = (Produto) produtoDao.carregar(produtoId);
                if (p != null) {
                    oItem.setPrecoUnitario(BigDecimal.valueOf(p.getPreco()));
                } else {
                    oItem.setPrecoUnitario(BigDecimal.ZERO);
                }

                oPedido.getItens().add(oItem);
            }
            
            // Executa a gravação
            if (dao.cadastrar(oPedido)) {
                response.getWriter().write("1");
            } else if (dao.isErroEstoque()) {
                response.getWriter().write("5;" + dao.getErroProdutoId() + ";" + dao.getErroDisponivel());
            } else {
                response.getWriter().write("0");
            }
        } catch (Exception ex) {
            System.out.println("Erro na Servlet PedidoCadastrar: " + ex.getMessage());
            ex.printStackTrace();
            response.getWriter().write("0");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Cadastra um Pedido";
    }// </editor-fold>

}