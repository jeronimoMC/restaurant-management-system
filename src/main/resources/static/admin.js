const API_BASE = 'http://localhost:8080/api';

// Cargar datos al iniciar
document.addEventListener('DOMContentLoaded', () => {
    cargarHistorial();
    cargarMenuAdmin();
});

function showTab(tabName) {
    // Ocultar todos los tabs
    document.querySelectorAll('.tab-content').forEach(tab => {
        tab.classList.remove('active');
    });
    document.querySelectorAll('.tab-btn').forEach(btn => {
        btn.classList.remove('active');
    });
    
    // Mostrar el tab seleccionado
    document.getElementById(tabName + 'Tab').classList.add('active');
    event.target.classList.add('active');
}

async function cargarHistorial() {
    try {
        const response = await fetch(`${API_BASE}/admin/historial`);
        const historial = await response.json();
        mostrarHistorial(historial);
    } catch (error) {
        console.error('Error al cargar historial:', error);
    }
}

function mostrarHistorial(historial) {
    const container = document.getElementById('historialContainer');
    
    if (historial.length === 0) {
        container.innerHTML = '<p style="text-align: center; color: #999; padding: 40px;">No hay historial de órdenes</p>';
        return;
    }
    
    container.innerHTML = '';
    historial.forEach(memento => {
        const item = document.createElement('div');
        item.className = 'historial-item';
        
        const fecha = new Date(memento.timestampCreacion).toLocaleString('es-ES');
        const itemsHTML = memento.items.map(item => 
            `<div class="order-item-mini">${item.nombre} - $${item.precio.toFixed(2)}</div>`
        ).join('');
        
        item.innerHTML = `
            <div class="historial-item-header">
                <div>
                    <div class="historial-item-id">Orden #${memento.id.substring(0, 8)}</div>
                    <div class="historial-item-date">${fecha}</div>
                </div>
                <div>
                    <span class="status-badge status-entregado">${memento.estadoNombre}</span>
                </div>
            </div>
            <div class="order-items-list">
                ${itemsHTML}
            </div>
            <div class="order-total">Total: $${memento.total.toFixed(2)}</div>
        `;
        
        container.appendChild(item);
    });
}

async function cargarMenuAdmin() {
    try {
        const response = await fetch(`${API_BASE}/admin/menu`);
        const menu = await response.json();
        mostrarMenuAdmin(menu);
    } catch (error) {
        console.error('Error al cargar menú:', error);
    }
}

function mostrarMenuAdmin(menu) {
    const container = document.getElementById('menuItemsList');
    container.innerHTML = '';
    
    menu.forEach(item => {
        const itemDiv = document.createElement('div');
        itemDiv.className = 'menu-item-admin';
        itemDiv.innerHTML = `
            <h4>${item.nombre}</h4>
            <p>${item.descripcion}</p>
            <div class="price">$${item.precio.toFixed(2)}</div>
            <p><strong>Tipo:</strong> ${item.tipo}</p>
        `;
        container.appendChild(itemDiv);
    });
}

async function agregarItem() {
    const nombre = document.getElementById('itemNombre').value;
    const descripcion = document.getElementById('itemDescripcion').value;
    const precio = parseFloat(document.getElementById('itemPrecio').value);
    const tipo = document.getElementById('itemTipo').value;
    
    if (!nombre || !descripcion || !precio) {
        alert('Por favor completa todos los campos');
        return;
    }
    
    const nuevoId = 'item-' + Date.now();
    
    try {
        const response = await fetch(`${API_BASE}/admin/menu/item`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                id: nuevoId,
                nombre: nombre,
                descripcion: descripcion,
                precio: precio,
                tipo: tipo
            })
        });
        
        if (response.ok) {
            // Limpiar formulario
            document.getElementById('itemNombre').value = '';
            document.getElementById('itemDescripcion').value = '';
            document.getElementById('itemPrecio').value = '';
            
            // Recargar menú
            cargarMenuAdmin();
            alert('Item agregado exitosamente');
        } else {
            alert('Error al agregar item');
        }
    } catch (error) {
        console.error('Error:', error);
        alert('Error al agregar item');
    }
}

