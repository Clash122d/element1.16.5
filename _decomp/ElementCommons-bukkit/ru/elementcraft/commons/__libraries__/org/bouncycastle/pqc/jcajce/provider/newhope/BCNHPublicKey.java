// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.newhope;

import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.util.SubjectPublicKeyInfoFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.util.PublicKeyFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.newhope.NHPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.interfaces.NHPublicKey;

public class BCNHPublicKey implements NHPublicKey
{
    private static final long serialVersionUID = 1L;
    private transient NHPublicKeyParameters params;
    
    public BCNHPublicKey(final NHPublicKeyParameters params) {
        this.params = params;
    }
    
    public BCNHPublicKey(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        this.init(subjectPublicKeyInfo);
    }
    
    private void init(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        this.params = (NHPublicKeyParameters)PublicKeyFactory.createKey(subjectPublicKeyInfo);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o != null && o instanceof BCNHPublicKey && Arrays.areEqual(this.params.getPubData(), ((BCNHPublicKey)o).params.getPubData());
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.params.getPubData());
    }
    
    public final String getAlgorithm() {
        return "NH";
    }
    
    public byte[] getEncoded() {
        try {
            return SubjectPublicKeyInfoFactory.createSubjectPublicKeyInfo(this.params).getEncoded();
        }
        catch (final IOException ex) {
            return null;
        }
    }
    
    public String getFormat() {
        return "X.509";
    }
    
    public byte[] getPublicData() {
        return this.params.getPubData();
    }
    
    CipherParameters getKeyParams() {
        return this.params;
    }
    
    private void readObject(final ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.init(SubjectPublicKeyInfo.getInstance(objectInputStream.readObject()));
    }
    
    private void writeObject(final ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.getEncoded());
    }
}
