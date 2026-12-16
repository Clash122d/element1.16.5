// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Iterator;
import java.security.PrivilegedAction;
import java.security.AccessController;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.securitymanager.SystemSecurityManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.AccessibleObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.BytecodeLazyAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptable;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.LazyInitializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.LoadState;

public final class PersistenceUtilHelper
{
    private PersistenceUtilHelper() {
    }
    
    public static LoadState getLoadState(final Object reference) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(reference);
        if (lazyInitializer != null) {
            return lazyInitializer.isUninitialized() ? LoadState.NOT_LOADED : LoadState.LOADED;
        }
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(reference)) {
            return isInitialized(ManagedTypeHelper.asPersistentAttributeInterceptable(reference)) ? LoadState.LOADED : LoadState.NOT_LOADED;
        }
        if (reference instanceof LazyInitializable) {
            return ((LazyInitializable)reference).wasInitialized() ? LoadState.LOADED : LoadState.NOT_LOADED;
        }
        return LoadState.UNKNOWN;
    }
    
    private static boolean isInitialized(final PersistentAttributeInterceptable interceptable) {
        final BytecodeLazyAttributeInterceptor interceptor = extractInterceptor(interceptable);
        return interceptor == null || !interceptor.hasAnyUninitializedAttributes();
    }
    
    private static BytecodeLazyAttributeInterceptor extractInterceptor(final PersistentAttributeInterceptable interceptable) {
        return (BytecodeLazyAttributeInterceptor)interceptable.$$_hibernate_getInterceptor();
    }
    
    public static LoadState isLoadedWithoutReference(Object entity, final String attributeName, final MetadataCache cache) {
        boolean sureFromUs = false;
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(entity);
        if (lazyInitializer != null) {
            if (lazyInitializer.isUninitialized()) {
                return LoadState.NOT_LOADED;
            }
            entity = lazyInitializer.getImplementation();
            sureFromUs = true;
        }
        if (ManagedTypeHelper.isPersistentAttributeInterceptable(entity)) {
            final BytecodeLazyAttributeInterceptor interceptor = extractInterceptor(ManagedTypeHelper.asPersistentAttributeInterceptable(entity));
            final boolean isInitialized = interceptor == null || interceptor.isAttributeLoaded(attributeName);
            LoadState state;
            if (isInitialized && interceptor != null) {
                try {
                    state = getLoadState(getAttributeValue(entity, attributeName, cache));
                    if (state == LoadState.UNKNOWN) {
                        state = LoadState.LOADED;
                    }
                }
                catch (final AttributeExtractionException ignore) {
                    state = LoadState.UNKNOWN;
                }
            }
            else if (interceptor != null) {
                state = LoadState.NOT_LOADED;
            }
            else if (sureFromUs) {
                try {
                    state = getLoadState(getAttributeValue(entity, attributeName, cache));
                    if (state == LoadState.UNKNOWN) {
                        state = LoadState.LOADED;
                    }
                }
                catch (final AttributeExtractionException ignore) {
                    state = LoadState.UNKNOWN;
                }
            }
            else {
                state = LoadState.UNKNOWN;
            }
            return state;
        }
        return LoadState.UNKNOWN;
    }
    
    public static LoadState isLoadedWithReference(Object entity, final String attributeName, final MetadataCache cache) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(entity);
        if (lazyInitializer != null) {
            if (lazyInitializer.isUninitialized()) {
                return LoadState.NOT_LOADED;
            }
            entity = lazyInitializer.getImplementation();
        }
        try {
            return getLoadState(getAttributeValue(entity, attributeName, cache));
        }
        catch (final AttributeExtractionException ignore) {
            return LoadState.UNKNOWN;
        }
    }
    
    private static Object getAttributeValue(final Object entity, final String attributeName, final MetadataCache cache) {
        return cache.getClassMetadata(entity.getClass()).getAttributeAccess(attributeName).extractValue(entity);
    }
    
    private static Method getMethod(final Class<?> clazz, final String attributeName) {
        try {
            final char[] string = attributeName.toCharArray();
            string[0] = Character.toUpperCase(string[0]);
            final String casedAttributeName = new String(string);
            try {
                return clazz.getDeclaredMethod("get" + casedAttributeName, (Class<?>[])new Class[0]);
            }
            catch (final NoSuchMethodException e) {
                return clazz.getDeclaredMethod("is" + casedAttributeName, (Class<?>[])new Class[0]);
            }
        }
        catch (final NoSuchMethodException e2) {
            return null;
        }
    }
    
    public static class AttributeExtractionException extends HibernateException
    {
        public AttributeExtractionException(final String message) {
            super(message);
        }
        
        public AttributeExtractionException(final String message, final Throwable cause) {
            super(message, cause);
        }
    }
    
    public static class FieldAttributeAccess implements AttributeAccess
    {
        private final String name;
        private final Field field;
        
        public FieldAttributeAccess(final Field field) {
            this.name = field.getName();
            try {
                ReflectHelper.ensureAccessibility(field);
            }
            catch (final Exception e) {
                this.field = null;
                return;
            }
            this.field = field;
        }
        
        @Override
        public Object extractValue(final Object owner) {
            if (this.field == null) {
                throw new AttributeExtractionException("Attribute (field) " + this.name + " is not accessible");
            }
            try {
                return this.field.get(owner);
            }
            catch (final IllegalAccessException e) {
                throw new AttributeExtractionException("Unable to access attribute (field): " + this.field.getDeclaringClass().getName() + "#" + this.name, (Throwable)e);
            }
        }
    }
    
    public static class MethodAttributeAccess implements AttributeAccess
    {
        private final String name;
        private final Method method;
        
        public MethodAttributeAccess(final String attributeName, final Method method) {
            this.name = attributeName;
            try {
                ReflectHelper.ensureAccessibility(method);
            }
            catch (final Exception e) {
                this.method = null;
                return;
            }
            this.method = method;
        }
        
        @Override
        public Object extractValue(final Object owner) {
            if (this.method == null) {
                throw new AttributeExtractionException("Attribute (method) " + this.name + " is not accessible");
            }
            try {
                return this.method.invoke(owner, new Object[0]);
            }
            catch (final IllegalAccessException e) {
                throw new AttributeExtractionException("Unable to access attribute (method): " + this.method.getDeclaringClass().getName() + "#" + this.name, (Throwable)e);
            }
            catch (final InvocationTargetException e2) {
                throw new AttributeExtractionException("Unable to access attribute (method): " + this.method.getDeclaringClass().getName() + "#" + this.name, e2.getCause());
            }
        }
    }
    
    private static class NoSuchAttributeAccess implements AttributeAccess
    {
        private final Class<?> clazz;
        private final String attributeName;
        
        public NoSuchAttributeAccess(final Class<?> clazz, final String attributeName) {
            this.clazz = clazz;
            this.attributeName = attributeName;
        }
        
        @Override
        public Object extractValue(final Object owner) throws AttributeExtractionException {
            throw new AttributeExtractionException("No such attribute : " + this.clazz.getName() + "#" + this.attributeName);
        }
    }
    
    public static class ClassMetadataCache
    {
        private final Class<?> specifiedClass;
        private final List<Class<?>> classHierarchy;
        private final Map<String, AttributeAccess> attributeAccessMap;
        
        public ClassMetadataCache(final Class<?> clazz) {
            this.attributeAccessMap = new HashMap<String, AttributeAccess>();
            this.specifiedClass = clazz;
            this.classHierarchy = findClassHierarchy(clazz);
        }
        
        private static List<Class<?>> findClassHierarchy(final Class<?> clazz) {
            final List<Class<?>> classes = new ArrayList<Class<?>>();
            Class<?> current = clazz;
            do {
                classes.add(current);
                current = current.getSuperclass();
            } while (current != null);
            return classes;
        }
        
        public AttributeAccess getAttributeAccess(final String attributeName) {
            AttributeAccess attributeAccess = this.attributeAccessMap.get(attributeName);
            if (attributeAccess == null) {
                attributeAccess = this.buildAttributeAccess(attributeName);
                this.attributeAccessMap.put(attributeName, attributeAccess);
            }
            return attributeAccess;
        }
        
        private AttributeAccess buildAttributeAccess(final String attributeName) {
            final PrivilegedAction<AttributeAccess> action = (PrivilegedAction<AttributeAccess>)(() -> {
                this.classHierarchy.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final Class<?> clazz = iterator.next();
                    try {
                        return new FieldAttributeAccess(clazz.getDeclaredField(attributeName));
                    }
                    catch (final NoSuchFieldException e) {
                        final Method method = PersistenceUtilHelper.getMethod(clazz, attributeName);
                        if (method != null) {
                            return new MethodAttributeAccess(attributeName, method);
                        }
                        else {
                            continue;
                        }
                    }
                    break;
                }
                return new NoSuchAttributeAccess(this.specifiedClass, attributeName);
            });
            return SystemSecurityManager.isSecurityManagerEnabled() ? AccessController.doPrivileged(action) : action.run();
        }
    }
    
    public static final class MetadataCache implements Serializable
    {
        private final ClassValue<ClassMetadataCache> metadataCacheClassValue;
        
        public MetadataCache() {
            this(new MetadataClassValue());
        }
        
        private MetadataCache(final ClassValue<ClassMetadataCache> metadataCacheClassValue) {
            this.metadataCacheClassValue = metadataCacheClassValue;
        }
        
        Object writeReplace() throws ObjectStreamException {
            return new MetadataCache(null);
        }
        
        private Object readResolve() throws ObjectStreamException {
            return new MetadataCache();
        }
        
        ClassMetadataCache getClassMetadata(final Class<?> clazz) {
            return this.metadataCacheClassValue.get(clazz);
        }
    }
    
    private static final class MetadataClassValue extends ClassValue<ClassMetadataCache>
    {
        @Override
        protected ClassMetadataCache computeValue(final Class type) {
            return new ClassMetadataCache(type);
        }
    }
    
    public interface AttributeAccess
    {
        Object extractValue(final Object p0) throws AttributeExtractionException;
    }
}
