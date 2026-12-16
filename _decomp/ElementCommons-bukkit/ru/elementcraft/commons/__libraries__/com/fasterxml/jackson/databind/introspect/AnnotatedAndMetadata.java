// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect;

public class AnnotatedAndMetadata<A extends Annotated, M>
{
    public final A annotated;
    public final M metadata;
    
    public AnnotatedAndMetadata(final A ann, final M md) {
        this.annotated = ann;
        this.metadata = md;
    }
    
    public static <A extends Annotated, M> AnnotatedAndMetadata<A, M> of(final A ann, final M md) {
        return new AnnotatedAndMetadata<A, M>(ann, md);
    }
}
