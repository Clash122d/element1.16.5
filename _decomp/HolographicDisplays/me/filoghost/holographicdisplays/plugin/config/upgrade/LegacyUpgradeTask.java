// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config.upgrade;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigException;
import java.io.IOException;

public interface LegacyUpgradeTask
{
    void run() throws IOException, ConfigException;
}
