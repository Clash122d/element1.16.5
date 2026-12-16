// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

public class QueryArgumentException extends IllegalArgumentException
{
    private final Class<?> parameterType;
    private final Object argument;
    
    public QueryArgumentException(final String message, final Class<?> parameterType, final Object argument) {
        super(message);
        this.parameterType = parameterType;
        this.argument = argument;
    }
    
    public Class<?> getParameterType() {
        return this.parameterType;
    }
    
    public Object getArgument() {
        return this.argument;
    }
}
