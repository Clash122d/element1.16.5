// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.configuration;

import lombok.Generated;
import java.util.Optional;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta.Setting;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class ModelsCooldown
{
    @Setting("models-cooldown")
    private Map<String, Integer> models;
    
    public ModelsCooldown() {
        this.models = new HashMap<String, Integer>();
    }
    
    public Optional<Integer> get(final String key) {
        if (key == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.models.get(key.toLowerCase()));
    }
    
    @Generated
    public Map<String, Integer> getModels() {
        return this.models;
    }
}
