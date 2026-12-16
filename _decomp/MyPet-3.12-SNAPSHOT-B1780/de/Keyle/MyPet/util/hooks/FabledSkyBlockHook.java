// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.entity.Entity;
import org.bukkit.configuration.file.FileConfiguration;
import com.songoda.skyblock.island.IslandRole;
import java.io.File;
import org.bukkit.entity.Player;
import com.songoda.skyblock.api.SkyBlockAPI;
import com.songoda.skyblock.config.FileManager;
import com.songoda.skyblock.island.IslandManager;
import com.songoda.skyblock.SkyBlock;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;

@PluginHookName("FabledSkyBlock")
public class FabledSkyBlockHook implements PlayerVersusPlayerHook, PlayerVersusEntityHook
{
    SkyBlock skyblock;
    IslandManager islandManager;
    FileManager fileManager;
    
    @Override
    public boolean onEnable() {
        this.skyblock = SkyBlockAPI.getImplementation();
        this.islandManager = this.skyblock.getIslandManager();
        this.fileManager = this.skyblock.getFileManager();
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        try {
            if (this.skyblock.getWorldManager().isIslandWorld(defender.getWorld())) {
                final FileManager.Config config = this.fileManager.getConfig(new File(this.skyblock.getDataFolder(), "config.yml"));
                final FileConfiguration configLoad = config.getFileConfiguration();
                if (configLoad.getBoolean("Island.Settings.PvP.Enable")) {
                    if (!this.islandManager.hasSetting(defender.getLocation(), IslandRole.Owner, "PvP")) {
                        return false;
                    }
                }
                else if (!configLoad.getBoolean("Island.PvP.Enable")) {
                    return false;
                }
            }
        }
        catch (final Throwable t) {}
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        try {
            if (this.skyblock.getWorldManager().isIslandWorld(defender.getWorld()) && !this.islandManager.hasPermission(attacker, defender.getLocation(), "MobHurting")) {
                return false;
            }
        }
        catch (final Throwable t) {}
        return true;
    }
}
