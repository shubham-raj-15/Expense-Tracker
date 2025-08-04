package servlet;

import model.Expense;
import util.FileUtil;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AddExpenseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String desc = request.getParameter("description");
        String amountStr = request.getParameter("amount");
        String date = request.getParameter("date");

        try {
            double amount = Double.parseDouble(amountStr);
            Expense expense = new Expense(desc, amount, date);
            FileUtil.writeLine(expense.toString());
            response.sendRedirect("index.html");
        } catch (Exception e) {
            response.getWriter().println("❌ Error adding expense: " + e.getMessage());
        }
    }
}
