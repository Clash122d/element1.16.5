// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ClassVisitor;

public interface TypeAttributeAppender
{
    void apply(final ClassVisitor p0, final TypeDescription p1, final AnnotationValueFilter p2);
    
    public enum NoOp implements TypeAttributeAppender
    {
        INSTANCE;
        
        public void apply(final ClassVisitor classVisitor, final TypeDescription instrumentedType, final AnnotationValueFilter annotationValueFilter) {
        }
    }
    
    public enum ForInstrumentedType implements TypeAttributeAppender
    {
        INSTANCE;
        
        public void apply(final ClassVisitor classVisitor, final TypeDescription instrumentedType, final AnnotationValueFilter annotationValueFilter) {
            AnnotationAppender annotationAppender = new AnnotationAppender.Default(new AnnotationAppender.Target.OnType(classVisitor));
            annotationAppender = AnnotationAppender.ForTypeAnnotations.ofTypeVariable(annotationAppender, annotationValueFilter, true, instrumentedType.getTypeVariables());
            final TypeDescription.Generic superClass = instrumentedType.getSuperClass();
            if (superClass != null) {
                annotationAppender = superClass.accept(AnnotationAppender.ForTypeAnnotations.ofSuperClass(annotationAppender, annotationValueFilter));
            }
            int interfaceIndex = 0;
            for (final TypeDescription.Generic interfaceType : instrumentedType.getInterfaces()) {
                annotationAppender = interfaceType.accept(AnnotationAppender.ForTypeAnnotations.ofInterfaceType(annotationAppender, annotationValueFilter, interfaceIndex++));
            }
            for (final AnnotationDescription annotation : instrumentedType.getDeclaredAnnotations()) {
                annotationAppender = annotationAppender.append(annotation, annotationValueFilter);
            }
        }
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Differentiating implements TypeAttributeAppender
        {
            private final int annotationIndex;
            private final int typeVariableIndex;
            private final int interfaceTypeIndex;
            
            public Differentiating(final TypeDescription typeDescription) {
                this(typeDescription.getDeclaredAnnotations().size(), typeDescription.getTypeVariables().size(), typeDescription.getInterfaces().size());
            }
            
            protected Differentiating(final int annotationIndex, final int typeVariableIndex, final int interfaceTypeIndex) {
                this.annotationIndex = annotationIndex;
                this.typeVariableIndex = typeVariableIndex;
                this.interfaceTypeIndex = interfaceTypeIndex;
            }
            
            public void apply(final ClassVisitor classVisitor, final TypeDescription instrumentedType, final AnnotationValueFilter annotationValueFilter) {
                AnnotationAppender annotationAppender = new AnnotationAppender.Default(new AnnotationAppender.Target.OnType(classVisitor));
                AnnotationAppender.ForTypeAnnotations.ofTypeVariable(annotationAppender, annotationValueFilter, true, this.typeVariableIndex, instrumentedType.getTypeVariables());
                final TypeList.Generic interfaceTypes = instrumentedType.getInterfaces();
                int interfaceTypeIndex = this.interfaceTypeIndex;
                for (final TypeDescription.Generic interfaceType : ((FilterableList<T, TypeList.Generic>)interfaceTypes).subList(this.interfaceTypeIndex, interfaceTypes.size())) {
                    annotationAppender = interfaceType.accept(AnnotationAppender.ForTypeAnnotations.ofInterfaceType(annotationAppender, annotationValueFilter, interfaceTypeIndex++));
                }
                final AnnotationList declaredAnnotations = instrumentedType.getDeclaredAnnotations();
                for (final AnnotationDescription annotationDescription : ((FilterableList<T, AnnotationList>)declaredAnnotations).subList(this.annotationIndex, declaredAnnotations.size())) {
                    annotationAppender = annotationAppender.append(annotationDescription, annotationValueFilter);
                }
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.annotationIndex == ((Differentiating)o).annotationIndex && this.typeVariableIndex == ((Differentiating)o).typeVariableIndex && this.interfaceTypeIndex == ((Differentiating)o).interfaceTypeIndex);
            }
            
            @Override
            public int hashCode() {
                return ((this.getClass().hashCode() * 31 + this.annotationIndex) * 31 + this.typeVariableIndex) * 31 + this.interfaceTypeIndex;
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Explicit implements TypeAttributeAppender
    {
        private final List<? extends AnnotationDescription> annotations;
        
        public Explicit(final List<? extends AnnotationDescription> annotations) {
            this.annotations = annotations;
        }
        
        public void apply(final ClassVisitor classVisitor, final TypeDescription instrumentedType, final AnnotationValueFilter annotationValueFilter) {
            AnnotationAppender appender = new AnnotationAppender.Default(new AnnotationAppender.Target.OnType(classVisitor));
            for (final AnnotationDescription annotation : this.annotations) {
                appender = appender.append(annotation, annotationValueFilter);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.annotations.equals(((Explicit)o).annotations));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.annotations.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Compound implements TypeAttributeAppender
    {
        private final List<TypeAttributeAppender> typeAttributeAppenders;
        
        public Compound(final TypeAttributeAppender... typeAttributeAppender) {
            this(Arrays.asList(typeAttributeAppender));
        }
        
        public Compound(final List<? extends TypeAttributeAppender> typeAttributeAppenders) {
            this.typeAttributeAppenders = new ArrayList<TypeAttributeAppender>();
            for (final TypeAttributeAppender typeAttributeAppender : typeAttributeAppenders) {
                if (typeAttributeAppender instanceof Compound) {
                    this.typeAttributeAppenders.addAll(((Compound)typeAttributeAppender).typeAttributeAppenders);
                }
                else {
                    if (typeAttributeAppender instanceof NoOp) {
                        continue;
                    }
                    this.typeAttributeAppenders.add(typeAttributeAppender);
                }
            }
        }
        
        public void apply(final ClassVisitor classVisitor, final TypeDescription instrumentedType, final AnnotationValueFilter annotationValueFilter) {
            for (final TypeAttributeAppender typeAttributeAppender : this.typeAttributeAppenders) {
                typeAttributeAppender.apply(classVisitor, instrumentedType, annotationValueFilter);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.typeAttributeAppenders.equals(((Compound)o).typeAttributeAppenders));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.typeAttributeAppenders.hashCode();
        }
    }
}
