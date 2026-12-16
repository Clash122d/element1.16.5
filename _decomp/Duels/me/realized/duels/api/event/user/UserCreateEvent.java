// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.user;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.user.User;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Event;

public class UserCreateEvent extends Event
{
    private static final HandlerList handlers;
    private final User user;
    
    public UserCreateEvent(@NotNull final User user) {
        Objects.requireNonNull(user, "user");
        this.user = user;
    }
    
    public static HandlerList getHandlerList() {
        return UserCreateEvent.handlers;
    }
    
    @NotNull
    public User getUser() {
        return this.user;
    }
    
    public HandlerList getHandlers() {
        return UserCreateEvent.handlers;
    }
    
    static {
        handlers = new HandlerList();
    }
}
