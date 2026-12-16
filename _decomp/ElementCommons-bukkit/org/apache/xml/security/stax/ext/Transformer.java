// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import java.io.InputStream;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import java.util.Map;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.io.OutputStream;

public interface Transformer
{
    void setOutputStream(final OutputStream p0) throws XMLSecurityException;
    
    void setTransformer(final Transformer p0) throws XMLSecurityException;
    
    void setProperties(final Map<String, Object> p0) throws XMLSecurityException;
    
    XMLSecurityConstants.TransformMethod getPreferredTransformMethod(final XMLSecurityConstants.TransformMethod p0);
    
    void transform(final XMLSecEvent p0) throws XMLStreamException;
    
    void transform(final InputStream p0) throws XMLStreamException;
    
    void doFinal() throws XMLStreamException;
}
