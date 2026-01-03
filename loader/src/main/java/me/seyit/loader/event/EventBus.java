package me.seyit.loader.event;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class EventBus {
    private static final Map<Class<?>, List<Consumer<?>>> listeners = new HashMap<>();

    public static <T> void register(Class<T> type, Consumer<T> listener) {
        listeners.computeIfAbsent(type, k -> new ArrayList<>()).add(listener);
    }

    public static <T> void post(T event) {
        List<Consumer<?>> list = listeners.get(event.getClass());
        if (list != null) for (Consumer<?> l : list) ((Consumer<T>) l).accept(event);
    }
}
