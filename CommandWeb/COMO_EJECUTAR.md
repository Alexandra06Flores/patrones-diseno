# CommandWeb — Patrón Command (Spring Boot)

App web que demuestra el patrón **Command**: un control remoto que enciende/apaga
luces y permite **deshacer** la última acción.

## Cómo ejecutarlo

### Opción 1 — IntelliJ IDEA (recomendado)
1. `File → Open` y selecciona la carpeta **CommandWeb** (la que tiene el `pom.xml`).
2. IntelliJ detecta Maven y descarga las dependencias solo (espera a que termine, barra de abajo).
3. Abre `src/main/java/com/utec/command/CommandWebApplication.java`.
4. Clic en el triángulo verde ▶ junto a `main` → **Run**.
5. Cuando veas en la consola `Started CommandWebApplication`, abre el navegador en:

   **http://localhost:8080**

### Opción 2 — VS Code
1. Instala la extensión **"Extension Pack for Java"** y **"Spring Boot Extension Pack"**.
2. `File → Open Folder` → carpeta **CommandWeb**.
3. Abre `CommandWebApplication.java` y pulsa **▶ Run** arriba de `main`.
4. Abre **http://localhost:8080**

### Opción 3 — Terminal
```
cd CommandWeb
./mvnw spring-boot:run      # En Windows: mvnw spring-boot:run
```
(Si no tienes el wrapper `mvnw`, usa `mvn spring-boot:run` con Maven instalado.)

## Cómo se ve
- Tres luces (Sala, Cocina, Cuarto) con botones Encender / Apagar.
- Botón "Deshacer" que revierte la última acción usando el historial.

## Estructura del patrón
| Clase | Rol |
|-------|-----|
| `Comando` | Command (interfaz) |
| `EncenderLuz`, `ApagarLuz` | ConcreteCommand |
| `Luz` | Receiver |
| `ControlRemoto` | Invoker (con historial) |
| `ControlController` | Cliente + capa web |
