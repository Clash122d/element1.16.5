// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import org.slf4j.LoggerFactory;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.w3c.dom.Attr;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.IOException;
import org.apache.xml.security.transforms.TransformationException;
import org.apache.xml.security.utils.resolver.ResourceResolverException;
import org.apache.xml.security.utils.resolver.ResourceResolver;
import org.apache.xml.security.utils.resolver.ResourceResolverContext;
import org.slf4j.Logger;

public class XMLCipherInput
{
    private static final Logger LOG;
    private CipherData cipherData;
    private boolean secureValidation;
    
    public XMLCipherInput(final CipherData data) throws XMLEncryptionException {
        this.cipherData = data;
        if (this.cipherData == null) {
            throw new XMLEncryptionException("CipherData is null");
        }
    }
    
    public XMLCipherInput(final EncryptedType input) throws XMLEncryptionException {
        this((input == null) ? null : input.getCipherData());
    }
    
    public void setSecureValidation(final boolean secureValidation) {
        this.secureValidation = secureValidation;
    }
    
    public byte[] getBytes() throws XMLEncryptionException {
        return this.getDecryptBytes();
    }
    
    private byte[] getDecryptBytes() throws XMLEncryptionException {
        String base64EncodedEncryptedOctets = null;
        if (this.cipherData.getDataType() == 2) {
            XMLCipherInput.LOG.debug("Found a reference type CipherData");
            final CipherReference cr = this.cipherData.getCipherReference();
            final Attr uriAttr = cr.getURIAsAttr();
            XMLSignatureInput input = null;
            try {
                final ResourceResolverContext resolverContext = new ResourceResolverContext(uriAttr, null, this.secureValidation);
                input = ResourceResolver.resolve(resolverContext);
            }
            catch (final ResourceResolverException ex) {
                throw new XMLEncryptionException(ex);
            }
            if (input != null) {
                XMLCipherInput.LOG.debug("Managed to resolve URI \"{}\"", (Object)cr.getURI());
            }
            else {
                XMLCipherInput.LOG.debug("Failed to resolve URI \"{}\"", (Object)cr.getURI());
            }
            final Transforms transforms = cr.getTransforms();
            if (transforms != null) {
                XMLCipherInput.LOG.debug("Have transforms in cipher reference");
                try {
                    final org.apache.xml.security.transforms.Transforms dsTransforms = transforms.getDSTransforms();
                    dsTransforms.setSecureValidation(this.secureValidation);
                    input = dsTransforms.performTransforms(input);
                }
                catch (final TransformationException ex2) {
                    throw new XMLEncryptionException(ex2);
                }
            }
            try {
                return input.getBytes();
            }
            catch (final IOException | CanonicalizationException ex3) {
                throw new XMLEncryptionException(ex3);
            }
        }
        if (this.cipherData.getDataType() == 1) {
            base64EncodedEncryptedOctets = this.cipherData.getCipherValue().getValue();
            XMLCipherInput.LOG.debug("Encrypted octets:\n{}", (Object)base64EncodedEncryptedOctets);
            return XMLUtils.decode(base64EncodedEncryptedOctets);
        }
        throw new XMLEncryptionException("CipherData.getDataType() returned unexpected value");
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XMLCipherInput.class);
    }
}
