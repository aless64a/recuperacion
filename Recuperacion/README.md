# Recuperación: bibliotecas propias en Java

**Asignatura:** Fundamentos de Programación B · NRC 37712
**Docente:** Ing. Esteban Gonzabay Jimenez Mgtr.
**Estudiante:** Randy Zambrano

## Estructura del proyecto

```
Recuperacion/
├── src/
│   ├── App.java
│   └── bibliotecas/
│       ├── Matematicas.java
│       ├── Texto.java
│       ├── Estadistica.java
│       └── Fechas.java
├── bin/
├── capturas/
└── README.md
```

## Cómo compilar y ejecutar

```
javac -d bin src/bibliotecas/*.java src/App.java
java -cp bin App
```

---

## Parte 1. Investigación

### 1. ¿Qué es un paquete (`package`) en Java y por qué se agrupan las clases en paquetes?

Un paquete es como una carpeta que junta clases que tienen algo en común, y se declara con la palabra `package` en la primera línea del archivo.
Se usan por tres razones. Primera, mantienen el código ordenado y fácil de encontrar.
Segunda, evitan choques de nombres, porque dos clases con el mismo nombre pueden estar en paquetes distintos.
Tercera, permiten reutilizar el código: otra clase puede importar solo el paquete que necesita.
En este proyecto, el paquete `bibliotecas` guarda las cuatro bibliotecas y `App` las importa.

*Fuente:* https://docs.oracle.com/javase/tutorial/java/package/packages.html

### 2. ¿Cuál es la diferencia entre una biblioteca estándar (API de Java) y un paquete propio?

La biblioteca estándar es el conjunto de clases que ya vienen listas con Java, hechas por Oracle y disponibles en cualquier computadora con el JDK.
Un paquete propio es el que escribimos nosotros para resolver nuestras necesidades.
Ejemplo de la estándar en el código base: `java.util.Arrays`, que se usa en `Estadistica` para ordenar las notas.
Ejemplo de paquete propio: `bibliotecas`, con clases como `Matematicas`, que creamos en clase.

*Fuente:* https://www.w3schools.com/java/java_packages.asp

### 3. ¿Por qué `Math` y `String` no necesitan `import`, pero `Arrays`, `Random` y `LocalDate` sí?

`Math` y `String` están en el paquete `java.lang`, que el compilador de Java importa solo, sin que lo pidamos.
En cambio, `Arrays` y `Random` están en `java.util`, y `LocalDate` está en `java.time`.
Como esos paquetes no se importan automáticamente, hay que escribir `import java.util.Arrays;` (o el nombre completo de la clase) para poder usarlos.

*Fuente:* https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/package-summary.html

### 4. ¿Qué significa que un método sea `public static`? ¿Por qué se puede escribir `Matematicas.sumar(2, 3)` sin crear nada antes?

`public` quiere decir que el método se puede llamar desde cualquier otra clase, incluso desde otro paquete.
`static` quiere decir que el método pertenece a la clase y no a un objeto en particular.
Por eso no hace falta usar `new Matematicas()`: basta escribir el nombre de la clase, un punto y el método, como en `Matematicas.sumar(2, 3)`.

*Fuente:* https://docs.oracle.com/javase/tutorial/java/javaOO/classvars.html

---

## Parte 3. Métodos nuevos

| Biblioteca | Método | ¿Qué hace? | Usa método estándar |
| --- | --- | --- | --- |
| Matematicas | `valorAbsoluto(double n)` | Devuelve el número sin su signo negativo. | `Math.abs` |
| Matematicas | `esPrimo(int n)` | Dice si un número es primo. | No (lógica con `for` y `%`) |
| Texto | `contarVocales(String t)` | Cuenta las vocales de un texto. | `toLowerCase`, `length`, `charAt` |
| Texto | `primeraMayuscula(String t)` | Deja la primera letra en mayúscula y el resto en minúscula. | `trim`, `substring`, `toUpperCase`, `toLowerCase` |
| Estadistica | `reprobados(int[] notas)` | Cuenta las notas menores a 14. | No (lógica con `for` e `if`) |
| Estadistica | `mediana(int[] notas)` | Devuelve la nota del centro de la lista ordenada. | `Arrays.sort` (mediante `ordenar`) |
| Fechas | `esBisiesto(int anio)` | Dice si un año es bisiesto. | `LocalDate.isLeapYear` |
| Fechas | `diasHasta(LocalDate fecha)` | Calcula cuántos días faltan desde hoy hasta una fecha. | `ChronoUnit.DAYS.between` |

## Enlaces consultados

- Packages (tutorial oficial de Oracle): https://docs.oracle.com/javase/tutorial/java/package/packages.html
- Java Packages & API (W3Schools): https://www.w3schools.com/java/java_packages.asp
- Paquete `java.lang` (Javadoc, JDK 21): https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/package-summary.html
- Understanding Class Members (Oracle): https://docs.oracle.com/javase/tutorial/java/javaOO/classvars.html
- `Math`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html
- `String`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html
- `Arrays`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html
- `LocalDate`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html
- `ChronoUnit`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/temporal/ChronoUnit.html

---

## Capturas de pantalla de la ejecución

> Reemplaza cada imagen por tu captura real (guárdala en la carpeta `capturas/` con el mismo nombre).

**Opción 1: Matematicas**
![Opción 1](capturas/opcion1_matematicas.png)

**Opción 2: Texto**
![Opción 2](capturas/opcion2_texto.png)

**Opción 3: Estadistica**
![Opción 3](capturas/opcion3_estadistica.png)

**Opción 4: Fechas**
![Opción 4](capturas/opcion4_fechas.png)

**Opción 5: Salir**
![Opción 5](capturas/opcion5_salir.png)
