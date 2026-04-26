package com.servlet;
import com.dao.HostelDAO;
import com.model.Student;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("studentName").trim();
        String room = request.getParameter("roomNumber").trim();
        String date = request.getParameter("admissionDate").trim();
        String paid = request.getParameter("feesPaid").trim();
        String pending = request.getParameter("pendingFees").trim();

        if (name.isEmpty() || room.isEmpty() || date.isEmpty()) {
            request.setAttribute("error", "All fields are required.");
            request.getRequestDispatcher("studentadd.jsp").forward(request, response); return;
        }
        try {
            Student s = new Student();
            s.setStudentName(name); s.setRoomNumber(room);
            s.setAdmissionDate(Date.valueOf(date));
            s.setFeesPaid(paid.isEmpty() ? 0.0 : Double.parseDouble(paid));
            s.setPendingFees(pending.isEmpty() ? 0.0 : Double.parseDouble(pending));
            if (new HostelDAO().addStudent(s))
                request.setAttribute("success", "Student added successfully!");
            else
                request.setAttribute("error", "Failed to add student.");
        } catch (Exception e) { request.setAttribute("error", "Error: " + e.getMessage()); }
        request.getRequestDispatcher("studentadd.jsp").forward(request, response);
    }
}
