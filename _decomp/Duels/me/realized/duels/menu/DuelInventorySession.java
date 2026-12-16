// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.menu;

import lombok.Generated;
import me.realized.duels.setting.Settings;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;

public class DuelInventorySession extends InventorySessionImpl
{
    private final Settings settings;
    private boolean firstlyKit;
    
    @Generated
    public DuelInventorySession(final Settings settings) {
        this.firstlyKit = false;
        this.settings = settings;
    }
    
    @Generated
    public Settings getSettings() {
        return this.settings;
    }
    
    @Generated
    public boolean isFirstlyKit() {
        return this.firstlyKit;
    }
    
    @Generated
    public void setFirstlyKit(final boolean firstlyKit) {
        this.firstlyKit = firstlyKit;
    }
}
