// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.filter;

import lonelibs.com.jayway.jsonpath.InvalidPathException;

public enum LogicalOperator
{
    AND("&&"), 
    NOT("!"), 
    OR("||");
    
    private final String operatorString;
    
    private LogicalOperator(final String operatorString) {
        this.operatorString = operatorString;
    }
    
    public String getOperatorString() {
        return this.operatorString;
    }
    
    @Override
    public String toString() {
        return this.operatorString;
    }
    
    public static LogicalOperator fromString(final String operatorString) {
        if (LogicalOperator.AND.operatorString.equals(operatorString)) {
            return LogicalOperator.AND;
        }
        if (LogicalOperator.NOT.operatorString.equals(operatorString)) {
            return LogicalOperator.NOT;
        }
        if (LogicalOperator.OR.operatorString.equals(operatorString)) {
            return LogicalOperator.OR;
        }
        throw new InvalidPathException("Failed to parse operator " + operatorString);
    }
}
