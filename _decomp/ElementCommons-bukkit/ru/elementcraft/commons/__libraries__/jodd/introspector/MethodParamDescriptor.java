// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

public class MethodParamDescriptor
{
    protected final Class type;
    protected final Class rawType;
    protected final Class rawComponentType;
    
    public MethodParamDescriptor(final Class parameterType, final Class rawParameterType, final Class rawParameterComponentType) {
        this.type = parameterType;
        this.rawType = rawParameterType;
        this.rawComponentType = rawParameterComponentType;
    }
    
    public Class getType() {
        return this.type;
    }
    
    public Class getRawType() {
        return this.rawType;
    }
    
    public Class getRawComponentType() {
        return this.rawComponentType;
    }
}
