// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.info;

import me.yic.xconomy.XConomy;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.bukkit.configuration.file.FileConfiguration;

public class UpdateConfig
{
    public static boolean update(final FileConfiguration config, final File cc) {
        final boolean update = false;
        final FileConfiguration ck = (FileConfiguration)YamlConfiguration.loadConfiguration(cc);
        if (!ck.contains("SyncData")) {
            XConomy.getInstance().logger(null, 1, "==================================================");
            XConomy.getInstance().logger(null, 1, "The configuration file is an older version");
            XConomy.getInstance().logger(null, 1, "The plugin may occur configuration problems");
            XConomy.getInstance().logger(null, 1, "It is recommended to regenerate configuration file");
            XConomy.getInstance().logger(null, 1, "==================================================");
        }
        return update;
    }
}
