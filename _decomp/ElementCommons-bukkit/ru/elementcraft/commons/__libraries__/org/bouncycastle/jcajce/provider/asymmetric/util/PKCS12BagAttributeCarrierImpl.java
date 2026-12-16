// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.util;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1InputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import java.util.Vector;
import java.util.Hashtable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class PKCS12BagAttributeCarrierImpl implements PKCS12BagAttributeCarrier
{
    private Hashtable pkcs12Attributes;
    private Vector pkcs12Ordering;
    
    PKCS12BagAttributeCarrierImpl(final Hashtable pkcs12Attributes, final Vector pkcs12Ordering) {
        this.pkcs12Attributes = pkcs12Attributes;
        this.pkcs12Ordering = pkcs12Ordering;
    }
    
    public PKCS12BagAttributeCarrierImpl() {
        this(new Hashtable(), new Vector());
    }
    
    public void setBagAttribute(final ASN1ObjectIdentifier asn1ObjectIdentifier, final ASN1Encodable asn1Encodable) {
        if (this.pkcs12Attributes.containsKey(asn1ObjectIdentifier)) {
            this.pkcs12Attributes.put(asn1ObjectIdentifier, asn1Encodable);
        }
        else {
            this.pkcs12Attributes.put(asn1ObjectIdentifier, asn1Encodable);
            this.pkcs12Ordering.addElement(asn1ObjectIdentifier);
        }
    }
    
    public ASN1Encodable getBagAttribute(final ASN1ObjectIdentifier key) {
        return this.pkcs12Attributes.get(key);
    }
    
    public Enumeration getBagAttributeKeys() {
        return this.pkcs12Ordering.elements();
    }
    
    int size() {
        return this.pkcs12Ordering.size();
    }
    
    Hashtable getAttributes() {
        return this.pkcs12Attributes;
    }
    
    Vector getOrdering() {
        return this.pkcs12Ordering;
    }
    
    public void writeObject(final ObjectOutputStream objectOutputStream) throws IOException {
        if (this.pkcs12Ordering.size() == 0) {
            objectOutputStream.writeObject(new Hashtable());
            objectOutputStream.writeObject(new Vector());
        }
        else {
            final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            final ASN1OutputStream create = ASN1OutputStream.create(byteArrayOutputStream);
            final Enumeration bagAttributeKeys = this.getBagAttributeKeys();
            while (bagAttributeKeys.hasMoreElements()) {
                final ASN1ObjectIdentifier instance = ASN1ObjectIdentifier.getInstance(bagAttributeKeys.nextElement());
                create.writeObject(instance);
                create.writeObject((ASN1Encodable)this.pkcs12Attributes.get(instance));
            }
            objectOutputStream.writeObject(byteArrayOutputStream.toByteArray());
        }
    }
    
    public void readObject(final ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        final Object object = objectInputStream.readObject();
        if (object instanceof Hashtable) {
            this.pkcs12Attributes = (Hashtable)object;
            this.pkcs12Ordering = (Vector)objectInputStream.readObject();
        }
        else {
            final ASN1InputStream asn1InputStream = new ASN1InputStream((byte[])object);
            ASN1ObjectIdentifier asn1ObjectIdentifier;
            while ((asn1ObjectIdentifier = (ASN1ObjectIdentifier)asn1InputStream.readObject()) != null) {
                this.setBagAttribute(asn1ObjectIdentifier, asn1InputStream.readObject());
            }
        }
    }
}
