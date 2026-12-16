// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.exception;

public class DuplicateRedstoneClockObjectException extends Exception
{
    private static final long serialVersionUID = 3251215030910170782L;
    
    public DuplicateRedstoneClockObjectException(final String message) {
        super(message);
    }
    
    public DuplicateRedstoneClockObjectException(final Throwable cause) {
        super(cause);
    }
    
    public DuplicateRedstoneClockObjectException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
