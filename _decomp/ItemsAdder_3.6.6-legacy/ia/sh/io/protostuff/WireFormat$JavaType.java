// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public enum WireFormat$JavaType
{
    INT((Object)0), 
    LONG((Object)0L), 
    FLOAT((Object)0.0f), 
    DOUBLE((Object)0.0), 
    BOOLEAN((Object)false), 
    STRING((Object)""), 
    BYTE_STRING((Object)ByteString.EMPTY), 
    ENUM((Object)null), 
    MESSAGE((Object)null);
    
    private final Object defaultDefault;
    
    private WireFormat$JavaType(final Object defaultDefault) {
        this.defaultDefault = defaultDefault;
    }
    
    Object getDefaultDefault() {
        return this.defaultDefault;
    }
}
