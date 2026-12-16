// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import org.w3c.dom.Element;
import java.util.Iterator;

public interface EncryptionMethod
{
    String getAlgorithm();
    
    int getKeySize();
    
    void setKeySize(final int p0);
    
    byte[] getOAEPparams();
    
    void setOAEPparams(final byte[] p0);
    
    void setDigestAlgorithm(final String p0);
    
    String getDigestAlgorithm();
    
    void setMGFAlgorithm(final String p0);
    
    String getMGFAlgorithm();
    
    Iterator<Element> getEncryptionMethodInformation();
    
    void addEncryptionMethodInformation(final Element p0);
    
    void removeEncryptionMethodInformation(final Element p0);
}
