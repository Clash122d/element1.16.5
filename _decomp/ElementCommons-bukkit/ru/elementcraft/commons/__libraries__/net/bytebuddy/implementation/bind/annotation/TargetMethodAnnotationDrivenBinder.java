// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.FieldLocator;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.ConstantValue;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import java.util.Collections;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationSource;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.MethodDelegationBinder;

@HashCodeAndEqualsPlugin.Enhance
public class TargetMethodAnnotationDrivenBinder implements MethodDelegationBinder
{
    private final DelegationProcessor delegationProcessor;
    
    protected TargetMethodAnnotationDrivenBinder(final DelegationProcessor delegationProcessor) {
        this.delegationProcessor = delegationProcessor;
    }
    
    public static MethodDelegationBinder of(final List<? extends ParameterBinder<?>> parameterBinders) {
        return new TargetMethodAnnotationDrivenBinder(DelegationProcessor.of(parameterBinders));
    }
    
    public MethodDelegationBinder.Record compile(final MethodDescription candidate) {
        if (IgnoreForBinding.Verifier.check(candidate)) {
            return MethodDelegationBinder.Record.Illegal.INSTANCE;
        }
        final List<DelegationProcessor.Handler> handlers = new ArrayList<DelegationProcessor.Handler>(candidate.getParameters().size());
        for (final ParameterDescription parameterDescription : candidate.getParameters()) {
            handlers.add(this.delegationProcessor.prepare(parameterDescription));
        }
        return new Record(candidate, handlers, RuntimeType.Verifier.check(candidate));
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.delegationProcessor.equals(((TargetMethodAnnotationDrivenBinder)o).delegationProcessor));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.delegationProcessor.hashCode();
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class Record implements MethodDelegationBinder.Record
    {
        private final MethodDescription candidate;
        private final List<DelegationProcessor.Handler> handlers;
        private final Assigner.Typing typing;
        
        protected Record(final MethodDescription candidate, final List<DelegationProcessor.Handler> handlers, final Assigner.Typing typing) {
            this.candidate = candidate;
            this.handlers = handlers;
            this.typing = typing;
        }
        
        public MethodBinding bind(final Implementation.Target implementationTarget, final MethodDescription source, final TerminationHandler terminationHandler, final MethodInvoker methodInvoker, final Assigner assigner) {
            if (!this.candidate.isAccessibleTo(implementationTarget.getInstrumentedType())) {
                return MethodBinding.Illegal.INSTANCE;
            }
            final StackManipulation methodTermination = terminationHandler.resolve(assigner, this.typing, source, this.candidate);
            if (!methodTermination.isValid()) {
                return MethodBinding.Illegal.INSTANCE;
            }
            final MethodBinding.Builder methodDelegationBindingBuilder = new MethodBinding.Builder(methodInvoker, this.candidate);
            for (final DelegationProcessor.Handler handler : this.handlers) {
                final ParameterBinding<?> parameterBinding = handler.bind(source, implementationTarget, assigner);
                if (!parameterBinding.isValid() || !methodDelegationBindingBuilder.append(parameterBinding)) {
                    return MethodBinding.Illegal.INSTANCE;
                }
            }
            return methodDelegationBindingBuilder.build(methodTermination);
        }
        
        @Override
        public String toString() {
            return this.candidate.toString();
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((Record)o).typing) && this.candidate.equals(((Record)o).candidate) && this.handlers.equals(((Record)o).handlers));
        }
        
        @Override
        public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.candidate.hashCode()) * 31 + this.handlers.hashCode()) * 31 + this.typing.hashCode();
        }
    }
    
    @SuppressFBWarnings(value = { "IC_SUPERCLASS_USES_SUBCLASS_DURING_INITIALIZATION" }, justification = "Safe initialization is implied.")
    public interface ParameterBinder<T extends Annotation>
    {
        public static final List<ParameterBinder<?>> DEFAULTS = Collections.unmodifiableList((List<? extends ParameterBinder<?>>)Arrays.asList(Argument.Binder.INSTANCE, AllArguments.Binder.INSTANCE, Origin.Binder.INSTANCE, This.Binder.INSTANCE, Super.Binder.INSTANCE, Default.Binder.INSTANCE, SuperCall.Binder.INSTANCE, SuperCallHandle.Binder.INSTANCE, DefaultCall.Binder.INSTANCE, DefaultCallHandle.Binder.INSTANCE, SuperMethod.Binder.INSTANCE, SuperMethodHandle.Binder.INSTANCE, DefaultMethod.Binder.INSTANCE, DefaultMethodHandle.Binder.INSTANCE, FieldValue.Binder.INSTANCE, FieldGetterHandle.Binder.INSTANCE, FieldSetterHandle.Binder.INSTANCE, StubValue.Binder.INSTANCE, Empty.Binder.INSTANCE));
        
        Class<T> getHandledType();
        
        ParameterBinding<?> bind(final AnnotationDescription.Loadable<T> p0, final MethodDescription p1, final ParameterDescription p2, final Implementation.Target p3, final Assigner p4, final Assigner.Typing p5);
        
        public abstract static class ForFixedValue<S extends Annotation> implements ParameterBinder<S>
        {
            public ParameterBinding<?> bind(final AnnotationDescription.Loadable<S> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
                final Object value = this.bind(annotation, source, target);
                if (value == null) {
                    return new ParameterBinding.Anonymous(DefaultValue.of(target.getType()));
                }
                final ConstantValue constant = ConstantValue.Simple.wrap(value);
                return new ParameterBinding.Anonymous(new StackManipulation.Compound(new StackManipulation[] { constant.toStackManipulation(), assigner.assign(constant.getTypeDescription().asGenericType(), target.getType(), typing) }));
            }
            
            @MaybeNull
            protected abstract Object bind(final AnnotationDescription.Loadable<S> p0, final MethodDescription p1, final ParameterDescription p2);
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class OfConstant<U extends Annotation> extends ForFixedValue<U>
            {
                private final Class<U> type;
                @MaybeNull
                @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                private final Object value;
                
                protected OfConstant(final Class<U> type, @MaybeNull final Object value) {
                    this.type = type;
                    this.value = value;
                }
                
                public static <V extends Annotation> ParameterBinder<V> of(final Class<V> type, @MaybeNull final Object value) {
                    return new OfConstant<V>(type, value);
                }
                
                public Class<U> getHandledType() {
                    return this.type;
                }
                
                @MaybeNull
                @Override
                protected Object bind(final AnnotationDescription.Loadable<U> annotation, final MethodDescription source, final ParameterDescription target) {
                    return this.value;
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    if (this == o) {
                        return true;
                    }
                    if (o == null) {
                        return false;
                    }
                    if (this.getClass() != o.getClass()) {
                        return false;
                    }
                    if (!this.type.equals(((OfConstant)o).type)) {
                        return false;
                    }
                    final Object value = this.value;
                    final Object value2 = ((OfConstant)o).value;
                    final Object o3;
                    final Object o2 = o3 = value;
                    if (value2 != null) {
                        if (o3 != null) {
                            if (!o2.equals(value2)) {
                                return false;
                            }
                            return true;
                        }
                    }
                    else if (o3 == null) {
                        return true;
                    }
                    return false;
                }
                
                @Override
                public int hashCode() {
                    final int n = (this.getClass().hashCode() * 31 + this.type.hashCode()) * 31;
                    final Object value = this.value;
                    if (value != null) {
                        final int n2 = n + value.hashCode();
                    }
                    return n;
                }
            }
        }
        
        public abstract static class ForFieldBinding<S extends Annotation> implements ParameterBinder<S>
        {
            protected static final String BEAN_PROPERTY = "";
            
            public ParameterBinding<?> bind(final AnnotationDescription.Loadable<S> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
                if (!this.declaringType(annotation).represents(Void.TYPE)) {
                    if (this.declaringType(annotation).isPrimitive() || this.declaringType(annotation).isArray()) {
                        throw new IllegalStateException("A primitive type or array type cannot declare a field: " + source);
                    }
                    if (!implementationTarget.getInstrumentedType().isAssignableTo(this.declaringType(annotation))) {
                        return ParameterBinding.Illegal.INSTANCE;
                    }
                }
                final FieldLocator fieldLocator = this.declaringType(annotation).represents(Void.TYPE) ? new FieldLocator.ForClassHierarchy(implementationTarget.getInstrumentedType()) : new FieldLocator.ForExactType(this.declaringType(annotation), implementationTarget.getInstrumentedType());
                final FieldLocator.Resolution resolution = this.fieldName(annotation).equals("") ? FieldLocator.Resolution.Simple.ofBeanAccessor(fieldLocator, source) : fieldLocator.locate(this.fieldName(annotation));
                return (resolution.isResolved() && (!source.isStatic() || resolution.getField().isStatic())) ? this.bind(resolution.getField(), annotation, source, target, implementationTarget, assigner) : ParameterBinding.Illegal.INSTANCE;
            }
            
            protected abstract String fieldName(final AnnotationDescription.Loadable<S> p0);
            
            protected abstract TypeDescription declaringType(final AnnotationDescription.Loadable<S> p0);
            
            protected abstract ParameterBinding<?> bind(final FieldDescription p0, final AnnotationDescription.Loadable<S> p1, final MethodDescription p2, final ParameterDescription p3, final Implementation.Target p4, final Assigner p5);
        }
    }
    
    @HashCodeAndEqualsPlugin.Enhance
    protected static class DelegationProcessor
    {
        private final Map<? extends TypeDescription, ? extends ParameterBinder<?>> parameterBinders;
        
        protected DelegationProcessor(final Map<? extends TypeDescription, ? extends ParameterBinder<?>> parameterBinders) {
            this.parameterBinders = parameterBinders;
        }
        
        protected static DelegationProcessor of(final List<? extends ParameterBinder<?>> parameterBinders) {
            final Map<TypeDescription, ParameterBinder<?>> parameterBinderMap = new HashMap<TypeDescription, ParameterBinder<?>>();
            for (final ParameterBinder<?> parameterBinder : parameterBinders) {
                if (parameterBinderMap.put(TypeDescription.ForLoadedType.of(parameterBinder.getHandledType()), parameterBinder) != null) {
                    throw new IllegalArgumentException("Attempt to bind two handlers to " + parameterBinder.getHandledType());
                }
            }
            return new DelegationProcessor(parameterBinderMap);
        }
        
        protected Handler prepare(final ParameterDescription target) {
            final Assigner.Typing typing = RuntimeType.Verifier.check(target);
            Handler handler = new Handler.Unbound(target, typing);
            for (final AnnotationDescription annotation : target.getDeclaredAnnotations()) {
                final ParameterBinder<?> parameterBinder = (ParameterBinder<?>)this.parameterBinders.get(annotation.getAnnotationType());
                if (parameterBinder != null && handler.isBound()) {
                    throw new IllegalStateException("Ambiguous binding for parameter annotated with two handled annotation types");
                }
                if (parameterBinder == null) {
                    continue;
                }
                handler = Handler.Bound.of(target, parameterBinder, annotation, typing);
            }
            return handler;
        }
        
        @Override
        public boolean equals(@MaybeNull final Object o) {
            return this == o || (o != null && this.getClass() == o.getClass() && this.parameterBinders.equals(((DelegationProcessor)o).parameterBinders));
        }
        
        @Override
        public int hashCode() {
            return this.getClass().hashCode() * 31 + this.parameterBinders.hashCode();
        }
        
        protected interface Handler
        {
            boolean isBound();
            
            ParameterBinding<?> bind(final MethodDescription p0, final Implementation.Target p1, final Assigner p2);
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Unbound implements Handler
            {
                private final ParameterDescription target;
                private final Assigner.Typing typing;
                
                protected Unbound(final ParameterDescription target, final Assigner.Typing typing) {
                    this.target = target;
                    this.typing = typing;
                }
                
                public boolean isBound() {
                    return false;
                }
                
                public ParameterBinding<?> bind(final MethodDescription source, final Implementation.Target implementationTarget, final Assigner assigner) {
                    return Argument.Binder.INSTANCE.bind((AnnotationDescription.Loadable<Argument>)AnnotationDescription.ForLoadedAnnotation.of(new DefaultArgument(this.target.getIndex())), source, this.target, implementationTarget, assigner, this.typing);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((Unbound)o).typing) && this.target.equals(((Unbound)o).target));
                }
                
                @Override
                public int hashCode() {
                    return (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.typing.hashCode();
                }
                
                protected static class DefaultArgument implements Argument
                {
                    private static final String VALUE = "value";
                    private static final String BINDING_MECHANIC = "bindingMechanic";
                    private final int parameterIndex;
                    
                    protected DefaultArgument(final int parameterIndex) {
                        this.parameterIndex = parameterIndex;
                    }
                    
                    public int value() {
                        return this.parameterIndex;
                    }
                    
                    public BindingMechanic bindingMechanic() {
                        return BindingMechanic.UNIQUE;
                    }
                    
                    public Class<Argument> annotationType() {
                        return Argument.class;
                    }
                    
                    @Override
                    public int hashCode() {
                        return (127 * "bindingMechanic".hashCode() ^ BindingMechanic.UNIQUE.hashCode()) + (127 * "value".hashCode() ^ this.parameterIndex);
                    }
                    
                    @Override
                    public boolean equals(@MaybeNull final Object other) {
                        return this == other || (other instanceof Argument && this.parameterIndex == ((Argument)other).value());
                    }
                    
                    @Override
                    public String toString() {
                        return "@" + Argument.class.getName() + "(bindingMechanic=" + BindingMechanic.UNIQUE + ", value=" + this.parameterIndex + ")";
                    }
                }
            }
            
            @HashCodeAndEqualsPlugin.Enhance
            public static class Bound<T extends Annotation> implements Handler
            {
                private final ParameterDescription target;
                private final ParameterBinder<T> parameterBinder;
                private final AnnotationDescription.Loadable<T> annotation;
                private final Assigner.Typing typing;
                
                protected Bound(final ParameterDescription target, final ParameterBinder<T> parameterBinder, final AnnotationDescription.Loadable<T> annotation, final Assigner.Typing typing) {
                    this.target = target;
                    this.parameterBinder = parameterBinder;
                    this.annotation = annotation;
                    this.typing = typing;
                }
                
                protected static Handler of(final ParameterDescription target, final ParameterBinder<?> parameterBinder, final AnnotationDescription annotation, final Assigner.Typing typing) {
                    return new Bound<Object>(target, parameterBinder, annotation.prepare(parameterBinder.getHandledType()), typing);
                }
                
                public boolean isBound() {
                    return true;
                }
                
                public ParameterBinding<?> bind(final MethodDescription source, final Implementation.Target implementationTarget, final Assigner assigner) {
                    return this.parameterBinder.bind(this.annotation, source, this.target, implementationTarget, assigner, this.typing);
                }
                
                @Override
                public boolean equals(@MaybeNull final Object o) {
                    return this == o || (o != null && this.getClass() == o.getClass() && this.typing.equals(((Bound)o).typing) && this.target.equals(((Bound)o).target) && this.parameterBinder.equals(((Bound)o).parameterBinder) && this.annotation.equals(((Bound)o).annotation));
                }
                
                @Override
                public int hashCode() {
                    return (((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.parameterBinder.hashCode()) * 31 + this.annotation.hashCode()) * 31 + this.typing.hashCode();
                }
            }
        }
    }
}
