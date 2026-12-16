// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.filter;

import org.slf4j.LoggerFactory;
import lonelibs.com.jayway.jsonpath.Predicate;
import org.slf4j.Logger;

public class RelationalExpressionNode extends ExpressionNode
{
    private static final Logger logger;
    private final ValueNode left;
    private final RelationalOperator relationalOperator;
    private final ValueNode right;
    
    public RelationalExpressionNode(final ValueNode left, final RelationalOperator relationalOperator, final ValueNode right) {
        this.left = left;
        this.relationalOperator = relationalOperator;
        this.right = right;
        RelationalExpressionNode.logger.trace("ExpressionNode {}", this.toString());
    }
    
    @Override
    public String toString() {
        if (this.relationalOperator == RelationalOperator.EXISTS) {
            return this.left.toString();
        }
        return this.left.toString() + " " + this.relationalOperator.toString() + " " + this.right.toString();
    }
    
    @Override
    public boolean apply(final Predicate.PredicateContext ctx) {
        ValueNode l = this.left;
        ValueNode r = this.right;
        if (this.left.isPathNode()) {
            l = this.left.asPathNode().evaluate(ctx);
        }
        if (this.right.isPathNode()) {
            r = this.right.asPathNode().evaluate(ctx);
        }
        final Evaluator evaluator = EvaluatorFactory.createEvaluator(this.relationalOperator);
        return evaluator != null && evaluator.evaluate(l, r, ctx);
    }
    
    static {
        logger = LoggerFactory.getLogger(RelationalExpressionNode.class);
    }
}
