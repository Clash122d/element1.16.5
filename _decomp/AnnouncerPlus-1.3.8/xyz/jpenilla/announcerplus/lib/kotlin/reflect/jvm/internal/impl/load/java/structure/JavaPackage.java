// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaPackage extends JavaAnnotationOwner
{
    @NotNull
    FqName getFqName();
    
    @NotNull
    Collection<JavaPackage> getSubPackages();
    
    @NotNull
    Collection<JavaClass> getClasses(@NotNull final Function1<? super Name, Boolean> p0);
}
