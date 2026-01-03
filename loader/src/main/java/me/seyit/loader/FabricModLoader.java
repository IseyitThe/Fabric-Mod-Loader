package me.seyit.loader;

import net.fabricmc.loader.impl.launch.knot.Knot;
import net.minecraft.client.MinecraftClient;

import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class FabricModLoader {
    private static final String jarfile = "file:///c:/users/admin/desktop/client-1.0-SNAPSHOT.jar"; // replace with your client jar url
    private static final String mainclass = "me.seyit.client.ClientMain"; // replace with your client main class which have fabric onInit method

    private static Object client;

    public static void load() throws Exception {
        Path temp = Files.createTempFile("client", ".jar"); // temp jar
        temp.toFile().deleteOnExit();

        try (InputStream in = new URL(jarfile).openStream()) {
            Files.copy(in, temp, StandardCopyOption.REPLACE_EXISTING);
        }

        Knot.getLauncher().addToClassPath(temp);
        client = Class.forName(mainclass).getDeclaredConstructor().newInstance();
    }

    public static void init() throws Exception {
        client.getClass().getMethod("onInit").invoke(client);
    }

    public static MinecraftClient getMinecraft() {
        return MinecraftClient.getInstance();
    }

    public static Object getClient() {
        return client;
    }
}
