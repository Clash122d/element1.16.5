// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;

public interface FieldAttributeAppender
{
    void apply(final FieldVisitor p0, final FieldDescription p1, final AnnotationValueFilter p2);
    
    public enum NoOp implements FieldAttributeAppender, Factory
    {
        INSTANCE;
        
        public FieldAttributeAppender make(final TypeDescription typeDescription) {
            return this;
        }
        
        public void apply(final FieldVisitor fieldVisitor, final FieldDescription fieldDescription, final AnnotationValueFilter annotationValueFilter) {
        }
    }
    
    public enum ForInstrumentedField implements FieldAttributeAppender, Factory
    {
        INSTANCE;
        
        public void apply(final FieldVisitor fieldVisitor, final FieldDescription fieldDescription, final AnnotationValueFilter annotationValueFilter) {
            AnnotationAppender annotationAppender = new AnnotationAppender.Default(new AnnotationAppender.Target.OnField(fieldVisitor));
            annotationAppender = fieldDescription.getType().accept(AnnotationAppender.ForTypeAnnotations.ofFieldType(annotationAppender, annotationValueFilter));
            for (final AnnotationDescription annotation : fieldDescription.getDeclaredAnnotations()) {
                annotationAppender = annotationAppender.append(annotation, annotationValueFilter);
            }
        }
        
        public FieldAttributeAppender make(final TypeDescription typeDescription) {
            return this;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Explicit implements FieldAttributeAppender, Factory
    {
        private final List<? extends AnnotationDescription> annotations;
        
        public Explicit(final List<? extends AnnotationDescription> annotations) {
            this.annotations = annotations;
        }
        
        public void apply(final FieldVisitor fieldVisitor, final FieldDescription fieldDescription, final AnnotationValueFilter annotationValueFilter) {
            AnnotationAppender appender = new AnnotationAppender.Default(new AnnotationAppender.Target.OnField(fieldVisitor));
            for (final AnnotationDescription annotation : this.annotations) {
                appender = appender.append(annotation, annotationValueFilter);
            }
        }
        
        public FieldAttributeAppender make(final TypeDescription typeDescription) {
            return this;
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
    public static class Compound implements FieldAttributeAppender
    {
        private final List<FieldAttributeAppender> fieldAttributeAppenders;
        
        public Compound(final FieldAttributeAppender... fieldAttributeAppender) {
            this(Arrays.asList(fieldAttributeAppender));
        }
        
        public Compound(final List<? extends FieldAttributeAppender> fieldAttributeAppenders) {
            this.fieldAttributeAppenders = new ArrayList<FieldAttributeAppender>();
            for (final FieldAttributeAppender fieldAttributeAppender : fieldAttributeAppenders) {
                if (fieldAttributeAppender instanceof Compound) {
                    this.fieldAttributeAppenders.addAll(((Compound)fieldAttributeAppender).fieldAttributeAppenders);
                }
                else {
                    if (fieldAttributeAppender instanceof NoOp) {
                        continue;
                    }
                    this.fieldAttributeAppenders.add(fieldAttributeAppender);
                }
            }
        }
        
        public void apply(final FieldVisitor fieldVisitor, final FieldDescription fieldDescription, final AnnotationValueFilter annotationValueFilter) {
            for (final FieldAttributeAppender fieldAttributeAppender : this.fieldAttributeAppenders) {
                fieldAttributeAppender.apply(fieldVisitor, fieldDescription, annotationValueFilter);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.fieldAttributeAppenders.equals(((Compound)o).fieldAttributeAppenders));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.fieldAttributeAppenders.hashCode();
        }
    }
    
    public interface Factory
    {
        FieldAttributeAppender make(final TypeDescription p0);
        
        @HashCodeAndEqualsPlugin.Enhance
        public static class Compound implements Factory
        {
            private final List<Factory> factories;
            
            public Compound(final Factory... factory) {
                this(Arrays.asList(factory));
            }
            
            public Compound(final List<? extends Factory> factories) {
                this.factories = new ArrayList<Factory>();
                for (final Factory factory : factories) {
                    if (factory instanceof Compound) {
                        this.factories.addAll(((Compound)factory).factories);
                    }
                    else {
                        if (factory instanceof NoOp) {
                            continue;
                        }
                        this.factories.add(factory);
                    }
                }
            }
            
            public FieldAttributeAppender make(final TypeDescription typeDescription) {
                final List<FieldAttributeAppender> fieldAttributeAppenders = new ArrayList<FieldAttributeAppender>(this.factories.size());
                for (final Factory factory : this.factories) {
                    fieldAttributeAppenders.add(factory.make(typeDescription));
                }
                return new FieldAttributeAppender.Compound(fieldAttributeAppenders);
            }
            
            @Override
            public boolean equals(@MaybeNull final Object o) {
                return this == o || (o != null && this.getClass() == o.getClass() && this.factories.equals(((Compound)o).factories));
            }
            
            @Override
            public int hashCode() {
                return this.getClass().hashCode() * 31 + this.factories.hashCode();
            }
        }
    }
}
