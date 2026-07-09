package com.example.modchecks;

import org.bukkit.plugin.java.JavaPlugin;

public class ModChecksPlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new PlayerJoinListener(this), this);
        getLogger().info("ModChecks已启用 - 适配 1.21.4");
    }
}