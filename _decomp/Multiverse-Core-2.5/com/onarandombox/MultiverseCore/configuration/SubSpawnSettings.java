// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.configuration;

import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import me.main__.util.SerializationConfig.Property;
import org.bukkit.configuration.serialization.SerializableAs;
import me.main__.util.SerializationConfig.SerializationConfig;

@SerializableAs("MVSpawnSubSettings")
public class SubSpawnSettings extends SerializationConfig
{
    @Property
    private boolean spawn;
    @Property
    private int spawnrate;
    @Property
    private List<String> exceptions;
    
    public SubSpawnSettings() {
    }
    
    public SubSpawnSettings(final Map<String, Object> values) {
        super(values);
    }
    
    public void setDefaults() {
        this.spawn = true;
        this.exceptions = new ArrayList<String>();
        this.spawnrate = -1;
    }
    
    public boolean doSpawn() {
        return this.spawn;
    }
    
    public void setSpawn(final boolean spawn) {
        this.spawn = spawn;
    }
    
    public List<String> getExceptions() {
        return this.exceptions;
    }
    
    public void setSpawnRate(final int rate) {
        this.spawnrate = rate;
    }
    
    public int getSpawnRate() {
        return this.spawnrate;
    }
}
