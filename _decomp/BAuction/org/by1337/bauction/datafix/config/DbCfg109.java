// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.datafix.config;

import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import org.by1337.blib.configuration.YamlConfig;
import org.by1337.bauction.util.config.ConfigUtil;

public class DbCfg109
{
    public void run() throws IOException, InvalidConfigurationException {
        final YamlConfig cfg = ConfigUtil.load("dbCfg.yml");
        cfg.set("server-id", (Object)"server-1");
        cfg.trySave();
    }
}
