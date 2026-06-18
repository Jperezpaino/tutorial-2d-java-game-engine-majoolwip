# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [0.0.0][0.0.0] - *Introduction and environment setup*
  Configuración inicial del proyecto y creación de la clase principal con el código genérico "¡Hola Mundo!".

## [0.1.0][0.1.0] - *Game loop initial setup*
  Implementación inicial del 'game loop' o bucle principal del juego, encargado de coordinar la actualización y representación del estado del juego durante su ejecución.

## [0.1.1][0.1.1] - *Game loop improvement, FPS control*
  Mejora de la implementación del 'game loop' o bucle principal del juego, incorporando un limitador de 'frames per second' (FPS) para mantener una tasa de refresco constante de 60 imágenes por segundo, garantizar una ejecución estable y consistente.

## [0.2.0][0.2.0] - *Game window implementation*
  Implementación de la ventana principal del juego, configuración del doble búfer (double buffering) y mecanismo de actualización de la pantalla.

## [0.2.1][0.2.1] - *Game window implementation, testing values*
  Pruebas iniciales sobre la ventana principal del juego para validar su correcto funcionamiento y verificar la aplicación de los parámetros de configuración establecidos.

## [0.3.0][0.3.0] - *Renderer implementation*
  Implementación inicial del 'renderer' o sistema de renderizado, responsable de la manipulación del DataBuffer y de la representación directa de píxeles en la ventana de juego.

## [0.3.1][0.3.1] - *Renderer improvement, clear method*
  Mejora de la implementación del 'renderer' o sistema de renderizado, incorporando el método de limpieza de pantalla (clear), encargado de reiniciar el contenido del DataBuffer al inicio de cada ciclo de renderizado.

## [0.4.0][0.4.0] - *Game input initial setup*
  Configurando inicial para la entrada de datos a través de teclado y ratón.

## [0.4.1][0.4.1] - *Game input improvement, keyboard implementation*
  Implementación y uso del control de entrada de datos a través de las pulsaciones del teclado.

## [0.4.2][0.4.2] - *Game input improvement, mouse implementation*
  Implementación y uso del control de entrada de datos a través de las pulsaciones del ratón.

## [0.4.3][0.4.3] - *Game input improvement, mouse wheel implementation*
  Implementación y uso del control de entrada de datos a través de la rueda del ratón.

## [0.4.4][0.4.4] - *Game input improvement, mouse position implementation*
  Implementación y uso del control de entrada de datos a través de la posición del ratón.

## [0.5.0][0.5.0] - *Abstract game implementation*
  Incorporación de la clase 'AbstractGam'e como base para la creación de juegos. La implementación principal del motor se reorganiza para actuar como un gestor genérico de ejecución, permitiendo reutilizar la misma infraestructura en múltiples proyectos mediante la definición de clases de juego específicas.

## [0.6.0][0.6.0] - *Pixel drawing implementation*
  Implementación del método para poder pintar píxeles en pantalla.

## [0.6.1][0.6.1] - *Imagen drawing implementation*
  Implementación del método para poder pintar imágenes completas en pantalla.

## [0.6.2][0.6.2] - *Imagen drawing improvement, transparency*
  Mejora de la implementación del método para poder pintar imágenes completas en pantalla, añadiendo un control de transparencia.

## [0.7.0][0.7.0] - *Imagen drawing improvement, size Control (Positive)*
  Mejora de la implementación del método para poder pintar imágenes completas en pantalla, añadiendo control de la posición para ajustar el tamaño de la imagen a pintar cuando esta está desplazada de manera positiva (derecha / abajo).

## [0.7.1][0.7.1] - *Imagen drawing improvement, size Control (Negative)*
  Mejora de la implementación del método para poder pintar imágenes completas en pantalla, añadiendo control de la posición para ajustar el tamaño de la imagen a pintar cuando esta está desplazada de manera negativa (izquierda / arriba).

## [0.7.2][0.7.2] - *Imagen drawing improvement, out of bounds*
  Mejora de la implementación del método para poder pintar imágenes completas en pantalla, añadiendo control de la posición para evitar el pintado en caso de que la imagen esté fuera de los límites de la pantalla.

## [0.8.0][0.8.0] - *Tile drawing implementation*
  Implementación del método para poder pintar 'Tiles' o baldosas definidas dentro de una imagen.

## [0.8.1][0.8.1] - *Tile drawing improvement*
  Mejora del método para poder pintar 'Tiles' o baldosas, encapsulando sus métodos dentro de la clase principal y dejando más claro el uso de la misma dentro del 'Render'.

## [0.9.0][0.9.0] - *Font drawing implementation*
  Implementación del método para poder pintar 'Fonts' o fuentes de texto definidas dentro de una imagen.

## [0.9.1][0.9.1] - *Font drawing improvement, default font*
  Implementación de una fuente genérica que se inicializa automáticamente con el propio motor del juego y solventa la no existencia de otra posible fuente.

## [0.9.2][0.9.2] - *Font drawing improvement, charset expansion*
  Implementación de mejoras al pintar las fuentes del texto y ampliación del conjunto de caracteres para admitir acentos y caracteres especiales.

## [0.10.0][0.10.0] - *Sound playing implementation*
  Implementación del método para poder cargar y reproducir clips de sonido.

## [0.10.1][0.10.1] - *Sound playing improvement, background music*
  Implementación de mejoras al cargar y reproducir clips de sonido continuos de fondo musical.

## [0.11.0][0.11.0] - *Renderer improvement, rectangle rendering support*
  Implementación en el 'Renderer' de soporte para el renderizado de rectángulos rellenos y de contorno dentro del renderer, ampliando el conjunto de primitivas gráficas disponibles.

## [0.11.1][0.11.1] - *Rectangle rendering improvement, bounds checking*
  Mejora de la implementación del método para poder renderizar rectángulos, añadiendo control de la posición para descartar los píxeles situados fuera de la ventana de renderizado.

## [0.11.2][0.11.2] - *Color utilities implementation*
  Implementación de una clase de utilidades para la gestión de colores con un método para la validación del canal alfa, permitiendo determinar si un color es transparente y facilitando las operaciones de renderizado.

[0.0.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.0.0
[0.1.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.1.0
[0.1.1]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.1.1
[0.2.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.2.0
[0.2.1]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.2.1
[0.3.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.3.0
[0.3.1]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.3.1
[0.4.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.4.0
[0.4.1]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.4.1
[0.4.2]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.4.2
[0.4.3]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.4.3
[0.4.4]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.4.4
[0.5.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.5.0
[0.6.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.6.0
[0.6.1]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.6.1
[0.6.2]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.6.2
[0.7.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.7.0
[0.7.1]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.7.1
[0.7.2]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.7.2
[0.8.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.8.0
[0.8.1]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.8.1
[0.9.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.9.0
[0.9.1]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.9.1
[0.9.2]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.9.2
[0.10.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.10.0
[0.10.1]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.10.1
[0.11.0]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.11.0
[0.11.1]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.11.1
[0.11.2]: https://github.com/Jperezpaino/tutorial-2d-java-game-engine-majoolwip/releases/tag/0.11.2
