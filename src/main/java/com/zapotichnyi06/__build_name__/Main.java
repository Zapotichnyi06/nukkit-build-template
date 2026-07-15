package com.zapotichnyi06.__build_name__;

import cn.nukkit.plugin.PluginBase;
import com.zapotichnyi06.__build_name__.listeners.ExampleListener;

public final class Main extends PluginBase {
    private static Main instance;

    public static Main getInstance() {
        return instance;
    }

    @Override
    public void onEnable() {
        instance = this;
        getServer().getPluginManager().registerEvents(new ExampleListener(), this);
        getLogger().info("__BUILD_NAME__ enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("__BUILD_NAME__ disabled");
    }
}

