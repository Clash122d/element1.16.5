// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.datafix.config;

import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;
import org.by1337.blib.configuration.YamlConfig;
import java.io.File;
import org.by1337.bauction.Main;

public class TagUtil107
{
    public void update() throws IOException, InvalidConfigurationException {
        final File file = new File(Main.getInstance().getDataFolder().getPath() + "/tagUtil.yml");
        if (!file.exists()) {
            Main.getInstance().saveResource("tagUtil.yml", true);
        }
        final YamlConfig config = new YamlConfig(file);
        final Map<String, String> map = config.getContext().getMap("translate", (Class)String.class);
        final Map<String, String> map2 = new HashMap<String, String>();
        map.forEach((s, s1) -> map1.put(s1, s));
        config.getContext().set("translate", (Object)map2);
        config.trySave();
    }
}
