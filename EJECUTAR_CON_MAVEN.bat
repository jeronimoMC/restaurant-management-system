@echo off
chcp 65001 >nul
echo ========================================
echo   🍽️  EJECUTAR SISTEMA CON MAVEN
echo ========================================
echo.

REM Verificar Java
echo [1/3] Verificando Java...
java -version >nul 2>&1
if errorlevel 1 (
    echo ❌ ERROR: Java no está instalado
    echo.
    echo Por favor instala Java 17+ desde:
    echo https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)
echo ✅ Java encontrado
echo.

REM Verificar Maven
echo [2/3] Verificando Maven...
mvn -version >nul 2>&1
if errorlevel 1 (
    echo ❌ Maven no está instalado
    echo.
    echo ========================================
    echo   OPCIONES PARA INSTALAR MAVEN:
    echo ========================================
    echo.
    echo OPCIÓN 1: Instalar Maven manualmente
    echo   1. Descarga desde: https://maven.apache.org/download.cgi
    echo   2. Extrae el ZIP
    echo   3. Agrega la carpeta \bin al PATH de Windows
    echo.
    echo OPCIÓN 2: Usar un IDE (MÁS FÁCIL)
    echo   • IntelliJ IDEA: Abre el proyecto y ejecuta
    echo   • Eclipse: Importa como Maven Project
    echo   • VS Code: Instala extensión Java
    echo.
    echo OPCIÓN 3: Usar el script INICIAR_SISTEMA.bat
    echo   (Intenta usar el wrapper de Maven)
    echo.
    pause
    exit /b 1
)

echo ✅ Maven encontrado
echo.

REM Compilar y ejecutar
echo [3/3] Compilando y ejecutando...
echo.
echo ========================================
echo   🚀 INICIANDO SERVIDOR...
echo ========================================
echo.
echo ⏳ Espera 10-30 segundos...
echo.
echo Una vez iniciado, abre:
echo   👤 Cliente:  http://localhost:8080/index.html
echo   👨‍🍳 Cocina:   http://localhost:8080/cocina.html
echo   ⚙️  Admin:    http://localhost:8080/admin.html
echo.
echo Para detener: Ctrl+C
echo.
echo ========================================
echo.

call mvn clean spring-boot:run

pause

