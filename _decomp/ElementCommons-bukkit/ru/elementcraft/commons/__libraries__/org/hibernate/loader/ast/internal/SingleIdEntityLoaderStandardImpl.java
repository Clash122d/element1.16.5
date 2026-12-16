// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CascadingFetchProfile;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.EnumMap;

public class SingleIdEntityLoaderStandardImpl<T> extends SingleIdEntityLoaderSupport<T>
{
    private final EnumMap<LockMode, SingleIdLoadPlan<T>> selectByLockMode;
    private EnumMap<CascadingFetchProfile, SingleIdLoadPlan<T>> selectByInternalCascadeProfile;
    private final BiFunction<LockOptions, LoadQueryInfluencers, SingleIdLoadPlan<T>> loadPlanCreator;
    
    public SingleIdEntityLoaderStandardImpl(final EntityMappingType entityDescriptor, final LoadQueryInfluencers loadQueryInfluencers) {
        this(entityDescriptor, loadQueryInfluencers, (lockOptions, influencers) -> createLoadPlan(entityDescriptor, lockOptions, influencers, influencers.getSessionFactory()));
    }
    
    protected SingleIdEntityLoaderStandardImpl(final EntityMappingType entityDescriptor, final LoadQueryInfluencers influencers, final BiFunction<LockOptions, LoadQueryInfluencers, SingleIdLoadPlan<T>> loadPlanCreator) {
        super(entityDescriptor, influencers.getSessionFactory());
        this.selectByLockMode = new EnumMap<LockMode, SingleIdLoadPlan<T>>(LockMode.class);
        this.loadPlanCreator = loadPlanCreator;
        final LockOptions lockOptions = LockOptions.NONE;
        final SingleIdLoadPlan<T> plan = loadPlanCreator.apply(LockOptions.NONE, influencers);
        if (this.isLoadPlanReusable(lockOptions, influencers)) {
            this.selectByLockMode.put(lockOptions.getLockMode(), plan);
        }
    }
    
    @Override
    public T load(final Object key, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        final SingleIdLoadPlan<T> loadPlan = this.resolveLoadPlan(lockOptions, session.getLoadQueryInfluencers(), session.getFactory());
        return loadPlan.load(key, readOnly, true, session);
    }
    
    @Override
    public T load(final Object key, final Object entityInstance, final LockOptions lockOptions, final Boolean readOnly, final SharedSessionContractImplementor session) {
        final SingleIdLoadPlan<T> loadPlan = this.resolveLoadPlan(lockOptions, session.getLoadQueryInfluencers(), session.getFactory());
        return loadPlan.load(key, entityInstance, readOnly, false, session);
    }
    
    @Internal
    public SingleIdLoadPlan<T> resolveLoadPlan(final LockOptions lockOptions, final LoadQueryInfluencers loadQueryInfluencers, final SessionFactoryImplementor sessionFactory) {
        if (this.getLoadable().isAffectedByEnabledFilters(loadQueryInfluencers, true)) {
            return this.loadPlanCreator.apply(lockOptions, loadQueryInfluencers);
        }
        if (loadQueryInfluencers.hasEnabledCascadingFetchProfile() && LockMode.PESSIMISTIC_READ.greaterThan(lockOptions.getLockMode())) {
            return this.getInternalCascadeLoadPlan(lockOptions, loadQueryInfluencers, sessionFactory);
        }
        return this.getRegularLoadPlan(lockOptions, loadQueryInfluencers, sessionFactory);
    }
    
    private SingleIdLoadPlan<T> getRegularLoadPlan(final LockOptions lockOptions, final LoadQueryInfluencers loadQueryInfluencers, final SessionFactoryImplementor sessionFactory) {
        if (!this.isLoadPlanReusable(lockOptions, loadQueryInfluencers)) {
            return this.loadPlanCreator.apply(lockOptions, loadQueryInfluencers);
        }
        final SingleIdLoadPlan<T> existing = this.selectByLockMode.get(lockOptions.getLockMode());
        if (existing != null) {
            return existing;
        }
        final SingleIdLoadPlan<T> plan = this.loadPlanCreator.apply(lockOptions, loadQueryInfluencers);
        this.selectByLockMode.put(lockOptions.getLockMode(), plan);
        return plan;
    }
    
    private SingleIdLoadPlan<T> getInternalCascadeLoadPlan(final LockOptions lockOptions, final LoadQueryInfluencers loadQueryInfluencers, final SessionFactoryImplementor sessionFactory) {
        final CascadingFetchProfile fetchProfile = loadQueryInfluencers.getEnabledCascadingFetchProfile();
        if (this.selectByInternalCascadeProfile == null) {
            this.selectByInternalCascadeProfile = new EnumMap<CascadingFetchProfile, SingleIdLoadPlan<T>>(CascadingFetchProfile.class);
        }
        else {
            final SingleIdLoadPlan<T> existing = this.selectByInternalCascadeProfile.get(fetchProfile);
            if (existing != null) {
                return existing;
            }
        }
        final SingleIdLoadPlan<T> plan = this.loadPlanCreator.apply(lockOptions, loadQueryInfluencers);
        this.selectByInternalCascadeProfile.put(fetchProfile, plan);
        return plan;
    }
    
    private boolean isLoadPlanReusable(final LockOptions lockOptions, final LoadQueryInfluencers loadQueryInfluencers) {
        return lockOptions.getTimeOut() == -1 && !this.getLoadable().isAffectedByEntityGraph(loadQueryInfluencers) && !this.getLoadable().isAffectedByEnabledFetchProfiles(loadQueryInfluencers);
    }
    
    private static <T> SingleIdLoadPlan<T> createLoadPlan(final EntityMappingType loadable, final LockOptions lockOptions, final LoadQueryInfluencers queryInfluencers, final SessionFactoryImplementor sessionFactory) {
        final JdbcParametersList.Builder jdbcParametersBuilder = JdbcParametersList.newBuilder();
        final List<? extends ModelPart> partsToSelect = null;
        final EntityIdentifierMapping identifierMapping = loadable.getIdentifierMapping();
        final DomainResult<?> cachedDomainResult = null;
        final int numberOfKeysToLoad = 1;
        final JdbcParametersList.Builder obj = jdbcParametersBuilder;
        Objects.requireNonNull(obj);
        final SelectStatement sqlAst = LoaderSelectBuilder.createSelect(loadable, partsToSelect, identifierMapping, cachedDomainResult, numberOfKeysToLoad, queryInfluencers, lockOptions, obj::add, sessionFactory);
        return new SingleIdLoadPlan<T>(loadable, loadable.getIdentifierMapping(), sqlAst, jdbcParametersBuilder.build(), lockOptions, sessionFactory);
    }
}
