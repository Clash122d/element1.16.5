// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.layout;

import me.neznamy.tab.api.TabPlayer;

public class FixedSlot
{
    private int slot;
    private String text;
    private String skin;
    
    public FixedSlot(final int slot, final String text, final String skin) {
        this.slot = slot;
        this.text = text;
        this.skin = skin;
    }
    
    public void onJoin(final TabPlayer p) {
        p.setProperty("SLOT-" + this.slot, this.text);
    }
    
    public int getSlot() {
        return this.slot;
    }
    
    public String getText(final TabPlayer viewer) {
        return viewer.getProperty("SLOT-" + this.slot).get();
    }
    
    public String getSkin() {
        return this.skin;
    }
}
