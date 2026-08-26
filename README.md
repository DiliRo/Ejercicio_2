## 1. ¿Qué propiedades y métodos tendrá cada clase?
- La clase Usuario tendra:
    - Propiedades:
        - Nombre
        - Usuario
        - Edad
        - Calificaciones
    - Metodos
        - Crear usuario
        - Ingresar la calificación
        - Obtener nombre 
        - Obtener usuario
        - Obtener calificaciones
        - Obtener edad
        - Setear nombre
        - Setear usuario
        - Setear edad
        - Modificar califación

## 2. ¿Qué tipo deben tener las propiedades y métodos de cada clase?
- Propiedades:
    - Nombre (String)
    - Usuario (String)
    - Edad (int)
    - Calificaciones (String[])
- Metodos
    - Crear usuario (void)
    - Ingresar la calificación (void)
    - Obtener nombre (String)
    - Obtener usuario (String)
    - Obtener calificaciones (String [])
    - Obtener edad (int)
    - Setear nombre (void)
    - Setear usuario (void)
    - Setear edad (void)
    - Modificar califación (void)

## 3. ¿Cuál de las propiedades identificadas debe implementarse utilizando un arreglo? ¿Qué tipe de datos almacenará?
- Calificaciones almacenara un arreglo de tipo String 

## 4. ¿Cuáles deben ser los modificadores de visibilidad de los miembros en cada clase?
- Todos los metodos van a ser privados y todos lo metodos peliculas van a ser publicos

## 5. ¿Qué parámetros serán requeridos por los métodos en sus clases?
- Crear usuario (Nombre, NombreUsuario y edad)
- Ingresar la calificación (Calificación pelicula)
- Obtener nombre ()
- Obtener usuario ()
- Obtener calificaciones ()
- Obtener edad ()
- Setear nombre (Nombre)
- Setear usuario (Nombre usuario)
- Setear edad (edad)
- Modificar califación (Calificación)
## 6. ¿Cómo proveerá de valores iniciales a sus objetos? ¿Qué valores iniciales les asignará?
- Por medio del constructor crearemos el objeto, el cual el objeto va a se construido a partir del nombre, nombre usuario y edad

## 7. ¿Cómo determinará cuál es la siguiente posición disponible dentro del arreglo?
- Se recorrera el arreglo por medio un ciclo for

## 8.¿Cómo recorrerá únicamente las posiciones del arreglo que contienen calificaciones registradas?
- Se recorrera el arreglo con una condición y esa condición sera la longitud del arreglo.
