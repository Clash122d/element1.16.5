// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.HashMap;
import java.lang.reflect.Modifier;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.ArrayList;
import java.io.ByteArrayInputStream;
import java.util.Enumeration;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.io.FileInputStream;
import java.io.FileFilter;
import java.io.File;
import java.util.Arrays;
import java.io.IOException;
import java.util.Iterator;
import java.util.Collections;
import java.util.Set;
import java.util.Collection;
import java.util.Map;
import java.util.List;

public final class Index implements IndexView
{
    private static final List<AnnotationInstance> EMPTY_ANNOTATION_LIST;
    private static final List<ClassInfo> EMPTY_CLASSINFO_LIST;
    final Map<DotName, AnnotationInstance[]> annotations;
    final Map<DotName, ClassInfo[]> subclasses;
    final Map<DotName, ClassInfo[]> subinterfaces;
    final Map<DotName, ClassInfo[]> implementors;
    final Map<DotName, ClassInfo> classes;
    final Map<DotName, ModuleInfo> modules;
    final Map<DotName, ClassInfo[]> users;
    volatile Map<DotName, Collection<ClassInfo>> classesInPackage;
    volatile Map<DotName, Set<DotName>> subpackages;
    
    Index(final Map<DotName, AnnotationInstance[]> annotations, final Map<DotName, ClassInfo[]> subclasses, final Map<DotName, ClassInfo[]> subinterfaces, final Map<DotName, ClassInfo[]> implementors, final Map<DotName, ClassInfo> classes, final Map<DotName, ModuleInfo> modules, final Map<DotName, ClassInfo[]> users) {
        this.annotations = annotations;
        this.classes = classes;
        this.subclasses = subclasses;
        this.subinterfaces = subinterfaces;
        this.implementors = implementors;
        this.modules = modules;
        this.users = users;
    }
    
    public static Index create(final Map<DotName, List<AnnotationInstance>> annotations, final Map<DotName, List<ClassInfo>> subclasses, final Map<DotName, List<ClassInfo>> implementors, final Map<DotName, ClassInfo> classes) {
        return new Index(Utils.unfold(annotations, AnnotationInstance.class), Utils.unfold(subclasses, ClassInfo.class), Collections.emptyMap(), Utils.unfold(implementors, ClassInfo.class), classes, Collections.emptyMap(), Collections.emptyMap());
    }
    
    public static Index create(final Map<DotName, List<AnnotationInstance>> annotations, final Map<DotName, List<ClassInfo>> subclasses, final Map<DotName, List<ClassInfo>> implementors, final Map<DotName, ClassInfo> classes, final Map<DotName, List<ClassInfo>> users) {
        return new Index(Utils.unfold(annotations, AnnotationInstance.class), Utils.unfold(subclasses, ClassInfo.class), Collections.emptyMap(), Utils.unfold(implementors, ClassInfo.class), classes, Collections.emptyMap(), Utils.unfold(users, ClassInfo.class));
    }
    
    public static Index create(final Map<DotName, List<AnnotationInstance>> annotations, final Map<DotName, List<ClassInfo>> subclasses, final Map<DotName, List<ClassInfo>> subinterfaces, final Map<DotName, List<ClassInfo>> implementors, final Map<DotName, ClassInfo> classes, final Map<DotName, List<ClassInfo>> users) {
        return new Index(Utils.unfold(annotations, AnnotationInstance.class), Utils.unfold(subclasses, ClassInfo.class), Utils.unfold(subinterfaces, ClassInfo.class), Utils.unfold(implementors, ClassInfo.class), classes, Collections.emptyMap(), Utils.unfold(users, ClassInfo.class));
    }
    
    public static Index create(final Map<DotName, List<AnnotationInstance>> annotations, final Map<DotName, List<ClassInfo>> subclasses, final Map<DotName, List<ClassInfo>> subinterfaces, final Map<DotName, List<ClassInfo>> implementors, final Map<DotName, ClassInfo> classes, final Map<DotName, ModuleInfo> modules, final Map<DotName, List<ClassInfo>> users) {
        return new Index(Utils.unfold(annotations, AnnotationInstance.class), Utils.unfold(subclasses, ClassInfo.class), Utils.unfold(subinterfaces, ClassInfo.class), Utils.unfold(implementors, ClassInfo.class), classes, modules, Utils.unfold(users, ClassInfo.class));
    }
    
    public static Index of(final Iterable<Class<?>> classes) throws IOException {
        final Indexer indexer = new Indexer();
        for (final Class<?> clazz : classes) {
            indexer.indexClass(clazz);
        }
        return indexer.complete();
    }
    
    public static Index of(final Class<?>... classes) throws IOException {
        return of(Arrays.asList(classes));
    }
    
