// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.event;

import org.jetbrains.annotations.Nullable;

public interface Validatable
{
    boolean isValid();
    
    void setValid(final boolean flag);
    
    @Nullable
    String getReason();
    
    void setReason(final String msg);
}
