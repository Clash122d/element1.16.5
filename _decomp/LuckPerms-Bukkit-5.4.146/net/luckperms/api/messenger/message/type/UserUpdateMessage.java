// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.messenger.message.type;

import java.util.UUID;
import net.luckperms.api.messenger.message.Message;

public interface UserUpdateMessage extends Message
{
    UUID getUserUniqueId();
}