    public static Index of(final File... files) throws IOException {
        final Indexer indexer = new Indexer();
        for (final File file : files) {
            if (file == null) {
                throw new IllegalArgumentException("File must not be null");
            }
            if (file.isDirectory()) {
                final File[] listFiles;
                final File[] classFiles = listFiles = file.listFiles(new FileFilter() {
                    @Override
                    public boolean accept(final File pathname) {
                        return pathname.isFile() && pathname.getName().endsWith(".class");
                    }
                });
                for (final File classFile : listFiles) {
                    try (final InputStream in = new FileInputStream(classFile)) {
                        indexer.index(in);
                    }
                }
            }
            else if (file.isFile() && file.getName().endsWith(".class")) {
                try (final InputStream in2 = new FileInputStream(file)) {
                    indexer.index(in2);
                }
            }
            else {
                if (!file.isFile() || !file.getName().endsWith(".jar")) {
                    throw new IllegalArgumentException("Not a class file, JAR file or directory: " + file);
                }
                try (final JarFile jarFile = new JarFile(file)) {
                    final Enumeration<JarEntry> entries = jarFile.entries();
                    while (entries.hasMoreElements()) {
                        final JarEntry entry = entries.nextElement();
                        if (entry.getName().endsWith(".class")) {
                            try (final InputStream in3 = jarFile.getInputStream(entry)) {
                                indexer.index(in3);
                                if (in3 == null) {
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
        }
        return indexer.complete();
    }
    
    public static ClassInfo singleClass(final Class<?> clazz) throws IOException {
        final Indexer indexer = new Indexer();
        indexer.indexClass(clazz);
        final Index index = indexer.complete();
        return index.getKnownClasses().iterator().next();
    }
    
    public static ClassInfo singleClass(final byte[] classData) throws IOException {
        return singleClass(new ByteArrayInputStream(classData));
    }
    
    public static ClassInfo singleClass(final InputStream classData) throws IOException {
        final Indexer indexer = new Indexer();
        indexer.index(classData);
        final Index index = indexer.complete();
        return index.getKnownClasses().iterator().next();
    }
    
    @Override
    public List<AnnotationInstance> getAnnotations(final DotName annotationName) {
        final AnnotationInstance[] list = this.annotations.get(annotationName);
        return (list == null) ? Index.EMPTY_ANNOTATION_LIST : new ImmutableArrayList<AnnotationInstance>(list);
    }
    
    @Override
    public Collection<AnnotationInstance> getAnnotationsWithRepeatable(final DotName annotationName, final IndexView index) {
        final ClassInfo annotationClass = index.getClassByName(annotationName);
        if (annotationClass == null) {
            throw new IllegalArgumentException("Index does not contain the annotation definition: " + annotationName);
        }
        if (!annotationClass.isAnnotation()) {
            throw new IllegalArgumentException("Not an annotation type: " + annotationClass);
        }
        final AnnotationInstance repeatable = annotationClass.declaredAnnotation(DotName.REPEATABLE_NAME);
        if (repeatable == null) {
            return this.getAnnotations(annotationName);
        }
        final Type containing = repeatable.value().asClass();
        return this.getRepeatableAnnotations(annotationName, containing.name());
    }
    
    private Collection<AnnotationInstance> getRepeatableAnnotations(final DotName annotationName, final DotName containingAnnotationName) {
        final List<AnnotationInstance> instances = new ArrayList<AnnotationInstance>();
        instances.addAll(this.getAnnotations(annotationName));
        for (final AnnotationInstance containingInstance : this.getAnnotations(containingAnnotationName)) {
            for (final AnnotationInstance nestedInstance : containingInstance.value().asNestedArray()) {
                instances.add(AnnotationInstance.create(nestedInstance, containingInstance.target()));
            }
        }
        return instances;
    }
    
    @Override
    public List<ClassInfo> getKnownDirectSubclasses(final DotName className) {
        final ClassInfo[] list = this.subclasses.get(className);
        return (list == null) ? Index.EMPTY_CLASSINFO_LIST : new ImmutableArrayList<ClassInfo>(list);
    }
    
    @Override
    public Collection<ClassInfo> getAllKnownSubclasses(final DotName className) {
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
        final List<ClassInfo> list = this.getKnownDirectSubclasses(name);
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
    
    @Override
    public List<ClassInfo> getKnownDirectSubinterfaces(final DotName interfaceName) {
        final ClassInfo[] list = this.subinterfaces.get(interfaceName);
        return (list == null) ? Index.EMPTY_CLASSINFO_LIST : new ImmutableArrayList<ClassInfo>(list);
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
            for (final ClassInfo directSubinterface : this.getKnownDirectSubinterfaces(iface)) {
                result.add(directSubinterface);
                workQueue.add(directSubinterface.name());
            }
        }
        return result;
    }
    
    @Override
    public List<ClassInfo> getKnownDirectImplementors(final DotName interfaceName) {
        final ClassInfo[] list = this.implementors.get(interfaceName);
        return (list == null) ? Index.EMPTY_CLASSINFO_LIST : new ImmutableArrayList<ClassInfo>(list);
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
        final List<ClassInfo> list = this.getKnownDirectImplementors(name);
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
    
    @Override
    public ClassInfo getClassByName(final DotName className) {
        return this.classes.get(className);
    }
    
    @Override
    public Collection<ClassInfo> getKnownClasses() {
        return this.classes.values();
    }
    
    @Override
    public Collection<ModuleInfo> getKnownModules() {
        return this.modules.values();
    }
    
    @Override
    public ModuleInfo getModuleByName(final DotName moduleName) {
        return this.modules.get(moduleName);
    }
    
    @Override
    public List<ClassInfo> getKnownUsers(final DotName className) {
        final ClassInfo[] ret = this.users.get(className);
        return (ret == null) ? Index.EMPTY_CLASSINFO_LIST : new ImmutableArrayList<ClassInfo>(ret);
    }
    
    @Override
    public Collection<ClassInfo> getClassesInPackage(final DotName packageName) {
        if (this.classesInPackage == null) {
            synchronized (this) {
                if (this.classesInPackage == null) {
                    final Map<DotName, Collection<ClassInfo>> map = new HashMap<DotName, Collection<ClassInfo>>();
                    for (final ClassInfo clazz : this.classes.values()) {
                        final DotName pkg = clazz.name().packagePrefixName();
                        map.computeIfAbsent(pkg, ignored -> new ArrayList()).add(clazz);
                    }
                    this.classesInPackage = Collections.unmodifiableMap((Map<? extends DotName, ? extends Collection<ClassInfo>>)map);
                }
            }
        }
        final Collection<ClassInfo> result = this.classesInPackage.get(packageName);
        return (result != null) ? Collections.unmodifiableCollection((Collection<? extends ClassInfo>)result) : Index.EMPTY_CLASSINFO_LIST;
    }
    
    @Override
    public Set<DotName> getSubpackages(final DotName packageName) {
        if (this.subpackages == null) {
            synchronized (this) {
                if (this.subpackages == null) {
                    final Map<DotName, Set<DotName>> map = new HashMap<DotName, Set<DotName>>();
                    for (final ClassInfo clazz : this.classes.values()) {
                        DotName superPkg;
                        for (DotName pkg = clazz.name().packagePrefixName(); pkg != null; pkg = superPkg) {
                            superPkg = pkg.packagePrefixName();
                            if (superPkg != null) {
                                map.computeIfAbsent(superPkg, ignored -> new HashSet()).add(pkg);
                            }
                        }
                    }
                    this.subpackages = Collections.unmodifiableMap((Map<? extends DotName, ? extends Set<DotName>>)map);
                }
            }
        }
        final Set<DotName> result = this.subpackages.get(packageName);
        return (result != null) ? Collections.unmodifiableSet((Set<? extends DotName>)result) : Collections.emptySet();
    }
    
    public void printAnnotations() {
        System.out.println("Annotations:");
        for (final Map.Entry<DotName, AnnotationInstance[]> e : this.annotations.entrySet()) {
            System.out.println(e.getKey() + ":");
            for (final AnnotationInstance instance : e.getValue()) {
                final AnnotationTarget target = instance.target();
                if (target instanceof ClassInfo) {
                    System.out.println("    Class: " + target);
                }
                else if (target instanceof FieldInfo) {
                    System.out.println("    Field: " + target);
                }
                else if (target instanceof MethodInfo) {
                    System.out.println("    Method: " + target);
                }
                else if (target instanceof MethodParameterInfo) {
                    System.out.println("    Parameter: " + target);
                }
                final List<AnnotationValue> values = instance.values();
                if (values.size() >= 1) {
                    final StringBuilder builder = new StringBuilder("        (");
                    for (int i = 0; i < values.size(); ++i) {
                        builder.append(values.get(i));
                        if (i < values.size() - 1) {
                            builder.append(", ");
                        }
                    }
                    builder.append(')');
                    System.out.println(builder.toString());
                }
            }
        }
    }
    
    public void printSubclasses() {
        System.out.println("Subclasses:");
        for (final Map.Entry<DotName, ClassInfo[]> entry : this.subclasses.entrySet()) {
            System.out.println(entry.getKey() + ":");
            for (final ClassInfo clazz : entry.getValue()) {
                System.out.println("    " + clazz.name());
            }
        }
    }
    
    static {
        EMPTY_ANNOTATION_LIST = Collections.emptyList();
        EMPTY_CLASSINFO_LIST = Collections.emptyList();
    }
}
