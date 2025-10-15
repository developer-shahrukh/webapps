<!DOCTYPE HTML>
<html>
<head>
<title>JSP Examples</title>
<meta charset='utf-8'>
</head>
<body>
<%
String n=request.getParameter("name");
String c=request.getParameter("city");
String g=request.getParameter("gender");
System.out.println(n+","+c+","+g);
%>
Data Arrived 
Name : <%=n%><br>
City : <%=c%><br>
Gender: <%=g%><br>



</body>
</html>