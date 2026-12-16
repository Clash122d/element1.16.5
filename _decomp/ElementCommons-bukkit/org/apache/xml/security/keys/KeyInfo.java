// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys;

import java.util.Collections;
import org.slf4j.LoggerFactory;
import java.security.PrivateKey;
import javax.crypto.SecretKey;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import org.apache.xml.security.keys.keyresolver.KeyResolver;
import org.apache.xml.security.keys.keyresolver.KeyResolverException;
import java.security.Key;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.content.KeyInfoReference;
import org.apache.xml.security.keys.content.DEREncodedKeyValue;
import org.apache.xml.security.encryption.XMLEncryptionException;
import org.w3c.dom.Node;
import org.apache.xml.security.encryption.XMLCipher;
import org.apache.xml.security.keys.content.SPKIData;
import org.apache.xml.security.keys.content.RetrievalMethod;
import org.apache.xml.security.transforms.Transforms;
import org.apache.xml.security.keys.content.PGPData;
import org.apache.xml.security.keys.content.MgmtData;
import org.apache.xml.security.keys.content.keyvalues.RSAKeyValue;
import org.apache.xml.security.keys.content.keyvalues.DSAKeyValue;
import org.apache.xml.security.keys.content.KeyValue;
import java.security.PublicKey;
import org.apache.xml.security.keys.content.KeyName;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.ElementProxy;
import java.util.ArrayList;
import org.w3c.dom.Document;
import org.apache.xml.security.keys.keyresolver.KeyResolverSpi;
import org.apache.xml.security.keys.storage.StorageResolver;
import org.apache.xml.security.encryption.EncryptedKey;
import org.apache.xml.security.keys.content.X509Data;
import java.util.List;
import org.slf4j.Logger;
import org.apache.xml.security.utils.SignatureElementProxy;

public class KeyInfo extends SignatureElementProxy
{
    private static final Logger LOG;
    private List<X509Data> x509Datas;
    private List<EncryptedKey> encryptedKeys;
    private static final List<StorageResolver> nullList;
    private List<StorageResolver> storageResolvers;
    private List<KeyResolverSpi> internalKeyResolvers;
    private boolean secureValidation;
    
