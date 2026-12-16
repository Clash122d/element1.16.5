// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.List;
import java.util.function.Predicate;
import java.util.Set;
import java.util.Collection;
import java.util.Collections;

final class MutableAnnotationOverlayImpl extends AnnotationOverlayImpl implements MutableAnnotationOverlay
{
    private volatile boolean frozen;
    
    MutableAnnotationOverlayImpl(final IndexView index, final boolean compatibleMode, final boolean runtimeAnnotationsOnly, final boolean inheritedAnnotations) {
        super(index, compatibleMode, runtimeAnnotationsOnly, inheritedAnnotations, (Collection<AnnotationTransformation>)Collections.emptyList());
    }
    
    @Override
    Set<AnnotationInstance> getAnnotationsFor(final Declaration declaration) {
        final EquivalenceKey key = EquivalenceKey.of(declaration);
        Set<AnnotationInstance> annotations = this.overlay.get(key);
        if (annotations == null) {
            annotations = this.getOriginalAnnotations(declaration);
            this.overlay.put(key, annotations);
        }
        return annotations;
    }
    
    @Override
    public void addAnnotation(final Declaration declaration, AnnotationInstance annotation) {
        if (this.frozen) {
            throw new IllegalStateException("Mutable annotation overlay is already frozen");
        }
        if (annotation.target() == null) {
            annotation = AnnotationInstance.create(annotation, declaration);
        }
        this.getAnnotationsFor(declaration).add(annotation);
        this.transformations.add(this.addTransformation(declaration, annotation));
    }
    
    private AnnotationTransformation addTransformation(final Declaration declaration, final AnnotationInstance annotation) {
        AnnotationTarget.Kind declarationKind;
        EquivalenceKey key;
        if (this.compatibleMode && declaration.kind() == AnnotationTarget.Kind.METHOD_PARAMETER) {
            declarationKind = AnnotationTarget.Kind.METHOD;
            key = EquivalenceKey.of(declaration.asMethodParameter().method());
        }
        else {
            declarationKind = declaration.kind();
            key = EquivalenceKey.of(declaration);
        }
        return new AnnotationTransformation() {
            @Override
            public boolean supports(final AnnotationTarget.Kind kind) {
                return kind == declarationKind;
            }
            
            @Override
            public void apply(final TransformationContext context) {
                if (key.equals(EquivalenceKey.of(context.declaration()))) {
                    context.add(annotation);
                }
            }
            
            @Override
            public boolean requiresCompatibleMode() {
                return MutableAnnotationOverlayImpl.this.compatibleMode;
            }
        };
    }
    
    @Override
    public void removeAnnotations(final Declaration declaration, final Predicate<AnnotationInstance> predicate) {
        if (this.frozen) {
            throw new IllegalStateException("Mutable annotation overlay is already frozen");
        }
        this.getAnnotationsFor(declaration).removeIf(predicate);
        this.transformations.add(this.removeTransformation(declaration, predicate));
    }
    
    private AnnotationTransformation removeTransformation(final Declaration declaration, final Predicate<AnnotationInstance> predicate) {
        AnnotationTarget.Kind declarationKind;
        EquivalenceKey key;
        Predicate<AnnotationInstance> finalPredicate;
        if (this.compatibleMode && declaration.kind() == AnnotationTarget.Kind.METHOD_PARAMETER) {
            declarationKind = AnnotationTarget.Kind.METHOD;
            key = EquivalenceKey.of(declaration.asMethodParameter().method());
            final int position = declaration.asMethodParameter().position();
            finalPredicate = new Predicate<AnnotationInstance>() {
                @Override
                public boolean test(final AnnotationInstance annotation) {
                    return annotation.target() != null && annotation.target().kind() == AnnotationTarget.Kind.METHOD_PARAMETER && annotation.target().asMethodParameter().position() == position && predicate.test(annotation);
                }
            };
        }
        else {
            declarationKind = declaration.kind();
            key = EquivalenceKey.of(declaration);
            finalPredicate = predicate;
        }
        return new AnnotationTransformation() {
            @Override
            public boolean supports(final AnnotationTarget.Kind kind) {
                return kind == declarationKind;
            }
            
            @Override
            public void apply(final TransformationContext context) {
                if (key.equals(EquivalenceKey.of(context.declaration()))) {
                    context.remove(finalPredicate);
                }
            }
            
            @Override
            public boolean requiresCompatibleMode() {
                return MutableAnnotationOverlayImpl.this.compatibleMode;
            }
        };
    }
    
    @Override
    public List<AnnotationTransformation> freeze() {
        this.frozen = true;
        return Collections.unmodifiableList((List<? extends AnnotationTransformation>)this.transformations);
    }
}
