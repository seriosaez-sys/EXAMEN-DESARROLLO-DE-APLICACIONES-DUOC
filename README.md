# EXAMEN-DESARROLLO-DE-APLICACIONES-DUOC

# Llanquihue Tour

Proyecto en Java para la Evaluación Final Transversal (EFT) de Desarrollo Orientado a Objetos I.

## De qué trata
Es un prototipo en consola para ayudar a la agencia **Llanquihue Tour** a ordenar sus datos y dejar de llevar todo a mano. El programa carga personas y tours desde archivos `.txt` y permite listar registros, agregar clientes nuevos validando su RUT, filtrar paquetes por categoría y crear reservas.

## Clases principales
El proyecto está separado en paquetes para mantener el orden:

* **`model`**: Aquí están las clases principales del negocio.
  * `Persona` (clase abstracta) de la que heredan `Cliente`, `GuiaTuristico` y `Proveedor`.
  * `Rut` y `Direccion`, que se usan dentro de `Persona`.
  * `PaqueteTuristico` para los tours y `Reserva` para armar las órdenes de compra y calcular totales (con y sin descuento).
  * `Registrable`, interfaz común para mostrar y registrar datos de forma polimórfica.
* **`data`**: Tiene `GestorDatos`, que guarda las listas (`ArrayList`, `List<Registrable>`) y el `HashMap` de paquetes para buscar y filtrar rápido.
* **`utils`**: Incluye `LectorArchivos`, que lee `personas.txt` y `paquetes.txt` al iniciar el programa.
* **`exceptions`**: Contiene `RutInvalidoException` para controlar errores si alguien ingresa un RUT con mal formato.
* **`app`**: Tiene el `Main` con el menú de consola para probar todo.

## Cómo ejecutarlo
1. Clona el repositorio:
   ```bash
   git clone <URL_DE_TU_REPOSITORIO>
