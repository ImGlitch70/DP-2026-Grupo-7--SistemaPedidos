# Observer en SistemaPedidos

**Tipo:** de comportamiento. **Autor:** Grabiel Olaya.

## Roles

| Rol | Clase | Responsabilidad |
| --- | --- | --- |
| Subject | `Sujeto` (interfaz), implementada por `Pedido` | Mantiene la lista de observadores y los notifica |
| Observer | `Observador` | Contrato con el método `actualizar(Pedido)` |
| ConcreteObserver | `NotificadorCliente`, `ControlInventario`, `PanelCocina`, `RegistroAuditoria` | Cada uno reacciona a su manera cuando cambia el estado |

## Flujo

1. El `PedidoCreator` crea el pedido y le suscribe los observadores.
2. Alguien llama `pedido.cambiarEstado(nuevoEstado)`.
3. `Pedido` ejecuta `notificarObservadores()`, que recorre su lista y llama `actualizar(this)` en cada uno.
4. Cada observador decide qué hacer (avisar al cliente, descontar stock, mostrar en cocina, registrar en el historial).

## Cómo se agrega un nuevo observador (ejemplo: `NotificadorWhatsApp`)

1. Crear `NotificadorWhatsApp implements Observador` en `patrones/observer/`.
2. Pasarlo en la lista de observadores al crear los creators en `Main`.
3. **No se modifica `Pedido`** (principio abierto/cerrado).

## Pruebas

```bash
java -cp out pruebas.PruebaObserver
```

Verifican que se notifica en cada cambio, que un observador quitado deja de recibir avisos y que se puede agregar uno nuevo sin tocar `Pedido`.
