// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

public final class SimpleColumnInfo
{
    public final String name;
    public final int type;
    public final String typeName;
    public final int precision;
    public final int scale;
    
    public SimpleColumnInfo(final String name, final int type, final String typeName, final int precision, final int scale) {
        this.name = name;
        this.type = type;
        this.typeName = typeName;
        this.precision = precision;
        this.scale = scale;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.name.equals(((SimpleColumnInfo)o).name));
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
}
