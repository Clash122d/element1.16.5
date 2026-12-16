// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.user;

import net.william278.husksync.libraries.annotations.NotNull;
import java.util.UUID;

public class User
{
    private final UUID uuid;
    private final String username;
    
    public User(@NotNull final UUID uuid, @NotNull final String username) {
        this.username = username;
        this.uuid = uuid;
    }
    
    @NotNull
    public UUID getUuid() {
        return this.uuid;
    }
    
    @NotNull
    public String getUsername() {
        return this.username;
    }
    
    @Override
    public boolean equals(final Object object) {
        if (object instanceof final User other) {
            return this.getUuid().equals(other.getUuid());
        }
        return super.equals(object);
    }
}
