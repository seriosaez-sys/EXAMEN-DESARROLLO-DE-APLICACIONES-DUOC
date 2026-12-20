# Llanquihue Tour - Prototipo de Gestión Turística (EFT)

Sistema modular desarrollado en Java aplicando los principios de la Programación Orientada a Objetos (POO) para la agencia **Llanquihue Tour**.

## Estructura de paquetes
- `app`: Punto de entrada y menú interactivo en consola (`Main`).
- `model`: Entidades del dominio, herencia (`Persona` -> `Cliente`, `GuiaTuristico`, `Proveedor`), composición (`Rut`, `Direccion`, `Reserva`) e interfaz `Registrable`.
- `data`: Gestión centralizada de colecciones (`ArrayList`, `HashMap`, lista polimórfica `List<Registrable>`).
- `utils`: Lectura y parseo de archivos externos `.txt` (`LectorArchivos`).
- `exceptions`: Excepción personalizada `RutInvalidoException`.

## Cómo clonar y ejecutar
1. Clonar el repositorio:
   ```bash
   git clone <URL_DE_TU_REPOSITORIO>
   ```
2. Abrir la carpeta `LlanquihueTour` en **IntelliJ IDEA**.
3. Verificar que la carpeta `src` esté marcada como *Sources Root* y que `data/` esté en la raíz del proyecto.
4. Ejecutar `src/app/Main.java`.
