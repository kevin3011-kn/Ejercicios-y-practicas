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


		document.getElementById("div_nombre1").innerHTML=misVariablesGet["nombre1"];
		
	
		document.getElementById("div_direccion1").innerHTML=misVariablesGet["direccion1"];

	
		document.getElementById("div_barrio1").innerHTML=misVariablesGet["barrio1"];

	
		document.getElementById("div_nit1").innerHTML=misVariablesGet["nit1"];

		document.getElementById("div_tel8").innerHTML=misVariablesGet["tel1"];

	
		document.getElementById("div_tel2").innerHTML=misVariablesGet["tel2"];


		document.getElementById("div_tel3").innerHTML=misVariablesGet["tel3"];


		document.getElementById("div_fax1").innerHTML=misVariablesGet["fax1"];

		document.getElementById("div_correo1").innerHTML=misVariablesGet["correo1"];


		document.getElementById("div_correo2").innerHTML=misVariablesGet["correo2"];

	
		document.getElementById("div_pagina1").innerHTML=misVariablesGet["pagina1"];
	
	
		document.getElementById("div_pagina2").innerHTML=misVariablesGet["pagina2"];	



		document.getElementById("div_horario1").innerHTML=misVariablesGet["horario1"];


		document.getElementById("div_sector1").innerHTML=misVariablesGet["sector1"];


		document.getElementById("div_tipo1").innerHTML=misVariablesGet["tipo1"];
		
		document.getElementById("div_nombre2").innerHTML=misVariablesGet["nombre2"];

		document.getElementById("div_direccion2").innerHTML=misVariablesGet["direccion2"];
		
		document.getElementById("div_barrio2").innerHTML=misVariablesGet["barrio2"];

		document.getElementById("div_cedula1").innerHTML=misVariablesGet["cedula1"];

		document.getElementById("div_tel4").innerHTML=misVariablesGet["tel4"];

		document.getElementById("div_tel5").innerHTML=misVariablesGet["tel5"];

		document.getElementById("div_correo5").innerHTML=misVariablesGet["correo5"];

		document.getElementById("div_cargo1").innerHTML=misVariablesGet["cargo1"];

		document.getElementById("div_descripcion1").innerHTML=misVariablesGet["descripcion1"];

		document.getElementById("div_servicios1").innerHTML=misVariablesGet["servicios1"];
		
			
	
}
function validar(){
	if(document.getElementById('nombre1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}

	if(document.getElementById('direccion1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}

	if(document.getElementById('barrio1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}

	if(document.getElementById('nit1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}

	if(document.getElementById('tel1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('tel2').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('tel3').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('fax1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('correo1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('correo2').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('pagina1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('pagina2').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('horario1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('sector1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('tipo1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('nombre2').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('direccion2').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('barrio2').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('cedula1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('tel4').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('tel5').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('correo5').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('cargo1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('descripcion1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	if(document.getElementById('servicios1').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}

	if(document.getElementById('confirmacion').value==""){
		alert('el nombre no puede ser vacio');
		document.getElementById('frmPersonal').action="directorio.html"
		return;
	}
	    alert("Formulario completo");
}