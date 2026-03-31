let modalDivision;

document.addEventListener("DOMContentLoaded", function () {

    modalDivision = new bootstrap.Modal(
        document.getElementById("divisionModal")
    );

    // BOTÓN EDITAR RÁPIDO
    document.addEventListener("click", function (e) {
        if (e.target.classList.contains("btn-editar")) {
            const id = e.target.getAttribute("data-id");
            editarDivisionRapido(id);
        }
    });

    // INTERCEPTAR SUBMIT
    document.getElementById("divisionForm")
        .addEventListener("submit", function (e) {
            e.preventDefault();
            guardarDivisionRapido();
        });
});

// ABRIR MODAL EN MODO CREAR
function abrirModalDivision() {
    limpiarFormulario();
    modalDivision.show();
}

// EDITAR
function editarDivisionRapido(id) {

    fetch(`/consola/divisiones/${id}`)
        .then(r => r.json())
        .then(data => {

            document.getElementById("divisionId").value = data.id;
            document.getElementById("claveInput").value = data.clave;
            document.getElementById("nombreInput").value = data.nombre;
            document.getElementById("activoInput").checked = data.activo;

            modalDivision.show();
        })
        .catch(() => alert("Error al cargar división"));
}

// GUARDAR
function guardarDivisionRapido() {

    const division = {
        id: document.getElementById("divisionId").value || null,
        clave: document.getElementById("claveInput").value,
        nombre: document.getElementById("nombreInput").value,
        activo: document.getElementById("activoInput").checked
    };

    fetch("/consola/divisiones/update", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(division)
    })
    .then(r => r.json())
    .then(data => {

        actualizarFilaDOM(data);
        modalDivision.hide();
    })
    .catch(() => alert("Error al guardar división"));
}

// ACTUALIZAR FILA SIN RECARGAR
function actualizarFilaDOM(division) {

    const fila = document.getElementById(`fila-${division.id}`);

    if (!fila) {
        location.reload();
        return;
    }

    const celdas = fila.children;

    celdas[1].innerText = division.clave;
    celdas[2].innerText = division.nombre;
    celdas[3].innerText = division.activo ? "Sí" : "No";
}

// LIMPIAR FORM
function limpiarFormulario() {
    document.getElementById("divisionId").value = "";
    document.getElementById("claveInput").value = "";
    document.getElementById("nombreInput").value = "";
    document.getElementById("activoInput").checked = false;
}