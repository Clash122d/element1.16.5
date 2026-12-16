// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.v2;

import org.bukkit.entity.Player;
import me.filoghost.holographicdisplays.api.hologram.VisibilitySettings;
import com.gmail.filoghost.holographicdisplays.api.VisibilityManager;

class V2VisibilityManager implements VisibilityManager
{
    private final VisibilitySettings v3VisibilitySettings;
    
    V2VisibilityManager(final VisibilitySettings visibilitySettings) {
        this.v3VisibilitySettings = visibilitySettings;
    }
    
    @Override
    public boolean isVisibleByDefault() {
        return this.v3VisibilitySettings.getGlobalVisibility() == VisibilitySettings.Visibility.VISIBLE;
    }
    
    @Override
    public void setVisibleByDefault(final boolean visibleByDefault) {
        this.v3VisibilitySettings.setGlobalVisibility(visibleByDefault ? VisibilitySettings.Visibility.VISIBLE : VisibilitySettings.Visibility.HIDDEN);
    }
    
    @Override
    public void showTo(final Player player) {
        this.v3VisibilitySettings.setIndividualVisibility(player, VisibilitySettings.Visibility.VISIBLE);
    }
    
    @Override
    public void hideTo(final Player player) {
        this.v3VisibilitySettings.setIndividualVisibility(player, VisibilitySettings.Visibility.HIDDEN);
    }
    
    @Override
    public boolean isVisibleTo(final Player player) {
        return this.v3VisibilitySettings.isVisibleTo(player);
    }
    
    @Override
    public void resetVisibility(final Player player) {
        this.v3VisibilitySettings.removeIndividualVisibility(player);
    }
    
    @Override
    public void resetVisibilityAll() {
        this.v3VisibilitySettings.clearIndividualVisibilities();
    }
}
