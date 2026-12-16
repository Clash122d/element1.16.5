// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.CollectionRemoveAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.pretty.MessageHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public abstract class ReattachVisitor extends ProxyVisitor
{
    private static final CoreMessageLogger LOG;
    private final Object ownerIdentifier;
    private final Object owner;
    
    public ReattachVisitor(final EventSource session, final Object ownerIdentifier, final Object owner) {
        super(session);
        this.ownerIdentifier = ownerIdentifier;
        this.owner = owner;
    }
    
    final Object getOwnerIdentifier() {
        return this.ownerIdentifier;
    }
    
    final Object getOwner() {
        return this.owner;
    }
    
    @Override
    Object processComponent(final Object component, final CompositeType componentType) throws HibernateException {
        final Type[] types = componentType.getSubtypes();
        if (component == null) {
            this.processValues(new Object[types.length], types);
        }
        else {
            super.processComponent(component, componentType);
        }
        return null;
    }
    
    void removeCollection(final CollectionPersister role, final Object collectionKey, final EventSource source) throws HibernateException {
        if (ReattachVisitor.LOG.isTraceEnabled()) {
            ReattachVisitor.LOG.tracev("Collection dereferenced while transient {0}", MessageHelper.collectionInfoString(role, this.ownerIdentifier, source.getFactory()));
        }
        source.getActionQueue().addAction(new CollectionRemoveAction(this.owner, role, collectionKey, false, source));
    }
    
    final Object extractCollectionKeyFromOwner(final CollectionPersister role) {
        if (role.getCollectionType().useLHSPrimaryKey()) {
            return this.ownerIdentifier;
        }
        return role.getOwnerEntityPersister().getPropertyValue(this.owner, role.getCollectionType().getLHSPropertyName());
    }
    
    static {
        LOG = CoreLogging.messageLogger(ReattachVisitor.class);
    }
}
