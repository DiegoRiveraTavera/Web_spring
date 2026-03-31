let modalOferta;

document.addEventListener("DOMContentLoaded", function () {

    modalOferta = new bootstrap.Modal(
        document.getElementById('modalOferta')
    );

    const form = document.getElementById("ofertaEducativaForm");

    form.addEventListener("submit", async function (e) {
        e.preventDefault();

        const formData = new FormData(form);

        const data = {
            id: formData.get("id") ? parseInt(formData.get("id")) : null,
            nombreOferta: formData.get("nombreOferta"),
            modalidad: formData.get("modalidad"),
            imagen: formData.get("imagen"),
            division: formData.get("division") ? {
                id: parseInt(formData.get("division"))
            } : null
        };

        const response = await fetch("/api/ofertaEducativa/save", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(data)
        });

        const result = await response.json();

        if (result.success) {

            modalOferta.hide();

            const oferta = result.data;
            const row = document.getElementById("row-" + oferta.id);

            if (row) {
                row.cells[2].textContent = oferta.nombreOferta;
                row.cells[3].textContent = oferta.modalidad;
                row.cells[4].textContent =
                    oferta.division ? oferta.division.nombre : "Sin división";

                const img = row.cells[1].querySelector("img");
                img.src = oferta.imagen;

            } else {
                location.reload();
            }

        } else {
            alert("Error al guardar");
        }
    });

});

// 🔵 Abrir modal para editar
function abrirModalEditar(id, nombre, modalidad, imagen, divisionId) {

    const form = document.getElementById("ofertaEducativaForm");

    form.querySelector("input[name='id']").value = id;
    form.querySelector("input[name='nombreOferta']").value = nombre;
    form.querySelector("input[name='modalidad']").value = modalidad;
    form.querySelector("input[name='imagen']").value = imagen;
    form.querySelector("select[name='division']").value = divisionId;

    modalOferta.show();
}