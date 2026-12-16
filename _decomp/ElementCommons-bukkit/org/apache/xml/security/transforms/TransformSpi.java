// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms;

import org.xml.sax.SAXException;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.IOException;
import org.w3c.dom.Element;
import java.io.OutputStream;
import org.apache.xml.security.signature.XMLSignatureInput;

public abstract class TransformSpi
{
    protected abstract XMLSignatureInput enginePerformTransform(final XMLSignatureInput p0, final OutputStream p1, final Element p2, final String p3, final boolean p4) throws IOException, CanonicalizationException, InvalidCanonicalizerException, TransformationException, ParserConfigurationException, SAXException;
    
    protected abstract String engineGetURI();
}
