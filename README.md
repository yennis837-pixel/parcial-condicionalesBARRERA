# Parcial de Condicionales - TaxiYopal S.A.S.

## Datos del estudiante
- Nombre completo: [Tu Nombre Completo]
- Código: [Tu Código]
- Programa: Ingeniería de Sistemas
- Semestre: [Tu Semestre]

## Curso
- Algoritmos I — Uniremington Yopal

## Lenguaje
- Java 17 (o la versión instalada compatible con `javac`)

## Descripción del proyecto
Este proyecto implementa un tarificador inteligente de viajes para TaxiYopal S.A.S. El programa calcula el valor de un viaje urbano o rural usando exclusivamente estructuras condicionales (`if`, `if-else`, `else if`, condicionales anidadas) y operadores lógicos (`&&`, `||`, `!`).

## Estructura del repositorio
- `README.md`
- `.gitignore`
- `src/`
  - `TarificadorTaxiYopal.java`

> Nota: coloque el archivo `TarificadorTaxiYopal.java` dentro de la carpeta `src/` para seguir la estructura solicitada.

## Instrucciones para compilar y ejecutar

1. Abra una terminal en la raíz del proyecto.
2. Compile el programa:

```powershell
javac src\TarificadorTaxiYopal.java
```

3. Ejecute el programa:

```powershell
java -cp src TarificadorTaxiYopal
```

> Si el archivo `TarificadorTaxiYopal.java` se encuentra en otra ruta, ajuste la ruta de compilación y ejecución según corresponda.

## Casos de prueba mínimos
A continuación se detallan los 6 casos de prueba requeridos con la salida real obtenida según las reglas del tarificador.

| Caso | Entrada | Salida real obtenida | Observaciones |
|---|---|---|---|
| 1 | V=2, km=10, hora=14, D=N, L=N, R=N, P=4, edad=35 | Subtotal $20.000, sin recargos, sin descuento → Total $20.000 | Viaje urbano ocasional sin recargos. |
| 2 | V=1, km=2, hora=10, D=N, L=N, R=N, P=4, edad=30 | Subtotal $2.400 → ajustado a tarifa mínima $5.000 → Total $5.000 | Se aplica tarifa mínima motocarro. |
| 3 | V=3, km=15, hora=23, D=S, L=N, R=S, P=1, edad=45 | Subtotal $42.000, recargos 60% (+$25.200) → $67.200, descuento 10% (-$6.720) → Total $60.480 | Recargos nocturno + dominical + rural, descuento frecuente. |
| 4 | V=2, km=8, hora=4, D=N, L=S, R=N, P=3, edad=68 | Subtotal $16.000, recargos 30% (+$4.800) → $20.800, descuento 12% (-$2.496) → Total $18.240 | Recargos nocturno + lluvia, descuento adulto mayor. |
| 5 | V=4, km=10, hora=12, D=N, L=N, R=N, P=4, edad=30 | Mensaje de error: "Tipo de vehículo no válido" | Validación de tipo de vehículo antes de calcular. |
| 6 | V=2, km=-5, hora=12, D=N, L=N, R=N, P=4, edad=30 | Mensaje de error: "Distancia inválida" | Validación de distancia antes de calcular. |

## Reflexión final
Al desarrollar este caso de uso aprendí que las estructuras condicionales permiten controlar el flujo del programa con gran precisión, incluso cuando se trata de múltiples reglas acumulativas. El desafío principal fue asegurar que cada validación se ejecutara antes de cualquier cálculo y que los recargos se sumaran correctamente sin usar ciclos ni estructuras de datos. También fue importante manejar condiciones anidadas para validar inconsistencias, como cuando un pasajero adulto mayor no cumple con la edad mínima. El uso de variables booleanas intermedias facilitó la lectura del código y la depuración de las condiciones. En general, este ejercicio reforzó la importancia de planificar bien las ramas lógicas para que el cálculo final sea transparente y confiable.
