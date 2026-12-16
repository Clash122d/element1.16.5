// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.attribute;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.FilterableList;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterList;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;

public interface MethodAttributeAppender
{
    void apply(final MethodVisitor p0, final MethodDescription p1, final AnnotationValueFilter p2);
    
    public enum NoOp implements MethodAttributeAppender, Factory
    {
        INSTANCE;
        
        public MethodAttributeAppender make(final TypeDescription typeDescription) {
            return this;
        }
        
        public void apply(final MethodVisitor methodVisitor, final MethodDescription methodDescription, final AnnotationValueFilter annotationValueFilter) {
        }
    }
    
    public enum ForInstrumentedMethod implements MethodAttributeAppender, Factory
    {
        EXCLUDING_RECEIVER {
            @Override
            protected AnnotationAppender appendReceiver(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter, final MethodDescription methodDescription) {
                return annotationAppender;
            }
        }, 
        INCLUDING_RECEIVER {
            @Override
            protected AnnotationAppender appendReceiver(final AnnotationAppender annotationAppender, final AnnotationValueFilter annotationValueFilter, final MethodDescription methodDescription) {
                final TypeDescription.Generic receiverType = methodDescription.getReceiverType();
                return (receiverType == null) ? annotationAppender : receiverType.accept(AnnotationAppender.ForTypeAnnotations.ofReceiverType(annotationAppender, annotationValueFilter));
            }
        };
        
        public MethodAttributeAppender make(final TypeDescription typeDescription) {
            return this;
        }
        
        public void apply(final MethodVisitor methodVisitor, final MethodDescription methodDescription, final AnnotationValueFilter annotationValueFilter) {
            AnnotationAppender annotationAppender = new AnnotationAppender.Default(new AnnotationAppender.Target.OnMethod(methodVisitor));
            annotationAppender = methodDescription.getReturnType().accept(AnnotationAppender.ForTypeAnnotations.ofMethodReturnType(annotationAppender, annotationValueFilter));
            annotationAppender = AnnotationAppender.ForTypeAnnotations.ofTypeVariable(annotationAppender, annotationValueFilter, false, methodDescription.getTypeVariables());
            for (final AnnotationDescription annotation : ((FilterableList<Object, AnnotationList>)methodDescription.getDeclaredAnnotations()).filter(ElementMatchers.not((ElementMatcher<? super Object>)ElementMatchers.annotationType(ElementMatchers.nameStartsWith("jdk.internal."))))) {
                annotationAppender = annotationAppender.append(annotation, annotationValueFilter);
            }
            for (final ParameterDescription parameterDescription : methodDescription.getParameters()) {
                AnnotationAppender parameterAppender = new AnnotationAppender.Default(new AnnotationAppender.Target.OnMethodParameter(methodVisitor, parameterDescription.getIndex()));
                parameterAppender = parameterDescription.getType().accept(AnnotationAppender.ForTypeAnnotations.ofMethodParameterType(parameterAppender, annotationValueFilter, parameterDescription.getIndex()));
                for (final AnnotationDescription annotation2 : parameterDescription.getDeclaredAnnotations()) {
                    parameterAppender = parameterAppender.append(annotation2, annotationValueFilter);
                }
            }
            annotationAppender = this.appendReceiver(annotationAppender, annotationValueFilter, methodDescription);
            int exceptionTypeIndex = 0;
            for (final TypeDescription.Generic exceptionType : methodDescription.getExceptionTypes()) {
                annotationAppender = exceptionType.accept(AnnotationAppender.ForTypeAnnotations.ofExceptionType(annotationAppender, annotationValueFilter, exceptionTypeIndex++));
            }
        }
        
        protected abstract AnnotationAppender appendReceiver(final AnnotationAppender p0, final AnnotationValueFilter p1, final MethodDescription p2);
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Explicit implements MethodAttributeAppender, Factory
    {
        private final Target target;
        private final List<? extends AnnotationDescription> annotations;
        
        public Explicit(final int parameterIndex, final List<? extends AnnotationDescription> annotations) {
            this(new Target.OnMethodParameter(parameterIndex), annotations);
        }
        
        public Explicit(final List<? extends AnnotationDescription> annotations) {
            this(Target.OnMethod.INSTANCE, annotations);
        }
        
        protected Explicit(final Target target, final List<? extends AnnotationDescription> annotations) {
            this.target = target;
            this.annotations = annotations;
        }
        
        public static Factory of(final MethodDescription methodDescription) {
            return new Factory.Compound(new Factory[] { ofMethodAnnotations(methodDescription), ofParameterAnnotations(methodDescription) });
        }
        
        public static Factory ofMethodAnnotations(final MethodDescription methodDescription) {
            return new Explicit(methodDescription.getDeclaredAnnotations());
        }
        
        public static Factory ofParameterAnnotations(final MethodDescription methodDescription) {
            final ParameterList<?> parameters = methodDescription.getParameters();
            final List<Factory> factories = new ArrayList<Factory>(parameters.size());
            for (final ParameterDescription parameter : parameters) {
                factories.add(new Explicit(parameter.getIndex(), parameter.getDeclaredAnnotations()));
            }
            return new Factory.Compound(factories);
        }
        
        public MethodAttributeAppender make(final TypeDescription typeDescription) {
            return this;
        }
        
        public void apply(final MethodVisitor methodVisitor, final MethodDescription methodDescription, final AnnotationValueFilter annotationValueFilter) {
            AnnotationAppender appender = new AnnotationAppender.Default(this.target.make(methodVisitor, methodDescription));
            for (final AnnotationDescription annotation : this.annotations) {
                appender = appender.append(annotation, annotationValueFilter);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.target.equals(((Explicit)o).target) && this.annotations.equals(((Explicit)o).annotations));
        }
        
        @Override
        public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.annotations.hashCode();
        }
        
