// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.org.fusesource.jansi;

import org.by1337.blib.minimessage.libs.org.fusesource.jansi.internal.Kernel32;

@Deprecated
public class WindowsSupport
{
    @Deprecated
    public static String getLastErrorMessage() {
        return Kernel32.getLastErrorMessage();
    }
    
    @Deprecated
    public static String getErrorMessage(final int errorCode) {
        return Kernel32.getErrorMessage(errorCode);
    }
}
