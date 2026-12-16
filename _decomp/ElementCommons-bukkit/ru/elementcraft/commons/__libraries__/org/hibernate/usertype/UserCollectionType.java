// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import java.util.Map;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

public interface UserCollectionType
{
    CollectionClassification getClassification();
    
    Class<?> getCollectionClass();
    
    PersistentCollection<?> instantiate(final SharedSessionContractImplementor p0, final CollectionPersister p1) throws HibernateException;
    
    PersistentCollection<?> wrap(final SharedSessionContractImplementor p0, final Object p1);
    
    Iterator<?> getElementsIterator(final Object p0);
    
    boolean contains(final Object p0, final Object p1);
    
    Object indexOf(final Object p0, final Object p1);
    
    Object replaceElements(final Object p0, final Object p1, final CollectionPersister p2, final Object p3, final Map p4, final SharedSessionContractImplementor p5) throws HibernateException;
    
    Object instantiate(final int p0);
}
