// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.profile.FetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.UnknownProfileException;
import java.util.Set;
import java.util.Collections;
import java.util.Map;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.FilterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.SessionCreationOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import java.util.TreeMap;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CascadingFetchProfile;
import java.io.Serializable;

public class LoadQueryInfluencers implements Serializable
{
    private final SessionFactoryImplementor sessionFactory;
    private CascadingFetchProfile enabledCascadingFetchProfile;
    private HashSet<String> enabledFetchProfileNames;
    private TreeMap<String, Filter> enabledFilters;
    private boolean subselectFetchEnabled;
    private int batchSize;
    private final EffectiveEntityGraph effectiveEntityGraph;
    private Boolean readOnly;
    
    public LoadQueryInfluencers(final SessionFactoryImplementor sessionFactory) {
        this.batchSize = -1;
        this.sessionFactory = sessionFactory;
        this.batchSize = sessionFactory.getSessionFactoryOptions().getDefaultBatchFetchSize();
        this.subselectFetchEnabled = sessionFactory.getSessionFactoryOptions().isSubselectFetchEnabled();
        this.effectiveEntityGraph = new EffectiveEntityGraph();
    }
    
    public LoadQueryInfluencers(final SessionFactoryImplementor sessionFactory, final SessionCreationOptions options) {
        this.batchSize = -1;
        this.sessionFactory = sessionFactory;
        this.batchSize = options.getDefaultBatchFetchSize();
        this.subselectFetchEnabled = options.isSubselectFetchEnabled();
        this.effectiveEntityGraph = new EffectiveEntityGraph();
        for (final FilterDefinition filterDefinition : sessionFactory.getAutoEnabledFilters()) {
            final FilterImpl filter = new FilterImpl(filterDefinition);
            if (this.enabledFilters == null) {
                this.enabledFilters = new TreeMap<String, Filter>();
            }
            this.enabledFilters.put(filterDefinition.getFilterName(), filter);
        }
    }
    
    public EffectiveEntityGraph applyEntityGraph(final RootGraphImplementor<?> rootGraph, final GraphSemantic graphSemantic) {
        final EffectiveEntityGraph effectiveEntityGraph = this.getEffectiveEntityGraph();
        if (graphSemantic != null) {
            if (rootGraph == null) {
                throw new IllegalArgumentException("Graph semantic specified, but no RootGraph was supplied");
            }
            effectiveEntityGraph.applyGraph(rootGraph, graphSemantic);
        }
        return effectiveEntityGraph;
    }
    
    public SessionFactoryImplementor getSessionFactory() {
        return this.sessionFactory;
    }
    
    public <T> T fromInternalFetchProfile(final CascadingFetchProfile profile, final Supplier<T> supplier) {
        final CascadingFetchProfile previous = this.enabledCascadingFetchProfile;
        this.enabledCascadingFetchProfile = profile;
        try {
            return supplier.get();
        }
        finally {
            this.enabledCascadingFetchProfile = previous;
        }
    }
    
    public CascadingFetchProfile getEnabledCascadingFetchProfile() {
        return this.enabledCascadingFetchProfile;
    }
    
    public boolean hasEnabledCascadingFetchProfile() {
        return this.enabledCascadingFetchProfile != null;
    }
    
    public void setEnabledCascadingFetchProfile(final CascadingFetchProfile enabledCascadingFetchProfile) {
        this.enabledCascadingFetchProfile = enabledCascadingFetchProfile;
    }
    
    @Deprecated(since = "6.0")
    public String getInternalFetchProfile() {
        return this.getEnabledCascadingFetchProfile().getLegacyName();
    }
    
    @Deprecated(since = "6.0")
    public void setInternalFetchProfile(final String internalFetchProfile) {
        this.setEnabledCascadingFetchProfile(CascadingFetchProfile.fromLegacyName(internalFetchProfile));
    }
    
    public boolean hasEnabledFilters() {
        return this.enabledFilters != null && !this.enabledFilters.isEmpty();
    }
    
