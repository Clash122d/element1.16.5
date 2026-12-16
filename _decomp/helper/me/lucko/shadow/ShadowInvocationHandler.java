// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.AnnotatedElement;
import java.lang.annotation.Annotation;
import java.util.Objects;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationHandler;

final class ShadowInvocationHandler implements InvocationHandler
{
    private static final Method GET_SHADOW_TARGET_METHOD;
    private static final Method GET_SHADOW_CLASS_METHOD;
    private static final Method OBJECT_TOSTRING_METHOD;
    private static final Method OBJECT_EQUALS_METHOD;
    private static final Method OBJECT_HASHCODE_METHOD;
    private final ShadowFactory shadowFactory;
    private final ShadowDefinition shadow;
    private final Object handle;
    
    ShadowInvocationHandler(final ShadowFactory shadowFactory, final ShadowDefinition shadow, final Object handle) {
        this.shadowFactory = shadowFactory;
        this.shadow = shadow;
        this.handle = handle;
    }
    
    @Override
    public Object invoke(final Object shadowInstance, final Method shadowMethod, Object[] args) throws Throwable {
        if (ShadowInvocationHandler.GET_SHADOW_TARGET_METHOD.equals(shadowMethod)) {
            return this.handle;
        }
        if (ShadowInvocationHandler.GET_SHADOW_CLASS_METHOD.equals(shadowMethod)) {
            return this.shadow.getShadowClass();
        }
        if (ShadowInvocationHandler.OBJECT_TOSTRING_METHOD.equals(shadowMethod)) {
            return "Shadow(shadowClass=" + this.shadow.getShadowClass() + ", targetClass=" + this.shadow.getTargetClass() + ", target=" + this.handle + ")";
        }
        if (ShadowInvocationHandler.OBJECT_EQUALS_METHOD.equals(shadowMethod)) {
            final Object otherObject = args[0];
            if (otherObject == this) {
                return true;
            }
            if (!(otherObject instanceof Shadow)) {
                return false;
            }
            final Shadow other = (Shadow)otherObject;
            return this.shadow.getShadowClass().equals(other.getShadowClass()) && Objects.equals(this.handle, other.getShadowTarget());
        }
        else {
            if (ShadowInvocationHandler.OBJECT_HASHCODE_METHOD.equals(shadowMethod)) {
                return this.shadow.getShadowClass().hashCode() ^ Objects.hashCode(this.handle);
            }
            if (shadowMethod.isDefault()) {
                final Class<?> declaringClass = shadowMethod.getDeclaringClass();
                return PrivateMethodHandles.forClass(declaringClass).unreflectSpecial(shadowMethod, declaringClass).bindTo(shadowInstance).invokeWithArguments(args);
            }
            if (args == null) {
                args = new Object[0];
            }
            Object returnValue;
            if (shadowMethod.isAnnotationPresent(Field.class)) {
                final ShadowDefinition.TargetField targetField = this.shadow.findTargetField(shadowMethod);
                if (args.length == 0) {
                    returnValue = this.bindWithHandle(targetField.getterHandle(), shadowMethod).invoke();
                }
                else {
                    if (args.length != 1) {
                        throw new IllegalStateException("Unable to determine accessor type (getter/setter) for " + this.shadow.getTargetClass().getName() + "#" + shadowMethod.getName());
                    }
                    final MethodHandle setter = this.bindWithHandle(targetField.setterHandle(), shadowMethod);
                    final ShadowingStrategy.Unwrapper unwrapper = getUnwrapper(shadowMethod);
                    final Class<?> unwrappedType = unwrapper.unwrap(shadowMethod.getParameterTypes()[0], this.shadowFactory);
                    final Object value = unwrapper.unwrap(args[0], unwrappedType, this.shadowFactory);
                    setter.invokeWithArguments(value);
                    if (shadowMethod.getReturnType() == Void.TYPE) {
                        returnValue = null;
                    }
                    else {
                        returnValue = this.handle;
                    }
                }
            }
            else {
                final ShadowingStrategy.Unwrapper unwrapper2 = getUnwrapper(shadowMethod);
                final Class<?>[] unwrappedParameterTypes = unwrapper2.unwrapAll(shadowMethod.getParameterTypes(), this.shadowFactory);
                final Object[] unwrappedArguments = unwrapper2.unwrapAll(args, unwrappedParameterTypes, this.shadowFactory);
                final Class<?>[] unwrappedArgumentTypes = getArgumentTypes(unwrappedArguments, unwrappedParameterTypes);
                final ShadowDefinition.TargetMethod targetMethod = this.shadow.findTargetMethod(shadowMethod, unwrappedArgumentTypes);
                returnValue = this.bindWithHandle(targetMethod.handle(), shadowMethod).invokeWithArguments(unwrappedArguments);
            }
            final ShadowingStrategy.Wrapper wrapper = getWrapper(shadowMethod);
            return wrapper.wrap(returnValue, shadowMethod.getReturnType(), this.shadowFactory);
        }
    }
    
