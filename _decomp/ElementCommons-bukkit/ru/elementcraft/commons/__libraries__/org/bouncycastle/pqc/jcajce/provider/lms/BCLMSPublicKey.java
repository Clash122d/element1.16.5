// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.provider.lms;

import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.HSSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.LMSPublicKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.CipherParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.util.SubjectPublicKeyInfoFactory;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.util.PublicKeyFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms.LMSKeyParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.jcajce.interfaces.LMSKey;
import java.security.PublicKey;

public class BCLMSPublicKey implements PublicKey, LMSKey
{
    private static final long serialVersionUID = -5617456225328969766L;
    private transient LMSKeyParameters keyParams;
    
    public BCLMSPublicKey(final LMSKeyParameters keyParams) {
        this.keyParams = keyParams;
    }
    
    public BCLMSPublicKey(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        this.init(subjectPublicKeyInfo);
    }
    
    private void init(final SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        this.keyParams = (LMSKeyParameters)PublicKeyFactory.createKey(subjectPublicKeyInfo);
    }
    
    public final String getAlgorithm() {
        return "LMS";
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
    
    CipherParameters getKeyParams() {
        return this.keyParams;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof BCLMSPublicKey) {
            final BCLMSPublicKey bclmsPublicKey = (BCLMSPublicKey)o;
            try {
                return Arrays.areEqual(this.keyParams.getEncoded(), bclmsPublicKey.keyParams.getEncoded());
            }
            catch (final IOException ex) {
                return false;
            }
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        try {
            return Arrays.hashCode(this.keyParams.getEncoded());
        }
        catch (final IOException ex) {
            return -1;
        }
    }
    
    public int getLevels() {
        if (this.keyParams instanceof LMSPublicKeyParameters) {
            return 1;
        }
        return ((HSSPublicKeyParameters)this.keyParams).getL();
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
