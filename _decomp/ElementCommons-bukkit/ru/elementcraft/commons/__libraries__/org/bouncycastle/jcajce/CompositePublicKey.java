// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.security.PublicKey;

public class CompositePublicKey implements PublicKey
{
    private final List<PublicKey> keys;
    
    public CompositePublicKey(final PublicKey... array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("at least one public key must be provided");
        }
        final ArrayList list = new ArrayList(array.length);
        for (int i = 0; i != array.length; ++i) {
            list.add(array[i]);
        }
        this.keys = (List<PublicKey>)Collections.unmodifiableList((List<?>)list);
    }
    
    public List<PublicKey> getPublicKeys() {
        return this.keys;
    }
    
    public String getAlgorithm() {
        return "Composite";
    }
    
    public String getFormat() {
        return "X.509";
    }
    
    public byte[] getEncoded() {
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        for (int i = 0; i != this.keys.size(); ++i) {
            asn1EncodableVector.add(SubjectPublicKeyInfo.getInstance(this.keys.get(i).getEncoded()));
        }
        try {
            return new SubjectPublicKeyInfo(new AlgorithmIdentifier(MiscObjectIdentifiers.id_alg_composite), new DERSequence(asn1EncodableVector)).getEncoded("DER");
        }
        catch (final IOException ex) {
            throw new IllegalStateException("unable to encode composite key: " + ex.getMessage());
        }
    }
    
    @Override
    public int hashCode() {
        return this.keys.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof CompositePublicKey && this.keys.equals(((CompositePublicKey)o).keys));
    }
}
