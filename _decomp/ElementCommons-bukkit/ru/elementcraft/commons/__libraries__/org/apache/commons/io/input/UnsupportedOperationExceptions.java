// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.io.input;

class UnsupportedOperationExceptions
{
    private static final String MARK_RESET = "mark/reset";
    
    static UnsupportedOperationException mark() {
        return method("mark/reset");
    }
    
    static UnsupportedOperationException method(final String method) {
        return new UnsupportedOperationException(method + " not supported");
    }
    
    static UnsupportedOperationException reset() {
        return method("mark/reset");
    }
}
