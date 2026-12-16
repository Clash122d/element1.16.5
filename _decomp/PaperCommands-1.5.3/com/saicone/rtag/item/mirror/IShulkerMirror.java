// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item.mirror;

import com.saicone.rtag.util.ServerInstance;
import com.saicone.rtag.item.ItemTagStream;
import org.jetbrains.annotations.ApiStatus;

@Deprecated
@ApiStatus.ScheduledForRemoval(inVersion = "1.6.0")
public class IShulkerMirror extends IContainerMirror
{
    @Deprecated
    public IShulkerMirror(final ItemTagStream stream) {
        super(stream, ServerInstance.VERSION >= 20.04f);
    }
    
    @Deprecated
    public void processTag(final Object tag, final float from, final float to) {
        this.processComponents(tag, from, to);
    }
}
