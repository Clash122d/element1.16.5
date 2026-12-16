// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.function.Predicate;
import java.util.Objects;
import java.lang.annotation.Annotation;
import java.util.HashSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.Map;
import java.util.List;
import java.util.Set;

class AnnotationOverlayImpl implements AnnotationOverlay
{
    private static final Set<AnnotationInstance> SENTINEL;
    final IndexView index;
    final boolean compatibleMode;
    final boolean runtimeAnnotationsOnly;
    final boolean inheritedAnnotations;
    final List<AnnotationTransformation> transformations;
    final Map<EquivalenceKey, Set<AnnotationInstance>> overlay;
    
    AnnotationOverlayImpl(final IndexView index, final boolean compatibleMode, final boolean runtimeAnnotationsOnly, final boolean inheritedAnnotations, final Collection<AnnotationTransformation> annotationTransformations) {
        this.overlay = new ConcurrentHashMap<EquivalenceKey, Set<AnnotationInstance>>();
        this.index = index;
        this.compatibleMode = compatibleMode;
        this.runtimeAnnotationsOnly = runtimeAnnotationsOnly;
        this.inheritedAnnotations = inheritedAnnotations;
        if (!compatibleMode) {
            for (final AnnotationTransformation transformation : annotationTransformations) {
                if (transformation.requiresCompatibleMode()) {
                    throw new IllegalStateException("Compatible mode required by " + transformation);
                }
            }
        }
        final List<AnnotationTransformation> transformations = new ArrayList<AnnotationTransformation>(annotationTransformations);
        transformations.sort(new Comparator<AnnotationTransformation>() {
            @Override
            public int compare(final AnnotationTransformation o1, final AnnotationTransformation o2) {
                return Integer.compare(o2.priority(), o1.priority());
            }
        });
        this.transformations = transformations;
    }
    
    @Override
    public final IndexView index() {
        return this.index;
    }
    
