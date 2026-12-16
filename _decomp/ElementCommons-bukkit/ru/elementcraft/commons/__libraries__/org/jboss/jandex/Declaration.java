// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public interface Declaration extends AnnotationTarget
{
    default boolean isDeclaration() {
        return true;
    }
    
    default Declaration asDeclaration() {
        return this;
    }
}
