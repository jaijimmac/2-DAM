const API = "http://localhost:3000/api/juegos";

const formulario = document.getElementById("formulario");
const tabla = document.getElementById("juegos");
const total = document.getElementById("total");
const cajaError = document.getElementById("error");

function mostrarError(mensaje) {
  cajaError.textContent = mensaje;
  cajaError.classList.remove("d-none");
}

function ocultarError() {
  cajaError.classList.add("d-none");
}

async function cargar() {
  try {
    const res = await fetch(API);
    const juegos = await res.json();

    total.textContent = `Total: ${juegos.length} juegos`;
    tabla.innerHTML = "";

    juegos.forEach((juego) => {
      tabla.innerHTML += `
        <tr>
          <td>${juego.titulo}</td>
          <td>${juego.plataforma}</td>
          <td>${juego.precio} €</td>
          <td><button class="btn btn-danger btn-sm" data-id="${juego._id}">Borrar</button></td>
        </tr>`;
    });
  } catch (err) {
    mostrarError("No se puede conectar con la API (¿servidor apagado o CORS?)");
  }
}

formulario.addEventListener("submit", async (e) => {
  e.preventDefault();
  const datos = Object.fromEntries(new FormData(formulario));

  try {
    const res = await fetch(API, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(datos),
    });

    if (res.status === 201) {
      ocultarError();
      formulario.reset();
      cargar();
    } else {
      const respuesta = await res.json();
      mostrarError(respuesta.error);
    }
  } catch (err) {
    mostrarError("No se puede conectar con la API (¿servidor apagado o CORS?)");
  }
});

tabla.addEventListener("click", async (e) => {
  const id = e.target.dataset.id;
  if (!id) return;

  if (!confirm("¿Seguro que quieres borrar este juego?")) return;

  try {
    const res = await fetch(`${API}/${id}`, { method: "DELETE" });
    if (res.status === 204) {
      ocultarError();
      cargar();
    } else {
      const respuesta = await res.json();
      mostrarError(respuesta.error);
    }
  } catch (err) {
    mostrarError("No se puede conectar con la API (¿servidor apagado o CORS?)");
  }
});

cargar();
