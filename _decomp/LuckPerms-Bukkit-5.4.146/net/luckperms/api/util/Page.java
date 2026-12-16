// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.util;

import java.util.List;

public interface Page<T>
{
    List<T> entries();
    
    int overallSize();
}
