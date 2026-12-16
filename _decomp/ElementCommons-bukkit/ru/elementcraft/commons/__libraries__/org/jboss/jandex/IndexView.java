// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Set;
import java.util.Collection;

public interface IndexView
{
    default IndexView empty() {
        return EmptyIndex.INSTANCE;
    }
    
    Collection<ClassInfo> getKnownClasses();
    
    ClassInfo getClassByName(final DotName p0);
    
    default ClassInfo getClassByName(final String className) {
        return this.getClassByName(DotName.createSimple(className));
    }
    
    default ClassInfo getClassByName(final Class<?> clazz) {
        return this.getClassByName(DotName.createSimple(clazz.getName()));
    }
    
    Collection<ClassInfo> getKnownDirectSubclasses(final DotName p0);
    
    default Collection<ClassInfo> getKnownDirectSubclasses(final String className) {
        return this.getKnownDirectSubclasses(DotName.createSimple(className));
    }
    
    default Collection<ClassInfo> getKnownDirectSubclasses(final Class<?> clazz) {
        return this.getKnownDirectSubclasses(DotName.createSimple(clazz.getName()));
    }
    
    Collection<ClassInfo> getAllKnownSubclasses(final DotName p0);
    
    default Collection<ClassInfo> getAllKnownSubclasses(final String className) {
        return this.getAllKnownSubclasses(DotName.createSimple(className));
    }
    
    default Collection<ClassInfo> getAllKnownSubclasses(final Class<?> clazz) {
        return this.getAllKnownSubclasses(DotName.createSimple(clazz.getName()));
    }
    
    Collection<ClassInfo> getKnownDirectSubinterfaces(final DotName p0);
    
    default Collection<ClassInfo> getKnownDirectSubinterfaces(final String interfaceName) {
        return this.getKnownDirectSubinterfaces(DotName.createSimple(interfaceName));
    }
    
    default Collection<ClassInfo> getKnownDirectSubinterfaces(final Class<?> interfaceClass) {
        return this.getKnownDirectSubinterfaces(DotName.createSimple(interfaceClass.getName()));
    }
    
    Collection<ClassInfo> getAllKnownSubinterfaces(final DotName p0);
    
    default Collection<ClassInfo> getAllKnownSubinterfaces(final String interfaceName) {
        return this.getAllKnownSubinterfaces(DotName.createSimple(interfaceName));
    }
    
    default Collection<ClassInfo> getAllKnownSubinterfaces(final Class<?> interfaceClass) {
        return this.getAllKnownSubinterfaces(DotName.createSimple(interfaceClass.getName()));
    }
    
    Collection<ClassInfo> getKnownDirectImplementors(final DotName p0);
    
    default Collection<ClassInfo> getKnownDirectImplementors(final String interfaceName) {
        return this.getKnownDirectImplementors(DotName.createSimple(interfaceName));
    }
    
    default Collection<ClassInfo> getKnownDirectImplementors(final Class<?> interfaceClass) {
        return this.getKnownDirectImplementors(DotName.createSimple(interfaceClass.getName()));
    }
    
    Collection<ClassInfo> getAllKnownImplementors(final DotName p0);
    
    default Collection<ClassInfo> getAllKnownImplementors(final String interfaceName) {
        return this.getAllKnownImplementors(DotName.createSimple(interfaceName));
    }
    
    default Collection<ClassInfo> getAllKnownImplementors(final Class<?> interfaceClass) {
        return this.getAllKnownImplementors(DotName.createSimple(interfaceClass.getName()));
    }
    
    Collection<AnnotationInstance> getAnnotations(final DotName p0);
    
    default Collection<AnnotationInstance> getAnnotations(final String annotationName) {
        return this.getAnnotations(DotName.createSimple(annotationName));
    }
    
    default Collection<AnnotationInstance> getAnnotations(final Class<?> annotationType) {
        return this.getAnnotations(DotName.createSimple(annotationType.getName()));
    }
    
    Collection<AnnotationInstance> getAnnotationsWithRepeatable(final DotName p0, final IndexView p1);
    
    default Collection<AnnotationInstance> getAnnotationsWithRepeatable(final String annotationName, final IndexView index) {
        return this.getAnnotationsWithRepeatable(DotName.createSimple(annotationName), index);
    }
    
    default Collection<AnnotationInstance> getAnnotationsWithRepeatable(final Class<?> annotationType, final IndexView index) {
        return this.getAnnotationsWithRepeatable(DotName.createSimple(annotationType.getName()), index);
    }
    
    Collection<ModuleInfo> getKnownModules();
    
    ModuleInfo getModuleByName(final DotName p0);
    
    default ModuleInfo getModuleByName(final String moduleName) {
        return this.getModuleByName(DotName.createSimple(moduleName));
    }
    
    Collection<ClassInfo> getKnownUsers(final DotName p0);
    
    default Collection<ClassInfo> getKnownUsers(final String className) {
        return this.getKnownUsers(DotName.createSimple(className));
    }
    
    default Collection<ClassInfo> getKnownUsers(final Class<?> clazz) {
        return this.getKnownUsers(DotName.createSimple(clazz.getName()));
    }
    
    Collection<ClassInfo> getClassesInPackage(final DotName p0);
    
    default Collection<ClassInfo> getClassesInPackage(final String packageName) {
        return this.getClassesInPackage(DotName.createSimple(packageName));
    }
    
    Set<DotName> getSubpackages(final DotName p0);
    
    default Set<DotName> getSubpackages(final String packageName) {
        return this.getSubpackages(DotName.createSimple(packageName));
    }
}
