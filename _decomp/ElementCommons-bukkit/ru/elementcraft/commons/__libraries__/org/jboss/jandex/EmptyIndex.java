// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Set;
import java.util.Collections;
import java.util.Collection;

public final class EmptyIndex implements IndexView
{
    public static final EmptyIndex INSTANCE;
    
    private EmptyIndex() {
    }
    
    @Override
    public Collection<ClassInfo> getKnownClasses() {
        return (Collection<ClassInfo>)Collections.emptySet();
    }
    
    @Override
    public ClassInfo getClassByName(final DotName className) {
        return null;
    }
    
    @Override
    public Collection<ClassInfo> getKnownDirectSubclasses(final DotName className) {
        return (Collection<ClassInfo>)Collections.emptySet();
    }
    
    @Override
    public Collection<ClassInfo> getAllKnownSubclasses(final DotName className) {
        return (Collection<ClassInfo>)Collections.emptySet();
    }
    
    @Override
    public Collection<ClassInfo> getKnownDirectSubinterfaces(final DotName interfaceName) {
        return (Collection<ClassInfo>)Collections.emptySet();
    }
    
    @Override
    public Collection<ClassInfo> getAllKnownSubinterfaces(final DotName interfaceName) {
        return (Collection<ClassInfo>)Collections.emptySet();
    }
    
    @Override
    public Collection<ClassInfo> getKnownDirectImplementors(final DotName interfaceName) {
        return (Collection<ClassInfo>)Collections.emptySet();
    }
    
    @Override
    public Collection<ClassInfo> getAllKnownImplementors(final DotName interfaceName) {
        return (Collection<ClassInfo>)Collections.emptySet();
    }
    
    @Override
    public Collection<AnnotationInstance> getAnnotations(final DotName annotationName) {
        return (Collection<AnnotationInstance>)Collections.emptySet();
    }
    
    @Override
    public Collection<AnnotationInstance> getAnnotationsWithRepeatable(final DotName annotationName, final IndexView index) {
        return (Collection<AnnotationInstance>)Collections.emptySet();
    }
    
    @Override
    public Collection<ModuleInfo> getKnownModules() {
        return (Collection<ModuleInfo>)Collections.emptySet();
    }
    
    @Override
    public ModuleInfo getModuleByName(final DotName moduleName) {
        return null;
    }
    
    @Override
    public Collection<ClassInfo> getKnownUsers(final DotName className) {
        return (Collection<ClassInfo>)Collections.emptySet();
    }
    
    @Override
    public Collection<ClassInfo> getClassesInPackage(final DotName packageName) {
        return (Collection<ClassInfo>)Collections.emptySet();
    }
    
    @Override
    public Set<DotName> getSubpackages(final DotName packageName) {
        return Collections.emptySet();
    }
    
    static {
        INSTANCE = new EmptyIndex();
    }
}
