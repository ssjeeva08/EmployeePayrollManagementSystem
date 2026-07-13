package com.wipro.payroll.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.wipro.payroll.bean.PayrollBean;
import com.wipro.payroll.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    Administrator admin = new Administrator();

    public String addRecord(HttpServletRequest request) {

        try {

            // Debug - Print all received values
            System.out.println("Employee Name = " + request.getParameter("employeeName"));
            System.out.println("Designation = " + request.getParameter("designation"));
            System.out.println("Payment Date = " + request.getParameter("paymentDate"));
            System.out.println("Salary = " + request.getParameter("salary"));
            System.out.println("Department = " + request.getParameter("department"));
            System.out.println("Remarks = " + request.getParameter("remarks"));

            PayrollBean bean = new PayrollBean();

            bean.setEmployeeName(request.getParameter("employeeName"));
            bean.setDesignation(request.getParameter("designation"));

            // Payment Date
            String dateStr = request.getParameter("paymentDate");

            if (dateStr == null || dateStr.trim().isEmpty()) {
                System.out.println("Payment Date is empty!");
                return "INVALID DATE";
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            bean.setPaymentDate(sdf.parse(dateStr));

        
            String sal = request.getParameter("salary");
            if (sal == null || sal.trim().isEmpty()) {
                System.out.println("Salary is empty!");
                return "INVALID INPUT";
            }
            bean.setSalary(Integer.parseInt(sal));
            bean.setDepartment(request.getParameter("department"));
            bean.setRemarks(request.getParameter("remarks"));
            return admin.addRecord(bean);
        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }
    public PayrollBean viewRecord(HttpServletRequest request) {
        try {
            String employeeName = request.getParameter("employeeName");
            String dateStr = request.getParameter("paymentDate");
            if(dateStr == null || dateStr.trim().isEmpty()) {
            	return null;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            return admin.viewRecord(employeeName, sdf.parse(dateStr));
        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public List<PayrollBean> viewAllRecords(HttpServletRequest request) {
        return admin.viewAllRecords();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        if("newRecord".equals(operation)) {

            String result = addRecord(request);

            if(result.equals("FAIL") ||
               result.equals("INVALID INPUT") ||
               result.equals("INVALID EMPLOYEE NAME") ||
               result.equals("INVALID DATE") ||
               result.equals("ALREADY EXISTS")) {

                response.sendRedirect("error.html");

            } else {

                response.sendRedirect("success.html");

            }

        }
        else if("viewRecord".equals(operation)) {

            PayrollBean bean = viewRecord(request);

            if(bean == null) {

                request.setAttribute("msg",
                        "No matching records exists! Please try again!");

            } else {

                request.setAttribute("bean", bean);

            }

            RequestDispatcher rd =
                    request.getRequestDispatcher("displayPayroll.jsp");

            rd.forward(request, response);

        }
        else if("viewAllRecords".equals(operation)) {

            List<PayrollBean> list = viewAllRecords(request);

            request.setAttribute("list", list);

            RequestDispatcher rd =
                    request.getRequestDispatcher("displayAllPayrolls.jsp");

            rd.forward(request, response);

        }

    }
}