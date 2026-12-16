// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import java.util.function.Function;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCrossJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.AliasCollisionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ParsingException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmTreeCreationLogger;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmAliasedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi.JpaCompliance;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;

public class SqmPathRegistryImpl implements SqmPathRegistry
{
    private final SqmCreationProcessingState associatedProcessingState;
    private final JpaCompliance jpaCompliance;
    private final Map<NavigablePath, SqmPath<?>> sqmPathByPath;
    private final Map<NavigablePath, SqmFrom<?, ?>> sqmFromByPath;
    private final Map<String, SqmFrom<?, ?>> sqmFromByAlias;
    private final List<SqmAliasedNode<?>> simpleSelectionNodes;
    
    public SqmPathRegistryImpl(final SqmCreationProcessingState associatedProcessingState) {
        this.sqmPathByPath = new HashMap<NavigablePath, SqmPath<?>>();
        this.sqmFromByPath = new HashMap<NavigablePath, SqmFrom<?, ?>>();
        this.sqmFromByAlias = new HashMap<String, SqmFrom<?, ?>>();
        this.simpleSelectionNodes = new ArrayList<SqmAliasedNode<?>>();
        this.associatedProcessingState = associatedProcessingState;
        this.jpaCompliance = associatedProcessingState.getCreationState().getCreationContext().getJpaMetamodel().getJpaCompliance();
    }
    
    @Override
    public void register(final SqmPath<?> sqmPath) {
        SqmTreeCreationLogger.LOGGER.tracef("SqmProcessingIndex#register(SqmPath) : %s", sqmPath.getNavigablePath());
        if (sqmPath instanceof SqmFrom) {
            final SqmFrom<?, ?> sqmFrom = (SqmFrom)sqmPath;
            this.registerByAliasOnly(sqmFrom);
            final SqmFrom<?, ?> previousFromByPath = this.sqmFromByPath.put(sqmPath.getNavigablePath(), sqmFrom);
            if (previousFromByPath != null) {
                throw new ParsingException(String.format(Locale.ROOT, "Registration for SqmFrom [%s] overrode previous registration: %s -> %s", sqmPath.getNavigablePath(), previousFromByPath, sqmFrom));
            }
        }
        final SqmPath<?> previousPath = this.sqmPathByPath.put(sqmPath.getNavigablePath(), sqmPath);
        if (previousPath instanceof SqmFrom) {
            throw new ParsingException(String.format(Locale.ROOT, "Registration for path [%s] overrode previous registration: %s -> %s", sqmPath.getNavigablePath(), previousPath, sqmPath));
        }
    }
    
    private static String fromPath(final SqmFrom<?, ?> sqmFrom, final boolean first) {
        final String path = sqmFrom.getNavigablePath().getLocalName();
        final String alias = sqmFrom.getExplicitAlias();
        String keyword;
        if (sqmFrom instanceof SqmRoot && first) {
            keyword = "from ";
        }
        else if (sqmFrom instanceof SqmJoin) {
            keyword = (first ? "join " : " join ");
        }
        else {
            keyword = (first ? "" : ", ");
        }
        return keyword + ((alias == null) ? path : (path + " as " + alias));
    }
    
    @Override
    public void registerByAliasOnly(final SqmFrom<?, ?> sqmFrom) {
        final String alias = sqmFrom.getExplicitAlias();
        if (alias != null) {
            final String aliasToUse = this.jpaCompliance.isJpaQueryComplianceEnabled() ? alias.toLowerCase(Locale.getDefault()) : alias;
            final SqmFrom<?, ?> previousFrom = this.sqmFromByAlias.put(aliasToUse, sqmFrom);
            if (previousFrom != null) {
                throw new AliasCollisionException(String.format(Locale.ENGLISH, "Duplicate identification variable '%s' in 'from' clause [%s%s]", alias, fromPath(previousFrom, true), fromPath(sqmFrom, false)));
            }
        }
    }
    
