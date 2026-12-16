// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.type;

import net.luckperms.api.event.util.Param;
import net.luckperms.api.event.source.Source;

public interface Sourced
{
    @Param(-1)
    Source getSource();
}
