// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

public class JdbcDataType
{
    private final int typeCode;
    private final String typeName;
    private final Class javaType;
    private final int hashCode;
    
    public JdbcDataType(final int typeCode, final String typeName, final Class javaType) {
        this.typeCode = typeCode;
        this.typeName = typeName;
        this.javaType = javaType;
        int result = typeCode;
        if (typeName != null) {
            result = 31 * result + typeName.hashCode();
        }
        if (javaType != null) {
            result = 31 * result + javaType.hashCode();
        }
        this.hashCode = result;
    }
    
    public int getTypeCode() {
        return this.typeCode;
    }
    
    public String getTypeName() {
        return this.typeName;
    }
    
    public Class getJavaType() {
        return this.javaType;
    }
    
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final JdbcDataType jdbcDataType = (JdbcDataType)o;
        return this.typeCode == jdbcDataType.typeCode && this.javaType.equals(jdbcDataType.javaType) && this.typeName.equals(jdbcDataType.typeName);
    }
    
    @Override
    public String toString() {
        return super.toString() + "[code=" + this.typeCode + ", name=" + this.typeName + ", javaClass=" + this.javaType.getName();
    }
}
