// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterImplementor;

public final class ParameterOccurrence
{
    private final QueryParameterImplementor<?> parameter;
    private final int sourcePosition;
    
    public ParameterOccurrence(final QueryParameterImplementor<?> parameter, final int sourcePosition) {
        this.parameter = parameter;
        this.sourcePosition = sourcePosition;
    }
    
    public QueryParameterImplementor<?> getParameter() {
        return this.parameter;
    }
    
    public int getSourcePosition() {
        return this.sourcePosition;
    }
}
