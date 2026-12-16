// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpromo.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.Component;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class PromosConfiguration
{
    private Map<String, PromoConfiguration> promos;
    
    @Generated
    public PromosConfiguration() {
        this.promos = Map.of("aang", new PromoConfiguration(true, 0.1, List.of("eco give {PLAYER} 100", "elementgrant giverandom {PLAYER} 300000"), 1, 300L, new ComponentWrapper((Component)Component.text("\u041f\u0440\u043e\u043c\u043e\u043a\u043e\u0434 aang \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0430\u043a\u0442\u0438\u0432\u0438\u0440\u043e\u0432\u0430\u043d!"))));
    }
    
    @Generated
    public Map<String, PromoConfiguration> getPromos() {
        return this.promos;
    }
    
    @Generated
    public void setPromos(final Map<String, PromoConfiguration> promos) {
        this.promos = promos;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PromosConfiguration)) {
            return false;
        }
        final PromosConfiguration other = (PromosConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$promos = this.getPromos();
        final Object other$promos = other.getPromos();
        if (this$promos == null) {
            if (other$promos == null) {
                return true;
            }
        }
        else if (this$promos.equals(other$promos)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PromosConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $promos = this.getPromos();
        result = result * 59 + (($promos == null) ? 43 : $promos.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "PromosConfiguration(promos=" + String.valueOf(this.getPromos());
    }
}
