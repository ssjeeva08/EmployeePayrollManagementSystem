<%@ page import="com.wipro.payroll.bean.PayrollBean"%>
<html>
<body>
<%
PayrollBean bean =
(PayrollBean)request.getAttribute("bean");
String msg =
(String)request.getAttribute("msg");
if(bean!=null){
%>
<h2>Payroll Details</h2>
Record ID : <%=bean.getRecordId()%><br>
Employee Name : <%=bean.getEmployeeName()%><br>
Designation : <%=bean.getDesignation()%><br>
Payment Date : <%=bean.getPaymentDate()%><br>
Salary : <%=bean.getSalary()%><br>
Department : <%=bean.getDepartment()%><br>
Remarks : <%=bean.getRemarks()%><br>
<%
}else{
out.print(msg);
}
%>
</body>
</html>