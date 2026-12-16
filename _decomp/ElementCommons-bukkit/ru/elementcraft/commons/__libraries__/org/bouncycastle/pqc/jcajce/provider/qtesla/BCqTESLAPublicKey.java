// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.qtesla;

import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.spec.QTESLAParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.util.SubjectPublicKeyInfoFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla.QTESLASecurityCategory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.util.PublicKeyFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.qtesla.QTESLAPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.interfaces.QTESLAKey;
import java.security.PublicKey;

public class BCqTESLAPublicKey implements PublicKey, QTESLAKey
{
    private static final long serialVersionUID = 1L;
    private transient QTESLAPublicKeyParameters keyParams;
    
    public BCqTESLAPublicKey(final QTESLAPublicKeyParameters keyParams) {
        this.keyParams = keyParams;
    }
    
    public BCqTESLAPublicKey(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        this.init(subjectPublicKeyInfo);
    }
    
    private void init(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        this.keyParams = (QTESLAPublicKeyParameters)PublicKeyFactory.createKey(subjectPublicKeyInfo);
    }
    
    public final String getAlgorithm() {
        return QTESLASecurityCategory.getName(this.keyParams.getSecurityCategory());
    }
    
    public byte[] getEncoded() {
        try {
            return SubjectPublicKeyInfoFactory.createSubjectPublicKeyInfo(this.keyParams).getEncoded();
        }
        catch (final IOException ex) {
            return null;
        }
    }
    
    public String getFormat() {
        return "X.509";
    }
    
    public QTESLAParameterSpec getParams() {
        return new QTESLAParameterSpec(this.getAlgorithm());
    }
    
    CipherParameters getKeyParams() {
        return this.keyParams;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof BCqTESLAPublicKey) {
            final BCqTESLAPublicKey bCqTESLAPublicKey = (BCqTESLAPublicKey)o;
            return this.keyParams.getSecurityCategory() == bCqTESLAPublicKey.keyParams.getSecurityCategory() && Arrays.areEqual(this.keyParams.getPublicData(), bCqTESLAPublicKey.keyParams.getPublicData());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.keyParams.getSecurityCategory() + 37 * Arrays.hashCode(this.keyParams.getPublicData());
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
