# Sistema de Restaurante

Sistema completo de gestión de pedidos para restaurante implementado con patrones de diseño y arquitectura bien organizada.

## 🎯 Características

- **Vista Cliente**: Realizar pedidos desde el menú digital
- **Vista Cocina**: Gestionar órdenes pendientes y listas
- **Vista Admin**: Consultar historial y gestionar menú
- **Notificaciones**: Sistema de notificaciones en tiempo real
- **Menú Flexible**: Fácil actualización de items del menú

## 🏗️ Patrones de Diseño Implementados

### Patrones Creacionales
- **Singleton**: `OrderManager` - Gestión centralizada de órdenes
- **Factory Method**: `MenuFactory` - Creación de items del menú

### Patrones Estructurales
- **Decorator**: `ExtraIngrediente` - Agregar extras a los platos (queso, tocino)
- **Proxy**: `KitchenProxy` - Control de acceso a la cocina

### Patrones de Comportamiento
- **Command**: `PlaceOrderCommand`, `CancelOrderCommand` - Encapsulación de acciones
- **Observer**: `Kitchen` y `Waiter` - Notificaciones a meseros
- **State**: Estados de orden (Pendiente, En Preparación, Listo, Entregado)
- **Strategy**: `PrecioRegular`, `PrecioEvento` - Estrategias de cálculo de precio
- **Memento**: `OrdenMemento` - Historial de órdenes

## 📁 Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/restaurante/
│   │   ├── modelo/              # Modelo de dominio
│   │   │   ├── MenuItem.java
│   │   │   ├── PlatoBase.java
│   │   │   ├── MenuItemDecorator.java
│   │   │   ├── ExtraIngrediente.java
│   │   │   ├── Orden.java
│   │   │   ├── EstadoPedido.java
│   │   │   ├── estados/          # Estados de orden
│   │   │   ├── estrategias/      # Estrategias de precio
│   │   │   └── OrdenMemento.java
│   │   ├── factory/              # Factory Method
│   │   ├── cocina/               # Lógica de cocina
│   │   │   ├── OrderManager.java (Singleton)
│   │   │   ├── Kitchen.java (Observer Subject)
│   │   │   ├── KitchenProxy.java
│   │   │   ├── Waiter.java (Observer)
│   │   │   └── *Command.java
│   │   ├── admin/                # Administración
│   │   ├── service/              # Servicios
│   │   ├── controller/           # Controladores REST
│   │   ├── dto/                  # Data Transfer Objects
│   │   └── config/               # Configuración
│   └── resources/
│       ├── static/                # Frontend
│       │   ├── index.html        # Vista Cliente
│       │   ├── cocina.html       # Vista Cocina
│       │   ├── admin.html        # Vista Admin
│       │   ├── styles.css
│       │   └── *.js
│       └── menu.json             # Menú flexible
```

## 🚀 Cómo Ejecutar

### Requisitos
- Java 17 o superior
- Maven 3.6+

### Pasos

1. **Compilar el proyecto**:
   ```bash
   mvn clean install
   ```

2. **Ejecutar la aplicación**:
   ```bash
   mvn spring-boot:run
   ```

3. **Acceder a la aplicación**:
   - Vista Cliente: http://localhost:8080/index.html
   - Vista Cocina: http://localhost:8080/cocina.html
   - Vista Admin: http://localhost:8080/admin.html

## 📡 API Endpoints

### Cliente
- `GET /api/cliente/menu` - Obtener menú
- `POST /api/cliente/orden` - Crear orden

### Cocina
- `GET /api/cocina/ordenes-pendientes` - Obtener órdenes pendientes
- `GET /api/cocina/ordenes-listas` - Obtener órdenes listas
- `PUT /api/cocina/orden/{id}/lista` - Marcar orden como lista
- `PUT /api/cocina/orden/{id}/entregada` - Marcar orden como entregada

### Admin
- `GET /api/admin/historial` - Obtener historial de órdenes
- `GET /api/admin/menu` - Obtener menú
- `PUT /api/admin/menu` - Actualizar menú completo
- `POST /api/admin/menu/item` - Agregar nuevo item

## 🎨 Funcionalidades por Vista

### Vista Cliente
- Ver menú disponible
- Agregar items al pedido
- Agregar extras (queso, tocino)
- Enviar pedido a cocina
- Ver estado del pedido

### Vista Cocina
- Ver órdenes pendientes
- Ver órdenes listas
- Marcar orden como lista
- Marcar orden como entregada

### Vista Admin
- Consultar historial de órdenes servidas
- Gestionar menú (agregar nuevos items)
- Ver estadísticas de órdenes

## 🔄 Flujo de una Orden

1. **Cliente** selecciona items del menú y crea una orden
2. La orden se envía **directamente a la cocina** (no a meseros)
3. La cocina recibe la orden y cambia su estado a "EN_PREPARACION"
4. Cuando la cocina termina, marca la orden como "LISTA"
5. Los **meseros son notificados** automáticamente (patrón Observer)
6. El mesero entrega la orden y la marca como "ENTREGADA"
7. La orden se guarda en el **historial** (patrón Memento)

## 🛠️ Tecnologías Utilizadas

- **Backend**: Spring Boot 3.2.0
- **Frontend**: HTML5, CSS3, JavaScript (Vanilla)
- **Build Tool**: Maven
- **WebSocket**: Para notificaciones en tiempo real

## 📝 Notas de Implementación

- El sistema utiliza patrones de diseño para mantener el código organizado y extensible
- El menú es flexible y puede actualizarse fácilmente desde la vista de admin
- Las notificaciones a meseros se implementan mediante el patrón Observer
- El historial utiliza el patrón Memento para preservar el estado de las órdenes
- Los extras se agregan usando el patrón Decorator sin modificar la estructura original

## 🔮 Mejoras Futuras

- Implementar autenticación y autorización
- Agregar base de datos persistente
- Mejorar notificaciones en tiempo real con WebSocket
- Agregar más estrategias de precio (descuentos, promociones)
- Implementar sistema de mesas
- Agregar reportes y estadísticas avanzadas

## 👥 Autor

Sistema desarrollado para el curso de Análisis y Diseño de Sistemas

