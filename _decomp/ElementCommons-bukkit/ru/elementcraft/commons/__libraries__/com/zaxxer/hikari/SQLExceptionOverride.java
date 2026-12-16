// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.zaxxer.hikari;

import java.sql.SQLException;

public interface SQLExceptionOverride
{
    default Override adjudicate(final SQLException sqlException) {
        return Override.CONTINUE_EVICT;
    }
    
    public enum Override
    {
        CONTINUE_EVICT, 
        DO_NOT_EVICT, 
        MUST_EVICT;
    }
}
