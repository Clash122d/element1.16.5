// 
// Decompiled by Procyon v0.6.0
// 

package ru.cyanoriss.leetrecipes;

import java.util.Iterator;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;
import org.bukkit.plugin.java.JavaPlugin;

public final class LeetRecipes extends JavaPlugin
{
    private static LeetRecipes instance;
    
    public void onEnable() {
        (LeetRecipes.instance = this).saveDefaultConfig();
        final PluginCommand command = this.getCommand("leetrecipes");
        final LeetRecipesCommand leetRecipesCommand = new LeetRecipesCommand(this);
        command.setExecutor((CommandExecutor)leetRecipesCommand);
        command.setTabCompleter((TabCompleter)leetRecipesCommand);
        for (final String key : this.getConfig().getConfigurationSection("recipes").getKeys(false)) {
            Recipes.register(this.getConfig().getConfigurationSection("recipes." + key), key);
        }
    }
    
    public void onDisable() {
        Recipes.unregister();
    }
    
    public static LeetRecipes getInstance() {
        return LeetRecipes.instance;
    }
}