    @Override
    public <E> void replace(final SqmEntityJoin<E> sqmJoin, final SqmRoot<E> sqmRoot) {
        final String alias = sqmJoin.getExplicitAlias();
        if (alias != null) {
            final String aliasToUse = this.jpaCompliance.isJpaQueryComplianceEnabled() ? alias.toLowerCase(Locale.getDefault()) : alias;
            final SqmFrom<?, ?> previousFrom = this.sqmFromByAlias.put(aliasToUse, sqmJoin);
            if (previousFrom != null && !(previousFrom instanceof SqmRoot)) {
                throw new AliasCollisionException(String.format(Locale.ENGLISH, "Duplicate identification variable '%s' in 'join' clause [%s%s]", alias, fromPath(previousFrom, true), fromPath(sqmJoin, false)));
            }
        }
        final SqmFrom<?, ?> previousFromByPath = this.sqmFromByPath.put(sqmJoin.getNavigablePath(), sqmJoin);
        if (previousFromByPath != null && !(previousFromByPath instanceof SqmRoot)) {
            throw new ParsingException(String.format(Locale.ROOT, "Registration for SqmFrom [%s] overrode previous registration: %s -> %s", sqmJoin.getNavigablePath(), previousFromByPath, sqmJoin));
        }
        final SqmPath<?> previousPath = this.sqmPathByPath.put(sqmJoin.getNavigablePath(), sqmJoin);
        if (previousPath instanceof SqmFrom && !(previousPath instanceof SqmRoot)) {
            throw new ParsingException(String.format(Locale.ROOT, "Registration for path [%s] overrode previous registration: %s -> %s", sqmJoin.getNavigablePath(), previousPath, sqmJoin));
        }
    }
    
    @Override
    public <X extends SqmFrom<?, ?>> X findFromByPath(final NavigablePath navigablePath) {
        return (X)this.sqmFromByPath.get(navigablePath);
    }
    
    @Override
    public <X extends SqmFrom<?, ?>> X findFromByAlias(final String alias, final boolean searchParent) {
        final String localAlias = this.jpaCompliance.isJpaQueryComplianceEnabled() ? alias.toLowerCase(Locale.getDefault()) : alias;
        final SqmFrom<?, ?> registered = this.sqmFromByAlias.get(localAlias);
        if (registered != null) {
            return (X)registered;
        }
        SqmCreationProcessingState parentProcessingState = this.associatedProcessingState.getParentProcessingState();
        if (searchParent && parentProcessingState != null) {
            X parentRegistered;
            do {
                parentRegistered = parentProcessingState.getPathRegistry().findFromByAlias(alias, false);
                parentProcessingState = parentProcessingState.getParentProcessingState();
            } while (parentProcessingState != null && parentRegistered == null);
            if (parentRegistered != null) {
                final SqmSubQuery<?> selectQuery = (SqmSubQuery)this.associatedProcessingState.getProcessingQuery();
                SqmFrom<?, ?> correlated;
                if (parentRegistered instanceof Root) {
                    correlated = selectQuery.correlate((Root<Object>)parentRegistered);
                }
                else if (parentRegistered instanceof Join) {
                    correlated = selectQuery.correlate((Join<Object, Object>)parentRegistered);
                }
                else if (parentRegistered instanceof SqmCrossJoin) {
                    correlated = selectQuery.correlate((JpaCrossJoin<Object>)parentRegistered);
                }
                else {
                    if (!(parentRegistered instanceof SqmEntityJoin)) {
                        throw new UnsupportedOperationException("Can't correlate from node: " + parentRegistered);
                    }
                    correlated = selectQuery.correlate((JpaEntityJoin<Object>)parentRegistered);
                }
                this.register(correlated);
                return (X)correlated;
            }
        }
        return null;
    }
    
    @Override
    public <X extends SqmFrom<?, ?>> X findFromExposing(final String navigableName) {
        SqmFrom<?, ?> found = null;
        for (final Map.Entry<NavigablePath, SqmFrom<?, ?>> entry : this.sqmFromByPath.entrySet()) {
            final SqmFrom<?, ?> fromElement = entry.getValue();
            if (this.definesAttribute(fromElement.getReferencedPathSource(), navigableName)) {
                if (found != null) {
                    throw new SemanticException("Ambiguous unqualified attribute reference '" + navigableName + "' (qualify the attribute reference by an identification variable)");
                }
                found = fromElement;
            }
        }
        if (found == null && this.associatedProcessingState.getParentProcessingState() != null) {
            HqlLogging.QUERY_LOGGER.debugf("Unable to resolve unqualified attribute [%s] in local from-clause; checking parent ", navigableName);
            found = this.associatedProcessingState.getParentProcessingState().getPathRegistry().findFromExposing(navigableName);
        }
        HqlLogging.QUERY_LOGGER.debugf("Unable to resolve unqualified attribute [%s] in local from-clause", navigableName);
        return (X)found;
    }
    
