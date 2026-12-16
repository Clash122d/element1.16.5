// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.provider.asymmetric.edec;

import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.interfaces.XDHPublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Properties;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.util.PrivateKeyInfoFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Set;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X25519PrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.X448PrivateKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1OctetString;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.interfaces.XDHPrivateKey;

public class BCXDHPrivateKey implements XDHPrivateKey
{
    static final long serialVersionUID = 1L;
    transient AsymmetricKeyParameter xdhPrivateKey;
    private final boolean hasPublicKey;
    private final byte[] attributes;
    
    BCXDHPrivateKey(final AsymmetricKeyParameter xdhPrivateKey) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.xdhPrivateKey = xdhPrivateKey;
    }
    
    BCXDHPrivateKey(final PrivateKeyInfo privateKeyInfo) throws IOException {
        this.hasPublicKey = privateKeyInfo.hasPublicKey();
        this.attributes = (byte[])((privateKeyInfo.getAttributes() != null) ? privateKeyInfo.getAttributes().getEncoded() : null);
        this.populateFromPrivateKeyInfo(privateKeyInfo);
    }
    
    private void populateFromPrivateKeyInfo(final PrivateKeyInfo privateKeyInfo) throws IOException {
        ASN1OctetString asn1OctetString = privateKeyInfo.getPrivateKey();
        final byte[] octets = asn1OctetString.getOctets();
        if (octets.length != 32 && octets.length != 56) {
            asn1OctetString = ASN1OctetString.getInstance(privateKeyInfo.parsePrivateKey());
        }
        if (EdECObjectIdentifiers.id_X448.equals(privateKeyInfo.getPrivateKeyAlgorithm().getAlgorithm())) {
            this.xdhPrivateKey = new X448PrivateKeyParameters(ASN1OctetString.getInstance(asn1OctetString).getOctets(), 0);
        }
        else {
            this.xdhPrivateKey = new X25519PrivateKeyParameters(ASN1OctetString.getInstance(asn1OctetString).getOctets(), 0);
        }
    }
    
    public String getAlgorithm() {
        return (this.xdhPrivateKey instanceof X448PrivateKeyParameters) ? "X448" : "X25519";
    }
    
    public String getFormat() {
        return "PKCS#8";
    }
    
    public byte[] getEncoded() {
        try {
            final ASN1Set instance = ASN1Set.getInstance(this.attributes);
            final PrivateKeyInfo privateKeyInfo = PrivateKeyInfoFactory.createPrivateKeyInfo(this.xdhPrivateKey, instance);
            if (this.hasPublicKey && !Properties.isOverrideSet("ru.elementcraft.commons.__libraries__.org.bouncycastle.pkcs8.v1_info_only")) {
                return privateKeyInfo.getEncoded();
            }
            return new PrivateKeyInfo(privateKeyInfo.getPrivateKeyAlgorithm(), privateKeyInfo.parsePrivateKey(), instance).getEncoded();
        }
        catch (final IOException ex) {
            return null;
        }
    }
    
    public XDHPublicKey getPublicKey() {
        if (this.xdhPrivateKey instanceof X448PrivateKeyParameters) {
            return new BCXDHPublicKey(((X448PrivateKeyParameters)this.xdhPrivateKey).generatePublicKey());
        }
        return new BCXDHPublicKey(((X25519PrivateKeyParameters)this.xdhPrivateKey).generatePublicKey());
    }
    
    AsymmetricKeyParameter engineGetKeyParameters() {
        return this.xdhPrivateKey;
    }
    
    @Override
    public String toString() {
        AsymmetricKeyParameter asymmetricKeyParameter;
        if (this.xdhPrivateKey instanceof X448PrivateKeyParameters) {
            asymmetricKeyParameter = ((X448PrivateKeyParameters)this.xdhPrivateKey).generatePublicKey();
        }
        else {
            asymmetricKeyParameter = ((X25519PrivateKeyParameters)this.xdhPrivateKey).generatePublicKey();
        }
        return Utils.keyToString("Private Key", this.getAlgorithm(), asymmetricKeyParameter);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof PrivateKey && Arrays.areEqual(((PrivateKey)o).getEncoded(), this.getEncoded()));
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.getEncoded());
    }
    
    private void readObject(final ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.populateFromPrivateKeyInfo(PrivateKeyInfo.getInstance(objectInputStream.readObject()));
    }
    
    private void writeObject(final ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.getEncoded());
    }
}
