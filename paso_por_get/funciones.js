function getVarsUrl(){
	    var url= location.search.replace("?", "");
	    var arrUrl = url.split("&");
	    var urlObj={};   
	    for(var i=0; i<arrUrl.length; i++){
		var x= arrUrl[i].split("=");
		urlObj[x[0]]=x[1]
	    }
	    return urlObj;
	}
function Escribir(){
	var misVariablesGet = getVarsUrl();  
	document.write (misVariablesGet.nombre)
}
function validar(){
	if(document.getElementById('nombre').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejemplo_paso.html"
		return;
	}
	    alert("Formulario completo");
}