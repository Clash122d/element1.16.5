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
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.RecordComponentDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.RecordComponentVisitor;

public interface RecordComponentAttributeAppender
{
    void apply(final RecordComponentVisitor p0, final RecordComponentDescription p1, final AnnotationValueFilter p2);
    
    public enum NoOp implements RecordComponentAttributeAppender, Factory
    {
        INSTANCE;
        
        public RecordComponentAttributeAppender make(final TypeDescription typeDescription) {
            return this;
        }
        
        public void apply(final RecordComponentVisitor recordComponentVisitor, final RecordComponentDescription recordComponentDescription, final AnnotationValueFilter annotationValueFilter) {
        }
    }
    
    public enum ForInstrumentedRecordComponent implements RecordComponentAttributeAppender, Factory
    {
        INSTANCE;
        
        public void apply(final RecordComponentVisitor recordComponentVisitor, final RecordComponentDescription recordComponentDescription, final AnnotationValueFilter annotationValueFilter) {
            AnnotationAppender annotationAppender = new AnnotationAppender.Default(new AnnotationAppender.Target.OnRecordComponent(recordComponentVisitor));
            annotationAppender = recordComponentDescription.getType().accept(AnnotationAppender.ForTypeAnnotations.ofFieldType(annotationAppender, annotationValueFilter));
            for (final AnnotationDescription annotation : recordComponentDescription.getDeclaredAnnotations()) {
                annotationAppender = annotationAppender.append(annotation, annotationValueFilter);
            }
        }
        
        public RecordComponentAttributeAppender make(final TypeDescription typeDescription) {
            return this;
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Explicit implements RecordComponentAttributeAppender, Factory
    {
        private final List<? extends AnnotationDescription> annotations;
        
        public Explicit(final List<? extends AnnotationDescription> annotations) {
            this.annotations = annotations;
        }
        
        public void apply(final RecordComponentVisitor recordComponentVisitor, final RecordComponentDescription recordComponentDescription, final AnnotationValueFilter annotationValueFilter) {
            AnnotationAppender appender = new AnnotationAppender.Default(new AnnotationAppender.Target.OnRecordComponent(recordComponentVisitor));
            for (final AnnotationDescription annotation : this.annotations) {
                appender = appender.append(annotation, annotationValueFilter);
            }
        }
        
        public RecordComponentAttributeAppender make(final TypeDescription typeDescription) {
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
    public static class Compound implements RecordComponentAttributeAppender
    {
        private final List<RecordComponentAttributeAppender> recordComponentAttributeAppenders;
        
        public Compound(final RecordComponentAttributeAppender... recordComponentAttributeAppender) {
            this(Arrays.asList(recordComponentAttributeAppender));
        }
        
        public Compound(final List<? extends RecordComponentAttributeAppender> recordComponentAttributeAppenders) {
            this.recordComponentAttributeAppenders = new ArrayList<RecordComponentAttributeAppender>();
            for (final RecordComponentAttributeAppender recordComponentAttributeAppender : recordComponentAttributeAppenders) {
                if (recordComponentAttributeAppender instanceof Compound) {
                    this.recordComponentAttributeAppenders.addAll(((Compound)recordComponentAttributeAppender).recordComponentAttributeAppenders);
                }
                else {
                    if (recordComponentAttributeAppender instanceof NoOp) {
                        continue;
                    }
                    this.recordComponentAttributeAppenders.add(recordComponentAttributeAppender);
                }
            }
        }
        
        public void apply(final RecordComponentVisitor recordComponentVisitor, final RecordComponentDescription recordComponentDescription, final AnnotationValueFilter annotationValueFilter) {
            for (final RecordComponentAttributeAppender recordComponentAttributeAppender : this.recordComponentAttributeAppenders) {
                recordComponentAttributeAppender.apply(recordComponentVisitor, recordComponentDescription, annotationValueFilter);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.recordComponentAttributeAppenders.equals(((Compound)o).recordComponentAttributeAppenders));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.recordComponentAttributeAppenders.hashCode();
        }
    }
    
    public interface Factory
    {
        RecordComponentAttributeAppender make(final TypeDescription p0);
        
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
            
            public RecordComponentAttributeAppender make(final TypeDescription typeDescription) {
                final List<RecordComponentAttributeAppender> recordComponentAttributeAppenders = new ArrayList<RecordComponentAttributeAppender>(this.factories.size());
                for (final Factory factory : this.factories) {
                    recordComponentAttributeAppenders.add(factory.make(typeDescription));
                }
                return new RecordComponentAttributeAppender.Compound(recordComponentAttributeAppenders);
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
