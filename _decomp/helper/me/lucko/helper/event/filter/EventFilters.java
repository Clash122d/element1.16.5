// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.filter;

import org.bukkit.event.player.PlayerEvent;
import me.lucko.helper.metadata.Metadata;
import org.bukkit.event.entity.EntityEvent;
import me.lucko.helper.metadata.MetadataKey;
import javax.annotation.Nonnull;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.Cancellable;
import java.util.function.Predicate;

public final class EventFilters
{
    private static final Predicate<? extends Cancellable> IGNORE_CANCELLED;
    private static final Predicate<? extends Cancellable> IGNORE_UNCANCELLED;
    private static final Predicate<? extends PlayerLoginEvent> IGNORE_DISALLOWED_LOGIN;
    private static final Predicate<? extends AsyncPlayerPreLoginEvent> IGNORE_DISALLOWED_PRE_LOGIN;
    private static final Predicate<? extends PlayerMoveEvent> IGNORE_SAME_BLOCK;
    private static final Predicate<? extends PlayerMoveEvent> IGNORE_SAME_BLOCK_AND_Y;
    private static final Predicate<? extends PlayerMoveEvent> IGNORE_SAME_CHUNK;
    
    @Nonnull
    public static <T extends Cancellable> Predicate<T> ignoreCancelled() {
        return (Predicate<T>)EventFilters.IGNORE_CANCELLED;
    }
    
    @Nonnull
    public static <T extends Cancellable> Predicate<T> ignoreNotCancelled() {
        return (Predicate<T>)EventFilters.IGNORE_UNCANCELLED;
    }
    
    @Nonnull
    public static <T extends PlayerLoginEvent> Predicate<T> ignoreDisallowedLogin() {
        return (Predicate<T>)EventFilters.IGNORE_DISALLOWED_LOGIN;
    }
    
    @Nonnull
    public static <T extends AsyncPlayerPreLoginEvent> Predicate<T> ignoreDisallowedPreLogin() {
        return (Predicate<T>)EventFilters.IGNORE_DISALLOWED_PRE_LOGIN;
    }
    
    @Nonnull
    public static <T extends PlayerMoveEvent> Predicate<T> ignoreSameBlock() {
        return (Predicate<T>)EventFilters.IGNORE_SAME_BLOCK;
    }
    
    @Nonnull
    public static <T extends PlayerMoveEvent> Predicate<T> ignoreSameBlockAndY() {
        return (Predicate<T>)EventFilters.IGNORE_SAME_BLOCK_AND_Y;
    }
    
    @Nonnull
    public static <T extends PlayerMoveEvent> Predicate<T> ignoreSameChunk() {
        return (Predicate<T>)EventFilters.IGNORE_SAME_CHUNK;
    }
    
    @Nonnull
    public static <T extends EntityEvent> Predicate<T> entityHasMetadata(final MetadataKey<?> key) {
        return e -> Metadata.provideForEntity(e.getEntity()).has(key);
    }
    
    @Nonnull
    public static <T extends PlayerEvent> Predicate<T> playerHasMetadata(final MetadataKey<?> key) {
        return e -> Metadata.provideForPlayer(e.getPlayer()).has(key);
    }
    
    @Nonnull
    public static <T extends PlayerEvent> Predicate<T> playerHasPermission(final String permission) {
        return e -> e.getPlayer().hasPermission(permission);
    }
    
    private EventFilters() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        IGNORE_CANCELLED = (e -> !e.isCancelled());
        IGNORE_UNCANCELLED = Cancellable::isCancelled;
        IGNORE_DISALLOWED_LOGIN = (e -> e.getResult() == PlayerLoginEvent.Result.ALLOWED);
        IGNORE_DISALLOWED_PRE_LOGIN = (e -> e.getLoginResult() == AsyncPlayerPreLoginEvent.Result.ALLOWED);
        IGNORE_SAME_BLOCK = (e -> e.getFrom().getBlockX() != e.getTo().getBlockX() || e.getFrom().getBlockZ() != e.getTo().getBlockZ() || e.getFrom().getBlockY() != e.getTo().getBlockY() || !e.getFrom().getWorld().equals(e.getTo().getWorld()));
        IGNORE_SAME_BLOCK_AND_Y = (e -> e.getFrom().getBlockX() != e.getTo().getBlockX() || e.getFrom().getBlockZ() != e.getTo().getBlockZ() || !e.getFrom().getWorld().equals(e.getTo().getWorld()));
        IGNORE_SAME_CHUNK = (e -> e.getFrom().getBlockX() >> 4 != e.getTo().getBlockX() >> 4 || e.getFrom().getBlockZ() >> 4 != e.getTo().getBlockZ() >> 4 || !e.getFrom().getWorld().equals(e.getTo().getWorld()));
    }
}
