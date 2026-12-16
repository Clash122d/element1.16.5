// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFromClause;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmQuerySpec;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmCorrelation;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmQualifiedJoin;

public class QualifiedJoinPredicatePathConsumer extends BasicDotIdentifierConsumer
{
    private final SqmQualifiedJoin<?, ?> sqmJoin;
    
    public QualifiedJoinPredicatePathConsumer(final SqmQualifiedJoin<?, ?> sqmJoin, final SqmCreationState creationState) {
        super(creationState);
        this.sqmJoin = sqmJoin;
    }
    
    @Override
    protected SemanticPathPart createBasePart() {
        return new BaseLocalSequencePart() {
            @Override
            protected void validateAsRoot(final SqmFrom<?, ?> pathRoot) {
                final SqmRoot<?> root = pathRoot.findRoot();
                final SqmRoot<?> joinRoot = QualifiedJoinPredicatePathConsumer.this.sqmJoin.findRoot();
                if (root == joinRoot) {
                    super.validateAsRoot(pathRoot);
                    return;
                }
                final SqmCreationProcessingState processingState = QualifiedJoinPredicatePathConsumer.this.getCreationState().getCurrentProcessingState();
                final SqmQuery<?> currentProcessingQuery = processingState.getProcessingQuery();
                if (currentProcessingQuery instanceof SqmSelectQuery) {
                    final SqmQuerySpec<?> querySpec = ((SqmSelectQuery)currentProcessingQuery).getQuerySpec();
                    final SqmFromClause fromClause = querySpec.getFromClause();
                    if (fromClause != null && fromClause.getRoots().contains(joinRoot)) {
                        if (!(root instanceof SqmCorrelation) || !fromClause.getRoots().contains(root)) {
                            this.validateAsRootOnParentQueryClosure(pathRoot, root, processingState.getParentProcessingState());
                        }
                        return;
                    }
                }
                if (currentProcessingQuery instanceof SqmSubQuery) {
                    this.validateAsRootOnParentQueryClosure(pathRoot, root, processingState);
                    return;
                }
                throw new SemanticException(String.format(Locale.ROOT, "SqmQualifiedJoin predicate referred to SqmRoot [%s] other than the join's root [%s]", pathRoot.getNavigablePath(), QualifiedJoinPredicatePathConsumer.this.sqmJoin.getNavigablePath()));
            }
            
            private void validateAsRootOnParentQueryClosure(final SqmFrom<?, ?> pathRoot, final SqmRoot<?> root, SqmCreationProcessingState processingState) {
                while (processingState != null) {
                    final SqmQuery<?> processingQuery = processingState.getProcessingQuery();
                    if (processingQuery instanceof SqmSelectQuery) {
                        final SqmQuerySpec<?> querySpec = ((SqmSelectQuery)processingQuery).getQuerySpec();
                        final SqmFromClause fromClause = querySpec.getFromClause();
                        if (fromClause != null && fromClause.getRoots().contains(root)) {
                            super.validateAsRoot(pathRoot);
                            return;
                        }
                    }
                    processingState = processingState.getParentProcessingState();
                }
                throw new SemanticException(String.format(Locale.ROOT, "SqmQualifiedJoin predicate referred to SqmRoot [%s] other than the join's root [%s]", pathRoot.getNavigablePath(), QualifiedJoinPredicatePathConsumer.this.sqmJoin.getNavigablePath()));
            }
        };
    }
}
