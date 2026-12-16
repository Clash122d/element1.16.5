// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import java.util.Vector;
import java.util.Hashtable;

public class ExtensionsGenerator
{
    private Hashtable extensions;
    private Vector extOrdering;
    
    public ExtensionsGenerator() {
        this.extensions = new Hashtable();
        this.extOrdering = new Vector();
    }
    
    public void reset() {
        this.extensions = new Hashtable();
        this.extOrdering = new Vector();
    }
    
    public void addExtension(final ASN1ObjectIdentifier asn1ObjectIdentifier, final boolean b, final ASN1Encodable asn1Encodable) throws IOException {
        this.addExtension(asn1ObjectIdentifier, b, asn1Encodable.toASN1Primitive().getEncoded("DER"));
    }
    
    public void addExtension(final ASN1ObjectIdentifier asn1ObjectIdentifier, final boolean b, final byte[] array) {
        if (this.extensions.containsKey(asn1ObjectIdentifier)) {
            throw new IllegalArgumentException("extension " + asn1ObjectIdentifier + " already added");
        }
        this.extOrdering.addElement(asn1ObjectIdentifier);
        this.extensions.put(asn1ObjectIdentifier, new Extension(asn1ObjectIdentifier, b, new DEROctetString(array)));
    }
    
    public void addExtension(final Extension value) {
        if (this.extensions.containsKey(value.getExtnId())) {
            throw new IllegalArgumentException("extension " + value.getExtnId() + " already added");
        }
        this.extOrdering.addElement(value.getExtnId());
        this.extensions.put(value.getExtnId(), value);
    }
    
    public void replaceExtension(final ASN1ObjectIdentifier asn1ObjectIdentifier, final boolean b, final ASN1Encodable asn1Encodable) throws IOException {
        this.replaceExtension(asn1ObjectIdentifier, b, asn1Encodable.toASN1Primitive().getEncoded("DER"));
    }
    
    public void replaceExtension(final ASN1ObjectIdentifier asn1ObjectIdentifier, final boolean b, final byte[] array) {
        this.replaceExtension(new Extension(asn1ObjectIdentifier, b, array));
    }
    
    public void replaceExtension(final Extension value) {
        if (!this.extensions.containsKey(value.getExtnId())) {
            throw new IllegalArgumentException("extension " + value.getExtnId() + " not present");
        }
        this.extensions.put(value.getExtnId(), value);
    }
    
    public void removeExtension(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        if (!this.extensions.containsKey(asn1ObjectIdentifier)) {
            throw new IllegalArgumentException("extension " + asn1ObjectIdentifier + " not present");
        }
        this.extOrdering.removeElement(asn1ObjectIdentifier);
        this.extensions.remove(asn1ObjectIdentifier);
    }
    
    public boolean hasExtension(final ASN1ObjectIdentifier key) {
        return this.extensions.containsKey(key);
    }
    
    public Extension getExtension(final ASN1ObjectIdentifier key) {
        return this.extensions.get(key);
    }
    
    public boolean isEmpty() {
        return this.extOrdering.isEmpty();
    }
    
    public Extensions generate() {
        final Extension[] array = new Extension[this.extOrdering.size()];
        for (int i = 0; i != this.extOrdering.size(); ++i) {
            array[i] = (Extension)this.extensions.get(this.extOrdering.elementAt(i));
        }
        return new Extensions(array);
    }
}
