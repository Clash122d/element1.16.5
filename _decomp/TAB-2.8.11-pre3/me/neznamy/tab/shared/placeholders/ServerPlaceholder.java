// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders;

import me.neznamy.tab.api.TabPlayer;

public abstract class ServerPlaceholder extends Placeholder
{
    private String lastValue;
    
    public ServerPlaceholder(final String identifier, final int refresh) {
        super(identifier, refresh);
    }
    
    public boolean update() {
        String newValue = this.get();
        if (newValue == null) {
            newValue = "";
        }
        if (newValue.equals(this.identifier) && this.lastValue == null) {
            this.lastValue = this.identifier;
        }
        if (!newValue.equals("ERROR") && !newValue.equals(this.identifier) && (this.lastValue == null || !this.lastValue.equals(newValue))) {
            this.lastValue = newValue;
            return true;
        }
        return false;
    }
    
    @Override
    public String getLastValue(final TabPlayer p) {
        if (this.lastValue == null) {
            this.update();
        }
        return this.lastValue;
    }
    
    public abstract String get();
}
