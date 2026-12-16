// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public final class ModuleDependenciesImpl implements ModuleDependencies
{
    @NotNull
    private final List<ModuleDescriptorImpl> allDependencies;
    @NotNull
    private final Set<ModuleDescriptorImpl> modulesWhoseInternalsAreVisible;
    @NotNull
    private final List<ModuleDescriptorImpl> directExpectedByDependencies;
    @NotNull
    private final Set<ModuleDescriptorImpl> allExpectedByDependencies;
    
    public ModuleDependenciesImpl(@NotNull final List<ModuleDescriptorImpl> allDependencies, @NotNull final Set<ModuleDescriptorImpl> modulesWhoseInternalsAreVisible, @NotNull final List<ModuleDescriptorImpl> directExpectedByDependencies, @NotNull final Set<ModuleDescriptorImpl> allExpectedByDependencies) {
        Intrinsics.checkNotNullParameter(allDependencies, "allDependencies");
        Intrinsics.checkNotNullParameter(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        Intrinsics.checkNotNullParameter(directExpectedByDependencies, "directExpectedByDependencies");
        Intrinsics.checkNotNullParameter(allExpectedByDependencies, "allExpectedByDependencies");
        this.allDependencies = allDependencies;
        this.modulesWhoseInternalsAreVisible = modulesWhoseInternalsAreVisible;
        this.directExpectedByDependencies = directExpectedByDependencies;
        this.allExpectedByDependencies = allExpectedByDependencies;
    }
    
    @NotNull
    @Override
    public List<ModuleDescriptorImpl> getAllDependencies() {
        return this.allDependencies;
    }
    
    @NotNull
    @Override
    public Set<ModuleDescriptorImpl> getModulesWhoseInternalsAreVisible() {
        return this.modulesWhoseInternalsAreVisible;
    }
    
    @NotNull
    @Override
    public List<ModuleDescriptorImpl> getDirectExpectedByDependencies() {
        return this.directExpectedByDependencies;
    }
}
