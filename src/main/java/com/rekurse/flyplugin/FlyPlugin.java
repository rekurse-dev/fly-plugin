package com.rekurse.flyplugin; // made by rekurse (github: github.com/rekurse-dev)

import org.bukkit.plugin.java.JavaPlugin;
import com.rekurse.flyplugin.commands.flyCommand;

public class FlyPlugin extends JavaPlugin {
    
    @Override
    public void onEnable() {
        
        // register commands
        this.getCommand("fly").setExecutor(new flyCommand());
        
        getLogger().info(getPluginMeta().getName() + " has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info(getPluginMeta().getName() + " has been disabled!");
    }
    
}
