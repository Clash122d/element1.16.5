// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n;

import java.util.Set;
import java.io.IOException;
import org.apache.xml.security.parser.XMLParserException;
import java.io.InputStream;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;

public abstract class CanonicalizerSpi
{
    public void engineCanonicalize(final byte[] inputBytes, final OutputStream writer, final boolean secureValidation) throws XMLParserException, IOException, CanonicalizationException {
        Document document = null;
        final InputStream bais = new ByteArrayInputStream(inputBytes);
        Throwable t = null;
        try {
            document = XMLUtils.read(bais, secureValidation);
        }
        catch (final Throwable t2) {
            t = t2;
            throw t2;
        }
        finally {
            if (t != null) {
                try {
                    bais.close();
                }
                catch (final Throwable exception) {
                    t.addSuppressed(exception);
                }
            }
            else {
                bais.close();
            }
        }
        this.engineCanonicalizeSubTree(document, writer);
    }
    
    public abstract String engineGetURI();
    
    public abstract void engineCanonicalizeXPathNodeSet(final Set<Node> p0, final OutputStream p1) throws CanonicalizationException;
    
    public abstract void engineCanonicalizeXPathNodeSet(final Set<Node> p0, final String p1, final OutputStream p2) throws CanonicalizationException;
    
    public abstract void engineCanonicalizeSubTree(final Node p0, final OutputStream p1) throws CanonicalizationException;
    
    public abstract void engineCanonicalizeSubTree(final Node p0, final String p1, final OutputStream p2) throws CanonicalizationException;
    
    public abstract void engineCanonicalizeSubTree(final Node p0, final String p1, final boolean p2, final OutputStream p3) throws CanonicalizationException;
}
