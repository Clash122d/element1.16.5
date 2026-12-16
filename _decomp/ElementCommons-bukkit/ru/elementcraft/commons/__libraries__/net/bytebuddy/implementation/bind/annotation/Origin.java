// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.ByteCodeElement;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.TextConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.MethodDelegationBinder;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.Assigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.ParameterDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant.MethodConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.annotation.AnnotationDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.PARAMETER })
public @interface Origin {
    boolean cache() default true;
    
    boolean privileged() default false;
    
    public enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Origin>
    {
        INSTANCE;
        
        private static final MethodDescription.InDefinedShape CACHE;
        private static final MethodDescription.InDefinedShape PRIVILEGED;
        
        private static StackManipulation methodConstant(final AnnotationDescription.Loadable<Origin> annotation, final MethodDescription.InDefinedShape methodDescription) {
            final MethodConstant.CanCache methodConstant = annotation.getValue(Binder.PRIVILEGED).resolve((Class<? extends Boolean>)Boolean.class) ? MethodConstant.ofPrivileged(methodDescription) : MethodConstant.of(methodDescription);
            return annotation.getValue(Binder.CACHE).resolve((Class<? extends Boolean>)Boolean.class) ? methodConstant.cached() : methodConstant;
        }
        
        public Class<Origin> getHandledType() {
            return Origin.class;
        }
        
        public MethodDelegationBinder.ParameterBinding<?> bind(final AnnotationDescription.Loadable<Origin> annotation, final MethodDescription source, final ParameterDescription target, final Implementation.Target implementationTarget, final Assigner assigner, final Assigner.Typing typing) {
            final TypeDescription parameterType = target.getType().asErasure();
            if (parameterType.represents(Class.class)) {
                return new MethodDelegationBinder.ParameterBinding.Anonymous(ClassConstant.of(implementationTarget.getOriginType().asErasure()));
            }
            if (parameterType.represents(Method.class)) {
                return (MethodDelegationBinder.ParameterBinding<?>)(source.isMethod() ? new MethodDelegationBinder.ParameterBinding.Anonymous(methodConstant(annotation, ((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)source).asDefined())) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
            }
            if (parameterType.represents(Constructor.class)) {
                return (MethodDelegationBinder.ParameterBinding<?>)(source.isConstructor() ? new MethodDelegationBinder.ParameterBinding.Anonymous(methodConstant(annotation, ((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)source).asDefined())) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
            }
            if (JavaType.EXECUTABLE.getTypeStub().equals(parameterType)) {
                return new MethodDelegationBinder.ParameterBinding.Anonymous(methodConstant(annotation, ((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)source).asDefined()));
            }
            if (parameterType.represents(String.class)) {
                return new MethodDelegationBinder.ParameterBinding.Anonymous(new TextConstant(source.toString()));
            }
            if (parameterType.represents(Integer.TYPE)) {
                return new MethodDelegationBinder.ParameterBinding.Anonymous(IntegerConstant.forValue(source.getModifiers()));
            }
            if (parameterType.equals(JavaType.METHOD_HANDLE.getTypeStub())) {
                return new MethodDelegationBinder.ParameterBinding.Anonymous(JavaConstant.MethodHandle.of(((ByteCodeElement.TypeDependant<MethodDescription.InDefinedShape, S>)source).asDefined()).toStackManipulation());
            }
            if (parameterType.equals(JavaType.METHOD_TYPE.getTypeStub())) {
                return new MethodDelegationBinder.ParameterBinding.Anonymous(JavaConstant.MethodType.of(((ByteCodeElement.TypeDependant<MethodDescription, S>)source).asDefined()).toStackManipulation());
            }
            if (parameterType.equals(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub())) {
                return new MethodDelegationBinder.ParameterBinding.Anonymous(MethodInvocation.lookup());
            }
            throw new IllegalStateException("The " + target + " method's " + target.getIndex() + " parameter is annotated with a Origin annotation with an argument not representing a Class, Method, Constructor, String, int, MethodType or MethodHandle type");
        }
        
        static {
            final MethodList<MethodDescription.InDefinedShape> methods = TypeDescription.ForLoadedType.of(Origin.class).getDeclaredMethods();
            CACHE = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("cache")).getOnly();
            PRIVILEGED = (MethodDescription.InDefinedShape)methods.filter(ElementMatchers.named("privileged")).getOnly();
        }
    }
}
