// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.lang;

import java.util.Map;
import org.bukkit.configuration.MemorySection;
import org.by1337.blib.configuration.YamlContext;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.bukkit.plugin.Plugin;
import org.by1337.bauction.assets.AssetsManager;
import java.util.HashMap;

public class Lang
{
    private static final HashMap<String, String> messages;
    private static AssetsManager assetsManager;
    
    public static void load(final Plugin plugin, final AssetsManager assetsManager) {
        Lang.messages.clear();
        Lang.assetsManager = assetsManager;
        final File file = new File(plugin.getDataFolder().getPath() + "/message.yml");
        if (!file.exists()) {
            plugin.saveResource("message.yml", true);
        }
        final YamlContext context = new YamlContext((MemorySection)YamlConfiguration.loadConfiguration(file));
        Lang.messages.putAll(context.getMap("messages", (Class)String.class));
    }
    
    public static String getMessage(final String s) {
        final String str = Lang.messages.getOrDefault(s, Lang.assetsManager.getItemNames().getTranslation().get(s));
        if (str == null) {
            return "missing message '" + s + "' in message.yml!";
        }
        return str;
    }
    
    static {
        messages = new HashMap<String, String>();
    }
}
