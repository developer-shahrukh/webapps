<!DOCTYPE>
<html lang='en'>
<head>
<meta charset='utf-8'>
<title>Department</title>
<style>
.line
{
border: 1px solid black;
border-collapse: collapse;
}
</style>
<script src='jquery/jquery.js'></script>
<script>
$(()=>{
$("table").addClass("line");
$("table th").addClass("tbl");
$("table td").addClass("tbl");
$("table thead").css("background","gray");
$("table thead").css("color","white");
$("table thead").css("border","1px solid black");
});
function populate()
{
$$$.ajax({
"url" : "TMService",
"methodType":"GET",
"success": function(responseData){
var depart=Json.parse(resonseData);
var title=Document.getElementById("department");
var obj;
for(i=0;i<responseData.length;i+=2)
{
obj=Document.createElement("option");
obj.value=depart[i].code;
obj.value=depart[i].title;
department.appendChild(obj);
}
},
"failure": function(){
alert('Some problem');
}
});
}
$(populate);
</script>
</head>
<body>
<table id='department'>
<thead>
<tr>
<th>Code</th>
<th>Title</th>
</tr>
</thead>
<tbody>
</tbody>
</table>
</body>
</html>
