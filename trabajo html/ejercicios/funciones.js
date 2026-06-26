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
	document.write (misVariablesGet.nombre1)

	var misVariablesGet = getVarsUrl();  
	document.write (misVariablesGet.apellido1)

	var misVariablesGet = getVarsUrl();  
	document.write (misVariablesGet.nombre2)

	var misVariablesGet = getVarsUrl();  
	document.write (misVariablesGet.apellido2)

	var misVariablesGet = getVarsUrl();  
	document.write (misVariablesGet.nombre3)

	var misVariablesGet = getVarsUrl();  
	document.write (misVariablesGet.apellido3)

	var misVariablesGet = getVarsUrl();  
	document.write (misVariablesGet.nombre4)

	var misVariablesGet = getVarsUrl();  
	document.write (misVariablesGet.apellido4)

	var misVariablesGet = getVarsUrl();  
	document.write (misVariablesGet.nombre5)

	var misVariablesGet = getVarsUrl();  
	document.write (misVariablesGet.apellido5)
}
function validar(){
	if(document.getElementById('nombre1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejercicio_2.html"
		return;
	}
if(document.getElementById('apellido1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejercicio_2.html"
		return;
	}
if(document.getElementById('nombre2').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejercicio_2.html"
		return;
	}
if(document.getElementById('apellido2').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejercicio_2.html"
		return;
	}
if(document.getElementById('nombre3').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejercicio_2.html"
		return;
	}
if(document.getElementById('apellido3').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejercicio_2.html"
		return;
	}
if(document.getElementById('nombre4').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejercicio_2.html"
		return;
	}
if(document.getElementById('apellido4').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejercicio_2.html"
		return;
	}
if(document.getElementById('nombre5').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejercicio_2.html"
		return;
	}
if(document.getElementById('apellido5').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="ejercicio_2.html"
		return;
	}
	    alert("Formulario completo");
}