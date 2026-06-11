# TradeHub - Prueba Tecnica

Este proyecto fue desarrollado como solucion a una prueba tecnica para una vacante de Desarrollador de Software Junior.

La aplicacion implementa un motor basico de procesamiento de ordenes de compra y venta de acciones, incluyendo:

* Operaciones de compra (BUY)
* Operaciones de venta (SELL)
* Validacion de fondos disponibles
* Validacion de cantidad de acciones disponibles
* Prevencion de operaciones duplicadas mediante idempotencia

De acuerdo con los requerimientos de la prueba, toda la informacion se maneja en memoria, sin utilizar bases de datos ni APIs REST.

## Requisitos

* Java 17 o superior
* Maven

## Ejecucion de pruebas

Para ejecutar las pruebas unitarias:

```bash
mvn test
```

O para limpiar y ejecutar nuevamente todas las pruebas:

```bash
mvn clean test
```

## Estructura general

* `domain`: Entidades y modelos del dominio.
* `service`: Logica de negocio y procesamiento de ordenes.
* `exceptions`: Excepciones personalizadas.
* `test`: Pruebas unitarias.

Gracias por revisar esta solucion.
