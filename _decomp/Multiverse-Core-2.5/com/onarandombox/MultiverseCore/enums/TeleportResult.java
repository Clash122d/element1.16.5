// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.enums;

public enum TeleportResult
{
    FAIL_PERMISSION("FAIL_PERMISSION", 0), 
    FAIL_UNSAFE("FAIL_UNSAFE", 1), 
    FAIL_TOO_POOR("FAIL_TOO_POOR", 2), 
    FAIL_INVALID("FAIL_INVALID", 3), 
    FAIL_OTHER("FAIL_OTHER", 4), 
    SUCCESS("SUCCESS", 5);
    
    private TeleportResult(final String name, final int ordinal) {
    }
}
