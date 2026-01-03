package me.seyit.loader;

import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public class LaunchEntrypoint implements PreLaunchEntrypoint {

    @Override
    public void onPreLaunch() {
        try {
            FabricModLoader.load();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
