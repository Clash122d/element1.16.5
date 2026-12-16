// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.database;

import lombok.Generated;

public final class PlayerSection
{
    private final String name;
    private final int value;
    
    @Generated
    public PlayerSection(final String name, final int value) {
        this.name = name;
        this.value = value;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public int getValue() {
        return this.value;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerSection)) {
            return false;
        }
        final PlayerSection other = (PlayerSection)o;
        if (this.getValue() != other.getValue()) {
            return false;
        }
        final Object this$name = this.getName();
        final Object other$name = other.getName();
        if (this$name == null) {
            if (other$name == null) {
                return true;
            }
        }
        else if (this$name.equals(other$name)) {
            return true;
        }
        return false;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getValue();
        final Object $name = this.getName();
        result = result * 59 + (($name == null) ? 43 : $name.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "PlayerSection(name=" + this.getName() + ", value=" + this.getValue();
    }
}
