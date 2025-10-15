<%@taglib uri='/WEB-INF/mytags/tmtags.tld' prefix='tm' %>
<tm:Guard>
</tm:Guard>
<jsp:forward page='/LoginForm.jsp'/>
<!DOCTYPE HTML>
<html lang='en'>
<head>
<title>HR Application</title>
<link rel='stylesheet' type='text/css' href='/stylethree/css/styles.css'>
</head>
<body>
<!-- Main container start here -->
<div class='main-container'>
<!-- header starts here -->
<div class='header'>
<img src='/stylethree/images/logo1.png' class='logo'>
<div class='brand-name'>Thinking Machine</div>
<div class='username'>
<img src='/stylethree/images/user1.png'/>
${username}&nbsp;
<a href='/stylethree/logout'>Logout</a>
</div>
</div> <!-- header ends here -->
<!-- content section starts here -->
<div class='content'>
<!-- left panel starts here -->
<div class='content-left-panel'>

<tm:If condition='${module==DESIGNATION}'>
<b>Designation</b><br>
</tm:If>
<tm:If condition='${module!=DESIGNATION}'>
<a href='/stylethree/Designations.jsp'>Designation</a><br>
</tm:If>
<tm:If condition='${module==EMPLOYEE}'>
<b>Employees</b><br>
</tm:If>
<tm:If condition='${module!=EMPLOYEE}'>
<a href='/stylethree/Employees.jsp'>Employees</a><br><br>
</tm:If>
<tm:If condition='${module!=HOME}'>
<br>
<a href='/stylethree/index.jsp'>Home</a><br><br>
</tm:If>


</div>
<!-- left panel ends here -->
<!-- right panel starts here -->
<div class='content-right-panel'>
