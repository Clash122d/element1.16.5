// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public class VoidType extends Type
{
    public static final VoidType VOID;
    
    private VoidType(final AnnotationInstance[] annotations) {
        super(new DotName(null, "void", true, false), annotations);
    }
    
    @Override
    public Kind kind() {
        return Kind.VOID;
    }
    
    @Override
    public VoidType asVoidType() {
        return this;
    }
    
    @Override
    Type copyType(final AnnotationInstance[] newAnnotations) {
        return new VoidType(newAnnotations);
    }
    
    static {
        VOID = new VoidType(null);
    }
}
