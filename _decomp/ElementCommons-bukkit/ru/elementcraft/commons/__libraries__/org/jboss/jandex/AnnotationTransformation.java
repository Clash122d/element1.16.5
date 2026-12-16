// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.function.Consumer;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.lang.annotation.Annotation;
import java.util.function.Predicate;

public interface AnnotationTransformation
{
    public static final int DEFAULT_PRIORITY_VALUE = 1000;
    
    default int priority() {
        return 1000;
    }
    
    default boolean supports(final AnnotationTarget.Kind kind) {
        return true;
    }
    
    void apply(final TransformationContext p0);
    
    default boolean requiresCompatibleMode() {
        return false;
    }
    
    default DeclarationBuilder builder() {
        return new DeclarationBuilder();
    }
    
    default ClassBuilder forClasses() {
        return new ClassBuilder();
    }
    
    default FieldBuilder forFields() {
        return new FieldBuilder();
    }
    
    default MethodBuilder forMethods() {
        return new MethodBuilder();
    }
    
    default MethodParameterBuilder forMethodParameters() {
        return new MethodParameterBuilder();
    }
    
    default RecordComponentBuilder forRecordComponents() {
        return new RecordComponentBuilder();
    }
    
    public abstract static class Builder<THIS extends Builder<THIS>>
    {
        private final AnnotationTarget.Kind kind;
        private int priority;
        private Predicate<TransformationContext> predicate;
        
        Builder(final AnnotationTarget.Kind kind) {
            this.kind = kind;
            this.priority = 1000;
        }
        
        public final THIS priority(final int priority) {
            this.priority = priority;
            return this.self();
        }
        
        @SafeVarargs
        private static Predicate<AnnotationInstance> annotationPredicate(final Class<? extends Annotation>... classes) {
            Objects.requireNonNull(classes);
            return annotation -> {
                final String annotationName = annotation.name().toString();
                final int length = classes.length;
                int i = 0;
                while (i < length) {
                    final Class<? extends Annotation> clazz = classes[i];
                    if (annotationName.equals(clazz.getName())) {
                        return true;
                    }
                    else {
                        ++i;
                    }
                }
                return false;
            };
        }
        
        private static Predicate<AnnotationInstance> annotationPredicate(final DotName... classes) {
            Objects.requireNonNull(classes);
            return annotation -> {
                final DotName annotationName = annotation.name();
                final int length = classes.length;
                int i = 0;
                while (i < length) {
                    final DotName clazz = classes[i];
                    if (annotationName.equals(clazz)) {
                        return true;
                    }
                    else {
                        ++i;
                    }
                }
                return false;
            };
        }
        
        @SafeVarargs
        public final THIS whenAnyMatch(final Class<? extends Annotation>... classes) {
            Objects.requireNonNull(classes);
            return this.whenAnyMatch(annotationPredicate(classes));
        }
        
        public final THIS whenAnyMatch(final DotName... classes) {
            Objects.requireNonNull(classes);
            return this.whenAnyMatch(annotationPredicate(classes));
        }
        
        public final THIS whenAnyMatch(final List<DotName> classes) {
            Objects.requireNonNull(classes);
            return this.whenAnyMatch((DotName[])classes.toArray(new DotName[0]));
        }
        
        public final THIS whenAnyMatch(final Predicate<AnnotationInstance> predicate) {
            Objects.requireNonNull(predicate);
            return this.when(ctx -> {
                final Collection<AnnotationInstance> annotations = ctx.annotations();
                annotations.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final AnnotationInstance annotation = iterator.next();
                    if (predicate.test(annotation)) {
                        return true;
                    }
                }
                return false;
            });
        }
        
        @SafeVarargs
        public final THIS whenAllMatch(final Class<? extends Annotation>... classes) {
            Objects.requireNonNull(classes);
            return this.whenAllMatch(annotationPredicate(classes));
        }
        
        public final THIS whenAllMatch(final DotName... classes) {
            Objects.requireNonNull(classes);
            return this.whenAllMatch(annotationPredicate(classes));
        }
        
