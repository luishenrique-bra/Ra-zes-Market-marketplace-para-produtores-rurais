/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package br.com.marketplace.controller.produto;

import br.com.marketplace.dao.ProdutoDAO;
import br.com.marketplace.model.Produto;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProdutoCadastrar", urlPatterns = {"/ProdutoCadastrar"})
public class ProdutoCadastrar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/plain;charset=iso-8859-1");
        try {
            String idStr = request.getParameter("id");
            int id = (idStr == null || idStr.isBlank()) ? 0 : Integer.parseInt(idStr.trim());
            String produtorIdStr = request.getParameter("produtorId");
            int produtorId = (produtorIdStr == null || produtorIdStr.isBlank()) ? 0 : Integer.parseInt(produtorIdStr.trim());
            String nome = request.getParameter("nome");
            nome = (nome == null) ? "" : nome.trim();
            String precoTexto = request.getParameter("preco");
            precoTexto = (precoTexto == null) ? "" : precoTexto.trim();
            String pesoTexto = request.getParameter("peso");
            pesoTexto = (pesoTexto == null) ? "" : pesoTexto.trim();
            String estoqueTexto = request.getParameter("qtdeEstoque");
            estoqueTexto = (estoqueTexto == null) ? "" : estoqueTexto.trim();

            if (produtorId == 0) {
                response.getWriter().write("2");
                return;
            }
            
            if (nome.isEmpty() || precoTexto.isEmpty() || pesoTexto.isEmpty() || estoqueTexto.isEmpty()) {
                response.getWriter().write("3");
                return;
            }

            String precoStr = precoTexto;
            if (precoStr.contains(",")) {
                precoStr = precoStr.replace(".", "").replace(",", ".");
            }
            double preco = Double.parseDouble(precoStr);

            String pesoStr = pesoTexto.toLowerCase();
            double multiplicador = (pesoStr.endsWith("g") && !pesoStr.endsWith("kg")) ? 0.001 : 1.0;
            pesoStr = pesoStr.replaceAll("[a-zA-Z]", "").trim();
            if (pesoStr.contains(",")) {
                pesoStr = pesoStr.replace(".", "").replace(",", ".");
            }
            double peso = Double.parseDouble(pesoStr) * multiplicador;

            int qtdeEstoque = Integer.parseInt(estoqueTexto);

            if (!Double.isFinite(preco) || !Double.isFinite(peso)
                    || preco < 0 || peso < 0 || qtdeEstoque < 0) {
                response.getWriter().write("4");
                return;
            }

            Produto oProduto = new Produto();
            oProduto.setId(id);
            oProduto.setProdutorId(produtorId);
            oProduto.setNome(nome);
            oProduto.setPreco(preco);
            oProduto.setPeso(peso);
            oProduto.setQtdeEstoque(qtdeEstoque);

            ProdutoDAO dao = new ProdutoDAO();

            if (dao.cadastrar(oProduto)) {
                response.getWriter().write("1");
            } else {
                response.getWriter().write("0");
            }

        } catch (NumberFormatException ex) {
            response.getWriter().write("4");

        } catch (Exception ex) {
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
        return "Cadastro e alteração de Produto";
    }// </editor-fold>

}
