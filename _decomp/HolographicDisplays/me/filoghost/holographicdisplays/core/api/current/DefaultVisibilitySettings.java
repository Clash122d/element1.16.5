// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.current;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import me.filoghost.holographicdisplays.api.hologram.VisibilitySettings;

public class DefaultVisibilitySettings implements VisibilitySettings
{
    private final AtomicInteger version;
    private Visibility globalVisibility;
    private Map<UUID, Visibility> individualVisibilities;
    
    public DefaultVisibilitySettings() {
        this.version = new AtomicInteger();
        this.globalVisibility = Visibility.VISIBLE;
    }
    
    @NotNull
    @Override
    public Visibility getGlobalVisibility() {
        return this.globalVisibility;
    }
    
    @Override
    public void setGlobalVisibility(@NotNull final Visibility visibility) {
        if (this.globalVisibility == visibility) {
            return;
        }
        this.globalVisibility = visibility;
        this.version.incrementAndGet();
    }
    
    @Override
    public void setIndividualVisibility(@NotNull final Player player, @NotNull final Visibility visibility) {
        if (this.individualVisibilities == null) {
            this.individualVisibilities = new ConcurrentHashMap<UUID, Visibility>();
        }
        final Visibility previousVisibility = this.individualVisibilities.put(player.getUniqueId(), visibility);
        if (visibility != previousVisibility) {
            this.version.incrementAndGet();
        }
    }
    
    @Override
    public boolean isVisibleTo(@NotNull final Player player) {
        Preconditions.notNull(player, "player");
        return this.getVisibility(player) == Visibility.VISIBLE;
    }
    
    private Visibility getVisibility(final Player player) {
        if (this.individualVisibilities != null) {
            final Visibility visibility = this.individualVisibilities.get(player.getUniqueId());
            if (visibility != null) {
                return visibility;
            }
        }
        return this.globalVisibility;
    }
    
    @Override
    public void removeIndividualVisibility(@NotNull final Player player) {
        Preconditions.notNull(player, "player");
        if (this.individualVisibilities == null) {
            return;
        }
        final Visibility previousVisibility = this.individualVisibilities.remove(player.getUniqueId());
        if (previousVisibility != null) {
            this.version.incrementAndGet();
        }
    }
    
    @Override
    public void clearIndividualVisibilities() {
        if (this.individualVisibilities == null || this.individualVisibilities.isEmpty()) {
            return;
        }
        this.individualVisibilities.clear();
        this.version.incrementAndGet();
    }
    
    public int getVersion() {
        return this.version.get();
    }
    
    @Override
    public String toString() {
        return "VisibilitySettings{globalVisibility=" + this.globalVisibility + ", individualVisibilities=" + this.individualVisibilities + "}";
    }
}
