package me.seyit.client.modules;

import org.lwjgl.glfw.GLFW;

public class TestModule {

    public void onKey(int key) {
        if (key == GLFW.GLFW_KEY_R) {
            System.out.println("test");
        }
    }
}
