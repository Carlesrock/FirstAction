Más adelante, si quieres complicarlo, puedes pasar el administrador a una herencia, añadir la caché del tiempo, categorías de prendas en su propia tabla, etc. Aunque rol esté ahora como un campo normal, migrarlo a herencia después es un cambio pequeño.

Cuando tengas el diagrama o las tablas hechas, enséñamelos y los reviso.


Atributos de Usuario
id
nombre
correo
contraseña_hash
fotoPerfil
ciudad 
rol(Puede ser administrador o usuario normal)
edad


Atributos para prendas
- id
- usuario_id
- nombre
- foto_url
- categoria
- parte
- color
- marca            (opcional)
- material
- estilo
- estacion
- temp_min
- temp_max
- impermeable
- estado           (limpia / sucia / en lavado)
- descripcion      (opcional)



Atributos para conjunto
- id 
- usuario_id
- fecha
- descripcion 
- meteología_id
- ocasion


Atributos para metoelogía

id
ubicacion

fecha_hora
temperatura
condicion
sensacion térmica
humedad
momento
probabilidad de lluvia
viento 