const API_BASE = 'http://localhost:8080/api';

// Cargar órdenes al iniciar
document.addEventListener('DOMContentLoaded', () => {
    cargarOrdenes();
    // Actualizar cada 3 segundos
    setInterval(cargarOrdenes, 3000);
});

async function cargarOrdenes() {
    await Promise.all([
        cargarOrdenesPendientes(),
        cargarOrdenesListas()
    ]);
}

async function cargarOrdenesPendientes() {
    try {
        const response = await fetch(`${API_BASE}/cocina/ordenes-pendientes`);
        const ordenes = await response.json();
        mostrarOrdenesPendientes(ordenes);
    } catch (error) {
        console.error('Error al cargar órdenes pendientes:', error);
    }
}

async function cargarOrdenesListas() {
    try {
        const response = await fetch(`${API_BASE}/cocina/ordenes-listas`);
        const ordenes = await response.json();
        mostrarOrdenesListas(ordenes);
    } catch (error) {
        console.error('Error al cargar órdenes listas:', error);
    }
}

function mostrarOrdenesPendientes(ordenes) {
    const container = document.getElementById('pendingOrders');
    
    if (ordenes.length === 0) {
        container.innerHTML = '<p style="text-align: center; color: #999; padding: 40px;">No hay órdenes pendientes</p>';
        return;
    }
    
    container.innerHTML = '';
    ordenes.forEach(orden => {
        const card = crearTarjetaOrden(orden, true);
        container.appendChild(card);
    });
}

function mostrarOrdenesListas(ordenes) {
    const container = document.getElementById('readyOrders');
    
    if (ordenes.length === 0) {
        container.innerHTML = '<p style="text-align: center; color: #999; padding: 40px;">No hay órdenes listas</p>';
        return;
    }
    
    container.innerHTML = '';
    ordenes.forEach(orden => {
        const card = crearTarjetaOrden(orden, false);
        container.appendChild(card);
    });
}

function crearTarjetaOrden(orden, esPendiente) {
    const card = document.createElement('div');
    card.className = 'order-card';
    
    // Determinar el estado correcto basado en el estado de la orden
    let estadoBadge = '';
    if (orden.estado === 'PENDIENTE') {
        estadoBadge = '<span class="status-badge status-pendiente">PENDIENTE</span>';
    } else if (orden.estado === 'EN_PREPARACION') {
        estadoBadge = '<span class="status-badge status-en-preparacion">EN PREPARACIÓN</span>';
    } else if (orden.estado === 'LISTO') {
        estadoBadge = '<span class="status-badge status-listo">LISTO</span>';
    } else {
        estadoBadge = '<span class="status-badge status-entregado">ENTREGADO</span>';
    }
    
    const itemsHTML = orden.items.map(item => 
        `<div class="order-item-mini">${item.nombre} - $${item.precio.toFixed(2)}</div>`
    ).join('');
    
    // Mostrar observaciones si existen
    let observacionesHTML = '';
    if (orden.observaciones && orden.observaciones.trim() !== '') {
        observacionesHTML = `
            <div class="observaciones-info" style="margin-top: 10px;">
                <strong>⚠️ Observaciones:</strong> ${orden.observaciones}
            </div>
        `;
    }
    
    card.innerHTML = `
        <div class="order-id">Orden #${orden.id.substring(0, 8)}</div>
        ${estadoBadge}
        <div class="order-items-list">
            ${itemsHTML}
        </div>
        ${observacionesHTML}
        <div class="order-total">Total: $${orden.total.toFixed(2)}</div>
        <div class="order-actions-buttons">
            ${esPendiente 
                ? `<button class="btn-success" onclick="marcarLista('${orden.id}')">Marcar como Lista</button>`
                : `<button class="btn-success" onclick="marcarEntregada('${orden.id}')">Marcar como Entregada</button>`
            }
        </div>
    `;
    
    return card;
}

async function marcarLista(ordenId) {
    try {
        const response = await fetch(`${API_BASE}/cocina/orden/${ordenId}/lista`, {
            method: 'PUT'
        });
        
        if (response.ok) {
            cargarOrdenes();
        } else {
            alert('Error al marcar orden como lista');
        }
    } catch (error) {
        console.error('Error:', error);
        alert('Error al marcar orden como lista');
    }
}

async function marcarEntregada(ordenId) {
    try {
        const response = await fetch(`${API_BASE}/cocina/orden/${ordenId}/entregada`, {
            method: 'PUT'
        });
        
        if (response.ok) {
            cargarOrdenes();
            alert('Orden marcada como entregada');
        } else {
            alert('Error al marcar orden como entregada');
        }
    } catch (error) {
        console.error('Error:', error);
        alert('Error al marcar orden como entregada');
    }
}

