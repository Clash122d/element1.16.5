// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.mozilla;

import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERBitString;
import java.security.KeyFactory;
import java.security.PublicKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import java.security.Signature;
import java.security.InvalidKeyException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.NoSuchAlgorithmException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.ContentVerifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.ContentVerifierProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.mozilla.PublicKeyAndChallenge;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Encodable;

public class SignedPublicKeyAndChallenge implements Encodable
{
    protected final ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.mozilla.SignedPublicKeyAndChallenge spkacSeq;
    
    public SignedPublicKeyAndChallenge(final byte[] array) {
        this.spkacSeq = ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.mozilla.SignedPublicKeyAndChallenge.getInstance(array);
    }
    
    protected SignedPublicKeyAndChallenge(final ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.mozilla.SignedPublicKeyAndChallenge spkacSeq) {
        this.spkacSeq = spkacSeq;
    }
    
    public ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.mozilla.SignedPublicKeyAndChallenge toASN1Structure() {
        return this.spkacSeq;
    }
    
    @Deprecated
    public ASN1Primitive toASN1Primitive() {
        return this.spkacSeq.toASN1Primitive();
    }
    
    public PublicKeyAndChallenge getPublicKeyAndChallenge() {
        return this.spkacSeq.getPublicKeyAndChallenge();
    }
    
    public boolean isSignatureValid(final ContentVerifierProvider contentVerifierProvider) throws OperatorCreationException, IOException {
        final ContentVerifier value = contentVerifierProvider.get(this.spkacSeq.getSignatureAlgorithm());
        final OutputStream outputStream = value.getOutputStream();
        this.spkacSeq.getPublicKeyAndChallenge().encodeTo(outputStream, "DER");
        outputStream.close();
        return value.verify(this.spkacSeq.getSignature().getOctets());
    }
    
    @Deprecated
    public boolean verify() throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException {
        return this.verify(null);
    }
    
    @Deprecated
    public boolean verify(final String provider) throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException {
        Signature signature;
        if (provider == null) {
            signature = Signature.getInstance(this.spkacSeq.getSignatureAlgorithm().getAlgorithm().getId());
        }
        else {
            signature = Signature.getInstance(this.spkacSeq.getSignatureAlgorithm().getAlgorithm().getId(), provider);
        }
        signature.initVerify(this.getPublicKey(provider));
        try {
            signature.update(this.spkacSeq.getPublicKeyAndChallenge().getEncoded());
            return signature.verify(this.spkacSeq.getSignature().getBytes());
        }
        catch (final Exception ex) {
            throw new InvalidKeyException("error encoding public key");
        }
    }
    
    public SubjectPublicKeyInfo getSubjectPublicKeyInfo() {
        return this.spkacSeq.getPublicKeyAndChallenge().getSubjectPublicKeyInfo();
    }
    
    public String getChallenge() {
        return this.spkacSeq.getPublicKeyAndChallenge().getChallenge().getString();
    }
    
    @Deprecated
    public PublicKey getPublicKey(final String provider) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
        final SubjectPublicKeyInfo subjectPublicKeyInfo = this.spkacSeq.getPublicKeyAndChallenge().getSubjectPublicKeyInfo();
        try {
            return KeyFactory.getInstance(subjectPublicKeyInfo.getAlgorithm().getAlgorithm().getId(), provider).generatePublic(new X509EncodedKeySpec(new DERBitString(subjectPublicKeyInfo).getOctets()));
        }
        catch (final Exception ex) {
            throw new InvalidKeyException("error encoding public key");
        }
    }
    
    public byte[] getEncoded() throws IOException {
        return this.toASN1Structure().getEncoded();
    }
}
