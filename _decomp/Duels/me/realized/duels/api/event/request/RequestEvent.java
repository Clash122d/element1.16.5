// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.request;

import java.util.Objects;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.request.Request;
import org.bukkit.entity.Player;
import me.realized.duels.api.event.SourcedEvent;

public abstract class RequestEvent extends SourcedEvent
{
    private final Player source;
    private final Player target;
    private final Request request;
    
    RequestEvent(@NotNull final Player source, @NotNull final Player target, @NotNull final Request request) {
        super((CommandSender)source);
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        Objects.requireNonNull(request, "request");
        this.source = source;
        this.target = target;
        this.request = request;
    }
    
    @NotNull
    public Player getSource() {
        return this.source;
    }
    
    @NotNull
    public Player getTarget() {
        return this.target;
    }
    
    @NotNull
    public Request getRequest() {
        return this.request;
    }
}
