// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.extension;

import net.luckperms.api.event.util.Param;
import net.luckperms.api.extension.Extension;
import net.luckperms.api.event.LuckPermsEvent;

public interface ExtensionLoadEvent extends LuckPermsEvent
{
    @Param(0)
    Extension getExtension();
}