    @Override
    public <X extends SqmFrom<?, ?>> X resolveFrom(final NavigablePath navigablePath, final Function<NavigablePath, SqmFrom<?, ?>> creator) {
        SqmTreeCreationLogger.LOGGER.tracef("SqmProcessingIndex#resolvePath(NavigablePath) : %s", navigablePath);
        final SqmFrom<?, ?> existing = this.sqmFromByPath.get(navigablePath);
        if (existing != null) {
            return (X)existing;
        }
        final SqmFrom<?, ?> sqmFrom = creator.apply(navigablePath);
        this.register(sqmFrom);
        return (X)sqmFrom;
    }
    
    @Override
    public <X extends SqmFrom<?, ?>> X resolveFrom(final SqmPath<?> path) {
        SqmTreeCreationLogger.LOGGER.tracef("SqmProcessingIndex#resolvePath(SqmPath) : %s", path);
        final SqmFrom<?, ?> existing = this.sqmFromByPath.get(path.getNavigablePath());
        if (existing != null) {
            return (X)existing;
        }
        final SqmFrom<?, ?> sqmFrom = this.resolveFrom(path.getLhs()).join(path.getNavigablePath().getLocalName());
        this.register(sqmFrom);
        return (X)sqmFrom;
    }
    
    private boolean definesAttribute(final SqmPathSource<?> containerType, final String name) {
        return !(containerType.getSqmType() instanceof BasicDomainType) && containerType.findSubPathSource(name, this.getJpaMetamodel()) != null;
    }
    
    private JpaMetamodelImplementor getJpaMetamodel() {
        return this.associatedProcessingState.getCreationState().getCreationContext().getJpaMetamodel();
    }
    
    @Override
    public SqmAliasedNode<?> findAliasedNodeByAlias(final String alias) {
        assert alias != null;
        final String aliasToUse = this.jpaCompliance.isJpaQueryComplianceEnabled() ? alias.toLowerCase(Locale.getDefault()) : alias;
        for (int i = 0; i < this.simpleSelectionNodes.size(); ++i) {
            final SqmAliasedNode<?> node = this.simpleSelectionNodes.get(i);
            if (aliasToUse.equals(node.getAlias())) {
                return node;
            }
        }
        return null;
    }
    
    @Override
    public Integer findAliasedNodePosition(final String alias) {
        if (alias == null) {
            return null;
        }
        final String aliasToUse = this.jpaCompliance.isJpaQueryComplianceEnabled() ? alias.toLowerCase(Locale.getDefault()) : alias;
        for (int i = 0; i < this.simpleSelectionNodes.size(); ++i) {
            final SqmAliasedNode<?> node = this.simpleSelectionNodes.get(i);
            if (aliasToUse.equals(node.getAlias())) {
                return i + 1;
            }
        }
        return null;
    }
    
    @Override
    public SqmAliasedNode<?> findAliasedNodeByPosition(final int position) {
        return (position > this.simpleSelectionNodes.size()) ? null : this.simpleSelectionNodes.get(position - 1);
    }
    
    @Override
    public void register(final SqmAliasedNode<?> node) {
        this.checkResultVariable(node);
        this.simpleSelectionNodes.add(node);
    }
    
    private void checkResultVariable(final SqmAliasedNode<?> selection) {
        final String alias = selection.getAlias();
        if (alias == null) {
            return;
        }
        final Integer position = this.findAliasedNodePosition(alias);
        if (position != null) {
            throw new AliasCollisionException(String.format(Locale.ENGLISH, "Duplicate alias '%s' at position %s in 'select' clause", alias, position));
        }
    }
}
