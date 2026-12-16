// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.Arrays;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentArrayHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.lang.reflect.Array;

public class ArrayType extends CollectionType
{
    private final Class<?> elementClass;
    private final Class<?> arrayClass;
    
    public ArrayType(final String role, final String propertyRef, final Class<?> elementClass) {
        super(role, propertyRef);
        this.elementClass = elementClass;
        this.arrayClass = Array.newInstance(elementClass, 0).getClass();
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return this.arrayClass;
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.ARRAY;
    }
    
    @Override
    public PersistentCollection<?> instantiate(final SharedSessionContractImplementor session, final CollectionPersister persister, final Object key) throws HibernateException {
        return new PersistentArrayHolder<Object>(session, persister);
    }
    
    @Override
    public Iterator<?> getElementsIterator(final Object collection) {
        return Arrays.asList((Object[])collection).iterator();
    }
    
    @Override
    public PersistentCollection<?> wrap(final SharedSessionContractImplementor session, final Object array) {
        return new PersistentArrayHolder<Object>(session, array);
    }
    
    @Override
    public boolean isArrayType() {
        return true;
    }
    
    @Override
    public String toLoggableString(final Object value, final SessionFactoryImplementor factory) throws HibernateException {
        if (value == null) {
            return "null";
        }
        final int length = Array.getLength(value);
        final List<String> list = new ArrayList<String>(length);
        final Type elemType = this.getElementType(factory);
        for (int i = 0; i < length; ++i) {
            final Object element = Array.get(value, i);
            if (element == LazyPropertyInitializer.UNFETCHED_PROPERTY || !Hibernate.isInitialized(element)) {
                list.add("<uninitialized>");
            }
            else {
                list.add(elemType.toLoggableString(element, factory));
            }
        }
        return list.toString();
    }
    
    public Object instantiateResult(final Object original) {
        return Array.newInstance(this.elementClass, Array.getLength(original));
    }
    
    @Override
    public Object replaceElements(final Object original, Object target, final Object owner, final Map copyCache, final SharedSessionContractImplementor session) throws HibernateException {
        final int length = Array.getLength(original);
        if (length != Array.getLength(target)) {
            target = this.instantiateResult(original);
        }
        final Type elemType = this.getElementType(session.getFactory());
        for (int i = 0; i < length; ++i) {
            Array.set(target, i, elemType.replace(Array.get(original, i), null, session, owner, copyCache));
        }
        return target;
    }
    
    @Override
    public Object instantiate(final int anticipatedSize) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Object indexOf(final Object array, final Object element) {
        for (int length = Array.getLength(array), i = 0; i < length; ++i) {
            if (Array.get(array, i) == element) {
                return i;
            }
        }
        return null;
    }
    
    @Override
    protected boolean initializeImmediately() {
        return true;
    }
    
    @Override
    public boolean hasHolder() {
        return true;
    }
}
