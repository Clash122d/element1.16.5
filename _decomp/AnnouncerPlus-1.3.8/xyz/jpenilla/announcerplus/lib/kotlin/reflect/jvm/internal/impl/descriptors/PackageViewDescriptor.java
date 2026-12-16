// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public interface PackageViewDescriptor extends DeclarationDescriptor
{
    @NotNull
    FqName getFqName();
    
    @NotNull
    MemberScope getMemberScope();
    
    @NotNull
    ModuleDescriptor getModule();
    
    @NotNull
    List<PackageFragmentDescriptor> getFragments();
    
    boolean isEmpty();
}
