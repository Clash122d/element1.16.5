// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.user;

import net.luckperms.api.event.util.Param;
import net.luckperms.api.model.user.User;
import net.luckperms.api.event.LuckPermsEvent;

public interface UserLoadEvent extends LuckPermsEvent
{
    @Param(0)
    User getUser();
}
