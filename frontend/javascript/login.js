   const formulario = document.getElementById("formularioLogin");
   const contenedorErrores = document.getElementById("contenedorErrores");


formulario.addEventListener("submit", async (event) => {
        event.preventDefault();


  const correo = document.getElementById("correo").value;
    const contrasena = document.getElementById("contrasena").value;

    console.log(correo);
    console.log(contrasena);

});
