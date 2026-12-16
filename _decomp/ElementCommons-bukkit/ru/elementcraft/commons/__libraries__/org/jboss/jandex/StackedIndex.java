// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Objects;
import java.util.List;

public final class StackedIndex implements IndexView
{
    private final IndexView[] stack;
    
    private StackedIndex(final IndexView[] stack) {
        this.stack = stack;
    }
    
    public static StackedIndex create(final List<IndexView> indexes) {
        return create((IndexView[])indexes.toArray(new IndexView[0]));
    }
    
    public static StackedIndex create(final IndexView... indexes) {
        Objects.requireNonNull(indexes);
        final List<IndexView> stack = new ArrayList<IndexView>();
        for (int i = indexes.length - 1; i >= 0; --i) {
            final IndexView index = indexes[i];
            Objects.requireNonNull(index);
            if (index instanceof StackedIndex) {
                Collections.addAll(stack, ((StackedIndex)index).stack);
            }
            else {
                stack.add(index);
            }
        }
        return new StackedIndex(stack.toArray(new IndexView[0]));
    }
    
    public StackedIndex pushIndex(final IndexView index) {
        IndexView[] newStack;
        if (index instanceof StackedIndex) {
            final IndexView[] indexes = ((StackedIndex)index).stack;
            newStack = new IndexView[indexes.length + this.stack.length];
            System.arraycopy(indexes, 0, newStack, 0, indexes.length);
            System.arraycopy(this.stack, 0, newStack, indexes.length, this.stack.length);
        }
        else {
            newStack = new IndexView[1 + this.stack.length];
            newStack[0] = index;
            System.arraycopy(this.stack, 0, newStack, 1, this.stack.length);
        }
        return new StackedIndex(newStack);
    }
    
