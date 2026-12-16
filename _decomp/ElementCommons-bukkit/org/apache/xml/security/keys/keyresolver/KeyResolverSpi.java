// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.keyresolver;

import org.w3c.dom.Document;
import java.io.InputStream;
import java.io.IOException;
import org.apache.xml.security.parser.XMLParserException;
import org.apache.xml.security.utils.XMLUtils;
import java.io.ByteArrayInputStream;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import java.security.cert.X509Certificate;
import java.security.PublicKey;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.w3c.dom.Element;

public abstract class KeyResolverSpi
{
    protected abstract boolean engineCanResolve(final Element p0, final String p1, final StorageResolver p2);
    
    protected abstract PublicKey engineResolvePublicKey(final Element p0, final String p1, final StorageResolver p2, final boolean p3) throws KeyResolverException;
    
    public PublicKey engineLookupAndResolvePublicKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        if (!this.engineCanResolve(element, baseURI, storage)) {
            return null;
        }
        return this.engineResolvePublicKey(element, baseURI, storage, secureValidation);
    }
    
    protected abstract X509Certificate engineResolveX509Certificate(final Element p0, final String p1, final StorageResolver p2, final boolean p3) throws KeyResolverException;
    
    public X509Certificate engineLookupResolveX509Certificate(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        if (!this.engineCanResolve(element, baseURI, storage)) {
            return null;
        }
        return this.engineResolveX509Certificate(element, baseURI, storage, secureValidation);
    }
    
    protected abstract SecretKey engineResolveSecretKey(final Element p0, final String p1, final StorageResolver p2, final boolean p3) throws KeyResolverException;
    
    public SecretKey engineLookupAndResolveSecretKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        if (!this.engineCanResolve(element, baseURI, storage)) {
            return null;
        }
        return this.engineResolveSecretKey(element, baseURI, storage, secureValidation);
    }
    
    protected abstract PrivateKey engineResolvePrivateKey(final Element p0, final String p1, final StorageResolver p2, final boolean p3) throws KeyResolverException;
    
    public PrivateKey engineLookupAndResolvePrivateKey(final Element element, final String baseURI, final StorageResolver storage, final boolean secureValidation) throws KeyResolverException {
        if (!this.engineCanResolve(element, baseURI, storage)) {
            return null;
        }
        return this.engineResolvePrivateKey(element, baseURI, storage, secureValidation);
    }
    
    protected static Element getDocFromBytes(final byte[] bytes, final boolean secureValidation) throws KeyResolverException {
        try {
            final InputStream is = new ByteArrayInputStream(bytes);
            Throwable t = null;
            try {
                final Document doc = XMLUtils.read(is, secureValidation);
                return doc.getDocumentElement();
            }
            catch (final Throwable t2) {
                t = t2;
                throw t2;
            }
            finally {
                if (t != null) {
                    try {
                        is.close();
                    }
                    catch (final Throwable exception) {
                        t.addSuppressed(exception);
                    }
                }
                else {
                    is.close();
                }
            }
        }
        catch (final XMLParserException ex) {
            throw new KeyResolverException(ex);
        }
        catch (final IOException ex2) {
            throw new KeyResolverException(ex2);
        }
    }
}