    static Class<?>[] getArgumentTypes(final Object[] arguments, final Class<?>[] fallback) {
        final Class<?>[] types = new Class[arguments.length];
        for (int i = 0; i < arguments.length; ++i) {
            final Object arg = arguments[i];
            if (arg == null) {
                types[i] = ((fallback == null) ? Object.class : fallback[i]);
            }
            else {
                types[i] = arg.getClass();
            }
        }
        return types;
    }
    
    private static ShadowingStrategy.Wrapper getWrapper(final Method shadowMethod) {
        final ShadowingStrategy shadowingStrategy = shadowMethod.getAnnotation(ShadowingStrategy.class);
        ShadowingStrategy.Wrapper wrapper;
        if (shadowingStrategy == null || shadowingStrategy.wrapper() == ShadowingStrategy.Wrapper.class) {
            wrapper = ShadowingStrategy.ForShadows.INSTANCE;
        }
        else {
            wrapper = Reflection.getInstance(ShadowingStrategy.Wrapper.class, shadowingStrategy.wrapper());
        }
        return wrapper;
    }
    
    private static ShadowingStrategy.Unwrapper getUnwrapper(final Method shadowMethod) {
        final ShadowingStrategy shadowingStrategy = shadowMethod.getAnnotation(ShadowingStrategy.class);
        ShadowingStrategy.Unwrapper unwrapper;
        if (shadowingStrategy == null || shadowingStrategy.unwrapper() == ShadowingStrategy.Unwrapper.class) {
            unwrapper = ShadowingStrategy.ForShadows.INSTANCE;
        }
        else {
            unwrapper = Reflection.getInstance(ShadowingStrategy.Unwrapper.class, shadowingStrategy.unwrapper());
        }
        return unwrapper;
    }
    
    private MethodHandle bindWithHandle(final MethodHandle methodHandle, final AnnotatedElement annotatedElement) {
        if (annotatedElement.isAnnotationPresent(Static.class)) {
            return methodHandle;
        }
        if (this.handle == null) {
            throw new IllegalStateException("Cannot call non-static method from a static shadow instance.");
        }
        return methodHandle.bindTo(this.handle);
    }
    
    static {
        try {
            GET_SHADOW_TARGET_METHOD = Shadow.class.getMethod("getShadowTarget", (Class<?>[])new Class[0]);
            GET_SHADOW_CLASS_METHOD = Shadow.class.getMethod("getShadowClass", (Class<?>[])new Class[0]);
            OBJECT_TOSTRING_METHOD = Object.class.getMethod("toString", (Class<?>[])new Class[0]);
            OBJECT_EQUALS_METHOD = Object.class.getMethod("equals", Object.class);
            OBJECT_HASHCODE_METHOD = Object.class.getMethod("hashCode", (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
