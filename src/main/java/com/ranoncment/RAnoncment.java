package com.ranoncment;

import org.bukkit.plugin.java.JavaPlugin;
import com.ranoncment.managers.PluginManager;
import com.ranoncment.listeners.PlayerListener;

public class RAnoncment extends JavaPlugin {
    
    @Override
    public void onEnable() {
        
        // Initialize managers
        PluginManager.getInstance().initialize();
        
        // Register listeners
        getServer().getPluginManager().registerEvents(new PlayerListener(), this);
        
        getLogger().info("RAnoncment has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("RAnoncment has been disabled!");
    }
    
}