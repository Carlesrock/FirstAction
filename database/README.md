# Base de datos First Action

Este directorio contiene el esquema y los datos iniciales de la base de datos MySQL de First Action. La definición completa y ejecutable está en [`first_action.sql`](first_action.sql).

## Requisitos y ejecución

Se necesita MySQL 8.0.16 o posterior. El esquema usa claves foráneas, `ENUM`, `BOOLEAN` y una restricción `CHECK` para validar los rangos de temperatura.

Para crear la base de datos y cargar los datos de ejemplo, ejecuta desde la terminal:

```bash
mysql -u <usuario> -p < database/first_action.sql
```

El script elimina primero cualquier base de datos existente llamada `first_action` (`DROP DATABASE IF EXISTS`). Por tanto, ejecutarlo de nuevo borra sus tablas y datos anteriores antes de reconstruirlos. No lo ejecutes sobre una instalación con datos que quieras conservar.

## Modelo de datos

### `usuario`

Guarda las cuentas. Cada usuario tiene un identificador autoincremental, nombre, correo único, código de país ISO de dos caracteres, rol (`ADMIN` o `USER`) y `password_hash`. El rol predeterminado es `USER`. El campo de contraseña admite el formato bcrypt de 60 caracteres; la cadena `hash_de_prueba` incluida en las filas de ejemplo es solo un marcador, no una contraseña válida para autenticación.

### `color`

Catálogo de colores disponibles. `nombre` es único; `hex` puede ser nulo (por ejemplo, para `MULTICOLOR`) y `neutro` indica si el color se considera neutro.

### `rango_temperatura`

Catálogo de rangos con nombre, temperatura mínima incluida y máxima excluida. La restricción `chk_rango` exige que `temp_min` sea menor que `temp_max`. El SQL inicial define `FRIO` (-30 a 12), `FRESCO` (12 a 18), `TEMPLADO` (18 a 25) y `CALOR` (25 a 50), en grados Celsius.

### `prenda`

Inventario de prendas propiedad de un usuario. Incluye nombre, URL opcional de foto, parte (`ARRIBA`, `ABAJO`, `CALZADO` o `ABRIGO`), color, impermeabilidad y marca y material opcionales. Un usuario no puede repetir el nombre de una prenda. Eliminar un usuario elimina sus prendas; cada prenda debe referenciar un color existente.

### `prenda_rango`

Relaciona prendas con los rangos de temperatura adecuados. La clave primaria compuesta evita repetir la misma asociación. Una prenda puede corresponder a varios rangos.

### `prenda_uso`

Asigna uno o más usos a una prenda: `CASUAL`, `TRABAJO`, `DEPORTE`, `FIESTA`, `ARREGLADO` o `CASA`. La combinación de prenda y uso no se puede repetir.

### `conjunto`

Conjuntos guardados por un usuario, con nombre y fecha/hora de creación. El nombre debe ser único por usuario. La fecha/hora se establece automáticamente al insertar el registro. Al eliminar al usuario se eliminan sus conjuntos.

### `conjunto_prenda`

Tabla de unión entre conjuntos y prendas: permite incluir varias prendas en un conjunto y reutilizar una prenda en distintos conjuntos. La pareja conjunto-prenda es única. Al eliminar un conjunto o una prenda, se eliminan sus asociaciones.

## Relaciones principales

```text
usuario 1 ── N prenda
usuario 1 ── N conjunto
color 1 ── N prenda
prenda N ── N rango_temperatura   (mediante prenda_rango)
prenda 1 ── N prenda_uso
conjunto N ── N prenda            (mediante conjunto_prenda)
```

## Datos de ejemplo

Además del esquema, `first_action.sql` inserta colores, cuatro rangos de temperatura, dos usuarios de prueba, prendas para el segundo usuario, sus rangos y usos, y dos conjuntos con sus prendas. Los identificadores usados en los comentarios de las inserciones corresponden a ese orden inicial del catálogo de colores y rangos.

## Alcance actual

El SQL actual no define tablas de meteorología ni almacena ciudad, edad, estilo, estado de limpieza, ocasión o descripción. Esos campos aparecían en el borrador anterior del README, pero no forman parte del esquema implementado.
