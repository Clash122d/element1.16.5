// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.BytecodeLazyAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeTracker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeOwner;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Transient;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Access;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.lang.reflect.Field;

public class AccessStrategyHelper
{
    public static final int COMPOSITE_TRACKER_MASK = 1;
    public static final int COMPOSITE_OWNER = 2;
    public static final int PERSISTENT_ATTRIBUTE_INTERCEPTABLE_MASK = 4;
    
    public static Field fieldOrNull(final Class<?> containerJavaType, final String propertyName) {
        try {
            return ReflectHelper.findField(containerJavaType, propertyName);
        }
        catch (final PropertyNotFoundException e) {
            return null;
        }
    }
    
    public static AccessType getAccessType(final Class<?> containerJavaType, final String propertyName) {
        final Field field = fieldOrNull(containerJavaType, propertyName);
        final AccessType explicitAccessType = getExplicitAccessType(containerJavaType, propertyName, field);
        if (explicitAccessType != null) {
            return explicitAccessType;
        }
        final AccessType classAccessType = getAccessTypeOrNull(containerJavaType);
        if (classAccessType != null) {
            return classAccessType;
        }
        return (field != null) ? AccessType.FIELD : AccessType.PROPERTY;
    }
    
    public static AccessType getExplicitAccessType(final Class<?> containerClass, final String propertyName, final Field field) {
        if (ReflectHelper.isRecord(containerClass)) {
            try {
                containerClass.getMethod(propertyName, ReflectHelper.NO_PARAM_SIGNATURE);
                return AccessType.PROPERTY;
            }
            catch (final NoSuchMethodException ex) {}
        }
        if (field != null && field.isAnnotationPresent(Access.class) && !field.isAnnotationPresent(Transient.class) && !Modifier.isStatic(field.getModifiers())) {
            return AccessType.FIELD;
        }
        final Method getter = ReflectHelper.getterMethodOrNull(containerClass, propertyName);
        if (getter != null && getter.isAnnotationPresent(Access.class)) {
            return AccessType.PROPERTY;
        }
        return null;
    }
    
    protected static AccessType getAccessTypeOrNull(final AnnotatedElement element) {
        if (element == null) {
            return null;
        }
        final Access elementAccess = element.getAnnotation(Access.class);
        return (elementAccess == null) ? null : elementAccess.value();
    }
    
    public static int determineEnhancementState(final Class<?> containerClass, final Class<?> attributeType) {
        return (CompositeOwner.class.isAssignableFrom(containerClass) ? 2 : 0) | (CompositeTracker.class.isAssignableFrom(attributeType) ? 1 : 0) | (ManagedTypeHelper.isPersistentAttributeInterceptableType(containerClass) ? 4 : 0);
    }
    
    public static void handleEnhancedInjection(final Object target, final Object value, final int enhancementState, final String propertyName) {
        if ((enhancementState & 0x2) != 0x0 && (((enhancementState & 0x1) != 0x0 && value != null) || ManagedTypeHelper.isCompositeTracker(value))) {
            ManagedTypeHelper.asCompositeTracker(NullnessUtil.castNonNull(value)).$$_hibernate_setOwner(propertyName, ManagedTypeHelper.asCompositeOwner(target));
        }
        if ((enhancementState & 0x4) != 0x0) {
            final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(target).$$_hibernate_getInterceptor();
            if (interceptor instanceof BytecodeLazyAttributeInterceptor) {
                ((BytecodeLazyAttributeInterceptor)interceptor).attributeInitialized(propertyName);
            }
        }
    }
}
