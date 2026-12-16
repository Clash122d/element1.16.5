// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders;

import me.neznamy.tab.api.TabPlayer;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;

public abstract class PlayerPlaceholder extends Placeholder
{
    public Map<String, String> lastValue;
    public Set<String> forceUpdate;
    
    public PlayerPlaceholder(final String identifier, final int refresh) {
        super(identifier, refresh);
        this.lastValue = new HashMap<String, String>();
        this.forceUpdate = new HashSet<String>();
    }
    
    public boolean update(final TabPlayer p) {
        String newValue = this.get(p);
        if (newValue == null) {
            newValue = "";
        }
        if (newValue.equals(this.identifier) && !this.lastValue.containsKey(p.getName())) {
            this.lastValue.put(p.getName(), this.identifier);
        }
        if (!newValue.equals("ERROR") && !newValue.equals(this.identifier) && (!this.lastValue.containsKey(p.getName()) || !this.lastValue.get(p.getName()).equals(newValue))) {
            this.lastValue.put(p.getName(), newValue);
            return true;
        }
        if (this.forceUpdate.contains(p.getName())) {
            this.forceUpdate.remove(p.getName());
            return true;
        }
        return false;
    }
    
    @Override
    public String getLastValue(final TabPlayer p) {
        if (p == null) {
            return this.identifier;
        }
        if (!this.lastValue.containsKey(p.getName())) {
            this.update(p);
        }
        return this.lastValue.get(p.getName());
    }
    
    public abstract String get(final TabPlayer p0);
}
