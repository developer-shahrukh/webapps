<jsp:useBean id='designationBean' scope='request' class='com.thinking.machines.hr.beans.DesignationBean'/>
<jsp:useBean id='errorBean' scope='request' class='com.thinking.machines.hr.beans.ErrorBean'/>
<!DOCTYPE HTML>
<html lang='en'>
<head>
<title>HR Application</title>
<script src='/styletwo/js/DesignationEditForm.js'></script>
<link rel='/stylesheet' type='text/css' href='/styletwo/css/styles.css'>
</head>
<body>
<!-- Main container start here -->
<div class='main-container'>
<!-- header starts here -->
<div class='header'>
<img src='/styleone/images/logo1.png' class='logo'>
<div class='brand-name'>Thinking Machine</div>
</div> <!-- header ends here -->
<!-- content -section starts here -->
<div class='content'>
<!-- left panel starts here -->
<div class='content-left-panel'>
<b>Designation</b></a><br>
<a href='/styletwo/Employees.jsp'>Employees</a><br><br>
<a href='/styletwo/index.html'>Home</a>
</div>
<!-- left panel ends here -->
<!-- right panel starts here -->
<div class='content-right-panel'>
<h3>Designation (Edit Module)</h3>
<span class='error'>
<jsp:getProperty name='errorBean' property='error'/>
</span>
<form method='post' action='/styletwo/UpdateDesignation.jsp' onsubmit='return validateForm(this)'>
Designation
<input type='hidden' id='code' name='code' values='${designationBean.code}'>
<input type='text' id='title' name='title' maxlength='35' size='36' value='${designationBean.title}'>
<span id='titleErrorSection' class='error'></span><br>
<button type='submit'>Update</button>
<button type='button' onclick='cancelAddition()'>Cancel</button>
</form>
</div>
<!--right panel ends here -->
</div>
<!-- content-section ends here -->
<!-- footer starts here -->
<div class='footer'>
&copy; Thinking Machines 2020
</div>
<!-- footer ends here -->
</div> <!-- Main container ends here -->
<form id='cancelAdditionForm' action='/styletwo/Designation.jsp'>
</from>
</body>
</html>