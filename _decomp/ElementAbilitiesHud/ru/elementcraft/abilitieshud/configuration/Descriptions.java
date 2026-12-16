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
public class Descriptions
{
    @Setting("descriptions")
    private Map<String, String> bindings;
    
    public Descriptions() {
        this.bindings = new HashMap<String, String>();
    }
    
    public Optional<String> get(final String key) {
        return Optional.ofNullable(this.bindings.get(key));
    }
    
    @Generated
    public Map<String, String> getBindings() {
        return this.bindings;
    }
}
