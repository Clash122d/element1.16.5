// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.lang.reflect.Modifier;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class CompositeIndex implements IndexView
{
    final Collection<IndexView> indexes;
    
    private CompositeIndex(final Collection<IndexView> indexes) {
        this.indexes = indexes;
    }
    
    public static CompositeIndex create(final Collection<IndexView> indexes) {
        return new CompositeIndex(indexes);
    }
    
    public static CompositeIndex create(final IndexView... indexes) {
        return new CompositeIndex(Arrays.asList(indexes));
    }
    
    public static CompositeIndex createMerged(final CompositeIndex... indexes) {
        final ArrayList<IndexView> list = new ArrayList<IndexView>();
        for (final CompositeIndex index : indexes) {
            list.addAll(index.indexes);
        }
        return create(list);
    }
    
    @Override
    public List<AnnotationInstance> getAnnotations(final DotName annotationName) {
        final List<AnnotationInstance> allInstances = new ArrayList<AnnotationInstance>();
        for (final IndexView index : this.indexes) {
            final Collection<AnnotationInstance> list = index.getAnnotations(annotationName);
            if (list != null) {
                allInstances.addAll(list);
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationInstance>)allInstances);
    }
    
    @Override
    public Collection<AnnotationInstance> getAnnotationsWithRepeatable(final DotName annotationName, final IndexView index) {
        final List<AnnotationInstance> allInstances = new ArrayList<AnnotationInstance>();
        for (final IndexView i : this.indexes) {
            allInstances.addAll(i.getAnnotationsWithRepeatable(annotationName, index));
        }
        return (Collection<AnnotationInstance>)Collections.unmodifiableList((List<?>)allInstances);
    }
    
    @Override
    public Set<ClassInfo> getKnownDirectSubclasses(final DotName className) {
        final Set<ClassInfo> allKnown = new HashSet<ClassInfo>();
        for (final IndexView index : this.indexes) {
            final Collection<ClassInfo> list = index.getKnownDirectSubclasses(className);
            if (list != null) {
                allKnown.addAll(list);
            }
        }
        return Collections.unmodifiableSet((Set<? extends ClassInfo>)allKnown);
    }
    
    @Override
    public Set<ClassInfo> getAllKnownSubclasses(final DotName className) {
        final Set<ClassInfo> allKnown = new HashSet<ClassInfo>();
        final Set<DotName> processedClasses = new HashSet<DotName>();
        this.getAllKnownSubClasses(className, allKnown, processedClasses);
        return allKnown;
    }
    
    private void getAllKnownSubClasses(final DotName className, final Set<ClassInfo> allKnown, final Set<DotName> processedClasses) {
        final Set<DotName> subClassesToProcess = new HashSet<DotName>();
        subClassesToProcess.add(className);
        while (!subClassesToProcess.isEmpty()) {
            final Iterator<DotName> toProcess = subClassesToProcess.iterator();
            final DotName name = toProcess.next();
            toProcess.remove();
            processedClasses.add(name);
            this.getAllKnownSubClasses(name, allKnown, subClassesToProcess, processedClasses);
        }
    }
    
    private void getAllKnownSubClasses(final DotName name, final Set<ClassInfo> allKnown, final Set<DotName> subClassesToProcess, final Set<DotName> processedClasses) {
        for (final IndexView index : this.indexes) {
            final Collection<ClassInfo> list = index.getKnownDirectSubclasses(name);
            if (list != null) {
                for (final ClassInfo clazz : list) {
                    final DotName className = clazz.name();
                    if (!processedClasses.contains(className)) {
                        allKnown.add(clazz);
                        subClassesToProcess.add(className);
                    }
                }
            }
        }
    }
    
    @Override
    public Collection<ClassInfo> getKnownDirectSubinterfaces(final DotName interfaceName) {
        final Set<ClassInfo> allKnown = new HashSet<ClassInfo>();
        for (final IndexView index : this.indexes) {
            final Collection<ClassInfo> list = index.getKnownDirectSubinterfaces(interfaceName);
            if (list != null) {
                allKnown.addAll(list);
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableSet((Set<?>)allKnown);
    }
    
    @Override
    public Collection<ClassInfo> getAllKnownSubinterfaces(final DotName interfaceName) {
        final Set<ClassInfo> result = new HashSet<ClassInfo>();
        final Queue<DotName> workQueue = new ArrayDeque<DotName>();
        final Set<DotName> alreadyProcessed = new HashSet<DotName>();
        workQueue.add(interfaceName);
        while (!workQueue.isEmpty()) {
            final DotName iface = workQueue.remove();
            if (!alreadyProcessed.add(iface)) {
                continue;
            }
            for (final IndexView index : this.indexes) {
                for (final ClassInfo directSubinterface : index.getKnownDirectSubinterfaces(iface)) {
                    result.add(directSubinterface);
                    workQueue.add(directSubinterface.name());
                }
            }
        }
        return result;
    }
    
    @Override
    public Collection<ClassInfo> getKnownDirectImplementors(final DotName interfaceName) {
        final Set<ClassInfo> allKnown = new HashSet<ClassInfo>();
        for (final IndexView index : this.indexes) {
            final Collection<ClassInfo> list = index.getKnownDirectImplementors(interfaceName);
            if (list != null) {
                allKnown.addAll(list);
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableSet((Set<?>)allKnown);
    }
    
    @Override
    public Set<ClassInfo> getAllKnownImplementors(final DotName interfaceName) {
        final Set<ClassInfo> allKnown = new HashSet<ClassInfo>();
        final Set<DotName> subInterfacesToProcess = new HashSet<DotName>();
        final Set<DotName> processedClasses = new HashSet<DotName>();
        subInterfacesToProcess.add(interfaceName);
        while (!subInterfacesToProcess.isEmpty()) {
            final Iterator<DotName> toProcess = subInterfacesToProcess.iterator();
            final DotName name = toProcess.next();
            toProcess.remove();
            processedClasses.add(name);
            this.getKnownImplementors(name, allKnown, subInterfacesToProcess, processedClasses);
        }
        return allKnown;
    }
    
    private void getKnownImplementors(final DotName name, final Set<ClassInfo> allKnown, final Set<DotName> subInterfacesToProcess, final Set<DotName> processedClasses) {
        for (final IndexView index : this.indexes) {
            final Collection<ClassInfo> list = index.getKnownDirectImplementors(name);
            if (list != null) {
                for (final ClassInfo clazz : list) {
                    final DotName className = clazz.name();
                    if (!processedClasses.contains(className)) {
                        if (Modifier.isInterface(clazz.flags())) {
                            subInterfacesToProcess.add(className);
                        }
                        else {
                            if (allKnown.contains(clazz)) {
                                continue;
                            }
                            allKnown.add(clazz);
                            processedClasses.add(className);
                            this.getAllKnownSubClasses(className, allKnown, processedClasses);
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public ClassInfo getClassByName(final DotName className) {
        for (final IndexView index : this.indexes) {
            final ClassInfo info = index.getClassByName(className);
            if (info != null) {
                return info;
            }
        }
        return null;
    }
    
    @Override
    public Collection<ClassInfo> getKnownClasses() {
        final List<ClassInfo> allKnown = new ArrayList<ClassInfo>();
        for (final IndexView index : this.indexes) {
            final Collection<ClassInfo> list = index.getKnownClasses();
            if (list != null) {
                allKnown.addAll(list);
            }
        }
        return Collections.unmodifiableCollection((Collection<? extends ClassInfo>)allKnown);
    }
    
    @Override
    public ModuleInfo getModuleByName(final DotName moduleName) {
        for (final IndexView index : this.indexes) {
            final ModuleInfo info = index.getModuleByName(moduleName);
            if (info != null) {
                return info;
            }
        }
        return null;
    }
    
    @Override
    public Collection<ModuleInfo> getKnownModules() {
        final List<ModuleInfo> allKnown = new ArrayList<ModuleInfo>();
        for (final IndexView index : this.indexes) {
            final Collection<ModuleInfo> list = index.getKnownModules();
            if (list != null) {
                allKnown.addAll(list);
            }
        }
        return Collections.unmodifiableCollection((Collection<? extends ModuleInfo>)allKnown);
    }
    
    @Override
    public Collection<ClassInfo> getKnownUsers(final DotName className) {
        final List<ClassInfo> users = new ArrayList<ClassInfo>();
        final Set<DotName> processedClasses = new HashSet<DotName>();
        for (final IndexView index : this.indexes) {
            final Collection<ClassInfo> set = index.getKnownUsers(className);
            if (set != null) {
                for (final ClassInfo classInfo : set) {
                    if (processedClasses.add(classInfo.name())) {
                        users.add(classInfo);
                    }
                }
            }
        }
        return Collections.unmodifiableCollection((Collection<? extends ClassInfo>)users);
    }
    
    @Override
    public Collection<ClassInfo> getClassesInPackage(final DotName packageName) {
        final List<ClassInfo> result = new ArrayList<ClassInfo>();
        final Set<DotName> alreadySeen = new HashSet<DotName>();
        for (final IndexView index : this.indexes) {
            for (final ClassInfo clazz : index.getClassesInPackage(packageName)) {
                if (alreadySeen.add(clazz.name())) {
                    result.add(clazz);
                }
            }
        }
        return Collections.unmodifiableCollection((Collection<? extends ClassInfo>)result);
    }
    
    @Override
    public Set<DotName> getSubpackages(final DotName packageName) {
        final Set<DotName> result = new HashSet<DotName>();
        for (final IndexView index : this.indexes) {
            result.addAll(index.getSubpackages(packageName));
        }
        return Collections.unmodifiableSet((Set<? extends DotName>)result);
    }
}
