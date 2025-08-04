package servlet;

import model.Expense;
import util.FileUtil;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ViewExpensesServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String> lines = FileUtil.readLines();
        response.setContentType("text/html");
        response.getWriter().println("<h2>All Expenses</h2>");
        if (lines.isEmpty()) {
            response.getWriter().println("<p>No expenses recorded.</p>");
        } else {
            double total = 0;
            response.getWriter().println("<ul>");
            for (String line : lines) {
                Expense e = Expense.fromString(line);
                response.getWriter().println("<li>" + e.getDescription() + " - ₹" + e.getAmount() + " - " + e.getDate() + "</li>");
                total += e.getAmount();
            }
            response.getWriter().println("</ul><p>Total: ₹" + total + "</p>");
        }
        response.getWriter().println("<br><a href='index.html'>Back</a>");
    }
}
