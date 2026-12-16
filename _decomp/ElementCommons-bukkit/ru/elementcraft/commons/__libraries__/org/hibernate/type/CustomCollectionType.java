// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.util.Map;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.LoggableUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserCollectionType;

public class CustomCollectionType extends CollectionType
{
    private final UserCollectionType userType;
    private final boolean customLogging;
    
    public CustomCollectionType(final ManagedBean<? extends UserCollectionType> userTypeBean, final String role, final String foreignKeyPropertyName) {
        super(role, foreignKeyPropertyName);
        this.userType = (UserCollectionType)userTypeBean.getBeanInstance();
        this.customLogging = (this.userType instanceof LoggableUserType);
    }
    
    @Override
    public Class<?> getReturnedClass() {
        return this.userType.instantiate(-1).getClass();
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return this.userType.getClassification();
    }
    
    @Override
    public PersistentCollection<?> instantiate(final SharedSessionContractImplementor session, final CollectionPersister persister, final Object key) throws HibernateException {
        return this.userType.instantiate(session, persister);
    }
    
    @Override
    public PersistentCollection<?> wrap(final SharedSessionContractImplementor session, final Object collection) {
        return this.userType.wrap(session, collection);
    }
    
    @Override
    public Object instantiate(final int anticipatedType) {
        return this.userType.instantiate(anticipatedType);
    }
    
    @Override
    public Iterator<?> getElementsIterator(final Object collection) {
        return this.userType.getElementsIterator(collection);
    }
    
    @Override
    public boolean contains(final Object collection, final Object entity, final SharedSessionContractImplementor session) {
        return this.userType.contains(collection, entity);
    }
    
    @Override
    public Object indexOf(final Object collection, final Object entity) {
        return this.userType.indexOf(collection, entity);
    }
    
    @Override
    public Object replaceElements(final Object original, final Object target, final Object owner, final Map copyCache, final SharedSessionContractImplementor session) throws HibernateException {
        final CollectionPersister cp = session.getFactory().getRuntimeMetamodels().getMappingMetamodel().getCollectionDescriptor(this.getRole());
        return this.userType.replaceElements(original, target, cp, owner, copyCache, session);
    }
    
    @Override
    protected String renderLoggableString(final Object value, final SessionFactoryImplementor factory) throws HibernateException {
        if (this.customLogging) {
            return ((LoggableUserType)this.userType).toLoggableString(value, factory);
        }
        return super.renderLoggableString(value, factory);
    }
    
    public UserCollectionType getUserType() {
        return this.userType;
    }
}