        protected interface Target
        {
            AnnotationAppender.Target make(final MethodVisitor p0, final MethodDescription p1);
            
            public enum OnMethod implements Target
            {
                INSTANCE;
                
                public AnnotationAppender.Target make(final MethodVisitor methodVisitor, final MethodDescription methodDescription) {
                    return new AnnotationAppender.Target.OnMethod(methodVisitor);
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class OnMethodParameter implements Target
            {
                private final int parameterIndex;
                
                protected OnMethodParameter(final int parameterIndex) {
                    this.parameterIndex = parameterIndex;
                }
                
                public AnnotationAppender.Target make(final MethodVisitor methodVisitor, final MethodDescription methodDescription) {
                    if (this.parameterIndex >= methodDescription.getParameters().size()) {
                        throw new IllegalArgumentException("Method " + methodDescription + " has less then " + this.parameterIndex + " parameters");
                    }
                    return new AnnotationAppender.Target.OnMethodParameter(methodVisitor, this.parameterIndex);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.parameterIndex == ((OnMethodParameter)o).parameterIndex);
                }
                
                @Override
                public int hashCode() {
                    return this.getClass().hashCode() * 31 + this.parameterIndex;
                }
            }
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class ForReceiverType implements MethodAttributeAppender, Factory
    {
        private final TypeDescription.Generic receiverType;
        
        public ForReceiverType(final TypeDescription.Generic receiverType) {
            this.receiverType = receiverType;
        }
        
        public MethodAttributeAppender make(final TypeDescription typeDescription) {
            return this;
        }
        
        public void apply(final MethodVisitor methodVisitor, final MethodDescription methodDescription, final AnnotationValueFilter annotationValueFilter) {
            this.receiverType.accept(AnnotationAppender.ForTypeAnnotations.ofReceiverType(new AnnotationAppender.Default(new AnnotationAppender.Target.OnMethod(methodVisitor)), annotationValueFilter));
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.receiverType.equals(((ForReceiverType)o).receiverType));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.receiverType.hashCode();
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    public static class Compound implements MethodAttributeAppender
    {
        private final List<MethodAttributeAppender> methodAttributeAppenders;
        
        public Compound(final MethodAttributeAppender... methodAttributeAppender) {
            this(Arrays.asList(methodAttributeAppender));
        }
        
        public Compound(final List<? extends MethodAttributeAppender> methodAttributeAppenders) {
            this.methodAttributeAppenders = new ArrayList<MethodAttributeAppender>();
            for (final MethodAttributeAppender methodAttributeAppender : methodAttributeAppenders) {
                if (methodAttributeAppender instanceof Compound) {
                    this.methodAttributeAppenders.addAll(((Compound)methodAttributeAppender).methodAttributeAppenders);
                }
                else {
                    if (methodAttributeAppender instanceof NoOp) {
                        continue;
                    }
                    this.methodAttributeAppenders.add(methodAttributeAppender);
                }
            }
        }
        
        public void apply(final MethodVisitor methodVisitor, final MethodDescription methodDescription, final AnnotationValueFilter annotationValueFilter) {
            for (final MethodAttributeAppender methodAttributeAppender : this.methodAttributeAppenders) {
                methodAttributeAppender.apply(methodVisitor, methodDescription, annotationValueFilter);
            }
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.methodAttributeAppenders.equals(((Compound)o).methodAttributeAppenders));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.methodAttributeAppenders.hashCode();
        }
    }
    
    public interface Factory
    {
        MethodAttributeAppender make(final TypeDescription p0);
        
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
            
            public MethodAttributeAppender make(final TypeDescription typeDescription) {
                final List<MethodAttributeAppender> methodAttributeAppenders = new ArrayList<MethodAttributeAppender>(this.factories.size());
                for (final Factory factory : this.factories) {
                    methodAttributeAppenders.add(factory.make(typeDescription));
                }
                return new MethodAttributeAppender.Compound(methodAttributeAppenders);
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
