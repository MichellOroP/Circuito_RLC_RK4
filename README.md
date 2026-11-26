
# Sistemas de EDOs y RK4 Vectorial (Circuito RLC)

## Información académica

- Institución: Instituto Tecnológico Superior de Xalapa.
- Carrera: Ingeniería en Sistemas Computacionales.
- Materia: Métodos Numéricos.
- Tema: 6.3 Sistemas de EDOs y RK4 Vectorial.
- Docente: Víctor Hugo Vásquez Herrera.

## Descripción

Implementación del método de Runge-Kutta de cuarto orden
(RK4) vectorial en Java para resolver un sistema de
ecuaciones diferenciales de primer orden que representa
un circuito RLC serie.

## Parámetros del circuito

- Inductancia: L = 1 H.
- Resistencia: R = 0.4 ohm.
- Capacitancia: C = 1 F.
- Carga inicial: q(0) = 1 C.
- Corriente inicial: q'(0) = 0 A.
- Iteraciones: 25.

## Sistema de ecuaciones

- y1' = y2
- y2' = -0.4y2 - y1

## Tecnologías utilizadas

- Java 21 LTS.
- Visual Studio Code.
- GitHub.
- Archivos CSV.

## Clonación del repositorio

```bash
git clone https://github.com/MichellOroP/Circuito_RLC_RK4.git
cd Circuito_RLC_RK4
```

## Compilación

```bash
javac RK4CircuitoRLC.java
```

## Ejecución

```bash
java RK4CircuitoRLC
```

## Archivos del proyecto

| Archivo | Descripción |
|---|---|
| RK4CircuitoRLC.java | Código fuente del método RK4 vectorial |
| resultados_h_0.2.csv | Resultados con paso de 0.2 |
| resultados_h_0.1.csv | Resultados con paso de 0.1 |
| resultados_h_0.05.csv | Resultados con paso de 0.05 |

## Resultados

El programa realiza tres simulaciones con tamaños de
paso de 0.2, 0.1 y 0.05.

Cada simulación genera 26 registros, incluyendo el
punto inicial, con los siguientes datos:

- Número de iteración.
- Tiempo.
- Carga numérica.
- Corriente.
- Solución analítica exacta.
- Error absoluto.

## Conclusión

El método RK4 vectorial permite obtener aproximaciones
numéricas de la carga y corriente del circuito RLC.
La comparación con la solución analítica permite
evaluar la precisión del método y analizar el efecto
del tamaño de paso.
