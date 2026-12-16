// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.regexp.joni;

public interface WarnCallback
{
    public static final WarnCallback DEFAULT = new WarnCallback() {
        @Override
        public void warn(final String message) {
            System.err.println(message);
        }
    };
    
    void warn(final String message);
}