        public final THIS whenAllMatch(final List<DotName> classes) {
            Objects.requireNonNull(classes);
            return this.whenAllMatch((DotName[])classes.toArray(new DotName[0]));
        }
        
        public final THIS whenAllMatch(final Predicate<AnnotationInstance> predicate) {
            Objects.requireNonNull(predicate);
            return this.when(ctx -> {
                final Collection<AnnotationInstance> annotations = ctx.annotations();
                annotations.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final AnnotationInstance annotation = iterator.next();
                    if (!predicate.test(annotation)) {
                        return false;
                    }
                }
                return true;
            });
        }
        
        @SafeVarargs
        public final THIS whenNoneMatch(final Class<? extends Annotation>... classes) {
            Objects.requireNonNull(classes);
            return this.whenNoneMatch(annotationPredicate(classes));
        }
        
        public final THIS whenNoneMatch(final DotName... classes) {
            Objects.requireNonNull(classes);
            return this.whenNoneMatch(annotationPredicate(classes));
        }
        
        public final THIS whenNoneMatch(final List<DotName> classes) {
            Objects.requireNonNull(classes);
            return this.whenNoneMatch((DotName[])classes.toArray(new DotName[0]));
        }
        
        public final THIS whenNoneMatch(final Predicate<AnnotationInstance> predicate) {
            Objects.requireNonNull(predicate);
            return this.when(ctx -> {
                final Collection<AnnotationInstance> annotations = ctx.annotations();
                annotations.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final AnnotationInstance annotation = iterator.next();
                    if (predicate.test(annotation)) {
                        return false;
                    }
                }
                return true;
            });
        }
        
        public THIS when(final Predicate<TransformationContext> predicate) {
            Objects.requireNonNull(predicate);
            if (this.predicate == null) {
                this.predicate = predicate;
            }
            else {
                this.predicate = this.predicate.and(predicate);
            }
            return this.self();
        }
        
        public AnnotationTransformation transform(final Consumer<TransformationContext> transformation) {
            Objects.requireNonNull(transformation);
            return new AnnotationTransformation() {
                @Override
                public int priority() {
                    return Builder.this.priority;
                }
                
                @Override
                public boolean supports(final AnnotationTarget.Kind kind) {
                    return Builder.this.kind == null || Builder.this.kind == kind;
                }
                
                @Override
                public void apply(final TransformationContext context) {
                    if (Builder.this.predicate == null || Builder.this.predicate.test(context)) {
                        transformation.accept(context);
                    }
                }
            };
        }
        
        THIS self() {
            return (THIS)this;
        }
    }
    
    public static class DeclarationBuilder extends Builder<DeclarationBuilder>
    {
        DeclarationBuilder() {
            super(null);
        }
        
        public DeclarationBuilder whenDeclaration(final Predicate<Declaration> predicate) {
            Objects.requireNonNull(predicate);
            return this.when(ctx -> predicate.test(ctx.declaration()));
        }
    }
    
    public static class ClassBuilder extends Builder<ClassBuilder>
    {
        ClassBuilder() {
            super(AnnotationTarget.Kind.CLASS);
        }
        
        public ClassBuilder whenClass(final Class<?> clazz) {
            Objects.requireNonNull(clazz);
            return this.whenClass(DotName.createSimple(clazz));
        }
        
        public ClassBuilder whenClass(final DotName name) {
            Objects.requireNonNull(name);
            return this.whenClass(clazz -> clazz.name().equals(name));
        }
        
        public ClassBuilder whenClass(final Predicate<ClassInfo> predicate) {
            Objects.requireNonNull(predicate);
            return this.when(ctx -> predicate.test(ctx.declaration().asClass()));
        }
    }
    
    public static class FieldBuilder extends Builder<FieldBuilder>
    {
        FieldBuilder() {
            super(AnnotationTarget.Kind.FIELD);
        }
        
        public FieldBuilder whenField(final Class<?> clazz, final String name) {
            Objects.requireNonNull(clazz);
            return this.whenField(DotName.createSimple(clazz), name);
        }
        
        public FieldBuilder whenField(final DotName clazz, final String name) {
            Objects.requireNonNull(clazz);
            Objects.requireNonNull(name);
            return this.whenField(field -> field.name().equals(name) && field.declaringClass().name().equals(clazz));
        }
        
        public FieldBuilder whenField(final Predicate<FieldInfo> predicate) {
            Objects.requireNonNull(predicate);
            return this.when(ctx -> predicate.test(ctx.declaration().asField()));
        }
    }
    
    public static class MethodBuilder extends Builder<MethodBuilder>
    {
        MethodBuilder() {
            super(AnnotationTarget.Kind.METHOD);
        }
        
        public MethodBuilder whenMethod(final Class<?> clazz, final String name) {
            Objects.requireNonNull(clazz);
            return this.whenMethod(DotName.createSimple(clazz), name);
        }
        
        public MethodBuilder whenMethod(final DotName clazz, final String name) {
            Objects.requireNonNull(clazz);
            Objects.requireNonNull(name);
            return this.whenMethod(method -> method.name().equals(name) && method.declaringClass().name().equals(clazz));
        }
        
        public MethodBuilder whenMethod(final Predicate<MethodInfo> predicate) {
            Objects.requireNonNull(predicate);
            return this.when(ctx -> predicate.test(ctx.declaration().asMethod()));
        }
    }
    
    public static class MethodParameterBuilder extends Builder<MethodParameterBuilder>
    {
        MethodParameterBuilder() {
            super(AnnotationTarget.Kind.METHOD_PARAMETER);
        }
        
        public MethodParameterBuilder whenMethodParameter(final Class<?> clazz, final String name) {
            Objects.requireNonNull(clazz);
            return this.whenMethodParameter(DotName.createSimple(clazz), name);
        }
        
        public MethodParameterBuilder whenMethodParameter(final DotName clazz, final String name) {
            Objects.requireNonNull(clazz);
            Objects.requireNonNull(name);
            return this.whenMethodParameter(param -> param.method().name().equals(name) && param.method().declaringClass().name().equals(clazz));
        }
        
        public MethodParameterBuilder whenMethodParameter(final Predicate<MethodParameterInfo> predicate) {
            Objects.requireNonNull(predicate);
            return this.when(ctx -> predicate.test(ctx.declaration().asMethodParameter()));
        }
    }
    
    public static class RecordComponentBuilder extends Builder<RecordComponentBuilder>
    {
        RecordComponentBuilder() {
            super(AnnotationTarget.Kind.RECORD_COMPONENT);
        }
        
        public RecordComponentBuilder whenRecordComponent(final Class<?> clazz, final String name) {
            Objects.requireNonNull(clazz);
            return this.whenRecordComponent(DotName.createSimple(clazz), name);
        }
        
        public RecordComponentBuilder whenRecordComponent(final DotName clazz, final String name) {
            Objects.requireNonNull(clazz);
            Objects.requireNonNull(name);
            return this.whenRecordComponent(component -> component.name().equals(name) && component.declaringClass().name().equals(clazz));
        }
        
        public RecordComponentBuilder whenRecordComponent(final Predicate<RecordComponentInfo> predicate) {
            Objects.requireNonNull(predicate);
            return this.when(ctx -> predicate.test(ctx.declaration().asRecordComponent()));
        }
    }
    
    public interface TransformationContext
    {
        Declaration declaration();
        
        Collection<AnnotationInstance> annotations();
        
        boolean hasAnnotation(final Class<? extends Annotation> p0);
        
        boolean hasAnnotation(final DotName p0);
        
        boolean hasAnnotation(final Predicate<AnnotationInstance> p0);
        
        void add(final Class<? extends Annotation> p0);
        
        void add(final AnnotationInstance p0);
        
        void addAll(final AnnotationInstance... p0);
        
        void addAll(final Collection<AnnotationInstance> p0);
        
        void remove(final Predicate<AnnotationInstance> p0);
        
        void removeAll();
    }
}
