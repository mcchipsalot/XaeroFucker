package github.mcchipsalot.xaeroFucker;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class XaeroFucker extends JavaPlugin implements Listener {
    @Override
    public void onEnable(){
        this.getServer().getPluginManager().registerEvents(this,this);
    }

    @Override
    public void onDisable(){}

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event){
        Player player = event.getPlayer();
        sendString(player, "§f§a§i§r§x§a§e§r§o");
        sendString(player, "§x§a§e§r§o§m§m§n§e§t§h§e§r§i§s§f§a§i§r");
    }

    private void sendString(Player player, String string){
        Bukkit.dispatchCommand(Bukkit.getConsoleSender(), String.format("tellraw %s \"%s\"", player.getName(), string));
    }

}