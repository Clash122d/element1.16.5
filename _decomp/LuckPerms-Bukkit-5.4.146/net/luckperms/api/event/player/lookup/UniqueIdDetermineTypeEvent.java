// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.player.lookup;

import java.util.Objects;
import net.luckperms.api.event.util.Param;
import java.util.UUID;
import net.luckperms.api.event.type.ResultEvent;
import net.luckperms.api.event.LuckPermsEvent;

public interface UniqueIdDetermineTypeEvent extends LuckPermsEvent, ResultEvent<String>
{
    public static final String TYPE_AUTHENTICATED = "authenticated";
    public static final String TYPE_UNAUTHENTICATED = "unauthenticated";
    public static final String TYPE_NPC = "npc";
    public static final String TYPE_UNKNOWN = "unknown";
    
    @Param(0)
    UUID getUniqueId();
    
    default String getType() {
        return this.result().get();
    }
    
    default void setType(final String type) {
        Objects.requireNonNull(type, "type");
        this.result().set(type);
    }
}
