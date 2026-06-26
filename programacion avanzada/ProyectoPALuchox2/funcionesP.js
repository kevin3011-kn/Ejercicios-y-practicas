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
	if(misVariablesGet.jugador1){
		document.getElementById("div_jugador1").innerHTML=misVariablesGet.jugador1;
		document.getElementById("div_valor1").innerHTML=misVariablesGet.valor1;
	}

	if(misVariablesGet.jugador2){
		document.getElementById("div_jugador2").innerHTML=misVariablesGet.jugador2;
		document.getElementById("div_valor2").innerHTML=misVariablesGet.valor2;
	}

	if(misVariablesGet.jugador3){
		document.getElementById("div_jugador3").innerHTML=misVariablesGet.jugador3;
		document.getElementById("div_valor3").innerHTML=misVariablesGet.valor3;
	}

	if(misVariablesGet.jugador4){
		document.getElementById("div_jugador4").innerHTML=misVariablesGet.jugador4;
		document.getElementById("div_valor4").innerHTML=misVariablesGet.valor4;
	}
	
	if(misVariablesGet.jugador5){
		document.getElementById("div_jugador5").innerHTML=misVariablesGet.jugador5;
		document.getElementById("div_valor5").innerHTML=misVariablesGet.valor5;
	}
	
	if(misVariablesGet.jugador4){
		document.getElementById("div_jugador6").innerHTML=misVariablesGet.jugador6;
		document.getElementById("div_valor6").innerHTML=misVariablesGet.valor6;
	}

}
function validar(){
	if(document.getElementById('jugador1').value==""){
		alert('Los campos no pueden estar vacios');
		document.getElementById('frmTest').action="tablaFutBlanco.html";
		return;
	}
	var misVariablesGet = getVarsUrl();
	document.getElementById('frmTest').action="tablaFutFinal.html?jugador1=" + 
	document.getElementById('jugador1').value + "&valor1=" + 
	document.getElementById('valor1').value + "&jugador2=" + 
	document.getElementById('jugador2').value + "&valor2=" + 
	document.getElementById('valor2').value + "&jugador3=" + 
	misVariablesGet.jugador3 + "&valor3=" + 
	misVariablesGet.valor3 + "&jugador4=" + 
	misVariablesGet.jugador4 + "&valor4=" + 
	misVariablesGet.valor4 + "&jugador5=" + 
	misVariablesGet.jugador5 + "&valor5=" + 
	misVariablesGet.valor5 + "&jugador6=" + 
	misVariablesGet.jugador6;
	document.getElementById('frmTest').submit();
}