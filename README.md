# SistemaPedidos

Proyecto Final - Diseño de Patrones (100000SI47) - 2026, Ciclo 2 Agosto  
Repositorio: `DP-2026-Grupo7-SistemaPedidos`  
Versión: **v1.0 (entrega final)**

## Integrantes

| Nombre | Código | Usuario de GitHub | Rol |
| --- | --- | --- | --- |
| Willy Loconi | U24208209 | [@ImGlitch70](https://github.com/ImGlitch70) | Desarrollador (Main, documentación) |
| Matías Pardo | U24208196 | [@mattiaspardofigueroacordova-gif] | Desarrollador (Factory Method) |
| Grabiel Olaya | U24219113 | [@legabrielweb] | Desarrollador (Observer) |

## Problema que resuelve

Un restaurante/tienda recibe pedidos **en local, para recoger y delivery**. Cada tipo calcula costos
distintos y, cuando el estado de un pedido cambia, deben enterarse varias áreas (cliente, cocina,
inventario, auditoría). Sin un buen diseño, el código se llena de `if/else` por tipo de pedido y el
pedido queda acoplado a cada área interesada.

El sistema está pensado para el personal de atención, la cocina y el encargado de inventario.

## Patrones aplicados

| Patrón | Tipo | Problema que resuelve | Clases que participan |
| --- | --- | --- | --- |
| Factory Method | Creacional | Crear distintos tipos de pedido sin `if/else` y sin modificar código existente al agregar uno nuevo | Creator: `PedidoCreator` · ConcreteCreator: `PedidoLocalCreator`, `PedidoDeliveryCreator`, `PedidoRecojoCreator` · Product: `Pedido` · ConcreteProduct: `PedidoLocal`, `PedidoDelivery`, `PedidoRecojo` |
| Observer | De comportamiento | Avisar automáticamente a cliente, cocina, inventario y auditoría cuando cambia el estado de un pedido, sin acoplarlos | Subject: `Sujeto` (implementado por `Pedido`) · Observer: `Observador` · ConcreteObserver: `NotificadorCliente`, `ControlInventario`, `PanelCocina`, `RegistroAuditoria` |

Los dos patrones trabajan juntos: el Creator fabrica el `Pedido` y, al registrarlo, le suscribe los observadores.

Documentación detallada:
- [Fichas de patrones y comparación antes/después](docs/fichas-patrones.md)
- [Factory Method](docs/factory-method.md) · [Observer](docs/observer.md)

### Principios aplicados

- **SOLID:** Responsabilidad Única (cada clase hace una sola cosa) y Abierto/Cerrado (un tipo de pedido u observador nuevo es una clase nueva, sin modificar las existentes).
- **GRASP:** Creador (`PedidoCreator` crea los pedidos) y Experto en información (`Pedido` calcula su propio total).

## Diagrama de clases

![Diagrama de clases](docs/diagrama-clases.png)

## Cómo compilar y ejecutar

Requisitos: JDK 17 o superior.

```bash
# Desde la raíz del repositorio
mkdir out
javac -d out $(find src -name "*.java")     # Linux / macOS
java -cp out Main
```

En Windows (PowerShell):

```powershell
mkdir out
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out Main
```

### Pruebas

```bash
java -cp out pruebas.PruebaFactoryMethod
java -cp out pruebas.PruebaObserver
```

## Capturas de pantalla

Pedidos en local, delivery y recojo (Factory Method + Observer):

![Captura 1](docs/capturas/captura-1-pedidos.png)

Desuscripción de un observador, validaciones del Creator y auditoría:

![Captura 2](docs/capturas/captura-2-observer-validaciones.png)

Pruebas de ambos patrones:

![Captura 3](docs/capturas/captura-3-pruebas.png)

## Estructura

```
├── README.md
├── docs/            # diagrama, fichas, capturas y presentaciones
└── src/
    ├── Main.java
    ├── modelo/
    ├── pruebas/
    └── patrones/
        ├── factory/
        └── observer/
```
