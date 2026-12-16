// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

public final class FunctionInfo
{
    public final String name;
    public final int type;
    final int parameterCount;
    public final int returnDataType;
    public final boolean nullIfParameterIsNull;
    public final boolean deterministic;
    
    public FunctionInfo(final String name, final int type, final int parameterCount, final int returnDataType, final boolean nullIfParameterIsNull, final boolean deterministic) {
        this.name = name;
        this.type = type;
        this.parameterCount = parameterCount;
        this.returnDataType = returnDataType;
        this.nullIfParameterIsNull = nullIfParameterIsNull;
        this.deterministic = deterministic;
    }
    
    public FunctionInfo(final FunctionInfo functionInfo, final String name) {
        this.name = name;
        this.type = functionInfo.type;
        this.returnDataType = functionInfo.returnDataType;
        this.parameterCount = functionInfo.parameterCount;
        this.nullIfParameterIsNull = functionInfo.nullIfParameterIsNull;
        this.deterministic = functionInfo.deterministic;
    }
}
