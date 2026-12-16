// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.internal;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.Token;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.StrictJpaComplianceViolation;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTree;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmTreeCreationLogger;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.hql.HqlParser;

public class SqmTreeCreationHelper
{
    public static <E> void handleRootAsCrossJoin(final HqlParser.EntityWithJoinsContext entityWithJoinsContext, final SqmRoot<?> sqmPrimaryRoot, final SemanticQueryBuilder<?> sqmBuilder) {
        final HqlParser.RootEntityContext fromRootContext = (HqlParser.RootEntityContext)entityWithJoinsContext.fromRoot();
        final SqmRoot<E> sqmRoot = fromRootContext.accept((ParseTreeVisitor<? extends SqmRoot<E>>)sqmBuilder);
        SqmTreeCreationLogger.LOGGER.debugf("Handling secondary root path as cross-join - %s", sqmRoot.getEntityName());
        final String alias = extractAlias(fromRootContext.variable(), sqmBuilder);
        final SqmEntityJoin<E> pseudoCrossJoin = new SqmEntityJoin<E>(sqmRoot.getManagedType(), alias, SqmJoinType.CROSS, sqmPrimaryRoot);
        sqmPrimaryRoot.addSqmJoin(pseudoCrossJoin);
        final SqmCreationProcessingState processingState = sqmBuilder.getProcessingStateStack().getCurrent();
        final SqmPathRegistry pathRegistry = processingState.getPathRegistry();
        pathRegistry.replace(pseudoCrossJoin, sqmRoot);
        for (int size = entityWithJoinsContext.getChildCount(), i = 1; i < size; ++i) {
            final ParseTree parseTree = entityWithJoinsContext.getChild(i);
            if (parseTree instanceof HqlParser.CrossJoinContext) {
                sqmBuilder.consumeCrossJoin((HqlParser.CrossJoinContext)parseTree, sqmPrimaryRoot);
            }
            else if (parseTree instanceof HqlParser.JoinContext) {
                sqmBuilder.consumeJoin((HqlParser.JoinContext)parseTree, sqmPrimaryRoot);
            }
            else if (parseTree instanceof HqlParser.JpaCollectionJoinContext) {
                sqmBuilder.consumeJpaCollectionJoin((HqlParser.JpaCollectionJoinContext)parseTree, sqmPrimaryRoot);
            }
        }
    }
    
    public static String extractAlias(final HqlParser.VariableContext ctx, final SemanticQueryBuilder<?> sqmBuilder) {
        return extractVariable(ctx, sqmBuilder);
    }
    
    public static String extractJpaCompliantAlias(final HqlParser.VariableContext ctx, final SemanticQueryBuilder<?> sqmBuilder) {
        return applyJpaCompliance(extractVariable(ctx, sqmBuilder), sqmBuilder);
    }
    
    public static String extractVariable(final HqlParser.VariableContext ctx, final SemanticQueryBuilder<?> sqmBuilder) {
        if (ctx == null) {
            return null;
        }
        final ParseTree lastChild = ctx.getChild(ctx.getChildCount() - 1);
        if (lastChild instanceof HqlParser.IdentifierContext) {
            final HqlParser.IdentifierContext identifierContext = (HqlParser.IdentifierContext)lastChild;
            if (sqmBuilder.getCreationOptions().useStrictJpaCompliance()) {
                final Token identificationVariableToken = identifierContext.getStart();
                if (identificationVariableToken.getType() != 221) {
                    throw new StrictJpaComplianceViolation(String.format(Locale.ROOT, "Strict JPQL compliance was violated : %s [%s]", StrictJpaComplianceViolation.Type.RESERVED_WORD_USED_AS_ALIAS.description(), identificationVariableToken.getText()), StrictJpaComplianceViolation.Type.RESERVED_WORD_USED_AS_ALIAS);
                }
            }
            return sqmBuilder.visitIdentifier(identifierContext);
        }
        final HqlParser.NakedIdentifierContext identifierContext2 = (HqlParser.NakedIdentifierContext)lastChild;
        if (sqmBuilder.getCreationOptions().useStrictJpaCompliance()) {
            final Token identificationVariableToken = identifierContext2.getStart();
            if (identificationVariableToken.getType() != 221) {
                throw new StrictJpaComplianceViolation(String.format(Locale.ROOT, "Strict JPQL compliance was violated : %s [%s]", StrictJpaComplianceViolation.Type.RESERVED_WORD_USED_AS_ALIAS.description(), identificationVariableToken.getText()), StrictJpaComplianceViolation.Type.RESERVED_WORD_USED_AS_ALIAS);
            }
        }
        return sqmBuilder.visitNakedIdentifier(identifierContext2);
    }
    
    public static String applyJpaCompliance(final String text, final SemanticQueryBuilder<?> sqmBuilder) {
        if (text == null) {
            return null;
        }
        if (sqmBuilder.getCreationOptions().useStrictJpaCompliance()) {
            return text.toLowerCase(Locale.getDefault());
        }
        return text;
    }
}
