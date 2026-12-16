// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders;

import me.neznamy.tab.api.TabPlayer;
import java.util.HashMap;
import java.util.Map;

public abstract class RelationalPlaceholder extends Placeholder
{
    public Map<String, String> lastValue;
    
    public RelationalPlaceholder(final String identifier, final int refresh) {
        super(identifier, refresh);
        this.lastValue = new HashMap<String, String>();
        if (!identifier.startsWith("%rel_")) {
            throw new IllegalArgumentException("Relational placeholder identifiers must start with \"rel_\"");
        }
    }
    
    public synchronized boolean update(final TabPlayer viewer, final TabPlayer target) {
        final String mapKey = viewer.getName() + "-" + target.getName();
        final String newValue = this.get(viewer, target);
        if (!this.lastValue.containsKey(mapKey) || !this.lastValue.get(mapKey).equals(newValue)) {
            this.lastValue.put(mapKey, newValue);
            return true;
        }
        return false;
    }
    
    public String getLastValue(final TabPlayer viewer, final TabPlayer target) {
        if (!this.lastValue.containsKey(viewer.getName() + "-" + target.getName())) {
            this.update(viewer, target);
        }
        return this.lastValue.get(viewer.getName() + "-" + target.getName());
    }
    
    @Override
    public String getLastValue(final TabPlayer p) {
        throw new IllegalStateException("Not supported for relational placeholders");
    }
    
    public abstract String get(final TabPlayer p0, final TabPlayer p1);
}
