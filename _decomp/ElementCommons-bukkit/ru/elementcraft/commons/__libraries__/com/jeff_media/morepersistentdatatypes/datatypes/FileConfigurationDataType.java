// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes;

import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.persistence.PersistentDataAdapterContext;
import org.jetbrains.annotations.NotNull;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.persistence.PersistentDataType;

public class FileConfigurationDataType implements PersistentDataType<String, FileConfiguration>
{
    @NotNull
    public Class<String> getPrimitiveType() {
        return String.class;
    }
    
    @NotNull
    public Class<FileConfiguration> getComplexType() {
        return FileConfiguration.class;
    }
    
    @NotNull
    public String toPrimitive(@NotNull final FileConfiguration fileConfiguration, @NotNull final PersistentDataAdapterContext persistentDataAdapterContext) {
        return fileConfiguration.saveToString();
    }
    
    @NotNull
    public FileConfiguration fromPrimitive(@NotNull final String s, @NotNull final PersistentDataAdapterContext persistentDataAdapterContext) {
        try {
            final YamlConfiguration yaml = new YamlConfiguration();
            yaml.loadFromString(s);
            return (FileConfiguration)yaml;
        }
        catch (final InvalidConfigurationException e) {
            e.printStackTrace();
            return (FileConfiguration)new YamlConfiguration();
        }
    }
}
