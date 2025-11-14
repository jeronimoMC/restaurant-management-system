# 🔄 Actualizar IntelliJ con los Cambios

## ✅ El Servidor Ya Está Funcionando

Veo que el servidor se inició correctamente desde la terminal:
```
Started SistemaRestauranteApplication in 1.643 seconds
```

**El sistema ya está disponible en:**
- 👤 **Cliente**: http://localhost:8080/index.html
- 👨‍🍳 **Cocina**: http://localhost:8080/cocina.html
- ⚙️ **Admin**: http://localhost:8080/admin.html

---

## 🔄 Para Actualizar IntelliJ con los Cambios

### Opción 1: Recargar Proyecto Maven (Recomendado)

1. En IntelliJ, click derecho en el proyecto (raíz) en el panel izquierdo
2. **Maven** → **Reload Project**
3. Espera a que termine de sincronizar

### Opción 2: Sincronizar Maven

1. Busca el icono **Maven** (m) en la barra lateral derecha
2. Click en el icono de **Actualizar** (flecha circular) en la ventana de Maven
3. O presiona `Ctrl + Shift + O`

### Opción 3: Invalidar Cachés

1. **File** → **Invalidate Caches...**
2. Marca todas las opciones
3. Click en **Invalidate and Restart**
4. IntelliJ se reiniciará y recargará todo

### Opción 4: Reimportar Proyecto

1. **File** → **Reload Project from Disk**
2. IntelliJ recargará todos los archivos

---

## ✅ Verificar que los Cambios se Aplicaron

Después de recargar, verifica que:

1. Los DTOs ya no tienen anotaciones de Lombok (`@Data`, etc.)
2. Los DTOs tienen métodos getter/setter explícitos
3. No hay errores en rojo en los archivos

---

## 🎉 El Sistema Ya Está Funcionando

Mientras actualizas IntelliJ, **el servidor ya está corriendo** desde la terminal.

Puedes abrir tu navegador ahora mismo y usar el sistema:
- http://localhost:8080/index.html

---

## 📝 Nota

Si quieres ejecutar desde IntelliJ en lugar de la terminal:

1. Detén el servidor en la terminal (Ctrl + C)
2. En IntelliJ, abre `SistemaRestauranteApplication.java`
3. Click derecho → **Run 'SistemaRestauranteApplication'**

Pero **no es necesario**, el servidor ya está funcionando desde la terminal.

