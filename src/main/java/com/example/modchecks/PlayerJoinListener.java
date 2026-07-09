package com.example.modchecks;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.Set;

public class PlayerJoinListener implements Listener {

    private final JavaPlugin plugin;
    //客户端模组注册的通道
    private static final String CHANNEL_NAME = "modcheckc:handshake";

    public PlayerJoinListener(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        new BukkitRunnable() {
            @Override
            public void run() {
                if (!player.isOnline()) return;

                Set<String> channels = player.getListeningPluginChannels();
                if (channels == null || !channels.contains(CHANNEL_NAME)) {
                boolean kick = plugin.getConfig().getBoolean("nomodkick", false);
                    //可以在下面改就行
                String msg = "§c你没有安装服务器整合包，为了更好的体验，请在QQ群文件下载安装整合包。";
                //player.sendMessage("§c你没有安装服务器整合包，为了更好的体验，请在QQ群文件下载安装整合包。");
                if (kick) {
                player.kickPlayer(msg);
                }else{player.sendMessage(msg);
                }
                }
            }
        }.runTaskLater(plugin, 20L); //20t=1s
    }
}