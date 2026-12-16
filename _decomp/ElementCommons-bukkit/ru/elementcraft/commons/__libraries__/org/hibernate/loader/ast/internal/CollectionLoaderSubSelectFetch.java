// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.BatchFetchQueue;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.ResultsHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.ListResultsConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SubselectFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CollectionLoader;

public class CollectionLoaderSubSelectFetch implements CollectionLoader
{
    private final PluralAttributeMapping attributeMapping;
    private final SubselectFetch subselect;
    private final SelectStatement sqlAst;
    
    public CollectionLoaderSubSelectFetch(final PluralAttributeMapping attributeMapping, final DomainResult<?> cachedDomainResult, final SubselectFetch subselect, final SharedSessionContractImplementor session) {
        this.attributeMapping = attributeMapping;
        this.subselect = subselect;
        this.sqlAst = LoaderSelectBuilder.createSubSelectFetchSelect(attributeMapping, subselect, cachedDomainResult, session.getLoadQueryInfluencers(), LockOptions.NONE, jdbcParameter -> {}, session.getFactory());
        final QuerySpec querySpec = this.sqlAst.getQueryPart().getFirstQuerySpec();
        final TableGroup tableGroup2;
        final TableGroup tableGroup = tableGroup2 = querySpec.getFromClause().getRoots().get(0);
        final QuerySpec obj = querySpec;
        Objects.requireNonNull(obj);
        attributeMapping.applySoftDeleteRestrictions(tableGroup2, obj::applyPredicate);
    }
    
    @Override
    public PluralAttributeMapping getLoadable() {
        return this.attributeMapping;
    }
    
    protected SelectStatement getSqlAst() {
        return this.sqlAst;
    }
    
    @Override
    public PersistentCollection<?> load(final Object triggerKey, final SharedSessionContractImplementor session) {
        final CollectionKey collectionKey = new CollectionKey(this.attributeMapping.getCollectionDescriptor(), triggerKey);
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        final JdbcServices jdbcServices = sessionFactory.getJdbcServices();
        final JdbcEnvironment jdbcEnvironment = jdbcServices.getJdbcEnvironment();
        final SqlAstTranslatorFactory sqlAstTranslatorFactory = jdbcEnvironment.getSqlAstTranslatorFactory();
        final PersistenceContext persistenceContext = session.getPersistenceContext();
        final PersistentCollection<?> collection = persistenceContext.getCollection(collectionKey);
        this.attributeMapping.getCollectionDescriptor().getCollectionType().getKeyOfOwner(collection.getOwner(), session);
        final BatchFetchQueue batchFetchQueue = persistenceContext.getBatchFetchQueue();
        final EntityEntry ownerEntry = persistenceContext.getEntry(collection.getOwner());
        List<PersistentCollection<?>> subSelectFetchedCollections = null;
        if (ownerEntry != null) {
            final EntityKey triggerKeyOwnerKey = ownerEntry.getEntityKey();
            final SubselectFetch registeredFetch = batchFetchQueue.getSubselect(triggerKeyOwnerKey);
            if (registeredFetch != null) {
                subSelectFetchedCollections = (List<PersistentCollection<?>>)CollectionHelper.arrayList(registeredFetch.getResultingEntityKeys().size());
                for (final EntityKey key : registeredFetch.getResultingEntityKeys()) {
                    final PersistentCollection<?> containedCollection = persistenceContext.getCollection(new CollectionKey(this.attributeMapping.getCollectionDescriptor(), key.getIdentifier()));
                    if (containedCollection != null && containedCollection != collection) {
                        containedCollection.beginRead();
                        containedCollection.beforeInitialize(this.getLoadable().getCollectionDescriptor(), -1);
                        subSelectFetchedCollections.add(containedCollection);
                    }
                }
            }
        }
        final JdbcOperationQuerySelect jdbcSelect = sqlAstTranslatorFactory.buildSelectTranslator(sessionFactory, this.sqlAst).translate(this.subselect.getLoadingJdbcParameterBindings(), QueryOptions.NONE);
        final SubselectFetch.RegistrationHandler subSelectFetchableKeysHandler = SubselectFetch.createRegistrationHandler(batchFetchQueue, this.sqlAst, this.subselect.getLoadingJdbcParameters(), this.subselect.getLoadingJdbcParameterBindings());
        jdbcServices.getJdbcSelectExecutor().list(jdbcSelect, this.subselect.getLoadingJdbcParameterBindings(), new ExecutionContextWithSubselectFetchHandler(session, subSelectFetchableKeysHandler), RowTransformerStandardImpl.instance(), ListResultsConsumer.UniqueSemantic.NONE);
        if (subSelectFetchedCollections != null && !subSelectFetchedCollections.isEmpty()) {
            subSelectFetchedCollections.forEach(c -> {
                if (c.wasInitialized()) {
                    return;
                }
                else {
                    c.initializeEmptyCollection(this.getLoadable().getCollectionDescriptor());
                    ResultsHelper.finalizeCollectionLoading(persistenceContext, this.getLoadable().getCollectionDescriptor(), c, NullnessUtil.castNonNull(c.getKey()), true);
                    return;
                }
            });
            subSelectFetchedCollections.clear();
        }
        return collection;
    }
}
