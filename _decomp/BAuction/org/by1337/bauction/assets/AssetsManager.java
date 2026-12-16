// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.assets;

import java.util.Iterator;
import org.by1337.blib.nbt.impl.CompoundTag;
import java.util.HashMap;
import java.nio.file.OpenOption;
import org.by1337.blib.nbt.NBT;
import org.by1337.blib.nbt.NBTToString;
import org.by1337.blib.nbt.NBTToStringStyle;
import org.by1337.blib.nbt.NBTParser;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import org.by1337.blib.util.Version;
import java.util.logging.Level;
import java.util.Map;
import java.io.IOException;
import java.io.File;
import org.bukkit.plugin.Plugin;

public class AssetsManager
{
    private final Plugin plugin;
    private final File dataFolder;
    private final String locale;
    private final ItemNames itemNames;
    
    public AssetsManager(final Plugin plugin, final String locale) throws IOException {
        this.plugin = plugin;
        this.dataFolder = new File(plugin.getDataFolder(), "assets");
        this.locale = locale;
        if (!this.dataFolder.mkdirs() && !this.dataFolder.exists()) {
            throw new IllegalStateException("Failed to create directory!");
        }
        this.itemNames = new ItemNames();
    }
    
    public ItemNames getItemNames() {
        return this.itemNames;
    }
    
    public class ItemNames
    {
        private Map<String, String> translation;
        private Map<String, String> translationTabCompleterStyle;
        
        public ItemNames() throws IOException {
            if (!AssetsManager.this.locale.contains("_")) {
                AssetsManager.this.plugin.getLogger().log(Level.SEVERE, "Invalid locale syntax! Example: ru_ru, en_us. locale=" + AssetsManager.this.locale);
                throw new IllegalArgumentException("Invalid locale syntax! Example: ru_ru, en_us. locale=" + AssetsManager.this.locale);
            }
            try {
                this.downloadAndApply();
            }
            catch (final IOException e) {
                AssetsManager.this.plugin.getLogger().log(Level.SEVERE, "Failed to download lang!", e);
                new File(AssetsManager.this.dataFolder, AssetsManager.this.locale + ".json").delete();
                this.downloadAndApply();
            }
        }
        
        private void downloadAndApply() throws IOException {
            final File f = AssetsDownloader.downloadFrom("https://raw.githubusercontent.com/InventivetalentDev/minecraft-assets/" + Version.VERSION.getVer() + "/assets/minecraft/lang/" + AssetsManager.this.locale + ".json", new File(AssetsManager.this.dataFolder, AssetsManager.this.locale + ".json")).join();
            final CompoundTag compoundTag = NBTParser.parseAsCompoundTag(Files.readString(f.toPath(), StandardCharsets.UTF_8));
            if (this.clear(compoundTag)) {
                compoundTag.putString("_fixed_", "true");
                Files.writeString(f.toPath(), NBTToString.toString((NBT)compoundTag, NBTToStringStyle.JSON_STYLE_COMPACT), new OpenOption[0]);
            }
            compoundTag.remove("_fixed_");
            this.translation = new HashMap<String, String>(compoundTag.getTags().size());
            this.translationTabCompleterStyle = new HashMap<String, String>(compoundTag.getTags().size());
            for (final String s : compoundTag.getTags().keySet()) {
                this.translationTabCompleterStyle.put(s, compoundTag.getAsString(s).toLowerCase().replace(" ", "_"));
                this.translation.put(s, compoundTag.getAsString(s).toLowerCase());
            }
        }
        
        private boolean clear(final CompoundTag compoundTag) {
            if (compoundTag.has("_fixed_")) {
                return false;
            }
            boolean hasRemoved = false;
            for (final String s : (String[])compoundTag.getTags().keySet().toArray(new String[0])) {
                if (!s.startsWith("item.minecraft.") && !s.startsWith("block.minecraft.")) {
                    compoundTag.remove(s);
                    hasRemoved = true;
                }
                else if ((s.startsWith("block.minecraft.") && s.substring("block.minecraft.".length()).contains(".")) || (s.startsWith("item.minecraft.") && s.substring("item.minecraft.".length()).contains("."))) {
                    compoundTag.remove(s);
                    hasRemoved = true;
                }
            }
            if (hasRemoved) {
                for (String s : (String[])compoundTag.getTags().keySet().toArray(new String[0])) {
                    final String data = compoundTag.getAsString(s);
                    compoundTag.remove(s);
                    if (s.startsWith("block.minecraft.")) {
                        s = s.substring("block.minecraft.".length());
                    }
                    else {
                        s = s.substring("item.minecraft.".length());
                    }
                    compoundTag.putString(s, data);
                }
            }
            return hasRemoved;
        }
        
        public Map<String, String> getTranslation() {
            return this.translation;
        }
        
        public Map<String, String> getTranslationTabCompleterStyle() {
            return this.translationTabCompleterStyle;
        }
    }
}
