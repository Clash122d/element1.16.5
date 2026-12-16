// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.ArgumentTypeResolver;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER })
public @interface Argument {
    int value();
    
    BindingMechanic bindingMechanic() default BindingMechanic.UNIQUE;
    
    public enum BindingMechanic
    {
        UNIQUE {
            @Override
            protected MethodDelegationBinder.ParameterBinding<?> makeBinding(final TypeDescription.Generic source, final TypeDescription.Generic target, final int sourceParameterIndex, final Assigner assigner, final Assigner.Typing typing, final int parameterOffset) {
                return MethodDelegationBinder.ParameterBinding.Unique.of(new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.of(source).loadFrom(parameterOffset), assigner.assign(source, target, typing) }), new ArgumentTypeResolver.ParameterIndexToken(sourceParameterIndex));
            }
        }, 
        ANONYMOUS {
            @Override
            protected MethodDelegationBinder.ParameterBinding<?> makeBinding(final TypeDescription.Generic source, final TypeDescription.Generic target, final int sourceParameterIndex, final Assigner assigner, final Assigner.Typing typing, final int parameterOffset) {
                return new MethodDelegationBinder.ParameterBinding.Anonymous(new StackManipulation.Compound(new StackManipulation[] { MethodVariableAccess.of(source).loadFrom(parameterOffset), assigner.assign(source, target, typing) }));
            }
        };
        
        protected abstract MethodDelegationBinder.ParameterBinding<?> makeBinding(final TypeDescription.Generic p0, final TypeDescription.Generic p1, final int p2, final Assigner p3, final Assigner.Typing p4, final int p5);
    }
    
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Argument>
    {
        INSTANCE;
        
        private static final MethodDescription.InDefinedShape VALUE;
        private static final MethodDescription.InDefinedShape BINDING_MECHANIC;
        
        public Class<Argument> getHandledType() {
            return Argument.class;
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<Argument> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            if (annotation.getValue(Binder.VALUE).resolve((Class<? extends Integer>)Integer.class) < 0) {
                throw new IllegalArgumentException("@Argument annotation on " + target + " specifies negative index");
            }
            if (source.getParameters().size() <= annotation.getValue(Binder.VALUE).resolve((Class<? extends Integer>)Integer.class)) {
                return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
            }
            return annotation.getValue(Binder.BINDING_MECHANIC).load(Argument.class.getClassLoader()).resolve((Class<? extends BindingMechanic>)BindingMechanic.class).makeBinding(source.getParameters().get(annotation.getValue(Binder.VALUE).resolve((Class<? extends Integer>)Integer.class)).getType(), target.getType(), annotation.getValue(Binder.VALUE).resolve((Class<? extends Integer>)Integer.class), assigner, typing, source.getParameters().get(annotation.getValue(Binder.VALUE).resolve((Class<? extends Integer>)Integer.class)).getOffset());
        }
        
        static {
            final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(Argument.class).getDeclaredMethods();
            VALUE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("value")).getOnly();
            BINDING_MECHANIC = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("bindingMechanic")).getOnly();
        }
    }
}
