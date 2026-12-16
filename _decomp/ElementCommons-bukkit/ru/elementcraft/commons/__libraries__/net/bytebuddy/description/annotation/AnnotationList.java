// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.AlwaysNull;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.Iterator;
import java.lang.reflect.Type;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import java.lang.annotation.RetentionPolicy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;

public interface AnnotationList extends FilterableList<AnnotationDescription, AnnotationList>
{
    boolean isAnnotationPresent(final Class<? extends Annotation> p0);
    
    boolean isAnnotationPresent(final TypeDescription p0);
    
    @MaybeNull
     <T extends Annotation> AnnotationDescription.Loadable<T> ofType(final Class<T> p0);
    
    AnnotationDescription ofType(final TypeDescription p0);
    
    AnnotationList inherited(final Set<? extends TypeDescription> p0);
    
    AnnotationList visibility(final ElementMatcher<? super RetentionPolicy> p0);
    
    TypeList asTypeList();
    
    List<String> asTypeNames();
    
    public abstract static class AbstractBase extends FilterableList.AbstractBase<AnnotationDescription, AnnotationList> implements AnnotationList
    {
        public boolean isAnnotationPresent(final Class<? extends Annotation> annotationType) {
            for (final AnnotationDescription annotation : this) {
                if (annotation.getAnnotationType().represents(annotationType)) {
                    return true;
                }
            }
            return false;
        }
        
        public boolean isAnnotationPresent(final TypeDescription annotationType) {
            for (final AnnotationDescription annotation : this) {
                if (annotation.getAnnotationType().equals(annotationType)) {
                    return true;
                }
            }
            return false;
        }
        
        @MaybeNull
        public <T extends Annotation> AnnotationDescription.Loadable<T> ofType(final Class<T> annotationType) {
            for (final AnnotationDescription annotation : this) {
                if (annotation.getAnnotationType().represents(annotationType)) {
                    return annotation.prepare(annotationType);
                }
            }
            return (AnnotationDescription.Loadable<T>)AnnotationDescription.UNDEFINED;
        }
        
        @MaybeNull
        public AnnotationDescription ofType(final TypeDescription annotationType) {
            for (final AnnotationDescription annotation : this) {
                if (annotation.getAnnotationType().equals(annotationType)) {
                    return annotation;
                }
            }
            return AnnotationDescription.UNDEFINED;
        }
        
        public AnnotationList inherited(final Set<? extends TypeDescription> ignoredTypes) {
            final List<AnnotationDescription> inherited = new ArrayList<AnnotationDescription>(this.size());
            for (final AnnotationDescription annotation : this) {
                if (!ignoredTypes.contains(annotation.getAnnotationType()) && annotation.isInherited()) {
                    inherited.add(annotation);
                }
            }
            return this.wrap(inherited);
        }
        
        public AnnotationList visibility(final ElementMatcher<? super RetentionPolicy> matcher) {
            final List<AnnotationDescription> annotationDescriptions = new ArrayList<AnnotationDescription>(this.size());
            for (final AnnotationDescription annotation : this) {
                if (matcher.matches(annotation.getRetention())) {
                    annotationDescriptions.add(annotation);
                }
            }
            return this.wrap(annotationDescriptions);
        }
        
        public TypeList asTypeList() {
            final List<TypeDescription> annotationTypes = new ArrayList<TypeDescription>(this.size());
            for (final AnnotationDescription annotation : this) {
                annotationTypes.add(annotation.getAnnotationType());
            }
            return new TypeList.Explicit(annotationTypes);
        }
        
        public List<String> asTypeNames() {
            final List<String> typeNames = new ArrayList<String>(this.size());
            for (final AnnotationDescription annotation : this) {
                typeNames.add(annotation.getAnnotationType().getName());
            }
            return typeNames;
        }
        
        @Override
        protected AnnotationList wrap(final List<AnnotationDescription> values) {
            return new Explicit(values);
        }
    }
    
    public static class ForLoadedAnnotations extends AbstractBase
    {
        private final List<? extends Annotation> annotations;
        
        public ForLoadedAnnotations(final Annotation... annotation) {
            this(Arrays.asList(annotation));
        }
        
        public ForLoadedAnnotations(final List<? extends Annotation> annotations) {
            this.annotations = annotations;
        }
        
        public static List<AnnotationList> asList(final Annotation[][] annotations) {
            final List<AnnotationList> result = new ArrayList<AnnotationList>(annotations.length);
            for (final Annotation[] annotation : annotations) {
                result.add(new ForLoadedAnnotations(annotation));
            }
            return result;
        }
        
        @Override
        public AnnotationDescription get(final int index) {
            return AnnotationDescription.ForLoadedAnnotation.of((Annotation)this.annotations.get(index));
        }
        
        @Override
        public int size() {
            return this.annotations.size();
        }
    }
    
    public static class Explicit extends AbstractBase
    {
        private final List<? extends AnnotationDescription> annotationDescriptions;
        
        public Explicit(final AnnotationDescription... annotationDescription) {
            this(Arrays.asList(annotationDescription));
        }
        
        public Explicit(final List<? extends AnnotationDescription> annotationDescriptions) {
            this.annotationDescriptions = annotationDescriptions;
        }
        
        public static List<AnnotationList> asList(final List<? extends List<? extends AnnotationDescription>> annotations) {
            final List<AnnotationList> result = new ArrayList<AnnotationList>(annotations.size());
            for (final List<? extends AnnotationDescription> annotation : annotations) {
                result.add(new Explicit(annotation));
            }
            return result;
        }
        
        @Override
        public AnnotationDescription get(final int index) {
            return (AnnotationDescription)this.annotationDescriptions.get(index);
        }
        
        @Override
        public int size() {
            return this.annotationDescriptions.size();
        }
    }
    
    public static class Empty extends FilterableList.Empty<AnnotationDescription, AnnotationList> implements AnnotationList
    {
        public static List<AnnotationList> asList(final int length) {
            final List<AnnotationList> result = new ArrayList<AnnotationList>(length);
            for (int i = 0; i < length; ++i) {
                result.add(new Empty());
            }
            return result;
        }
        
        public boolean isAnnotationPresent(final Class<? extends Annotation> annotationType) {
            return false;
        }
        
        public boolean isAnnotationPresent(final TypeDescription annotationType) {
            return false;
        }
        
        @AlwaysNull
        public <T extends Annotation> AnnotationDescription.Loadable<T> ofType(final Class<T> annotationType) {
            return (AnnotationDescription.Loadable<T>)AnnotationDescription.UNDEFINED;
        }
        
        @AlwaysNull
        public AnnotationDescription ofType(final TypeDescription annotationType) {
            return AnnotationDescription.UNDEFINED;
        }
        
        public AnnotationList inherited(final Set<? extends TypeDescription> ignoredTypes) {
            return this;
        }
        
        public AnnotationList visibility(final ElementMatcher<? super RetentionPolicy> matcher) {
            return this;
        }
        
        public TypeList asTypeList() {
            return new TypeList.Empty();
        }
        
        public List<String> asTypeNames() {
            return Collections.emptyList();
        }
    }
}
