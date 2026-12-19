   const formularioLogin = document.getElementById("formularioLogin");
   const correo = document.getElementById("correo");
   const contrasena = document.getElementById("contrasena");
   const contenedorErrores = document.getElementById("contenedorErrores");
   const listaErrores = document.getElementById("listaErrores");
   const urlBackendLogin = "http://localhost:8080/controladorlogin";


formularioLogin.addEventListener("submit", async (event) => {
        event.preventDefault();

 contenedorErrores.style.display = "none";
    listaErrores.innerHTML = "";

    try {
        let datosFormulario = {
            correo: correo.value,
            contrasena: contrasena.value
        };

        const respuesta = await fetch(urlBackendLogin, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(datosFormulario)
        });

        const datos = await respuesta.json();

        if (respuesta.ok) {
            alert("Login correcto");
        } else {
            datos.forEach(error => {
                const elemento = document.createElement("li");
                elemento.textContent = error;
                listaErrores.appendChild(elemento);
            });
            contenedorErrores.style.display = "block";
        }
    } catch (error) {
        contenedorErrores.style.display = "block";
    }

});