    @Override
    public final boolean hasAnnotation(final Declaration declaration, final DotName name) {
        if (this.compatibleMode && declaration.kind() == AnnotationTarget.Kind.METHOD_PARAMETER) {
            throw new UnsupportedOperationException();
        }
        final Collection<AnnotationInstance> annotations = this.getAnnotationsFor(declaration);
        for (final AnnotationInstance annotation : annotations) {
            if (annotation.name().equals(name)) {
                return true;
            }
        }
        if (this.inheritedAnnotations && declaration.kind() == AnnotationTarget.Kind.CLASS) {
            for (ClassInfo clazz = this.index.getClassByName(declaration.asClass().superName()); clazz != null && !DotName.OBJECT_NAME.equals(clazz.name()); clazz = this.index.getClassByName(clazz.superName())) {
                for (final AnnotationInstance annotation2 : this.getAnnotationsFor(clazz)) {
                    final ClassInfo annotationClass = this.index.getClassByName(annotation2.name());
                    if (annotationClass != null && annotationClass.hasDeclaredAnnotation(DotName.INHERITED_NAME) && annotation2.name().equals(name)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public final boolean hasAnyAnnotation(final Declaration declaration, final Set<DotName> names) {
        if (this.compatibleMode && declaration.kind() == AnnotationTarget.Kind.METHOD_PARAMETER) {
            throw new UnsupportedOperationException();
        }
        final Collection<AnnotationInstance> annotations = this.getAnnotationsFor(declaration);
        for (final AnnotationInstance annotation : annotations) {
            for (final DotName name : names) {
                if (annotation.name().equals(name)) {
                    return true;
                }
            }
        }
        if (this.inheritedAnnotations && declaration.kind() == AnnotationTarget.Kind.CLASS) {
            for (ClassInfo clazz = this.index.getClassByName(declaration.asClass().superName()); clazz != null && !DotName.OBJECT_NAME.equals(clazz.name()); clazz = this.index.getClassByName(clazz.superName())) {
                for (final AnnotationInstance annotation2 : this.getAnnotationsFor(clazz)) {
                    final ClassInfo annotationClass = this.index.getClassByName(annotation2.name());
                    if (annotationClass != null && annotationClass.hasDeclaredAnnotation(DotName.INHERITED_NAME)) {
                        for (final DotName name2 : names) {
                            if (annotation2.name().equals(name2)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    public final AnnotationInstance annotation(final Declaration declaration, final DotName name) {
        if (this.compatibleMode && declaration.kind() == AnnotationTarget.Kind.METHOD_PARAMETER) {
            throw new UnsupportedOperationException();
        }
        final Collection<AnnotationInstance> annotations = this.getAnnotationsFor(declaration);
        for (final AnnotationInstance annotation : annotations) {
            if (annotation.name().equals(name)) {
                return annotation;
            }
        }
        if (this.inheritedAnnotations && declaration.kind() == AnnotationTarget.Kind.CLASS) {
            for (ClassInfo clazz = this.index.getClassByName(declaration.asClass().superName()); clazz != null && !DotName.OBJECT_NAME.equals(clazz.name()); clazz = this.index.getClassByName(clazz.superName())) {
                for (final AnnotationInstance annotation2 : this.getAnnotationsFor(clazz)) {
                    final ClassInfo annotationClass = this.index.getClassByName(annotation2.name());
                    if (annotationClass != null && annotationClass.hasDeclaredAnnotation(DotName.INHERITED_NAME) && annotation2.name().equals(name)) {
                        return annotation2;
                    }
                }
            }
        }
        return null;
    }
    
    @Override
    public final Collection<AnnotationInstance> annotationsWithRepeatable(final Declaration declaration, final DotName name) {
        if (this.compatibleMode && declaration.kind() == AnnotationTarget.Kind.METHOD_PARAMETER) {
            throw new UnsupportedOperationException();
        }
        DotName containerName = null;
        final ClassInfo annotationClass = this.index.getClassByName(name);
        if (annotationClass != null) {
            final AnnotationInstance repeatable = annotationClass.declaredAnnotation(DotName.REPEATABLE_NAME);
            if (repeatable != null) {
                containerName = repeatable.value().asClass().name();
            }
        }
        final List<AnnotationInstance> result = new ArrayList<AnnotationInstance>();
        for (final AnnotationInstance annotation : this.getAnnotationsFor(declaration)) {
            if (annotation.name().equals(name)) {
                result.add(annotation);
            }
            else {
                if (!annotation.name().equals(containerName)) {
                    continue;
                }
                final AnnotationInstance[] nestedArray;
                final AnnotationInstance[] nestedAnnotations = nestedArray = annotation.value().asNestedArray();
                for (final AnnotationInstance nestedAnnotation : nestedArray) {
                    result.add(AnnotationInstance.create(nestedAnnotation, annotation.target()));
                }
            }
        }
        if (this.inheritedAnnotations && declaration.kind() == AnnotationTarget.Kind.CLASS) {
            for (ClassInfo clazz = this.index.getClassByName(declaration.asClass().superName()); result.isEmpty() && clazz != null && !DotName.OBJECT_NAME.equals(clazz.name()); clazz = this.index.getClassByName(clazz.superName())) {
                for (final AnnotationInstance annotation2 : this.getAnnotationsFor(clazz)) {
                    final ClassInfo annotationClass2 = this.index.getClassByName(annotation2.name());
                    if (annotationClass2 != null && annotationClass2.hasDeclaredAnnotation(DotName.INHERITED_NAME)) {
                        if (annotation2.name().equals(name)) {
                            result.add(annotation2);
                        }
                        else {
                            if (!annotation2.name().equals(containerName)) {
                                continue;
                            }
                            final AnnotationInstance[] nestedArray2;
                            final AnnotationInstance[] nestedAnnotations2 = nestedArray2 = annotation2.value().asNestedArray();
                            for (final AnnotationInstance nestedAnnotation2 : nestedArray2) {
                                result.add(AnnotationInstance.create(nestedAnnotation2, annotation2.target()));
                            }
                        }
                    }
                }
            }
        }
        return (Collection<AnnotationInstance>)Collections.unmodifiableList((List<?>)result);
    }
    
    @Override
    public final Collection<AnnotationInstance> annotations(final Declaration declaration) {
        if (this.compatibleMode && declaration.kind() == AnnotationTarget.Kind.METHOD_PARAMETER) {
            throw new UnsupportedOperationException();
        }
        Collection<AnnotationInstance> result = this.getAnnotationsFor(declaration);
        if (this.inheritedAnnotations && declaration.kind() == AnnotationTarget.Kind.CLASS) {
            result = new ArrayList<AnnotationInstance>(result);
            for (ClassInfo clazz = this.index.getClassByName(declaration.asClass().superName()); clazz != null && !DotName.OBJECT_NAME.equals(clazz.name()); clazz = this.index.getClassByName(clazz.superName())) {
                for (final AnnotationInstance annotation : this.getAnnotationsFor(clazz)) {
                    final ClassInfo annotationClass = this.index.getClassByName(annotation.name());
                    if (annotationClass != null && annotationClass.hasDeclaredAnnotation(DotName.INHERITED_NAME) && result.stream().noneMatch(it -> it.name().equals(annotation.name()))) {
                        result.add(annotation);
                    }
                }
            }
        }
        return Collections.unmodifiableCollection((Collection<? extends AnnotationInstance>)result);
    }
    
    Set<AnnotationInstance> getAnnotationsFor(final Declaration declaration) {
        final EquivalenceKey key = EquivalenceKey.of(declaration);
        Set<AnnotationInstance> annotations = this.overlay.get(key);
        if (annotations == null) {
            final Collection<AnnotationInstance> original = new HashSet<AnnotationInstance>(this.getOriginalAnnotations(declaration));
            final TransformationContextImpl transformationContext = new TransformationContextImpl(declaration, original);
            for (final AnnotationTransformation transformation : this.transformations) {
                if (transformation.supports(declaration.kind())) {
                    transformation.apply(transformationContext);
                }
            }
            final Set<AnnotationInstance> result = transformationContext.annotations;
            annotations = (original.equals(result) ? AnnotationOverlayImpl.SENTINEL : Collections.unmodifiableSet((Set<? extends AnnotationInstance>)result));
            this.overlay.put(key, annotations);
        }
        if (annotations == AnnotationOverlayImpl.SENTINEL) {
            annotations = this.getOriginalAnnotations(declaration);
        }
        return annotations;
    }
    
    final Set<AnnotationInstance> getOriginalAnnotations(final Declaration declaration) {
        final Set<AnnotationInstance> result = new HashSet<AnnotationInstance>();
        if (this.compatibleMode && declaration.kind() == AnnotationTarget.Kind.METHOD) {
            for (final AnnotationInstance annotation : declaration.asMethod().annotations()) {
                if (annotation.target() != null && (annotation.target().kind() == AnnotationTarget.Kind.METHOD || annotation.target().kind() == AnnotationTarget.Kind.METHOD_PARAMETER) && (!this.runtimeAnnotationsOnly || annotation.runtimeVisible())) {
                    result.add(annotation);
                }
            }
        }
        else {
            for (final AnnotationInstance annotation : declaration.declaredAnnotations()) {
                if (!this.runtimeAnnotationsOnly || annotation.runtimeVisible()) {
                    result.add(annotation);
                }
            }
        }
        return result;
    }
    
    static {
        SENTINEL = Collections.unmodifiableSet((Set<? extends AnnotationInstance>)new HashSet<AnnotationInstance>());
    }
    
    private static final class TransformationContextImpl implements AnnotationTransformation.TransformationContext
    {
        private final Declaration declaration;
        private final Set<AnnotationInstance> annotations;
        
        TransformationContextImpl(final Declaration declaration, final Collection<AnnotationInstance> annotations) {
            this.declaration = declaration;
            this.annotations = new HashSet<AnnotationInstance>(annotations);
        }
        
        @Override
        public Declaration declaration() {
            return this.declaration;
        }
        
        @Override
        public Collection<AnnotationInstance> annotations() {
            return this.annotations;
        }
        
        @Override
        public boolean hasAnnotation(final Class<? extends Annotation> annotationClass) {
            Objects.requireNonNull(annotationClass);
            return this.hasAnnotation(DotName.createSimple(annotationClass));
        }
        
        @Override
        public boolean hasAnnotation(final DotName annotationName) {
            Objects.requireNonNull(annotationName);
            for (final AnnotationInstance annotation : this.annotations) {
                if (annotation.name().equals(annotationName)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public boolean hasAnnotation(final Predicate<AnnotationInstance> predicate) {
            Objects.requireNonNull(predicate);
            for (final AnnotationInstance annotation : this.annotations) {
                if (predicate.test(annotation)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public void add(final Class<? extends Annotation> annotationClass) {
            Objects.requireNonNull(annotationClass);
            this.annotations.add(AnnotationInstance.builder(annotationClass).build());
        }
        
        @Override
        public void add(final AnnotationInstance annotation) {
            this.annotations.add(Objects.requireNonNull(annotation));
        }
        
        @Override
        public void addAll(final AnnotationInstance... annotations) {
            Collections.addAll((Collection<? super Object>)this.annotations, (Object[])Objects.requireNonNull((T[])annotations));
        }
        
        @Override
        public void addAll(final Collection<AnnotationInstance> annotations) {
            this.annotations.addAll(Objects.requireNonNull(annotations));
        }
        
        @Override
        public void remove(final Predicate<AnnotationInstance> predicate) {
            this.annotations.removeIf(Objects.requireNonNull(predicate));
        }
        
        @Override
        public void removeAll() {
            this.annotations.clear();
        }
    }
}
