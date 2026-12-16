// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.api.event;

import java.util.Objects;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.api.event.SkinApplyEvent;

public class SkinApplyEventImpl implements SkinApplyEvent
{
    @Nullable
    private final Object player;
    private SkinProperty property;
    private boolean cancelled;
    
    public SkinApplyEventImpl(@Nullable final Object player, final SkinProperty property) {
        this.player = player;
        this.property = property;
    }
    
    @Override
    public <P> P getPlayer(final Class<P> playerClass) {
        return playerClass.cast(this.player);
    }
    
    @Override
    public void setProperty(final SkinProperty property) {
        Objects.requireNonNull(property, "property");
        this.property = property;
    }
    
    @Nullable
    public Object getPlayer() {
        return this.player;
    }
    
    @Override
    public SkinProperty getProperty() {
        return this.property;
    }
    
    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Override
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
}
