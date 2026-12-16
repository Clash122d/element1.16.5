// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.messenger.message.type;

import net.luckperms.api.actionlog.Action;
import net.luckperms.api.messenger.message.Message;

public interface ActionLogMessage extends Message
{
    Action getAction();
}
