# 🚀 Cómo Ejecutar el Sistema en IntelliJ IDEA

## 📋 Pasos para Ejecutar

### 1. Abrir el Proyecto en IntelliJ IDEA

1. Abre **IntelliJ IDEA**
2. **File** → **Open** (o `Ctrl + O`)
3. Selecciona la carpeta del proyecto:
   ```
   C:\Users\8jerm\Desktop\U\4to semestre\analisis y diseño\sistema restaurante
   ```
4. Click en **OK**

### 2. Esperar a que IntelliJ Configure el Proyecto

- IntelliJ detectará automáticamente que es un proyecto Maven
- Espera a que descargue las dependencias (puede tardar 1-2 minutos la primera vez)
- Verás una barra de progreso en la parte inferior
- **No cierres IntelliJ** mientras descarga

### 3. Encontrar la Clase Principal

1. En el panel izquierdo (Project), navega a:
   ```
   src/main/java/com/restaurante/SistemaRestauranteApplication.java
   ```
2. Abre ese archivo haciendo doble clic

### 4. Ejecutar el Sistema

**Opción A: Desde el archivo**
- Click derecho en `SistemaRestauranteApplication.java`
- Selecciona **Run 'SistemaRestauranteApplication'**

**Opción B: Desde el método main**
- Busca el método `main` (línea 8)
- Verás un icono verde ▶️ a la izquierda del número de línea
- Click en ese icono → **Run 'SistemaRestauranteApplication.main()'**

**Opción C: Atajo de teclado**
- Con el archivo abierto, presiona `Shift + F10`

### 5. Verificar que Funciona

En la consola de IntelliJ (parte inferior) deberías ver:
```
Started SistemaRestauranteApplication in X.XXX seconds
✅ Sistema inicializado con 3 mesero(s) registrado(s)
```

### 6. Abrir en el Navegador

Una vez que el servidor esté corriendo, abre tu navegador:

- **👤 Vista Cliente**: http://localhost:8080/index.html
- **👨‍🍳 Vista Cocina**: http://localhost:8080/cocina.html
- **⚙️ Vista Admin**: http://localhost:8080/admin.html

---

## 🔧 Solución de Problemas

### ❌ Error: "Cannot resolve symbol"
**Solución**: 
- Click derecho en el proyecto → **Maven** → **Reload Project**
- O: **File** → **Invalidate Caches** → **Invalidate and Restart**

### ❌ Error: "Port 8080 is already in use"
**Solución**:
- Cierra otras aplicaciones que usen el puerto 8080
- O cambia el puerto en `src/main/resources/application.properties`:
  ```
  server.port=8081
  ```

### ❌ Las dependencias no se descargan
**Solución**:
- **File** → **Settings** → **Build, Execution, Deployment** → **Build Tools** → **Maven**
- Verifica que "Maven home directory" esté configurado
- Click en **Apply** y **OK**
- Luego: Click derecho en el proyecto → **Maven** → **Reload Project**

---

## ✅ Verificación Rápida

Antes de ejecutar, verifica que:
- ✅ El proyecto se abrió correctamente
- ✅ IntelliJ detectó Maven (verás "Maven" en la barra lateral derecha)
- ✅ No hay errores en rojo en los archivos Java
- ✅ La clase `SistemaRestauranteApplication.java` existe y tiene el método `main`

---

## 🎉 ¡Listo!

Una vez ejecutado, el sistema estará disponible en:
- **Cliente**: http://localhost:8080/index.html
- **Cocina**: http://localhost:8080/cocina.html  
- **Admin**: http://localhost:8080/admin.html

Para detener el servidor, click en el botón rojo ⏹️ en la consola o presiona `Ctrl + F2`.

