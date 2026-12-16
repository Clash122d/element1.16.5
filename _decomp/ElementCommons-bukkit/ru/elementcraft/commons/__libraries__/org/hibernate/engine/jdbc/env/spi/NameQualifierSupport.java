// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi;

public enum NameQualifierSupport
{
    CATALOG, 
    SCHEMA, 
    BOTH, 
    NONE;
    
    public boolean supportsCatalogs() {
        return this == NameQualifierSupport.CATALOG || this == NameQualifierSupport.BOTH;
    }
    
    public boolean supportsSchemas() {
        return this == NameQualifierSupport.SCHEMA || this == NameQualifierSupport.BOTH;
    }
}
