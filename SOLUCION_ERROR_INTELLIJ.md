# 🔧 Solución al Error ExceptionInInitializerError en IntelliJ

## 📋 Pasos para Solucionar

### 1. Habilitar el Plugin de Lombok en IntelliJ

El proyecto usa **Lombok** para los DTOs. IntelliJ necesita tener el plugin habilitado:

1. **File** → **Settings** (o `Ctrl + Alt + S`)
2. **Plugins** → Busca "Lombok"
3. Si no está instalado:
   - Click en **Marketplace**
   - Busca "Lombok"
   - Click en **Install**
4. Si ya está instalado, verifica que esté **habilitado** (checkbox marcado)
5. Click en **Apply** y **OK**

### 2. Habilitar Anotaciones de Procesamiento

1. **File** → **Settings** → **Build, Execution, Deployment** → **Compiler** → **Annotation Processors**
2. Marca la casilla: **✅ Enable annotation processing**
3. Click en **Apply** y **OK**

### 3. Recargar el Proyecto Maven

1. Click derecho en el proyecto (raíz) en el panel izquierdo
2. **Maven** → **Reload Project**
3. Espera a que termine de descargar dependencias

### 4. Invalidar Cachés de IntelliJ

1. **File** → **Invalidate Caches...**
2. Marca todas las opciones:
   - ✅ Clear file system cache and Local History
   - ✅ Clear downloaded shared indexes
   - ✅ Clear VCS Log caches and indexes
3. Click en **Invalidate and Restart**
4. IntelliJ se reiniciará automáticamente

### 5. Verificar que las Dependencias se Descargaron

1. En el panel derecho, busca el icono **Maven** (m)
2. Expande: **sistema-restaurante** → **Dependencies**
3. Verifica que todas las dependencias estén descargadas (sin iconos de error)

### 6. Limpiar y Recompilar

1. **Build** → **Rebuild Project** (o `Ctrl + Shift + F9`)
2. Espera a que termine la compilación
3. Verifica que no haya errores en rojo

### 7. Intentar Ejecutar de Nuevo

1. Abre `SistemaRestauranteApplication.java`
2. Click derecho → **Run 'SistemaRestauranteApplication'**

---

## 🔍 Si el Error Persiste

### Verificar el Error Completo

1. En la consola de IntelliJ (parte inferior), busca el error completo
2. Copia el mensaje de error completo (incluye el "Caused by:")
3. El error te dirá exactamente qué clase está causando el problema

### Posibles Causas Adicionales

1. **Java Version**: Verifica que IntelliJ esté usando Java 17
   - **File** → **Project Structure** → **Project**
   - **SDK**: Debe ser Java 17 o superior

2. **Maven Configuration**: Verifica la configuración de Maven
   - **File** → **Settings** → **Build, Execution, Deployment** → **Build Tools** → **Maven**
   - **Maven home directory**: Debe estar configurado
   - **User settings file**: Debe existir

3. **Reimportar el Proyecto**:
   - Cierra IntelliJ
   - Elimina la carpeta `.idea` (si existe)
   - Abre IntelliJ y vuelve a abrir el proyecto

---

## ✅ Verificación Final

Después de seguir estos pasos, deberías poder:

1. ✅ Compilar sin errores
2. ✅ Ejecutar `SistemaRestauranteApplication`
3. ✅ Ver en la consola: "Started SistemaRestauranteApplication"
4. ✅ Acceder a http://localhost:8080/index.html

---

## 📝 Nota Importante

Si después de todos estos pasos sigue fallando, **copia el error completo** de la consola y compártelo para poder ayudarte mejor. El error `ExceptionInInitializerError` siempre tiene una causa raíz que se muestra en el stack trace completo.

