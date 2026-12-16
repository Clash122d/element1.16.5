// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.configs;

import java.io.File;
import net.diecode.killermoney.BukkitMain;

public class PlayersConfig
{
    public PlayersConfig() {
        final File dir = new File(BukkitMain.getInstance().getDataFolder(), "/players/");
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
}
