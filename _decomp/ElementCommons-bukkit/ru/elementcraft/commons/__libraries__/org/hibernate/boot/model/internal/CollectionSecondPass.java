// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Selectable;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.IndexedCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SecondPass;

public abstract class CollectionSecondPass implements SecondPass
{
    private static final CoreMessageLogger LOG;
    private final Collection collection;
    
    public CollectionSecondPass(final Collection collection) {
        this.collection = collection;
    }
    
    @Override
    public void doSecondPass(final Map<String, PersistentClass> persistentClasses) throws MappingException {
        if (CollectionSecondPass.LOG.isDebugEnabled()) {
            CollectionSecondPass.LOG.debugf("Second pass for collection: %s", this.collection.getRole());
        }
        this.secondPass(persistentClasses);
        this.collection.createAllKeys();
        if (CollectionSecondPass.LOG.isDebugEnabled()) {
            String msg = "Mapped collection key: " + columns(this.collection.getKey());
            if (this.collection.isIndexed()) {
                msg = msg + ", index: " + columns(((IndexedCollection)this.collection).getIndex());
            }
            if (this.collection.isOneToMany()) {
                msg = msg + ", one-to-many: " + ((OneToMany)this.collection.getElement()).getReferencedEntityName();
            }
            else {
                msg = msg + ", element: " + columns(this.collection.getElement());
            }
            CollectionSecondPass.LOG.debug(msg);
        }
    }
    
    public abstract void secondPass(final Map<String, PersistentClass> p0) throws MappingException;
    
    private static String columns(final Value val) {
        final StringBuilder columns = new StringBuilder();
        for (final Selectable selectable : val.getSelectables()) {
            if (columns.length() > 0) {
                columns.append(", ");
            }
            columns.append(selectable.getText());
        }
        return columns.toString();
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, CollectionSecondPass.class.getName());
    }
}
