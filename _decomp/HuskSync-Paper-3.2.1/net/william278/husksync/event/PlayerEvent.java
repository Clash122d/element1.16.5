// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.event;

import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.user.OnlineUser;

public interface PlayerEvent extends Event
{
    @NotNull
    OnlineUser getUser();
}
