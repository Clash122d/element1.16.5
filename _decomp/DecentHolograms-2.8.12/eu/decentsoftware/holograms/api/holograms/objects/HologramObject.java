// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.holograms.objects;

import lombok.Generated;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.Bukkit;
import java.util.List;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import org.bukkit.entity.Player;
import java.util.concurrent.ConcurrentHashMap;
import lombok.NonNull;
import org.bukkit.Location;
import java.util.UUID;
import java.util.Set;
import eu.decentsoftware.holograms.api.holograms.DisableCause;

public abstract class HologramObject extends FlagHolder
{
    protected boolean enabled;
    protected DisableCause cause;
    protected final Set<UUID> viewers;
    protected Location location;
    protected String permission;
    protected float facing;
    
    protected HologramObject(@NonNull final Location location) {
        this.enabled = true;
        this.cause = DisableCause.NONE;
        this.viewers = (Set<UUID>)ConcurrentHashMap.newKeySet();
        this.permission = null;
        this.facing = 0.0f;
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        (this.location = location).setPitch(0.0f);
    }
    
    public void destroy() {
        this.disable();
    }
    
    public void delete() {
        this.destroy();
    }
    
    public boolean isDisabled() {
        return !this.enabled;
    }
    
    public void enable() {
        this.cause = DisableCause.NONE;
        this.enabled = true;
    }
    
    public void disable() {
        this.disable(DisableCause.API);
    }
    
    public void disable(@NonNull final DisableCause cause) {
        if (cause == null) {
            throw new NullPointerException("cause is marked non-null but is null");
        }
        if (cause == DisableCause.NONE) {
            throw new IllegalArgumentException("Cannot use DisableCause NONE while disabling Hologram!");
        }
        this.cause = cause;
        this.enabled = false;
    }
    
    @NonNull
    public DisableCause getDisableCause() {
        return this.cause;
    }
    
    public boolean canShow(final Player player) {
        return this.permission == null || this.permission.trim().isEmpty() || (player != null && player.hasPermission(this.permission));
    }
    
    public void setFacing(final float facing) {
        this.facing = facing;
        this.location.setYaw(facing);
    }
    
    public void setLocation(@NonNull final Location location) {
        if (location == null) {
            throw new NullPointerException("location is marked non-null but is null");
        }
        (this.location = location).setYaw(this.facing);
        this.location.setPitch(0.0f);
    }
    
    @NonNull
    public Set<UUID> getViewers() {
        return (Set<UUID>)ImmutableSet.copyOf((Collection)this.viewers);
    }
    
    @NonNull
    public List<Player> getViewerPlayers() {
        return this.getViewers().stream().map((Function<? super Object, ?>)Bukkit::getPlayer).filter(player -> player != null && player.isOnline()).collect((Collector<? super Object, ?, List<Player>>)Collectors.toList());
    }
    
    public boolean isVisible(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        return this.viewers.contains(player.getUniqueId());
    }
    
    @Generated
    public boolean isEnabled() {
        return this.enabled;
    }
    
    @Generated
    public DisableCause getCause() {
        return this.cause;
    }
    
    @Generated
    public Location getLocation() {
        return this.location;
    }
    
    @Generated
    public String getPermission() {
        return this.permission;
    }
    
    @Generated
    public float getFacing() {
        return this.facing;
    }
    
    @Generated
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    @Generated
    public void setCause(final DisableCause cause) {
        this.cause = cause;
    }
    
    @Generated
    public void setPermission(final String permission) {
        this.permission = permission;
    }
}
