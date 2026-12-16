// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import java.util.Iterator;

public interface EncryptionProperties
{
    String getId();
    
    void setId(final String p0);
    
    Iterator<EncryptionProperty> getEncryptionProperties();
    
    void addEncryptionProperty(final EncryptionProperty p0);
    
    void removeEncryptionProperty(final EncryptionProperty p0);
}
