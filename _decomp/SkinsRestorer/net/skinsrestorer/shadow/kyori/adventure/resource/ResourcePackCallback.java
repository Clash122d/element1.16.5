// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.resource;

import net.skinsrestorer.shadow.kyori.adventure.audience.Audience;
import java.util.UUID;
import java.util.function.BiConsumer;
import net.skinsrestorer.shadow.jbannotations.NotNull;

@FunctionalInterface
public interface ResourcePackCallback
{
    @NotNull
    default ResourcePackCallback noOp() {
        return ResourcePackCallbacks.NO_OP;
    }
    
    @NotNull
    default ResourcePackCallback onTerminal(@NotNull final BiConsumer<UUID, Audience> success, @NotNull final BiConsumer<UUID, Audience> failure) {
        return (uuid, status, audience) -> {
            if (status == ResourcePackStatus.SUCCESSFULLY_LOADED) {
                success.accept(uuid, audience);
            }
            else if (!status.intermediate()) {
                failure.accept(uuid, audience);
            }
        };
    }
    
    void packEventReceived(@NotNull final UUID uuid, @NotNull final ResourcePackStatus status, @NotNull final Audience audience);
}
