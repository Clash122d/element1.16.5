// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio;

public enum MappedElementKind
{
    CLASS(0), 
    FIELD(1), 
    METHOD(1), 
    METHOD_ARG(2), 
    METHOD_VAR(2);
    
    public final int level;
    
    private MappedElementKind(final int level) {
        this.level = level;
    }
}
