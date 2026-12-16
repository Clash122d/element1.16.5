// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

abstract class TimeFormatter
{
    int digits;
    
    TimeFormatter() {
        this.digits = 0;
    }
    
    abstract String format(final Time p0);
}
