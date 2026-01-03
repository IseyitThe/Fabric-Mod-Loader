package me.seyit.client;

import me.seyit.client.modules.TestModule;
import me.seyit.loader.event.EventBus;
import me.seyit.loader.event.events.KeyEvent;

public class ClientMain {
    private final TestModule testModule = new TestModule();

    public void onInit() {
        EventBus.register(KeyEvent.class, e -> testModule.onKey(e.key));
        System.out.println("Client initialized!");
    }
}
