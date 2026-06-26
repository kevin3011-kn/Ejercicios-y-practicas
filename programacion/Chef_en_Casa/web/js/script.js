
        function agregarAlCarrito(receta) {
            const xhr = new XMLHttpRequest();
            xhr.open("GET", "AgregarCarrito?receta=" + encodeURIComponent(receta), true);
            xhr.setRequestHeader("Content-Type", "application/json");
            xhr.onreadystatechange = function() {
                if (xhr.readyState === 4 && xhr.status === 200) {
                    const response = JSON.parse(xhr.responseText);
                    if (response.status === "success") {
                        document.getElementById("success-message").style.display = "block";
                        setTimeout(() => {
                            document.getElementById("success-message").style.display = "none";
                        }, 3000);
                    }
                }
            };
            xhr.send();
        }
