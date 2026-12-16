// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.user;

import net.luckperms.api.event.util.Param;
import net.luckperms.api.model.user.User;
import net.luckperms.api.event.type.Cancellable;
import net.luckperms.api.event.LuckPermsEvent;

public interface UserUnloadEvent extends LuckPermsEvent, Cancellable
{
    @Param(0)
    User getUser();
}
