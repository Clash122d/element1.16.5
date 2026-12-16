// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.RootTableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;

public interface Loadable extends ModelPart, RootTableGroupProducer
{
    String getRootPathName();
    
    @Deprecated(forRemoval = true)
    default boolean isAffectedByInfluencers(final LoadQueryInfluencers influencers) {
        return this.isAffectedByInfluencers(influencers, false);
    }
    
    default boolean isAffectedByInfluencers(final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKeyFilters) {
        return this.isAffectedByEntityGraph(influencers) || this.isAffectedByEnabledFetchProfiles(influencers) || this.isAffectedByEnabledFilters(influencers, onlyApplyForLoadByKeyFilters) || this.isAffectedByBatchSize(influencers);
    }
    
    default boolean isNotAffectedByInfluencers(final LoadQueryInfluencers influencers) {
        return !this.isAffectedByEntityGraph(influencers) && !this.isAffectedByEnabledFetchProfiles(influencers) && !this.isAffectedByEnabledFilters(influencers) && !this.isAffectedByBatchSize(influencers) && influencers.getEnabledCascadingFetchProfile() == null;
    }
    
    default boolean isAffectedByBatchSize(final LoadQueryInfluencers influencers) {
        return influencers.getBatchSize() > 0 && influencers.getBatchSize() != this.getBatchSize();
    }
    
    int getBatchSize();
    
    @Deprecated(forRemoval = true)
    default boolean isAffectedByEnabledFilters(final LoadQueryInfluencers influencers) {
        return this.isAffectedByEnabledFilters(influencers, false);
    }
    
    boolean isAffectedByEnabledFilters(final LoadQueryInfluencers p0, final boolean p1);
    
    boolean isAffectedByEntityGraph(final LoadQueryInfluencers p0);
    
    boolean isAffectedByEnabledFetchProfiles(final LoadQueryInfluencers p0);
}
