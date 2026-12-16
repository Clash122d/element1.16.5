// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.configuration.objects;

import lombok.Generated;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta.Setting;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class BindingConfig
{
    @Setting("color")
    private String color;
    @Setting("name")
    private String name;
    @Setting("abilities")
    private List<String> abilities;
    @Setting("models")
    private Map<String, String> models;
    
    public String getAbilityModel() {
        return this.models.get("ability");
    }
    
    @Generated
    public String getColor() {
        return this.color;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public List<String> getAbilities() {
        return this.abilities;
    }
    
    @Generated
    public Map<String, String> getModels() {
        return this.models;
    }
    
    @Generated
    public BindingConfig(final String color, final String name, final List<String> abilities, final Map<String, String> models) {
        this.color = color;
        this.name = name;
        this.abilities = abilities;
        this.models = models;
    }
    
    @Generated
    public BindingConfig() {
    }
}
