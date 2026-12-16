// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.search;

import java.util.Iterator;
import java.util.Map;
import org.bukkit.configuration.MemorySection;
import org.by1337.blib.configuration.YamlContext;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import org.by1337.bauction.assets.AssetsManager;
import org.bukkit.plugin.Plugin;

public class TrieManager
{
    private Trie trie;
    
    public TrieManager(final Plugin plugin, final AssetsManager assetsManager) {
        this.load(plugin, assetsManager);
    }
    
    public void load(final Plugin plugin, final AssetsManager assetsManager) {
        this.trie = new Trie();
        final File file = new File(plugin.getDataFolder().getPath() + "/tagUtil.yml");
        if (!file.exists()) {
            plugin.saveResource("tagUtil.yml", true);
        }
        final YamlContext context = new YamlContext((MemorySection)YamlConfiguration.loadConfiguration(file));
        final Map<String, String> map = context.getMap("translate", (Class)String.class);
        for (final Map.Entry<String, String> entry : map.entrySet()) {
            this.trie.insert(entry.getKey(), entry.getValue());
        }
        for (final Map.Entry<String, String> entry : assetsManager.getItemNames().getTranslationTabCompleterStyle().entrySet()) {
            this.trie.insert(entry.getValue(), entry.getKey());
        }
    }
    
    public Trie getTrie() {
        return this.trie;
    }
}
