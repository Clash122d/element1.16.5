// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.datafix.config;

import java.io.InputStream;
import org.bukkit.configuration.MemorySection;
import org.by1337.blib.configuration.YamlContext;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.FileOutputStream;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;
import org.by1337.blib.configuration.YamlConfig;
import java.io.File;
import org.by1337.bauction.Main;

public class MessagesUpdater
{
    public void update() throws IOException, InvalidConfigurationException {
        final File messages = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/message.yml");
        if (!messages.exists()) {
            return;
        }
        final Map<String, String> map = getMessagesFromPlugin();
        final YamlConfig file = new YamlConfig(messages);
        final Map<String, String> map2 = file.getContext().getMap("messages", (Class)String.class, (Map)new HashMap());
        map.forEach((k, v) -> {
            if (!map1.containsKey(k)) {
                file.set("messages." + k, (Object)v);
            }
            return;
        });
        file.trySave();
    }
    
    public static Map<String, String> getMessagesFromPlugin() throws IOException {
        Map<String, String> map;
        try (final InputStream in = Main.getInstance().getResource("message.yml")) {
            final File tempFile = File.createTempFile("message", ".yml");
            try (final FileOutputStream fos = new FileOutputStream(tempFile)) {
                final byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    fos.write(buffer, 0, bytesRead);
                }
            }
            final YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration(tempFile);
            final YamlContext context = new YamlContext((MemorySection)yamlConfiguration);
            map = context.getMap("messages", (Class)String.class, (Map)new HashMap());
            tempFile.delete();
        }
        return map;
    }
}
