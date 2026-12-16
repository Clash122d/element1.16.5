// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.xsd;

import javax.xml.validation.Schema;

public final class XsdDescriptor
{
    private final String localResourceName;
    private final String namespaceUri;
    private final String version;
    private final Schema schema;
    
    XsdDescriptor(final String localResourceName, final Schema schema, final String version, final String namespaceUri) {
        this.localResourceName = localResourceName;
        this.schema = schema;
        this.version = version;
        this.namespaceUri = namespaceUri;
    }
    
    public String getLocalResourceName() {
        return this.localResourceName;
    }
    
    public String getNamespaceUri() {
        return this.namespaceUri;
    }
    
    public String getVersion() {
        return this.version;
    }
    
    public Schema getSchema() {
        return this.schema;
    }
}
