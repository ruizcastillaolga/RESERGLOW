{
    const formulario = document.getElementById("formularioRegistro");
    const botonCliente = document.getElementById("botonCliente");
    const botonEmpresa = document.getElementById("botonEmpresa");
    const datosEmpresa = document.getElementById("datosEmpresa");
    const contenedorErrores = document.getElementById("contenedorErrores");
    const listaErrores = document.getElementById("listaErrores");
    const contenedorRegistroOK = document.getElementById("contenedorRegistroOK");

    let tipoUsuario = "cliente";

    function cambiarTipoUsuario(nuevoTipo) {
        contenedorRegistroOK.style.display = "none";
        contenedorErrores.style.display = "none";
        tipoUsuario = nuevoTipo;

        if (tipoUsuario === "empresa") {
            botonEmpresa.classList.add("activo");
            botonCliente.classList.remove("activo");
            datosEmpresa.style.display = "block";
        } else {
            botonCliente.classList.add("activo");
            botonEmpresa.classList.remove("activo");
            datosEmpresa.style.display = "none";
        }
    }

    cambiarTipoUsuario("cliente");

    botonCliente.addEventListener("click", () => {
        cambiarTipoUsuario("cliente");
    });

    botonEmpresa.addEventListener("click", () => {
        cambiarTipoUsuario("empresa");
    });

    formulario.addEventListener("submit", async (event) => {
        event.preventDefault();

        let urlBackend;
        let datosFormulario;

        if (tipoUsuario === "cliente") {
            urlBackend = "http://localhost:8080/controladorclientes";
            datosFormulario = {
                nombre: document.getElementById("nombre").value,
                correo: document.getElementById("correo").value,
                contrasena: document.getElementById("contrasena").value
            };
        } else {
            urlBackend = "http://localhost:8080/controladorempresa";
            datosFormulario = {
                nombre: document.getElementById("nombre").value,
                correo: document.getElementById("correo").value,
                contrasena: document.getElementById("contrasena").value,
                ciudad: document.getElementById("ciudad").value,
                descripcion: document.getElementById("descripcion").value
            };
        }

        try {
            const respuesta = await fetch(urlBackend, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(datosFormulario)
            });

            const datos = await respuesta.json();

            if (respuesta.ok) {
                contenedorRegistroOK.style.display = "block";
                contenedorErrores.style.display = "none";
            } else {
                contenedorRegistroOK.style.display = "none";
                listaErrores.innerHTML = "";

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
}
