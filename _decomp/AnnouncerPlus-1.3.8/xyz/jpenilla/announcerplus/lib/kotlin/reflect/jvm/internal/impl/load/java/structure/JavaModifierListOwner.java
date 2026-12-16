// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Visibility;

public interface JavaModifierListOwner extends JavaElement
{
    boolean isAbstract();
    
    boolean isStatic();
    
    boolean isFinal();
    
    @NotNull
    Visibility getVisibility();
}
