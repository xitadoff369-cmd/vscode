# VS Code en Android (code-server en Render + APK)

## 1. Subir a GitHub
Sube todo este contenido a un repositorio. La pestaña Actions compila el APK
solo: descárgalo en el artefacto "CodeApp-apk".

## 2. Servidor en Render
1. En render.com: New > Blueprint (o Web Service con Docker) y elige tu repo.
2. Define la variable PASSWORD con una contraseña fuerte.
3. Cuando termine el deploy, copia la URL (https://xxxx.onrender.com).

## 3. App
Instala el APK, escribe la URL al abrir. Botón atrás = menú (cambiar URL, recargar, salir).

Nota: en el plan gratis el servidor se duerme y el disco es temporal. Usa Git.
