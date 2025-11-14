const API_BASE = 'http://localhost:8080/api';
let currentOrder = {
    items: [],
    extras: []
};
let currentOrderId = null;

// Cargar menú al iniciar
document.addEventListener('DOMContentLoaded', () => {
    cargarMenu();
    actualizarVistaPedido();
    
    // Generar ID de cliente único
    const clienteId = localStorage.getItem('clienteId') || 'Cliente-' + Date.now();
    localStorage.setItem('clienteId', clienteId);
    document.getElementById('clienteId').textContent = clienteId;
});

async function cargarMenu() {
    try {
        const response = await fetch(`${API_BASE}/cliente/menu`);
        const menu = await response.json();
        mostrarMenu(menu);
    } catch (error) {
        console.error('Error al cargar menú:', error);
    }
}

function mostrarMenu(menu) {
    const container = document.getElementById('menuContainer');
    container.innerHTML = '';
    
    menu.forEach(item => {
        const itemDiv = document.createElement('div');
        itemDiv.className = 'menu-item';
        itemDiv.innerHTML = `
            <h3>${item.nombre}</h3>
            <p>${item.descripcion}</p>
            <div class="price">$${item.precio.toFixed(2)}</div>
            <button onclick="agregarAlPedido('${item.id}', '${item.nombre}', ${item.precio})">
                Agregar al Pedido
            </button>
        `;
        container.appendChild(itemDiv);
    });
}

function agregarAlPedido(itemId, nombre, precio) {
    currentOrder.items.push({
        id: itemId,
        nombre: nombre,
        precio: precio
    });
    actualizarVistaPedido();
}

function actualizarVistaPedido() {
    const container = document.getElementById('orderContainer');
    const totalElement = document.getElementById('total');
    
    if (currentOrder.items.length === 0) {
        container.innerHTML = '<p class="empty-order">No hay items en tu pedido</p>';
        totalElement.textContent = '0.00';
        document.getElementById('btnEnviarPedido').disabled = true;
        return;
    }
    
    container.innerHTML = '';
    let total = 0;
    
    currentOrder.items.forEach((item, index) => {
        const itemDiv = document.createElement('div');
        itemDiv.className = 'order-item';
        itemDiv.innerHTML = `
            <div class="order-item-info">
                <h4>${item.nombre}</h4>
                <p>$${item.precio.toFixed(2)}</p>
            </div>
            <div class="order-item-price">$${item.precio.toFixed(2)}</div>
            <button onclick="removerDelPedido(${index})">Eliminar</button>
        `;
        container.appendChild(itemDiv);
        total += item.precio;
    });
    
    // Aplicar extras
    const extraQueso = document.getElementById('extraQueso').checked;
    const extraTocino = document.getElementById('extraTocino').checked;
    
    if (extraQueso) total += 2.0;
    if (extraTocino) total += 3.0;
    
    totalElement.textContent = total.toFixed(2);
    document.getElementById('btnEnviarPedido').disabled = false;
}

function removerDelPedido(index) {
    currentOrder.items.splice(index, 1);
    actualizarVistaPedido();
}

document.getElementById('btnEnviarPedido').addEventListener('click', async () => {
    if (currentOrder.items.length === 0) {
        alert('Agrega al menos un item a tu pedido');
        return;
    }
    
    const clienteId = localStorage.getItem('clienteId');
    const extras = [];
    
    if (document.getElementById('extraQueso').checked) extras.push('QUESO');
    if (document.getElementById('extraTocino').checked) extras.push('TOCINO');
    
    try {
        const response = await fetch(`${API_BASE}/cliente/orden`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                clienteId: clienteId,
                itemIds: currentOrder.items.map(item => item.id),
                extras: extras,
                observaciones: document.getElementById('observaciones').value.trim()
            })
        });
        
        if (response.ok) {
            const orden = await response.json();
            currentOrderId = orden.id;
            currentOrder.items = [];
            document.getElementById('extraQueso').checked = false;
            document.getElementById('extraTocino').checked = false;
            document.getElementById('observaciones').value = '';
            actualizarVistaPedido();
            mostrarEstadoPedido(orden);
            alert('¡Pedido enviado exitosamente!');
            
            // Iniciar polling para verificar estado
            iniciarPollingEstado(orden.id);
        } else {
            alert('Error al enviar el pedido');
        }
    } catch (error) {
        console.error('Error:', error);
        alert('Error al enviar el pedido');
    }
});

function mostrarEstadoPedido(orden) {
    actualizarEstadoPedido(orden);
    
    // Polling para actualizar estado
    if (orden.estado !== 'ENTREGADO') {
        iniciarPollingEstado(orden.id);
    }
}

let pollingInterval = null;

function iniciarPollingEstado(ordenId) {
    // Limpiar intervalo anterior si existe
    if (pollingInterval) {
        clearInterval(pollingInterval);
    }
    
    // Verificar estado cada 3 segundos
    pollingInterval = setInterval(async () => {
        await verificarEstadoPedido(ordenId);
    }, 3000);
    
    // Verificar inmediatamente
    verificarEstadoPedido(ordenId);
}

async function verificarEstadoPedido(ordenId) {
    try {
        const response = await fetch(`${API_BASE}/cliente/orden/${ordenId}`);
        if (response.ok) {
            const orden = await response.json();
            actualizarEstadoPedido(orden);
            
            // Si el pedido está listo, mostrar notificación
            if (orden.estado === 'LISTO') {
                mostrarNotificacion();
                // Detener polling cuando esté listo
                if (pollingInterval) {
                    clearInterval(pollingInterval);
                    pollingInterval = null;
                }
            }
            
            // Si el pedido está entregado, detener polling
            if (orden.estado === 'ENTREGADO') {
                if (pollingInterval) {
                    clearInterval(pollingInterval);
                    pollingInterval = null;
                }
            }
        }
    } catch (error) {
        console.error('Error al verificar estado:', error);
    }
}

function actualizarEstadoPedido(orden) {
    const statusContainer = document.getElementById('orderStatus');
    const estadoClass = `status-${orden.estado.toLowerCase().replace('_', '-')}`;
    
    let observacionesHtml = '';
    if (orden.observaciones) {
        observacionesHtml = `<p class="observaciones-info"><strong>Observaciones:</strong> ${orden.observaciones}</p>`;
    }
    
    statusContainer.innerHTML = `
        <div class="status-badge ${estadoClass}">${orden.estado}</div>
        <p><strong>Orden ID:</strong> ${orden.id}</p>
        <p><strong>Total:</strong> $${orden.total.toFixed(2)}</p>
        ${observacionesHtml}
    `;
}

function mostrarNotificacion() {
    const notification = document.getElementById('notification');
    notification.classList.remove('hidden');
    
    // Reproducir sonido de notificación (opcional)
    // const audio = new Audio('notification.mp3');
    // audio.play();
}

function cerrarNotificacion() {
    const notification = document.getElementById('notification');
    notification.classList.add('hidden');
}

// Event listeners para extras
document.getElementById('extraQueso').addEventListener('change', actualizarVistaPedido);
document.getElementById('extraTocino').addEventListener('change', actualizarVistaPedido);

