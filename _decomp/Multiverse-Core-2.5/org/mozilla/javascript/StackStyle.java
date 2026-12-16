// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public enum StackStyle
{
    RHINO("RHINO", 0), 
    MOZILLA("MOZILLA", 1), 
    V8("V8", 2);
    
    private StackStyle(final String name, final int ordinal) {
    }
}
