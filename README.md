# Fabric Mod Loader

An example fabric mod loader project and base client for Minecraft 1.21.4.

Fabric mod that loads a remote jar on fabric PreLaunch

## Structure

```
loader/     Fabric mod - loads jar and provides event system
client/     Remote jar - uses loader events
```

## Configuration

In `FabricModLoader.java`:
```java
private static final String jarfile = "https://example.com/client.jar";
private static final String mainclass = "me.seyit.client.ClientMain";
```

### Loader

Provides:
- `EventBus.register(EventClass, listener)` - register event listener
- `EventBus.post(event)` - fire event
- `FabricModLoader.getMinecraft()` - get MinecraftClient instance

### Client

```java
public class ClientMain {
    public void onInit() {
        EventBus.register(KeyEvent.class, e -> {
            // handle key press
        });
    }
}
```

### Adding Events

1. Create event class in `loader/event/events/`
2. Post from mixin using `EventBus.post(new YourEvent())`
3. Register in client using `EventBus.register(YourEvent.class, e -> {})`

Output:
- `loader/build/libs/` - Loader, fabric mod
- `client/build/libs/` - Client
