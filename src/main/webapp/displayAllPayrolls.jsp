<%@ page import="java.util.*"%>
<%@ page import="com.wipro.payroll.bean.PayrollBean"%>

<html>

<body>

<%

List<PayrollBean> list =
(List<PayrollBean>)
request.getAttribute("list");

if(list==null || list.size()==0){

%>

No records available!

<%

}else{

%>

<table border="1">

<tr>

<th>ID</th>

<th>Name</th>

<th>Designation</th>

<th>Date</th>

<th>Salary</th>

<th>Department</th>

<th>Remarks</th>

</tr>

<%

for(PayrollBean bean:list){

%>

<tr>

<td><%=bean.getRecordId()%></td>

<td><%=bean.getEmployeeName()%></td>

<td><%=bean.getDesignation()%></td>

<td><%=bean.getPaymentDate()%></td>

<td><%=bean.getSalary()%></td>

<td><%=bean.getDepartment()%></td>

<td><%=bean.getRemarks()%></td>

</tr>

<%

}

%>

</table>

<%

}

%>

</body>

</html>