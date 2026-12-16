// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate;

public final class Expression
{
    private final String value;
    private final String as;
    
    public Expression(final String expression, final String as) {
        this.value = expression;
        this.as = as;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public String getAs() {
        return this.as;
    }
}
