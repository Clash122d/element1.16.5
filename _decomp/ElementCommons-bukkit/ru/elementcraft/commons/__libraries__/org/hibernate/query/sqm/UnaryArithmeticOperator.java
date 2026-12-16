// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

public enum UnaryArithmeticOperator
{
    UNARY_PLUS('+'), 
    UNARY_MINUS('-');
    
    private final char operatorChar;
    
    private UnaryArithmeticOperator(final char operatorChar) {
        this.operatorChar = operatorChar;
    }
    
    public char getOperatorChar() {
        return this.operatorChar;
    }
}
