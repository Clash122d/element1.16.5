// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import org.checkerframework.dataflow.qual.SideEffectFree;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.QuerySpec;

public class SubselectFetch
{
    private final QuerySpec loadingSqlAst;
    private final TableGroup ownerTableGroup;
    private final JdbcParametersList loadingJdbcParameters;
    private final JdbcParameterBindings loadingJdbcParameterBindings;
    private final Set<EntityKey> resultingEntityKeys;
    private static final RegistrationHandler NO_OP_REG_HANDLER;
    
    public SubselectFetch(final QuerySpec loadingSqlAst, final TableGroup ownerTableGroup, final JdbcParametersList loadingJdbcParameters, final JdbcParameterBindings loadingJdbcParameterBindings, final Set<EntityKey> resultingEntityKeys) {
        this.loadingSqlAst = loadingSqlAst;
        this.ownerTableGroup = ownerTableGroup;
        this.loadingJdbcParameters = loadingJdbcParameters;
        this.loadingJdbcParameterBindings = loadingJdbcParameterBindings;
        this.resultingEntityKeys = resultingEntityKeys;
    }
    
    public JdbcParametersList getLoadingJdbcParameters() {
        return this.loadingJdbcParameters;
    }
    
    public QuerySpec getLoadingSqlAst() {
        return this.loadingSqlAst;
    }
    
    public TableGroup getOwnerTableGroup() {
        return this.ownerTableGroup;
    }
    
    public JdbcParameterBindings getLoadingJdbcParameterBindings() {
        return this.loadingJdbcParameterBindings;
    }
    
    public Set<EntityKey> getResultingEntityKeys() {
        return this.resultingEntityKeys;
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "SubselectFetch(" + this.ownerTableGroup.getNavigablePath();
    }
    
    public static RegistrationHandler createRegistrationHandler(final BatchFetchQueue batchFetchQueue, final SelectStatement sqlAst, final TableGroup tableGroup, final JdbcParametersList jdbcParameters, final JdbcParameterBindings jdbcParameterBindings) {
        return new StandardRegistrationHandler(batchFetchQueue, sqlAst, tableGroup, jdbcParameters, jdbcParameterBindings);
    }
    
    public static RegistrationHandler createRegistrationHandler(final BatchFetchQueue batchFetchQueue, final SelectStatement sqlAst, final JdbcParametersList jdbcParameters, final JdbcParameterBindings jdbcParameterBindings) {
        final List<TableGroup> roots = sqlAst.getQuerySpec().getFromClause().getRoots();
        if (roots.isEmpty()) {
            return SubselectFetch.NO_OP_REG_HANDLER;
        }
        return createRegistrationHandler(batchFetchQueue, sqlAst, roots.get(0), jdbcParameters, jdbcParameterBindings);
    }
    
    static {
        NO_OP_REG_HANDLER = new RegistrationHandler() {
            @Override
            public void addKey(final EntityHolder holder) {
            }
        };
    }
    
    public static class StandardRegistrationHandler implements RegistrationHandler
    {
        private final BatchFetchQueue batchFetchQueue;
        private final SelectStatement loadingSqlAst;
        private final JdbcParametersList loadingJdbcParameters;
        private final JdbcParameterBindings loadingJdbcParameterBindings;
        private final Map<NavigablePath, SubselectFetch> subselectFetches;
        
        private StandardRegistrationHandler(final BatchFetchQueue batchFetchQueue, final SelectStatement loadingSqlAst, final TableGroup ownerTableGroup, final JdbcParametersList loadingJdbcParameters, final JdbcParameterBindings loadingJdbcParameterBindings) {
            this.subselectFetches = new HashMap<NavigablePath, SubselectFetch>();
            this.batchFetchQueue = batchFetchQueue;
            this.loadingSqlAst = loadingSqlAst;
            this.loadingJdbcParameters = loadingJdbcParameters;
            this.loadingJdbcParameterBindings = loadingJdbcParameterBindings;
        }
        
        @Override
        public void addKey(final EntityHolder holder) {
            if (this.batchFetchQueue.getSession().getLoadQueryInfluencers().hasSubselectLoadableCollections(holder.getDescriptor())) {
                final EntityInitializer<?> entityInitializer = NullnessUtil.castNonNull(holder.getEntityInitializer());
                final SubselectFetch subselectFetch = this.subselectFetches.computeIfAbsent(entityInitializer.getNavigablePath(), navigablePath -> {
                    new SubselectFetch(this.loadingSqlAst.getQuerySpec(), this.loadingSqlAst.getQuerySpec().getFromClause().findTableGroup(entityInitializer.getNavigablePath()), this.loadingJdbcParameters, this.loadingJdbcParameterBindings, new HashSet<EntityKey>());
                    return;
                });
                subselectFetch.resultingEntityKeys.add(holder.getEntityKey());
                this.batchFetchQueue.addSubselect(holder.getEntityKey(), subselectFetch);
            }
        }
    }
    
    public interface RegistrationHandler
    {
        void addKey(final EntityHolder p0);
    }
}
