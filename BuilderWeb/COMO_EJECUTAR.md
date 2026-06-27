# BuilderWeb — Patrón Builder (Spring Boot)

App web que demuestra el patrón **Builder**: un constructor de pizzas que arma
el producto paso a paso, o mediante recetas predefinidas (Director).

## Cómo ejecutarlo

### Opción 1 — IntelliJ IDEA (recomendado)
1. `File → Open` y selecciona la carpeta **BuilderWeb** (la que tiene el `pom.xml`).
2. Espera a que Maven descargue las dependencias.
3. Abre `src/main/java/com/utec/builder/BuilderWebApplication.java`.
4. Clic en el triángulo verde ▶ junto a `main` → **Run**.
5. Cuando aparezca `Started BuilderWebApplication`, abre:

   **http://localhost:8080**

### Opción 2 — VS Code
1. Instala **"Extension Pack for Java"** y **"Spring Boot Extension Pack"**.
2. `File → Open Folder` → carpeta **BuilderWeb**.
3. Abre `BuilderWebApplication.java` y pulsa **▶ Run**.
4. Abre **http://localhost:8080**

### Opción 3 — Terminal
```
cd BuilderWeb
mvn spring-boot:run
```

> ⚠️ Importante: no ejecutes las dos apps (Command y Builder) al mismo tiempo,
> porque ambas usan el puerto **8080**. Cierra una antes de abrir la otra
> (o cambia el puerto creando `src/main/resources/application.properties`
> con `server.port=8081`).

## Cómo se ve
- Panel izquierdo: elige masa, salsa e ingredientes y pulsa "Construir" (Builder paso a paso).
- Panel derecho: botones de recetas (Margarita, Hawaiana, Pepperoni) que usa el Director.

## Estructura del patrón
| Clase | Rol |
|-------|-----|
| `Pizza` | Product |
| `PizzaBuilder` | Builder (interfaz fluida) |
| `Pizzeria` | Director |
| `PizzaController` | Cliente + capa web |
