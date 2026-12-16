// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.filter;

import lonelibs.com.jayway.jsonpath.Predicate;

public abstract class ExpressionNode implements Predicate
{
    public static ExpressionNode createExpressionNode(final ExpressionNode right, final LogicalOperator operator, final ExpressionNode left) {
        if (operator == LogicalOperator.AND) {
            if (right instanceof LogicalExpressionNode && ((LogicalExpressionNode)right).getOperator() == LogicalOperator.AND) {
                final LogicalExpressionNode len = (LogicalExpressionNode)right;
                return len.append(left);
            }
            return LogicalExpressionNode.createLogicalAnd(left, right);
        }
        else {
            if (right instanceof LogicalExpressionNode && ((LogicalExpressionNode)right).getOperator() == LogicalOperator.OR) {
                final LogicalExpressionNode len = (LogicalExpressionNode)right;
                return len.append(left);
            }
            return LogicalExpressionNode.createLogicalOr(left, right);
        }
    }
}
