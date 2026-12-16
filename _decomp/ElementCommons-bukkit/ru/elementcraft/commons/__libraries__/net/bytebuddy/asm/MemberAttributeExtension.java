// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.asm;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.pool.TypePool;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.FieldVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import java.util.List;
import java.util.Arrays;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.FieldAttributeAppender;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;

@HashCodeAndEqualsPlugin.Enhance
public abstract class MemberAttributeExtension<T>
{
    protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
    protected final T attributeAppenderFactory;
    
    protected MemberAttributeExtension(final AnnotationValueFilter.Factory annotationValueFilterFactory, final T attributeAppenderFactory) {
        this.annotationValueFilterFactory = annotationValueFilterFactory;
        this.attributeAppenderFactory = attributeAppenderFactory;
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.annotationValueFilterFactory.equals(((MemberAttributeExtension)o).annotationValueFilterFactory) && this.attributeAppenderFactory.equals(((MemberAttributeExtension)o).attributeAppenderFactory));
    }
    
    @Override
    public int hashCode() {
        return (this.getClass().hashCode() * 31 + this.annotationValueFilterFactory.hashCode()) * 31 + this.attributeAppenderFactory.hashCode();
    }
    
    public static class ForField extends MemberAttributeExtension<FieldAttributeAppender.Factory> implements AsmVisitorWrapper.ForDeclaredFields.FieldVisitorWrapper
    {
        public ForField() {
            this(AnnotationValueFilter.Default.APPEND_DEFAULTS);
        }
        
        public ForField(final AnnotationValueFilter.Factory annotationValueFilterFactory) {
            this(annotationValueFilterFactory, FieldAttributeAppender.NoOp.INSTANCE);
        }
        
        protected ForField(final AnnotationValueFilter.Factory annotationValueFilterFactory, final FieldAttributeAppender.Factory attributeAppenderFactory) {
            super(annotationValueFilterFactory, attributeAppenderFactory);
        }
        
        public ForField annotate(final Annotation... annotation) {
            return this.annotate(Arrays.asList((Annotation[])annotation));
        }
        
        public ForField annotate(final List<? extends Annotation> annotations) {
            return this.annotate((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
        }
        
        public ForField annotate(final AnnotationDescription... annotation) {
            return this.annotate(Arrays.asList(annotation));
        }
        
        public ForField annotate(final Collection<? extends AnnotationDescription> annotations) {
            return this.attribute(new FieldAttributeAppender.Explicit(new ArrayList<AnnotationDescription>(annotations)));
        }
        
        public ForField attribute(final FieldAttributeAppender.Factory attributeAppenderFactory) {
            return new ForField(this.annotationValueFilterFactory, new FieldAttributeAppender.Factory.Compound(new FieldAttributeAppender.Factory[] { (FieldAttributeAppender.Factory)this.attributeAppenderFactory, attributeAppenderFactory }));
        }
        
        public FieldVisitor wrap(final TypeDescription instrumentedType, final FieldDescription.InDefinedShape fieldDescription, final FieldVisitor fieldVisitor) {
            return new FieldAttributeVisitor(fieldVisitor, (FieldDescription)fieldDescription, ((FieldAttributeAppender.Factory)this.attributeAppenderFactory).make(instrumentedType), this.annotationValueFilterFactory.on(fieldDescription));
        }
        
        public AsmVisitorWrapper on(final ElementMatcher<? super FieldDescription.InDefinedShape> matcher) {
            return new AsmVisitorWrapper.ForDeclaredFields().field(matcher, this);
        }
        
        private static class FieldAttributeVisitor extends FieldVisitor
        {
            private final FieldDescription fieldDescription;
            private final FieldAttributeAppender fieldAttributeAppender;
            private final AnnotationValueFilter annotationValueFilter;
            
            private FieldAttributeVisitor(final FieldVisitor fieldVisitor, final FieldDescription fieldDescription, final FieldAttributeAppender fieldAttributeAppender, final AnnotationValueFilter annotationValueFilter) {
                super(OpenedClassReader.ASM_API, fieldVisitor);
                this.fieldDescription = fieldDescription;
                this.fieldAttributeAppender = fieldAttributeAppender;
                this.annotationValueFilter = annotationValueFilter;
            }
            
            @Override
            public void visitEnd() {
                this.fieldAttributeAppender.apply(this.fv, this.fieldDescription, this.annotationValueFilter);
                super.visitEnd();
            }
        }
    }
    
    public static class ForMethod extends MemberAttributeExtension<MethodAttributeAppender.Factory> implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper
    {
        public ForMethod() {
            this(AnnotationValueFilter.Default.APPEND_DEFAULTS);
        }
        
        public ForMethod(final AnnotationValueFilter.Factory annotationValueFilterFactory) {
            this(annotationValueFilterFactory, MethodAttributeAppender.NoOp.INSTANCE);
        }
        
        protected ForMethod(final AnnotationValueFilter.Factory annotationValueFilterFactory, final MethodAttributeAppender.Factory attributeAppenderFactory) {
            super(annotationValueFilterFactory, attributeAppenderFactory);
        }
        
        public ForMethod annotateMethod(final Annotation... annotation) {
            return this.annotateMethod(Arrays.asList((Annotation[])annotation));
        }
        
        public ForMethod annotateMethod(final List<? extends Annotation> annotations) {
            return this.annotateMethod((Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
        }
        
        public ForMethod annotateMethod(final AnnotationDescription... annotation) {
            return this.annotateMethod(Arrays.asList(annotation));
        }
        
        public ForMethod annotateMethod(final Collection<? extends AnnotationDescription> annotations) {
            return this.attribute(new MethodAttributeAppender.Explicit(new ArrayList<AnnotationDescription>(annotations)));
        }
        
        public ForMethod annotateParameter(final int index, final Annotation... annotation) {
            return this.annotateParameter(index, Arrays.asList((Annotation[])annotation));
        }
        
        public ForMethod annotateParameter(final int index, final List<? extends Annotation> annotations) {
            return this.annotateParameter(index, (Collection<? extends AnnotationDescription>)new AnnotationList.ForLoadedAnnotations(annotations));
        }
        
        public ForMethod annotateParameter(final int index, final AnnotationDescription... annotation) {
            return this.annotateParameter(index, Arrays.asList(annotation));
        }
        
        public ForMethod annotateParameter(final int index, final Collection<? extends AnnotationDescription> annotations) {
            if (index < 0) {
                throw new IllegalArgumentException("Parameter index cannot be negative: " + index);
            }
            return this.attribute(new MethodAttributeAppender.Explicit(index, new ArrayList<AnnotationDescription>(annotations)));
        }
        
        public ForMethod attribute(final MethodAttributeAppender.Factory attributeAppenderFactory) {
            return new ForMethod(this.annotationValueFilterFactory, new MethodAttributeAppender.Factory.Compound(new MethodAttributeAppender.Factory[] { (MethodAttributeAppender.Factory)this.attributeAppenderFactory, attributeAppenderFactory }));
        }
        
        public MethodVisitor wrap(final TypeDescription instrumentedType, final MethodDescription instrumentedMethod, final MethodVisitor methodVisitor, final Implementation.Context implementationContext, final TypePool typePool, final int writerFlags, final int readerFlags) {
            return new AttributeAppendingMethodVisitor(methodVisitor, instrumentedMethod, ((MethodAttributeAppender.Factory)this.attributeAppenderFactory).make(instrumentedType), this.annotationValueFilterFactory.on(instrumentedMethod));
        }
        
        public AsmVisitorWrapper on(final ElementMatcher<? super MethodDescription> matcher) {
            return new AsmVisitorWrapper.ForDeclaredMethods().invokable(matcher, this);
        }
        
        private static class AttributeAppendingMethodVisitor extends MethodVisitor
        {
            private final MethodDescription methodDescription;
            private final MethodAttributeAppender methodAttributeAppender;
            private final AnnotationValueFilter annotationValueFilter;
            private boolean applicable;
            
            private AttributeAppendingMethodVisitor(final MethodVisitor methodVisitor, final MethodDescription methodDescription, final MethodAttributeAppender methodAttributeAppender, final AnnotationValueFilter annotationValueFilter) {
                super(OpenedClassReader.ASM_API, methodVisitor);
                this.methodDescription = methodDescription;
                this.methodAttributeAppender = methodAttributeAppender;
                this.annotationValueFilter = annotationValueFilter;
                this.applicable = true;
            }
            
            @Override
            public void visitCode() {
                if (this.applicable) {
                    this.methodAttributeAppender.apply(this.mv, this.methodDescription, this.annotationValueFilter);
                    this.applicable = false;
                }
                super.visitCode();
            }
            
            @Override
            public void visitEnd() {
                if (this.applicable) {
                    this.methodAttributeAppender.apply(this.mv, this.methodDescription, this.annotationValueFilter);
                    this.applicable = false;
                }
                super.visitEnd();
            }
        }
    }
}
