// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.configuration;

import java.util.Map;
import me.main__.util.SerializationConfig.Property;
import org.bukkit.configuration.serialization.SerializableAs;
import me.main__.util.SerializationConfig.SerializationConfig;

@SerializableAs("MVSpawnSettings")
public class SpawnSettings extends SerializationConfig
{
    @Property
    private SubSpawnSettings animals;
    @Property
    private SubSpawnSettings monsters;
    
    public SpawnSettings() {
    }
    
    public SpawnSettings(final Map<String, Object> values) {
        super(values);
    }
    
    public void setDefaults() {
        this.animals = new SubSpawnSettings();
        this.monsters = new SubSpawnSettings();
    }
    
    public SubSpawnSettings getAnimalSettings() {
        return this.animals;
    }
    
    public SubSpawnSettings getMonsterSettings() {
        return this.monsters;
    }
}
