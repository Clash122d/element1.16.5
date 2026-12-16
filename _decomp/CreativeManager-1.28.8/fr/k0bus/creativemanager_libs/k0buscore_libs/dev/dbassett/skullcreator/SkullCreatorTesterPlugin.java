// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore_libs.dev.dbassett.skullcreator;

import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class SkullCreatorTesterPlugin extends JavaPlugin
{
    private static final String TEST_SKULL = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDllY2NjNWMxYzc5YWE3ODI2YTE1YTdmNWYxMmZiNDAzMjgxNTdjNTI0MjE2NGJhMmFlZjQ3ZTVkZTlhNWNmYyJ9fX0=";
    
    public void onEnable() {
        if (!this.getDescription().getVersion().endsWith("SNAPSHOT")) {
            throw new IllegalStateException("This is not intended to run as a plugin!");
        }
        Bukkit.getLogger().info("Loaded!");
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String lbl, final String[] args) {
        final Player p = (Player)sender;
        if (args[0].equals("item")) {
            p.getInventory().setItemInMainHand(SkullCreator.itemWithBase64(SkullCreator.createSkull(), "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDllY2NjNWMxYzc5YWE3ODI2YTE1YTdmNWYxMmZiNDAzMjgxNTdjNTI0MjE2NGJhMmFlZjQ3ZTVkZTlhNWNmYyJ9fX0="));
        }
        else if (args[0].equals("block")) {
            SkullCreator.blockWithBase64(p.getLocation().getBlock(), "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDllY2NjNWMxYzc5YWE3ODI2YTE1YTdmNWYxMmZiNDAzMjgxNTdjNTI0MjE2NGJhMmFlZjQ3ZTVkZTlhNWNmYyJ9fX0=");
        }
        return true;
    }
}
