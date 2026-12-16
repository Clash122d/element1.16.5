// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.messenger.message.type;

import net.luckperms.api.messenger.message.Message;

public interface CustomMessage extends Message
{
    String getChannelId();
    
    String getPayload();
}
