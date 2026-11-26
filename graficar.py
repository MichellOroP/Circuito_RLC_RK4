import csv
import math
import matplotlib.pyplot as plt

for h in ["0.2", "0.1", "0.05"]:

    tiempo = []
    carga = []

    with open(f"resultados_h_{h}.csv", newline="") as archivo:
        lector = csv.DictReader(archivo)

        for fila in lector:
            tiempo.append(float(fila["Tiempo"]))
            carga.append(float(fila["Carga"]))

    wd = math.sqrt(0.96)

    t_exacta = [
        tiempo[-1] * i / 500 for i in range(501)
    ]

    carga_exacta = [
        math.exp(-0.2 * t) *
        (math.cos(wd * t) +
         (0.2 / wd) * math.sin(wd * t))
        for t in t_exacta
    ]

    plt.figure(figsize=(10, 6))

    plt.plot(
        t_exacta, carga_exacta,
        color="blue",
        linewidth=2,
        label="Solución exacta"
    )

    plt.plot(
        tiempo, carga,
        color="red",
        marker="o",
        linestyle="--",
        markersize=4,
        label="Solución numérica RK4"
    )

    plt.title(f"Circuito RLC - Método RK4 (h = {h})")
    plt.xlabel("Tiempo (s)")
    plt.ylabel("Carga eléctrica (C)")
    plt.grid(True, alpha=0.3)
    plt.legend()
    plt.tight_layout()

    plt.savefig(f"grafica_h_{h}.png", dpi=300)
    plt.close()

    print(f"Gráfica generada: grafica_h_{h}.png")

print("Todas las gráficas fueron generadas.")