    public Map<String, Filter> getEnabledFilters() {
        final TreeMap<String, Filter> enabledFilters = this.enabledFilters;
        if (enabledFilters == null) {
            return Collections.emptyMap();
        }
        for (final Filter filter : enabledFilters.values()) {
            filter.validate();
        }
        return enabledFilters;
    }
    
    public Set<String> getEnabledFilterNames() {
        if (this.enabledFilters == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet((Set<? extends String>)this.enabledFilters.keySet());
    }
    
    public Filter getEnabledFilter(final String filterName) {
        if (this.enabledFilters == null) {
            return null;
        }
        return this.enabledFilters.get(filterName);
    }
    
    public Filter enableFilter(final String filterName) {
        final FilterImpl filter = new FilterImpl(this.sessionFactory.getFilterDefinition(filterName));
        if (this.enabledFilters == null) {
            this.enabledFilters = new TreeMap<String, Filter>();
        }
        this.enabledFilters.put(filterName, filter);
        return filter;
    }
    
    public void disableFilter(final String filterName) {
        if (this.enabledFilters != null) {
            this.enabledFilters.remove(filterName);
        }
    }
    
    public Object getFilterParameterValue(final String filterParameterName) {
        final String[] parsed = parseFilterParameterName(filterParameterName);
        if (this.enabledFilters == null) {
            throw new IllegalArgumentException("Filter [" + parsed[0] + "] currently not enabled");
        }
        final FilterImpl filter = this.enabledFilters.get(parsed[0]);
        if (filter == null) {
            throw new IllegalArgumentException("Filter [" + parsed[0] + "] currently not enabled");
        }
        return filter.getParameter(parsed[1]);
    }
    
    public static String[] parseFilterParameterName(final String filterParameterName) {
        final int dot = filterParameterName.lastIndexOf(46);
        if (dot <= 0) {
            throw new IllegalArgumentException("Invalid filter-parameter name format [" + filterParameterName + "]; expecting {filter-name}.{param-name}");
        }
        final String filterName = filterParameterName.substring(0, dot);
        final String parameterName = filterParameterName.substring(dot + 1);
        return new String[] { filterName, parameterName };
    }
    
    public boolean hasEnabledFetchProfiles() {
        return this.enabledFetchProfileNames != null && !this.enabledFetchProfileNames.isEmpty();
    }
    
    public Set<String> getEnabledFetchProfileNames() {
        return (this.enabledFetchProfileNames == null) ? Collections.emptySet() : this.enabledFetchProfileNames;
    }
    
    private void checkFetchProfileName(final String name) {
        if (!this.sessionFactory.containsFetchProfileDefinition(name)) {
            throw new UnknownProfileException(name);
        }
    }
    
    public boolean isFetchProfileEnabled(final String name) throws UnknownProfileException {
        this.checkFetchProfileName(name);
        return this.enabledFetchProfileNames != null && this.enabledFetchProfileNames.contains(name);
    }
    
    public void enableFetchProfile(final String name) throws UnknownProfileException {
        this.checkFetchProfileName(name);
        if (this.enabledFetchProfileNames == null) {
            this.enabledFetchProfileNames = new HashSet<String>();
        }
        this.enabledFetchProfileNames.add(name);
    }
    
    public void disableFetchProfile(final String name) throws UnknownProfileException {
        this.checkFetchProfileName(name);
        if (this.enabledFetchProfileNames != null) {
            this.enabledFetchProfileNames.remove(name);
        }
    }
    
    @Internal
    public HashSet<String> adjustFetchProfiles(final Set<String> disabledFetchProfiles, final Set<String> enabledFetchProfiles) {
        final HashSet<String> currentEnabledFetchProfileNames = this.enabledFetchProfileNames;
        HashSet<String> oldFetchProfiles;
        if (currentEnabledFetchProfileNames == null || currentEnabledFetchProfileNames.isEmpty()) {
            oldFetchProfiles = null;
        }
        else {
            oldFetchProfiles = new HashSet<String>(currentEnabledFetchProfileNames);
        }
        if (disabledFetchProfiles != null && this.enabledFetchProfileNames != null) {
            this.enabledFetchProfileNames.removeAll(disabledFetchProfiles);
        }
        if (enabledFetchProfiles != null) {
            if (this.enabledFetchProfileNames == null) {
                this.enabledFetchProfileNames = new HashSet<String>();
            }
            this.enabledFetchProfileNames.addAll((Collection<?>)enabledFetchProfiles);
        }
        return oldFetchProfiles;
    }
    
    @Internal
    public void setEnabledFetchProfileNames(final HashSet<String> enabledFetchProfileNames) {
        this.enabledFetchProfileNames = enabledFetchProfileNames;
    }
    
    public EffectiveEntityGraph getEffectiveEntityGraph() {
        return this.effectiveEntityGraph;
    }
    
    public Boolean getReadOnly() {
        return this.readOnly;
    }
    
    public void setReadOnly(final Boolean readOnly) {
        this.readOnly = readOnly;
    }
    
    public int getBatchSize() {
        return this.batchSize;
    }
    
    public void setBatchSize(final int batchSize) {
        this.batchSize = batchSize;
    }
    
    public int effectiveBatchSize(final CollectionPersister persister) {
        final int persisterBatchSize = persister.getBatchSize();
        return (persisterBatchSize >= 0) ? persisterBatchSize : this.batchSize;
    }
    
    public boolean effectivelyBatchLoadable(final CollectionPersister persister) {
        return persister.isBatchLoadable() || this.effectiveBatchSize(persister) > 1;
    }
    
    public int effectiveBatchSize(final EntityPersister persister) {
        final int persisterBatchSize = persister.getBatchSize();
        return (persisterBatchSize >= 0) ? persisterBatchSize : this.batchSize;
    }
    
    public boolean effectivelyBatchLoadable(final EntityPersister persister) {
        return persister.isBatchLoadable() || this.effectiveBatchSize(persister) > 1;
    }
    
    public boolean getSubselectFetchEnabled() {
        return this.subselectFetchEnabled;
    }
    
    public void setSubselectFetchEnabled(final boolean subselectFetchEnabled) {
        this.subselectFetchEnabled = subselectFetchEnabled;
    }
    
    public boolean effectiveSubselectFetchEnabled(final CollectionPersister persister) {
        return this.subselectFetchEnabled || persister.isSubselectLoadable() || this.isSubselectFetchEnabledInProfile(persister);
    }
    
    private boolean isSubselectFetchEnabledInProfile(final CollectionPersister persister) {
        if (this.hasEnabledFetchProfiles()) {
            for (final String profile : this.getEnabledFetchProfileNames()) {
                final FetchProfile fetchProfile = persister.getFactory().getFetchProfile(profile);
                if (fetchProfile != null) {
                    final Fetch fetch = fetchProfile.getFetchByRole(persister.getRole());
                    if (fetch != null && fetch.getMethod() == FetchStyle.SUBSELECT) {
                        return true;
                    }
                    continue;
                }
            }
        }
        return false;
    }
    
    public boolean hasSubselectLoadableCollections(final EntityPersister persister) {
        return persister.hasSubselectLoadableCollections() || (this.subselectFetchEnabled && persister.hasCollections()) || this.hasSubselectLoadableCollectionsEnabledInProfile(persister);
    }
    
    private boolean hasSubselectLoadableCollectionsEnabledInProfile(final EntityPersister persister) {
        if (this.hasEnabledFetchProfiles()) {
            for (final String profile : this.getEnabledFetchProfileNames()) {
                if (persister.getFactory().getFetchProfile(profile).hasSubselectLoadableCollectionsEnabled(persister)) {
                    return true;
                }
            }
        }
        return false;
    }
}
