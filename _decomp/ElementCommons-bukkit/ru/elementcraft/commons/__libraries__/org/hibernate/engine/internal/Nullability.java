// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyValueException;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public final class Nullability
{
    private final SharedSessionContractImplementor session;
    private final boolean checkNullability;
    
    public Nullability(final SharedSessionContractImplementor session) {
        this.session = session;
        this.checkNullability = session.getFactory().getSessionFactoryOptions().isCheckNullability();
    }
    
    public void checkNullability(final Object[] values, final EntityPersister persister, final boolean isUpdate) {
        this.checkNullability(values, persister, isUpdate ? NullabilityCheckType.UPDATE : NullabilityCheckType.CREATE);
    }
    
    public void checkNullability(final Object[] values, final EntityPersister persister, final NullabilityCheckType checkType) {
        if (this.checkNullability) {
            final boolean[] nullability = persister.getPropertyNullability();
            final boolean[] checkability = (checkType == NullabilityCheckType.CREATE) ? persister.getPropertyInsertability() : persister.getPropertyUpdateability();
            final Type[] propertyTypes = persister.getPropertyTypes();
            final Generator[] generators = persister.getEntityMetamodel().getGenerators();
            for (int i = 0; i < values.length; ++i) {
                if (checkability[i] && values[i] != LazyPropertyInitializer.UNFETCHED_PROPERTY && !generated(generators[i])) {
                    final Object value = values[i];
                    if (!nullability[i] && value == null) {
                        throw new PropertyValueException("not-null property references a null or transient value", persister.getEntityName(), persister.getPropertyNames()[i]);
                    }
                    if (value != null) {
                        final String breakProperties = this.checkSubElementsNullability(propertyTypes[i], value);
                        if (breakProperties != null) {
                            throw new PropertyValueException("not-null property references a null or transient value", persister.getEntityName(), buildPropertyPath(persister.getPropertyNames()[i], breakProperties));
                        }
                    }
                }
            }
        }
    }
    
    private static boolean generated(final Generator generator) {
        return generator != null && generator.generatesSometimes();
    }
    
    private String checkSubElementsNullability(final Type propertyType, final Object value) throws HibernateException {
        if (propertyType instanceof AnyType) {
            return this.checkComponentNullability(value, (CompositeType)propertyType);
        }
        if (propertyType instanceof ComponentType) {
            return this.checkComponentNullability(value, (CompositeType)propertyType);
        }
        if (propertyType instanceof CollectionType) {
            final CollectionType collectionType = (CollectionType)propertyType;
            final Type collectionElementType = collectionType.getElementType(this.session.getFactory());
            if (collectionElementType instanceof ComponentType || collectionElementType instanceof AnyType) {
                final CompositeType componentType = (CompositeType)collectionElementType;
                final Iterator<?> itr = CascadingActions.getLoadedElementsIterator(this.session, collectionType, value);
                while (itr.hasNext()) {
                    final Object compositeElement = itr.next();
                    if (compositeElement != null) {
                        return this.checkComponentNullability(compositeElement, componentType);
                    }
                }
            }
        }
        return null;
    }
    
    private String checkComponentNullability(final Object value, final CompositeType compositeType) throws HibernateException {
        if (compositeType instanceof AnyType) {
            return null;
        }
        final boolean[] nullability = compositeType.getPropertyNullability();
        if (nullability != null) {
            final Object[] subValues = compositeType.getPropertyValues(value, this.session);
            final Type[] propertyTypes = compositeType.getSubtypes();
            for (int i = 0; i < subValues.length; ++i) {
                final Object subValue = subValues[i];
                if (!nullability[i] && subValue == null) {
                    return compositeType.getPropertyNames()[i];
                }
                if (subValue != null) {
                    final String breakProperties = this.checkSubElementsNullability(propertyTypes[i], subValue);
                    if (breakProperties != null) {
                        return buildPropertyPath(compositeType.getPropertyNames()[i], breakProperties);
                    }
                }
            }
        }
        return null;
    }
    
    private static String buildPropertyPath(final String parent, final String child) {
        return parent + "." + child;
    }
    
    public enum NullabilityCheckType
    {
        CREATE, 
        UPDATE, 
        DELETE;
    }
}
