// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc;

import com.google.common.collect.Maps;
import net.citizensnpcs.api.util.Messaging;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.google.common.io.Files;
import java.util.Arrays;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.util.YamlStorage;
import java.io.IOException;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import net.citizensnpcs.api.event.SpawnReason;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.event.DespawnReason;
import net.citizensnpcs.api.util.MemoryDataKey;
import net.citizensnpcs.api.npc.NPC;
import java.util.Map;

public class Template
{
    private final String name;
    private final boolean override;
    private final Map<String, Object> replacements;
    private static Map<String, Template> TEMPLATES;
    
    private Template(final String name, final Map<String, Object> replacements, final boolean override) {
        this.replacements = replacements;
        this.override = override;
        this.name = name;
    }
    
    public void apply(final NPC npc) {
        final MemoryDataKey memoryKey = new MemoryDataKey();
        final boolean wasSpawned = npc.isSpawned();
        if (wasSpawned) {
            npc.despawn(DespawnReason.PENDING_RESPAWN);
        }
        npc.save(memoryKey);
        final List<Node> queue = Lists.newArrayList((Object[])new Node[] { new Node("", (Map)this.replacements) });
        for (int i = 0; i < queue.size(); ++i) {
            final Node node = queue.get(i);
            for (final Map.Entry<String, Object> entry : node.map.entrySet()) {
                final String fullKey = node.headKey.isEmpty() ? entry.getKey() : (node.headKey + '.' + entry.getKey());
                if (entry.getValue() instanceof Map) {
                    queue.add(new Node(fullKey, (Map)entry.getValue()));
                }
                else {
                    final boolean overwrite = memoryKey.keyExists(fullKey) | this.override;
                    if (!overwrite) {
                        continue;
                    }
                    if (fullKey.equals("uuid")) {
                        continue;
                    }
                    memoryKey.setRaw(fullKey, entry.getValue());
                }
            }
        }
        npc.load(memoryKey);
        if (wasSpawned && npc.getStoredLocation() != null) {
            npc.spawn(npc.getStoredLocation(), SpawnReason.RESPAWN);
        }
    }
    
    public void delete() {
        new File(getDirectory(), this.name + ".yml").delete();
    }
    
    public String getName() {
        return this.name;
    }
    
    public void save() throws IOException {
        final File file = new File(getDirectory(), this.name + ".yml");
        if (!file.getParentFile().equals(getDirectory())) {
            throw new IOException();
        }
        try {
            file.createNewFile();
        }
        catch (final IOException e) {
            throw e;
        }
        final YamlStorage storage = new YamlStorage(file);
        final DataKey root = storage.getKey("");
        root.setBoolean("override", this.override);
        root.setRaw("replacements", this.replacements);
        storage.save();
    }
    
    public static Template byName(final String name) {
        if (Template.TEMPLATES.containsKey(name)) {
            return Template.TEMPLATES.get(name);
        }
        final File file = new File(getDirectory(), name + ".yml");
        if (!file.exists() || !file.getParentFile().equals(getDirectory())) {
            return null;
        }
        final YamlStorage storage = new YamlStorage(file);
        storage.load();
        final YamlStorage.YamlKey key = storage.getKey("");
        final boolean override = key.getBoolean("override", true);
        final Map<String, Object> replacements = key.getRelative("replacements").getValuesDeep();
        final Template res = new Template(name, replacements, override);
        Template.TEMPLATES.put(name, res);
        return res;
    }
    
    private static File getDirectory() {
        return new File(CitizensAPI.getDataFolder(), "templates");
    }
    
    public static Iterable<Template> getTemplates() {
        return Arrays.asList(getDirectory().list()).stream().map(f -> new File(getDirectory(), f)).filter(f -> !f.isDirectory() && Files.getFileExtension(f.getName()).equals(".yml")).map(f -> byName(Files.getNameWithoutExtension(f.getName()))).collect((Collector<? super Object, ?, Iterable<Template>>)Collectors.toList());
    }
    
    public static void migrate() {
        final File folder = getDirectory();
        if (!folder.exists()) {
            folder.mkdir();
        }
        final File from = new File(CitizensAPI.getDataFolder(), "templates.yml");
        if (from.exists()) {
            final YamlStorage storage = new YamlStorage(from);
            storage.load();
            for (final DataKey key : storage.getKey("").getSubKeys()) {
                final String name = key.name();
                final Map<String, Object> replacements = key.getRelative("replacements").getValuesDeep();
                final boolean override = key.getBoolean("override", true);
                try {
                    new Template(name, replacements, override).save();
                }
                catch (final IOException e) {
                    Messaging.severe("Unable to migrate template", name, "due to invalid filename");
                }
            }
            try {
                Files.move(from, new File(CitizensAPI.getDataFolder(), "templates_migrated.yml"));
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public static void shutdown() {
        Template.TEMPLATES.clear();
    }
    
    static {
        Template.TEMPLATES = Maps.newHashMap();
    }
    
    public static class Builder
    {
        private final String name;
        private boolean override;
        private final Map<String, Object> replacements;
        
        private Builder(final String name) {
            this.override = true;
            this.replacements = Maps.newHashMap();
            this.name = name;
        }
        
        public Template buildAndSave() throws IOException {
            final Template tpl = new Template(this.name, this.replacements, this.override, null);
            tpl.save();
            return tpl;
        }
        
        public Builder from(final NPC npc) {
            this.replacements.clear();
            final MemoryDataKey key = new MemoryDataKey();
            ((CitizensNPC)npc).save(key);
            this.replacements.putAll(key.getValuesDeep());
            return this;
        }
        
        public Builder override(final boolean override) {
            this.override = override;
            return this;
        }
        
        public static Builder create(final String name) {
            return new Builder(name);
        }
    }
    
    private static class Node
    {
        String headKey;
        Map<String, Object> map;
        
        private Node(final String headKey, final Map<String, Object> map) {
            this.headKey = headKey;
            this.map = map;
        }
    }
}
