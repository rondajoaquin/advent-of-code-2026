# Advent of Code 2026

Soluciones de [Advent of Code 2026](https://adventofcode.com/) en Clojure.

## Estructura

Cada día es un proyecto independiente de Clojure CLI:

```
day-N/
├── deps.edn        # dependencias del día
├── input.txt       # entrada del puzzle
└── src/
    └── day_N.clj   # namespace day-N, con part_one y part_two
```

## Requisitos

- [Clojure CLI](https://clojure.org/guides/install_clojure) (`clj`)
- [`cljfmt`](https://github.com/weavejester/cljfmt) para formatear (opcional)

## Ejecutar

Hay que ejecutar **desde dentro del directorio del día**: cada solución lee
`input.txt` por ruta relativa.

```bash
cd day-1
clj -X day-1/part_one
clj -X day-1/part_two
```

## Formato

La configuración de `cljfmt` es compartida y vive en la raíz (`.cljfmt.edn`):

```bash
cljfmt fix day-1/src
```
