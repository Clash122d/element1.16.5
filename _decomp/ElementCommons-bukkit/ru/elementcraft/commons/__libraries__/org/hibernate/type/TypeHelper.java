// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBackRefImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class TypeHelper
{
    private TypeHelper() {
    }
    
    public static void deepCopy(final Object[] values, final Type[] types, final boolean[] copy, final Object[] target, final SharedSessionContractImplementor session) {
        for (int i = 0; i < types.length; ++i) {
            if (copy[i]) {
                if (values[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY || values[i] == PropertyAccessStrategyBackRefImpl.UNKNOWN) {
                    target[i] = values[i];
                }
                else {
                    target[i] = types[i].deepCopy(values[i], session.getFactory());
                }
            }
        }
    }
    
    public static Object[] replace(final Object[] original, final Object[] target, final Type[] types, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) {
        final Object[] copied = new Object[original.length];
        for (int i = 0; i < types.length; ++i) {
            if (original[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY || original[i] == PropertyAccessStrategyBackRefImpl.UNKNOWN) {
                copied[i] = target[i];
            }
            else if (target[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                copied[i] = types[i].replace(original[i], null, session, owner, copyCache);
            }
            else {
                copied[i] = types[i].replace(original[i], target[i], session, owner, copyCache);
            }
        }
        return copied;
    }
    
    public static void replace(final EntityPersister persister, final Object entity, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache) {
        final Object[] values = persister.getValues(entity);
        final Type[] types = persister.getPropertyTypes();
        for (int i = 0; i < types.length; ++i) {
            final Object oldValue = values[i];
            final Object newValue;
            if (oldValue != LazyPropertyInitializer.UNFETCHED_PROPERTY && oldValue != PropertyAccessStrategyBackRefImpl.UNKNOWN && (newValue = types[i].replace(values[i], values[i], session, owner, copyCache)) != oldValue) {
                persister.setValue(entity, i, newValue);
            }
        }
    }
    
    public static Object[] replace(final Object[] original, final Object[] target, final Type[] types, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache, final ForeignKeyDirection foreignKeyDirection) {
        final Object[] copied = new Object[original.length];
        for (int i = 0; i < types.length; ++i) {
            if (original[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY || original[i] == PropertyAccessStrategyBackRefImpl.UNKNOWN) {
                copied[i] = target[i];
            }
            else if (target[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY) {
                copied[i] = types[i].replace(original[i], null, session, owner, copyCache, foreignKeyDirection);
            }
            else {
                copied[i] = types[i].replace(original[i], target[i], session, owner, copyCache, foreignKeyDirection);
            }
        }
        return copied;
    }
    
    public static Object[] replaceAssociations(final Object[] original, final Object[] target, final Type[] types, final SharedSessionContractImplementor session, final Object owner, final Map<Object, Object> copyCache, final ForeignKeyDirection foreignKeyDirection) {
        final Object[] copied = new Object[original.length];
        for (int i = 0; i < types.length; ++i) {
            final Object currentOriginal = original[i];
            if (currentOriginal == LazyPropertyInitializer.UNFETCHED_PROPERTY || currentOriginal == PropertyAccessStrategyBackRefImpl.UNKNOWN) {
                copied[i] = target[i];
            }
            else {
                final Type type = types[i];
                if (type instanceof EntityType || type instanceof CollectionType || type instanceof AnyType) {
                    copied[i] = types[i].replace(currentOriginal, target[i], session, owner, copyCache, foreignKeyDirection);
                }
                else {
                    if (type instanceof ComponentType) {
                        final ComponentType compositeType = (ComponentType)type;
                        if (target[i] != null) {
                            final Object[] objects = replaceCompositeAssociations(session, copyCache, foreignKeyDirection, target[i], currentOriginal, compositeType);
                            target[i] = compositeType.replacePropertyValues(target[i], objects, session);
                        }
                    }
                    copied[i] = target[i];
                }
            }
        }
        return copied;
    }
    
    private static Object[] replaceCompositeAssociations(final SharedSessionContractImplementor session, final Map<Object, Object> copyCache, final ForeignKeyDirection foreignKeyDirection, final Object target, final Object currentOriginal, final ComponentType compositeType) {
        final Type[] subtypes = compositeType.getSubtypes();
        return replaceAssociations((currentOriginal == null) ? new Object[subtypes.length] : compositeType.getPropertyValues(currentOriginal, session), (target == null) ? new Object[subtypes.length] : compositeType.getPropertyValues(target, session), subtypes, session, null, copyCache, foreignKeyDirection);
    }
}
