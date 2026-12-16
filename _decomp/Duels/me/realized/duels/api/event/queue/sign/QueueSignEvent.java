// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.queue.sign;

import java.util.Objects;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.api.queue.sign.QueueSign;
import org.bukkit.entity.Player;
import me.realized.duels.api.event.SourcedEvent;

public abstract class QueueSignEvent extends SourcedEvent
{
    private final Player source;
    private final QueueSign queueSign;
    
    QueueSignEvent(@NotNull final Player source, @NotNull final QueueSign queueSign) {
        super((CommandSender)source);
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(queueSign, "queueSign");
        this.source = source;
        this.queueSign = queueSign;
    }
    
    @NotNull
    public Player getSource() {
        return this.source;
    }
    
    @NotNull
    public QueueSign getQueueSign() {
        return this.queueSign;
    }
}
