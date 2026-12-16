// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.api.event.kit;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.bukkit.command.CommandSender;
import me.realized.duels.api.kit.Kit;
import me.realized.duels.api.event.SourcedEvent;

public abstract class KitEvent extends SourcedEvent
{
    private final Kit kit;
    
    KitEvent(@Nullable final CommandSender source, @NotNull final Kit kit) {
        super(source);
        Objects.requireNonNull(kit, "kit");
        this.kit = kit;
    }
    
    @NotNull
    public Kit getKit() {
        return this.kit;
    }
}
