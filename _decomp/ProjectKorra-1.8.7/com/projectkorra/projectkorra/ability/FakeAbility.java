// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import lombok.Generated;
import org.bukkit.Location;
import com.projectkorra.projectkorra.Element;

public class FakeAbility extends CoreAbility
{
    final String name;
    final Element element;
    
    @Override
    public void progress() {
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public boolean isIgniteAbility() {
        return false;
    }
    
    @Override
    public boolean isExplosiveAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public Element getElement() {
        return this.element;
    }
    
    @Override
    public Location getLocation() {
        return null;
    }
    
    @Generated
    public FakeAbility(final String name, final Element element) {
        this.name = name;
        this.element = element;
    }
}
