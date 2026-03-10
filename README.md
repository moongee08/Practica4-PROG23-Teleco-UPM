# Práctica 4 - PROGRAMACIÓN (PROG23)

Este repositorio contiene la cuarta práctica de la asignatura de Programación (PROG23) del primer curso (2º Cuatrimestre) del Grado en Ingeniería de Tecnologías y Servicios de Telecomunicación de la Universidad Politécnica de Madrid (UPM). Es una continuación de la Práctica 3.

## Descripción del Proyecto
El proyecto amplía la simulación de satélites de la tercera práctica. En esta iteración, se introduce el concepto de clases que actúan como "filtros" o "criterios" basados en el patrón de diseño Estrategia (Strategy pattern) mediante una interfaz común para seleccionar, discriminar o buscar satélites en función de sus características (como su altitud, probabilidad de colisión o identificador).

Las nuevas clases permiten que la estación de seguimiento no dependa de métodos de filtrado cerrados en su propio código, sino que opere genéricamente delegando esa responsabilidad en objetos de tipo selector. El código está alojado en el paquete `es.upm.dit.prog.practica4`.

## Clases Principales y Novedades

- **Posicion.java**, **Satelite.java** y **Deteccion.java**: Mantienen su rol de prácticas anteriores para simular las posiciones 3D, el comportamiento y la predicción de movimiento temporal y espacial de los diversos satélites artificiales detectados, así como las señales de avistamiento puntuales.

- **SelectorSatelite.java**: Novedad fundamental de la práctica. Es una interfaz funcional que obliga a implementar el método `boolean seleccionar(Satelite s)`. Permite desacoplar las búsquedas de satélites según el criterio que requiera cada escenario en tiempo de ejecución. De esta interfaz cuelgan diversas implementaciones concretas:
  - `SelectorSateliteTrue`: Selecciona incondicionalmente todos los satélites (siempre devuelve `true`). Ideal para listar el array entero sin filtros.
  - `SelectorSateliteCompatible`: Filtra si el satélite es geométricamente compatible (según su tolerancia de error) con una posición detectada por radar.
  - `SelectorSateliteAltura`: Discrimina los satélites que orbitan por encima de una altitud dada.
  - `SelectorSateliteEnPeligro`: Selecciona únicamente a aquellos satélites que se encuentran en trayectoria crítica de colisión inminente respecto a otro objeto o posición.
  - `SelectorSateliteId`: Devuelve los satélites que coindicen exactamente con el registro de matrícula (`id`) proporcionado.
  - `SelectorSateliteY`: Operador lógico AND para encadenar las condiciones de dos selectores dados al mismo tiempo (por ejemplo, buscar satélites que sean compatibles Y a la vez estén en peligro). 

- **EstacionSeguimiento.java**: Ahora opera de forma polimórfica y ha refactorizado la búsqueda de su inventario. El método genérico de búsqueda `getSatelitesValidos(SelectorSatelite s)` se ha convertido en el núcleo de procesamiento:
  - Aplica a cualquier consulta del array el criterio que dicte el selector pasado como argumento en `s.seleccionar(...)`.
  - Simplifica el filtrado de satélites no nulos de manera que la gestión del array es dinámica y no requiere hardcodear cada posible búsqueda dentro de la propia clase (evitándose los antiguos métodos de `getSatelitesCompatibles(...)` en favor de usar `getSatelitesValidos(new SelectorSateliteCompatible(pos))`).

- **MapaPanel.java**: Sigue permitiendo dibujar gráficos 2D interactivos a través de Java Swing para la visualización del mapa y los marcadores de las señales.

## Clases de Prueba
Se incluyen clases predefinidas para validar los requerimientos tanto en terminal como en entorno gráfico:
- `Prueba4.java`: Verifica mediante JUnit que todo el sistema de selectores lógicos se comporta correctamente y que la delegación a los interfaces es limpia sobre los satélites en memoria.
- `PruebaInteractiva4.java`: Al igual que en versiones anteriores, abre la vista del radar y genera simulaciones para observar cómo el sistema visual clasifica y actualiza cada satélite en circulación mediante el uso dinámico de los distintos selectores generados en cada "click". 

## Estructura del Proyecto
```
PROG23-practica4/
├── bin/            # Archivos binarios compilados (.class)
└── src/            # Código fuente (.java)
    └── es/upm/dit/prog/practica4/
        ├── Deteccion.java
        ├── EstacionSeguimiento.java
        ├── MapaPanel.java
        ├── Posicion.java
        ├── Prueba4.java
        ├── PruebaInteractiva4.java
        ├── Satelite.java
        ├── SelectorSatelite.java
        ├── SelectorSateliteAltura.java
        ├── SelectorSateliteCompatible.java
        ├── SelectorSateliteEnPeligro.java
        ├── SelectorSateliteId.java
        ├── SelectorSateliteTrue.java
        └── SelectorSateliteY.java
```

## Requisitos y Configuración
- **Lenguaje**: Java (JDK 8 o superior).
- **IDE Recomendado**: Eclipse (el proyecto incluye los archivos `.project` y `.classpath` preconfigurados).

## Cómo ejecutar
1. Clona el repositorio en tu máquina local.
2. Abre tu IDE (por ejemplo, Eclipse) y selecciona `Import -> Existing Projects into Workspace` señalando a la carpeta de este repositorio.
3. Para validar que la lógica interna de los métodos y los selectores funciona, ejecuta la clase `Prueba4.java` como aplicación Java con JUnit (`Click derecho -> Run As -> JUnit Test` o similar, dependiendo del entorno).
4. Para abrir la simulación gráfica interactiva y ver cómo los satélites y la estación responden al radar, ejecuta como aplicación estándar la clase `PruebaInteractiva4.java`.