    public KeyInfo(final Document doc) {
        super(doc);
        this.storageResolvers = KeyInfo.nullList;
        this.internalKeyResolvers = new ArrayList<KeyResolverSpi>();
        this.addReturnToSelf();
        final String prefix = ElementProxy.getDefaultPrefix(this.getBaseNamespace());
        if (prefix != null && prefix.length() > 0) {
            this.getElement().setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + prefix, this.getBaseNamespace());
        }
    }
    
    public KeyInfo(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
        this.storageResolvers = KeyInfo.nullList;
        this.internalKeyResolvers = new ArrayList<KeyResolverSpi>();
        final Attr attr = element.getAttributeNodeNS(null, "Id");
        if (attr != null) {
            element.setIdAttributeNode(attr, true);
        }
    }
    
    public void setSecureValidation(final boolean secureValidation) {
        this.secureValidation = secureValidation;
    }
    
    public void setId(final String id) {
        if (id != null) {
            this.setLocalIdAttribute("Id", id);
        }
    }
    
    public String getId() {
        return this.getLocalAttribute("Id");
    }
    
    public void addKeyName(final String keynameString) {
        this.add(new KeyName(this.getDocument(), keynameString));
    }
    
    public void add(final KeyName keyname) {
        this.appendSelf(keyname);
        this.addReturnToSelf();
    }
    
    public void addKeyValue(final PublicKey pk) {
        this.add(new KeyValue(this.getDocument(), pk));
    }
    
    public void addKeyValue(final Element unknownKeyValueElement) {
        this.add(new KeyValue(this.getDocument(), unknownKeyValueElement));
    }
    
    public void add(final DSAKeyValue dsakeyvalue) {
        this.add(new KeyValue(this.getDocument(), dsakeyvalue));
    }
    
    public void add(final RSAKeyValue rsakeyvalue) {
        this.add(new KeyValue(this.getDocument(), rsakeyvalue));
    }
    
    public void add(final PublicKey pk) {
        this.add(new KeyValue(this.getDocument(), pk));
    }
    
    public void add(final KeyValue keyvalue) {
        this.appendSelf(keyvalue);
        this.addReturnToSelf();
    }
    
    public void addMgmtData(final String mgmtdata) {
        this.add(new MgmtData(this.getDocument(), mgmtdata));
    }
    
    public void add(final MgmtData mgmtdata) {
        this.appendSelf(mgmtdata);
        this.addReturnToSelf();
    }
    
    public void add(final PGPData pgpdata) {
        this.appendSelf(pgpdata);
        this.addReturnToSelf();
    }
    
    public void addRetrievalMethod(final String uri, final Transforms transforms, final String Type) {
        this.add(new RetrievalMethod(this.getDocument(), uri, transforms, Type));
    }
    
    public void add(final RetrievalMethod retrievalmethod) {
        this.appendSelf(retrievalmethod);
        this.addReturnToSelf();
    }
    
    public void add(final SPKIData spkidata) {
        this.appendSelf(spkidata);
        this.addReturnToSelf();
    }
    
    public void add(final X509Data x509data) {
        if (this.x509Datas == null) {
            this.x509Datas = new ArrayList<X509Data>();
        }
        this.x509Datas.add(x509data);
        this.appendSelf(x509data);
        this.addReturnToSelf();
    }
    
    public void add(final EncryptedKey encryptedKey) throws XMLEncryptionException {
        if (this.encryptedKeys == null) {
            this.encryptedKeys = new ArrayList<EncryptedKey>();
        }
        this.encryptedKeys.add(encryptedKey);
        final XMLCipher cipher = XMLCipher.getInstance();
        this.appendSelf(cipher.martial(encryptedKey));
    }
    
    public void addDEREncodedKeyValue(final PublicKey pk) throws XMLSecurityException {
        this.add(new DEREncodedKeyValue(this.getDocument(), pk));
    }
    
    public void add(final DEREncodedKeyValue derEncodedKeyValue) {
        this.appendSelf(derEncodedKeyValue);
        this.addReturnToSelf();
    }
    
    public void addKeyInfoReference(final String URI) throws XMLSecurityException {
        this.add(new KeyInfoReference(this.getDocument(), URI));
    }
    
    public void add(final KeyInfoReference keyInfoReference) {
        this.appendSelf(keyInfoReference);
        this.addReturnToSelf();
    }
    
    public void addUnknownElement(final Element element) {
        this.appendSelf(element);
        this.addReturnToSelf();
    }
    
    public int lengthKeyName() {
        return this.length("http://www.w3.org/2000/09/xmldsig#", "KeyName");
    }
    
    public int lengthKeyValue() {
        return this.length("http://www.w3.org/2000/09/xmldsig#", "KeyValue");
    }
    
    public int lengthMgmtData() {
        return this.length("http://www.w3.org/2000/09/xmldsig#", "MgmtData");
    }
    
    public int lengthPGPData() {
        return this.length("http://www.w3.org/2000/09/xmldsig#", "PGPData");
    }
    
    public int lengthRetrievalMethod() {
        return this.length("http://www.w3.org/2000/09/xmldsig#", "RetrievalMethod");
    }
    
    public int lengthSPKIData() {
        return this.length("http://www.w3.org/2000/09/xmldsig#", "SPKIData");
    }
    
    public int lengthX509Data() {
        if (this.x509Datas != null) {
            return this.x509Datas.size();
        }
        return this.length("http://www.w3.org/2000/09/xmldsig#", "X509Data");
    }
    
    public int lengthDEREncodedKeyValue() {
        return this.length("http://www.w3.org/2009/xmldsig11#", "DEREncodedKeyValue");
    }
    
    public int lengthKeyInfoReference() {
        return this.length("http://www.w3.org/2009/xmldsig11#", "KeyInfoReference");
    }
    
    public int lengthUnknownElement() {
        int res = 0;
        for (Node childNode = this.getElement().getFirstChild(); childNode != null; childNode = childNode.getNextSibling()) {
            if (childNode.getNodeType() == 1 && childNode.getNamespaceURI().equals("http://www.w3.org/2000/09/xmldsig#")) {
                ++res;
            }
        }
        return res;
    }
    
    public KeyName itemKeyName(final int i) throws XMLSecurityException {
        final Element e = XMLUtils.selectDsNode(this.getFirstChild(), "KeyName", i);
        if (e != null) {
            return new KeyName(e, this.baseURI);
        }
        return null;
    }
    
    public KeyValue itemKeyValue(final int i) throws XMLSecurityException {
        final Element e = XMLUtils.selectDsNode(this.getFirstChild(), "KeyValue", i);
        if (e != null) {
            return new KeyValue(e, this.baseURI);
        }
        return null;
    }
    
    public MgmtData itemMgmtData(final int i) throws XMLSecurityException {
        final Element e = XMLUtils.selectDsNode(this.getFirstChild(), "MgmtData", i);
        if (e != null) {
            return new MgmtData(e, this.baseURI);
        }
        return null;
    }
    
    public PGPData itemPGPData(final int i) throws XMLSecurityException {
        final Element e = XMLUtils.selectDsNode(this.getFirstChild(), "PGPData", i);
        if (e != null) {
            return new PGPData(e, this.baseURI);
        }
        return null;
    }
    
    public RetrievalMethod itemRetrievalMethod(final int i) throws XMLSecurityException {
        final Element e = XMLUtils.selectDsNode(this.getFirstChild(), "RetrievalMethod", i);
        if (e != null) {
            return new RetrievalMethod(e, this.baseURI);
        }
        return null;
    }
    
    public SPKIData itemSPKIData(final int i) throws XMLSecurityException {
        final Element e = XMLUtils.selectDsNode(this.getFirstChild(), "SPKIData", i);
        if (e != null) {
            return new SPKIData(e, this.baseURI);
        }
        return null;
    }
    
    public X509Data itemX509Data(final int i) throws XMLSecurityException {
        if (this.x509Datas != null) {
            return this.x509Datas.get(i);
        }
        final Element e = XMLUtils.selectDsNode(this.getFirstChild(), "X509Data", i);
        if (e != null) {
            return new X509Data(e, this.baseURI);
        }
        return null;
    }
    
    public EncryptedKey itemEncryptedKey(final int i) throws XMLSecurityException {
        if (this.encryptedKeys != null) {
            return this.encryptedKeys.get(i);
        }
        final Element e = XMLUtils.selectXencNode(this.getFirstChild(), "EncryptedKey", i);
        if (e != null) {
            final XMLCipher cipher = XMLCipher.getInstance();
            cipher.init(4, null);
            return cipher.loadEncryptedKey(e);
        }
        return null;
    }
    
    public DEREncodedKeyValue itemDEREncodedKeyValue(final int i) throws XMLSecurityException {
        final Element e = XMLUtils.selectDs11Node(this.getFirstChild(), "DEREncodedKeyValue", i);
        if (e != null) {
            return new DEREncodedKeyValue(e, this.baseURI);
        }
        return null;
    }
    
    public KeyInfoReference itemKeyInfoReference(final int i) throws XMLSecurityException {
        final Element e = XMLUtils.selectDs11Node(this.getFirstChild(), "KeyInfoReference", i);
        if (e != null) {
            return new KeyInfoReference(e, this.baseURI);
        }
        return null;
    }
    
    public Element itemUnknownElement(final int i) {
        int res = 0;
        for (Node childNode = this.getElement().getFirstChild(); childNode != null; childNode = childNode.getNextSibling()) {
            if (childNode.getNodeType() == 1 && childNode.getNamespaceURI().equals("http://www.w3.org/2000/09/xmldsig#") && ++res == i) {
                return (Element)childNode;
            }
        }
        return null;
    }
    
    public boolean isEmpty() {
        return this.getFirstChild() == null;
    }
    
    public boolean containsKeyName() {
        return this.lengthKeyName() > 0;
    }
    
    public boolean containsKeyValue() {
        return this.lengthKeyValue() > 0;
    }
    
    public boolean containsMgmtData() {
        return this.lengthMgmtData() > 0;
    }
    
    public boolean containsPGPData() {
        return this.lengthPGPData() > 0;
    }
    
    public boolean containsRetrievalMethod() {
        return this.lengthRetrievalMethod() > 0;
    }
    
    public boolean containsSPKIData() {
        return this.lengthSPKIData() > 0;
    }
    
    public boolean containsUnknownElement() {
        return this.lengthUnknownElement() > 0;
    }
    
    public boolean containsX509Data() {
        return this.lengthX509Data() > 0;
    }
    
    public boolean containsDEREncodedKeyValue() {
        return this.lengthDEREncodedKeyValue() > 0;
    }
    
    public boolean containsKeyInfoReference() {
        return this.lengthKeyInfoReference() > 0;
    }
    
    public PublicKey getPublicKey() throws KeyResolverException {
        PublicKey pk = this.getPublicKeyFromInternalResolvers();
        if (pk != null) {
            KeyInfo.LOG.debug("I could find a key using the per-KeyInfo key resolvers");
            return pk;
        }
        KeyInfo.LOG.debug("I couldn't find a key using the per-KeyInfo key resolvers");
        pk = this.getPublicKeyFromStaticResolvers();
        if (pk != null) {
            KeyInfo.LOG.debug("I could find a key using the system-wide key resolvers");
            return pk;
        }
        KeyInfo.LOG.debug("I couldn't find a key using the system-wide key resolvers");
        return null;
    }
    
    PublicKey getPublicKeyFromStaticResolvers() throws KeyResolverException {
        for (final KeyResolverSpi keyResolver : KeyResolver) {
            Node currentChild = this.getFirstChild();
            final String uri = this.getBaseURI();
            while (currentChild != null) {
                if (currentChild.getNodeType() == 1) {
                    for (final StorageResolver storage : this.storageResolvers) {
                        final PublicKey pk = keyResolver.engineLookupAndResolvePublicKey((Element)currentChild, uri, storage, this.secureValidation);
                        if (pk != null) {
                            return pk;
                        }
                    }
                }
                currentChild = currentChild.getNextSibling();
            }
        }
        return null;
    }
    
    PublicKey getPublicKeyFromInternalResolvers() throws KeyResolverException {
        for (final KeyResolverSpi keyResolver : this.internalKeyResolvers) {
            KeyInfo.LOG.debug("Try {}", (Object)keyResolver.getClass().getName());
            Node currentChild = this.getFirstChild();
            final String uri = this.getBaseURI();
            while (currentChild != null) {
                if (currentChild.getNodeType() == 1) {
                    for (final StorageResolver storage : this.storageResolvers) {
                        final PublicKey pk = keyResolver.engineLookupAndResolvePublicKey((Element)currentChild, uri, storage, this.secureValidation);
                        if (pk != null) {
                            return pk;
                        }
                    }
                }
                currentChild = currentChild.getNextSibling();
            }
        }
        return null;
    }
    
    public X509Certificate getX509Certificate() throws KeyResolverException {
        X509Certificate cert = this.getX509CertificateFromInternalResolvers();
        if (cert != null) {
            KeyInfo.LOG.debug("I could find a X509Certificate using the per-KeyInfo key resolvers");
            return cert;
        }
        KeyInfo.LOG.debug("I couldn't find a X509Certificate using the per-KeyInfo key resolvers");
        cert = this.getX509CertificateFromStaticResolvers();
        if (cert != null) {
            KeyInfo.LOG.debug("I could find a X509Certificate using the system-wide key resolvers");
            return cert;
        }
        KeyInfo.LOG.debug("I couldn't find a X509Certificate using the system-wide key resolvers");
        return null;
    }
    
    X509Certificate getX509CertificateFromStaticResolvers() throws KeyResolverException {
        KeyInfo.LOG.debug("Start getX509CertificateFromStaticResolvers() with {} resolvers", (Object)KeyResolver.length());
        final String uri = this.getBaseURI();
        for (final KeyResolverSpi keyResolver : KeyResolver) {
            final X509Certificate cert = this.applyCurrentResolver(uri, keyResolver);
            if (cert != null) {
                return cert;
            }
        }
        return null;
    }
    
    private X509Certificate applyCurrentResolver(final String uri, final KeyResolverSpi keyResolver) throws KeyResolverException {
        for (Node currentChild = this.getFirstChild(); currentChild != null; currentChild = currentChild.getNextSibling()) {
            if (currentChild.getNodeType() == 1) {
                for (final StorageResolver storage : this.storageResolvers) {
                    final X509Certificate cert = keyResolver.engineLookupResolveX509Certificate((Element)currentChild, uri, storage, this.secureValidation);
                    if (cert != null) {
                        return cert;
                    }
                }
            }
        }
        return null;
    }
    
    X509Certificate getX509CertificateFromInternalResolvers() throws KeyResolverException {
        KeyInfo.LOG.debug("Start getX509CertificateFromInternalResolvers() with {} resolvers", (Object)this.lengthInternalKeyResolver());
        final String uri = this.getBaseURI();
        for (final KeyResolverSpi keyResolver : this.internalKeyResolvers) {
            KeyInfo.LOG.debug("Try {}", (Object)keyResolver.getClass().getName());
            final X509Certificate cert = this.applyCurrentResolver(uri, keyResolver);
            if (cert != null) {
                return cert;
            }
        }
        return null;
    }
    
    public SecretKey getSecretKey() throws KeyResolverException {
        SecretKey sk = this.getSecretKeyFromInternalResolvers();
        if (sk != null) {
            KeyInfo.LOG.debug("I could find a secret key using the per-KeyInfo key resolvers");
            return sk;
        }
        KeyInfo.LOG.debug("I couldn't find a secret key using the per-KeyInfo key resolvers");
        sk = this.getSecretKeyFromStaticResolvers();
        if (sk != null) {
            KeyInfo.LOG.debug("I could find a secret key using the system-wide key resolvers");
            return sk;
        }
        KeyInfo.LOG.debug("I couldn't find a secret key using the system-wide key resolvers");
        return null;
    }
    
    SecretKey getSecretKeyFromStaticResolvers() throws KeyResolverException {
        for (final KeyResolverSpi keyResolver : KeyResolver) {
            Node currentChild = this.getFirstChild();
            final String uri = this.getBaseURI();
            while (currentChild != null) {
                if (currentChild.getNodeType() == 1) {
                    for (final StorageResolver storage : this.storageResolvers) {
                        final SecretKey sk = keyResolver.engineLookupAndResolveSecretKey((Element)currentChild, uri, storage, this.secureValidation);
                        if (sk != null) {
                            return sk;
                        }
                    }
                }
                currentChild = currentChild.getNextSibling();
            }
        }
        return null;
    }
    
    SecretKey getSecretKeyFromInternalResolvers() throws KeyResolverException {
        for (final KeyResolverSpi keyResolver : this.internalKeyResolvers) {
            KeyInfo.LOG.debug("Try {}", (Object)keyResolver.getClass().getName());
            Node currentChild = this.getFirstChild();
            final String uri = this.getBaseURI();
            while (currentChild != null) {
                if (currentChild.getNodeType() == 1) {
                    for (final StorageResolver storage : this.storageResolvers) {
                        final SecretKey sk = keyResolver.engineLookupAndResolveSecretKey((Element)currentChild, uri, storage, this.secureValidation);
                        if (sk != null) {
                            return sk;
                        }
                    }
                }
                currentChild = currentChild.getNextSibling();
            }
        }
        return null;
    }
    
    public PrivateKey getPrivateKey() throws KeyResolverException {
        PrivateKey pk = this.getPrivateKeyFromInternalResolvers();
        if (pk != null) {
            KeyInfo.LOG.debug("I could find a private key using the per-KeyInfo key resolvers");
            return pk;
        }
        KeyInfo.LOG.debug("I couldn't find a secret key using the per-KeyInfo key resolvers");
        pk = this.getPrivateKeyFromStaticResolvers();
        if (pk != null) {
            KeyInfo.LOG.debug("I could find a private key using the system-wide key resolvers");
            return pk;
        }
        KeyInfo.LOG.debug("I couldn't find a private key using the system-wide key resolvers");
        return null;
    }
    
    PrivateKey getPrivateKeyFromStaticResolvers() throws KeyResolverException {
        for (final KeyResolverSpi keyResolver : KeyResolver) {
            Node currentChild = this.getFirstChild();
            final String uri = this.getBaseURI();
            while (currentChild != null) {
                if (currentChild.getNodeType() == 1) {
                    final PrivateKey pk = keyResolver.engineLookupAndResolvePrivateKey((Element)currentChild, uri, null, this.secureValidation);
                    if (pk != null) {
                        return pk;
                    }
                }
                currentChild = currentChild.getNextSibling();
            }
        }
        return null;
    }
    
    PrivateKey getPrivateKeyFromInternalResolvers() throws KeyResolverException {
        for (final KeyResolverSpi keyResolver : this.internalKeyResolvers) {
            KeyInfo.LOG.debug("Try {}", (Object)keyResolver.getClass().getName());
            Node currentChild = this.getFirstChild();
            final String uri = this.getBaseURI();
            while (currentChild != null) {
                if (currentChild.getNodeType() == 1) {
                    final PrivateKey pk = keyResolver.engineLookupAndResolvePrivateKey((Element)currentChild, uri, null, this.secureValidation);
                    if (pk != null) {
                        return pk;
                    }
                }
                currentChild = currentChild.getNextSibling();
            }
        }
        return null;
    }
    
    public void registerInternalKeyResolver(final KeyResolverSpi realKeyResolver) {
        this.internalKeyResolvers.add(realKeyResolver);
    }
    
    int lengthInternalKeyResolver() {
        return this.internalKeyResolvers.size();
    }
    
    KeyResolverSpi itemInternalKeyResolver(final int i) {
        return this.internalKeyResolvers.get(i);
    }
    
    public void addStorageResolver(final StorageResolver storageResolver) {
        if (this.storageResolvers == KeyInfo.nullList) {
            this.storageResolvers = new ArrayList<StorageResolver>();
        }
        this.storageResolvers.add(storageResolver);
    }
    
    @Override
    public String getBaseLocalName() {
        return "KeyInfo";
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)KeyInfo.class);
        final List<StorageResolver> list = new ArrayList<StorageResolver>(1);
        list.add(null);
        nullList = Collections.unmodifiableList((List<? extends StorageResolver>)list);
    }
}
