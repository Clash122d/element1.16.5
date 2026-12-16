// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.data;

import java.util.Iterator;
import be.dieterblancke.configuration.api.ISection;
import java.util.List;

public class WorldEventData extends EventData
{
    private boolean shouldFilterWorlds;
    private boolean whitelistMode;
    private List<String> worldNames;
    
    public WorldEventData(final EventType type) {
        super(type);
        this.shouldFilterWorlds = false;
    }
    
    public void fromSection(final ISection worldSection, final ISection section) {
        super.fromSection(section);
        if (worldSection.exists("worlds")) {
            final ISection worlds = worldSection.getSection("worlds");
            this.shouldFilterWorlds = true;
            this.whitelistMode = worlds.getString("mode").equalsIgnoreCase("whitelist");
            this.worldNames = worlds.getStringList("list");
        }
    }
    
    public boolean ckeckWorld(final String world) {
        if (!this.shouldFilterWorlds) {
            return false;
        }
        if (this.whitelistMode) {
            for (final String worldName : this.worldNames) {
                if (world.equalsIgnoreCase(worldName)) {
                    return false;
                }
            }
            return true;
        }
        for (final String worldName : this.worldNames) {
            if (world.equalsIgnoreCase(worldName)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isShouldFilterWorlds() {
        return this.shouldFilterWorlds;
    }
    
    public boolean isWhitelistMode() {
        return this.whitelistMode;
    }
    
    public List<String> getWorldNames() {
        return this.worldNames;
    }
    
    public void setShouldFilterWorlds(final boolean shouldFilterWorlds) {
        this.shouldFilterWorlds = shouldFilterWorlds;
    }
    
    public void setWhitelistMode(final boolean whitelistMode) {
        this.whitelistMode = whitelistMode;
    }
    
    public void setWorldNames(final List<String> worldNames) {
        this.worldNames = worldNames;
    }
    
    @Override
    public String toString() {
        return "WorldEventData(shouldFilterWorlds=" + this.isShouldFilterWorlds() + ", whitelistMode=" + this.isWhitelistMode() + ", worldNames=" + this.getWorldNames();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WorldEventData)) {
            return false;
        }
        final WorldEventData other = (WorldEventData)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        if (this.isShouldFilterWorlds() != other.isShouldFilterWorlds()) {
            return false;
        }
        if (this.isWhitelistMode() != other.isWhitelistMode()) {
            return false;
        }
        final Object this$worldNames = this.getWorldNames();
        final Object other$worldNames = other.getWorldNames();
        if (this$worldNames == null) {
            if (other$worldNames == null) {
                return true;
            }
        }
        else if (this$worldNames.equals(other$worldNames)) {
            return true;
        }
        return false;
    }
    
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof WorldEventData;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = result * 59 + (this.isShouldFilterWorlds() ? 79 : 97);
        result = result * 59 + (this.isWhitelistMode() ? 79 : 97);
        final Object $worldNames = this.getWorldNames();
        result = result * 59 + (($worldNames == null) ? 43 : $worldNames.hashCode());
        return result;
    }
}
