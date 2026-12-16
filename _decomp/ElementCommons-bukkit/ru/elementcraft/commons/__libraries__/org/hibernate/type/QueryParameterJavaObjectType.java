// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

public class QueryParameterJavaObjectType extends JavaObjectType
{
    public static final QueryParameterJavaObjectType INSTANCE;
    
    @Override
    public String getName() {
        return "QUERY_PARAMETER_JAVA_OBJECT";
    }
    
    static {
        INSTANCE = new QueryParameterJavaObjectType();
    }
}