    @Override
    public Collection<ClassInfo> getKnownClasses() {
        final List<ClassInfo> result = new ArrayList<ClassInfo>();
        final Set<DotName> seen = new HashSet<DotName>();
        for (final IndexView idx : this.stack) {
            for (final ClassInfo clazz : idx.getKnownClasses()) {
                if (seen.add(clazz.name())) {
                    result.add(clazz);
                }
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public ClassInfo getClassByName(final DotName className) {
        for (final IndexView index : this.stack) {
            final ClassInfo result = index.getClassByName(className);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    @Override
    public Collection<ClassInfo> getKnownDirectSubclasses(final DotName className) {
        final List<ClassInfo> result = new ArrayList<ClassInfo>();
        final Set<DotName> seen = new HashSet<DotName>();
        for (final IndexView idx : this.stack) {
            for (final ClassInfo clazz : idx.getKnownDirectSubclasses(className)) {
                if (seen.add(clazz.name())) {
                    result.add(clazz);
                }
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public Collection<ClassInfo> getAllKnownSubclasses(final DotName className) {
        final List<ClassInfo> result = new ArrayList<ClassInfo>();
        final Queue<DotName> worklist = new ArrayDeque<DotName>();
        final Set<DotName> seen = new HashSet<DotName>();
        worklist.add(className);
        while (!worklist.isEmpty()) {
            final DotName cls = worklist.remove();
            for (final IndexView index : this.stack) {
                for (final ClassInfo directSubclass : index.getKnownDirectSubclasses(cls)) {
                    worklist.add(directSubclass.name());
                    if (seen.add(directSubclass.name())) {
                        result.add(directSubclass);
                    }
                }
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public Collection<ClassInfo> getKnownDirectSubinterfaces(final DotName interfaceName) {
        final List<ClassInfo> result = new ArrayList<ClassInfo>();
        final Set<DotName> seen = new HashSet<DotName>();
        for (final IndexView idx : this.stack) {
            for (final ClassInfo clazz : idx.getKnownDirectSubinterfaces(interfaceName)) {
                if (seen.add(clazz.name())) {
                    result.add(clazz);
                }
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public Collection<ClassInfo> getAllKnownSubinterfaces(final DotName interfaceName) {
        final List<ClassInfo> result = new ArrayList<ClassInfo>();
        final Queue<DotName> worklist = new ArrayDeque<DotName>();
        final Set<DotName> seen = new HashSet<DotName>();
        worklist.add(interfaceName);
        while (!worklist.isEmpty()) {
            final DotName iface = worklist.remove();
            for (final IndexView index : this.stack) {
                for (final ClassInfo directSubinterface : index.getKnownDirectSubinterfaces(iface)) {
                    worklist.add(directSubinterface.name());
                    if (seen.add(directSubinterface.name())) {
                        result.add(directSubinterface);
                    }
                }
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public Collection<ClassInfo> getKnownDirectImplementors(final DotName interfaceName) {
        final List<ClassInfo> result = new ArrayList<ClassInfo>();
        final Set<DotName> seen = new HashSet<DotName>();
        for (final IndexView idx : this.stack) {
            for (final ClassInfo clazz : idx.getKnownDirectImplementors(interfaceName)) {
                if (seen.add(clazz.name())) {
                    result.add(clazz);
                }
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public Collection<ClassInfo> getAllKnownImplementors(final DotName interfaceName) {
        final List<ClassInfo> result = new ArrayList<ClassInfo>();
        final Queue<DotName> worklist = new ArrayDeque<DotName>();
        final Set<DotName> seen = new HashSet<DotName>();
        worklist.add(interfaceName);
        while (!worklist.isEmpty()) {
            final DotName iface = worklist.remove();
            for (final IndexView index : this.stack) {
                for (final ClassInfo directImplementor : index.getKnownDirectImplementors(iface)) {
                    if (directImplementor.isInterface()) {
                        worklist.add(directImplementor.name());
                    }
                    else {
                        if (!seen.add(directImplementor.name())) {
                            continue;
                        }
                        result.add(directImplementor);
                    }
                }
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public Collection<AnnotationInstance> getAnnotations(final DotName annotationName) {
        final List<AnnotationInstance> result = new ArrayList<AnnotationInstance>();
        final Set<DotName> seen = new HashSet<DotName>();
        final Set<DotName> seenInThisIteration = new HashSet<DotName>();
        for (final IndexView idx : this.stack) {
            for (final AnnotationInstance annotation : idx.getAnnotations(annotationName)) {
                final DotName inClass = nameOfDeclaringClass(annotation.target());
                if (inClass == null) {
                    continue;
                }
                if (seen.contains(inClass)) {
                    continue;
                }
                result.add(annotation);
                seenInThisIteration.add(inClass);
            }
            seen.addAll(seenInThisIteration);
            seenInThisIteration.clear();
        }
        return (Collection<AnnotationInstance>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public Collection<AnnotationInstance> getAnnotationsWithRepeatable(final DotName annotationName, final IndexView index) {
        final List<AnnotationInstance> result = new ArrayList<AnnotationInstance>();
        final Set<DotName> seen = new HashSet<DotName>();
        final Set<DotName> seenInThisIteration = new HashSet<DotName>();
        for (final IndexView idx : this.stack) {
            for (final AnnotationInstance annotation : idx.getAnnotationsWithRepeatable(annotationName, index)) {
                final DotName inClass = nameOfDeclaringClass(annotation.target());
                if (inClass == null) {
                    continue;
                }
                if (seen.contains(inClass)) {
                    continue;
                }
                result.add(annotation);
                seenInThisIteration.add(inClass);
            }
            seen.addAll(seenInThisIteration);
            seenInThisIteration.clear();
        }
        return (Collection<AnnotationInstance>)Collections.unmodifiableList((List<?>)result);
    }
    
    private static DotName nameOfDeclaringClass(final AnnotationTarget target) {
        if (target == null) {
            return null;
        }
        if (target.kind() == AnnotationTarget.Kind.CLASS) {
            return target.asClass().name();
        }
        if (target.kind() == AnnotationTarget.Kind.METHOD) {
            return target.asMethod().declaringClass().name();
        }
        if (target.kind() == AnnotationTarget.Kind.METHOD_PARAMETER) {
            return target.asMethodParameter().method().declaringClass().name();
        }
        if (target.kind() == AnnotationTarget.Kind.FIELD) {
            return target.asField().declaringClass().name();
        }
        if (target.kind() == AnnotationTarget.Kind.RECORD_COMPONENT) {
            return target.asRecordComponent().declaringClass().name();
        }
        if (target.kind() == AnnotationTarget.Kind.TYPE) {
            return nameOfDeclaringClass(target.asType().enclosingTarget());
        }
        throw new IllegalArgumentException("Unknown annotation target: " + target);
    }
    
    @Override
    public Collection<ModuleInfo> getKnownModules() {
        final List<ModuleInfo> result = new ArrayList<ModuleInfo>();
        final Set<DotName> seen = new HashSet<DotName>();
        for (final IndexView idx : this.stack) {
            for (final ModuleInfo module : idx.getKnownModules()) {
                if (seen.add(module.name())) {
                    result.add(module);
                }
            }
        }
        return (Collection<ModuleInfo>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public ModuleInfo getModuleByName(final DotName moduleName) {
        for (final IndexView idx : this.stack) {
            final ModuleInfo result = idx.getModuleByName(moduleName);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
    
    @Override
    public Collection<ClassInfo> getKnownUsers(final DotName className) {
        final List<ClassInfo> result = new ArrayList<ClassInfo>();
        final Set<DotName> seen = new HashSet<DotName>();
        for (final IndexView idx : this.stack) {
            for (final ClassInfo clazz : idx.getKnownUsers(className)) {
                if (seen.add(clazz.name())) {
                    result.add(clazz);
                }
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public Collection<ClassInfo> getClassesInPackage(final DotName packageName) {
        final List<ClassInfo> result = new ArrayList<ClassInfo>();
        final Set<DotName> seen = new HashSet<DotName>();
        for (final IndexView idx : this.stack) {
            for (final ClassInfo clazz : idx.getClassesInPackage(packageName)) {
                if (seen.add(clazz.name())) {
                    result.add(clazz);
                }
            }
        }
        return (Collection<ClassInfo>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public Set<DotName> getSubpackages(final DotName packageName) {
        final Set<DotName> result = new HashSet<DotName>();
        for (final IndexView idx : this.stack) {
            result.addAll(idx.getSubpackages(packageName));
        }
        return Collections.unmodifiableSet((Set<? extends DotName>)result);
    }
}
