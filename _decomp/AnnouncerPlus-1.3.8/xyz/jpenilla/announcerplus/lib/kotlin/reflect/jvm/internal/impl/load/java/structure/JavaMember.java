// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.NotNull;

public interface JavaMember extends JavaAnnotationOwner, JavaModifierListOwner, JavaNamedElement
{
    @NotNull
    JavaClass getContainingClass();
}
