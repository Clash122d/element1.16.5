// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BagType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class FetchProfile
{
    private static final CoreMessageLogger LOG;
    private final String name;
    private final Map<String, Fetch> fetches;
    private boolean containsJoinFetchedCollection;
    private boolean containsJoinFetchedBag;
    private Fetch bagJoinFetch;
    
    public FetchProfile(final String name) {
        this.fetches = new HashMap<String, Fetch>();
        this.name = name;
    }
    
    @Deprecated(forRemoval = true)
    public void addFetch(final Association association, final String fetchStyleName) {
        this.addFetch(new Fetch(association, Fetch.Style.parse(fetchStyleName)));
    }
    
    @Deprecated(forRemoval = true)
    public void addFetch(final Association association, final Fetch.Style style) {
        this.addFetch(new Fetch(association, style));
    }
    
    @Internal
    public void addFetch(final Fetch fetch) {
        final Association association = fetch.getAssociation();
        final String role = association.getRole();
        final Type associationType = association.getOwner().getPropertyType(association.getAssociationPath());
        if (associationType instanceof CollectionType) {
            FetchProfile.LOG.tracev("Handling request to add collection fetch [{0}]", role);
            if (fetch.getMethod() == FetchStyle.JOIN) {
                if (associationType instanceof BagType && this.containsJoinFetchedCollection) {
                    FetchProfile.LOG.containsJoinFetchedCollection(role);
                    return;
                }
                if (this.containsJoinFetchedBag) {
                    if (this.bagJoinFetch != null && this.fetches.remove(this.bagJoinFetch.getAssociation().getRole()) != this.bagJoinFetch) {
                        FetchProfile.LOG.unableToRemoveBagJoinFetch();
                    }
                    this.bagJoinFetch = null;
                    this.containsJoinFetchedBag = false;
                }
                this.containsJoinFetchedCollection = true;
            }
        }
        this.fetches.put(role, fetch);
    }
    
    public String getName() {
        return this.name;
    }
    
    public Map<String, Fetch> getFetches() {
        return this.fetches;
    }
    
    public Fetch getFetchByRole(final String role) {
        return this.fetches.get(role);
    }
    
    @Deprecated(forRemoval = true)
    public boolean isContainsJoinFetchedCollection() {
        return this.containsJoinFetchedCollection;
    }
    
    @Deprecated(forRemoval = true)
    public boolean isContainsJoinFetchedBag() {
        return this.containsJoinFetchedBag;
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "FetchProfile[" + this.name;
    }
    
    public boolean hasSubselectLoadableCollectionsEnabled(final EntityPersister persister) {
        for (final Fetch fetch : this.getFetches().values()) {
            if (fetch.getMethod() == FetchStyle.SUBSELECT && fetch.getAssociation().getOwner() == persister) {
                return true;
            }
        }
        return false;
    }
    
    static {
        LOG = CoreLogging.messageLogger(FetchProfile.class);
    }
}
