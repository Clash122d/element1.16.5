// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

public interface PackageFragmentDescriptor extends ClassOrPackageFragmentDescriptor
{
    @NotNull
    ModuleDescriptor getContainingDeclaration();
    
    @NotNull
    FqName getFqName();
    
    @NotNull
    MemberScope getMemberScope();
}
