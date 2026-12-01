let idEditar = null;
let movimientos = [];

// Cargar los datos al iniciar la página
cargarCategorias();
cargarMovimientos();
cargarResumen();

// Obtener las categorías
async function cargarCategorias() {

    let respuesta = await fetch("/categorias");
    let categorias = await respuesta.json();

    let select = document.getElementById("categoria");
    let filtro = document.getElementById("filtroCategoria");

    select.innerHTML = "";
    filtro.innerHTML = '<option value="">Todas</option>';

    for (let categoria of categorias) {

        let opcion = document.createElement("option");

        opcion.value = categoria.id;
        opcion.textContent = categoria.nombre;

        select.appendChild(opcion);
        filtro.appendChild(opcion.cloneNode(true));
    }
}

// Crear una categoría
document.getElementById("formCategoria").addEventListener("submit", async function (e) {

    e.preventDefault();

    let categoria = {
        nombre: document.getElementById("nombreCategoria").value,
        descripcion: document.getElementById("descripcionCategoria").value
    };

    let respuesta = await fetch("/categorias", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(categoria)
    });

    let mensaje = await respuesta.text();

    alert(mensaje);

    if (mensaje === "Categoria creada correctamente") {
        this.reset();
        cargarCategorias();
    }
});

// Obtener los movimientos
async function cargarMovimientos() {

    let respuesta = await fetch("/movimientos");

    movimientos = await respuesta.json();

    filtrarMovimientos();
}

// Mostrar los movimientos
function mostrarMovimientos(lista) {

    let tabla = document.getElementById("tablaMovimientos");

    tabla.innerHTML = "";

    for (let movimiento of lista) {

        let fila = document.createElement("tr");

        let datos = [
            movimiento.concepto,
            movimiento.cantidad.toFixed(2) + " €",
            movimiento.tipo,
            movimiento.nombreCategoria,
            movimiento.fecha
        ];

        for (let dato of datos) {
            let celda = document.createElement("td");
            celda.textContent = dato;
            fila.appendChild(celda);
        }

        let acciones = document.createElement("td");

        let editar = document.createElement("button");
        editar.textContent = "Editar";
        editar.className = "botonEditar";
        editar.onclick = function () {
            editarMovimiento(movimiento);
        };

        let eliminar = document.createElement("button");
        eliminar.textContent = "Eliminar";
        eliminar.className = "botonEliminar";
        eliminar.onclick = function () {
            eliminarMovimiento(movimiento.id);
        };

        acciones.appendChild(editar);
        acciones.appendChild(eliminar);

        fila.appendChild(acciones);
        tabla.appendChild(fila);
    }
}

// Crear o modificar un movimiento
document.getElementById("formMovimiento").addEventListener("submit", async function (e) {

    e.preventDefault();

    let movimiento = {
        concepto: document.getElementById("concepto").value,
        cantidad: Number(document.getElementById("cantidad").value),
        tipo: document.getElementById("tipo").value,
        categoriaId: Number(document.getElementById("categoria").value),
        fecha: document.getElementById("fecha").value
    };

    let url = "/movimientos";
    let metodo = "POST";

    if (idEditar !== null) {
        url = "/movimientos/" + idEditar;
        metodo = "PUT";
    }

    let respuesta = await fetch(url, {
        method: metodo,
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(movimiento)
    });

    let mensaje = await respuesta.text();

    alert(mensaje);

    if (mensaje === "Movimiento creado correctamente" ||
        mensaje === "Movimiento modificado correctamente") {

        cancelarEdicion();
        cargarMovimientos();
        cargarResumen();
    }
});

// Rellenar el formulario para modificar
function editarMovimiento(movimiento) {

    idEditar = movimiento.id;

    document.getElementById("concepto").value = movimiento.concepto;
    document.getElementById("cantidad").value = movimiento.cantidad;
    document.getElementById("tipo").value = movimiento.tipo;
    document.getElementById("categoria").value = movimiento.categoriaId;
    document.getElementById("fecha").value = movimiento.fecha;

    document.getElementById("botonGuardar").textContent = "Modificar movimiento";
    document.getElementById("cancelarEdicion").hidden = false;
}

// Cancelar la modificación
function cancelarEdicion() {

    idEditar = null;

    document.getElementById("formMovimiento").reset();
    document.getElementById("botonGuardar").textContent = "Guardar movimiento";
    document.getElementById("cancelarEdicion").hidden = true;
}

document.getElementById("cancelarEdicion").onclick = cancelarEdicion;

// Eliminar un movimiento
async function eliminarMovimiento(id) {

    if (confirm("¿Quieres eliminar este movimiento?")) {

        let respuesta = await fetch("/movimientos/" + id, {
            method: "DELETE"
        });

        let mensaje = await respuesta.text();

        alert(mensaje);

        if (mensaje === "Movimiento eliminado correctamente") {

            if (idEditar === id) {
                cancelarEdicion();
            }

            cargarMovimientos();
            cargarResumen();
        }
    }
}

// Obtener el resumen económico
async function cargarResumen() {

    let respuesta = await fetch("/movimientos/resumen");
    let resumen = await respuesta.json();

    document.getElementById("totalIngresos").textContent =
        resumen.ingresos.toFixed(2) + " €";

    document.getElementById("totalGastos").textContent =
        resumen.gastos.toFixed(2) + " €";

    document.getElementById("saldo").textContent =
        resumen.saldo.toFixed(2) + " €";
}

// Filtrar los movimientos
function filtrarMovimientos() {

    let tipo = document.getElementById("filtroTipo").value;
    let categoria = document.getElementById("filtroCategoria").value;

    let lista = [];

    for (let movimiento of movimientos) {

        if ((tipo === "" || movimiento.tipo === tipo) &&
            (categoria === "" || movimiento.categoriaId === Number(categoria))) {

            lista.push(movimiento);
        }
    }

    mostrarMovimientos(lista);
}

document.getElementById("filtroTipo").onchange = filtrarMovimientos;
document.getElementById("filtroCategoria").onchange = filtrarMovimientos;