// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.jcajce;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import java.security.spec.MGF1ParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DefaultDigestAlgorithmIdentifierFinder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import java.util.List;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERBitString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.TeeOutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import java.security.GeneralSecurityException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import java.security.SignatureException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.RuntimeOperatorException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.io.OutputStreamFactory;
import java.security.Signature;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.CompositePrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.ContentSigner;
import java.security.PrivateKey;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.NamedJcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.ProviderJcaJceHelper;
import java.security.Provider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.spec.CompositeAlgorithmSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import java.security.spec.PSSParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DefaultSignatureAlgorithmIdentifierFinder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.JcaJceHelper;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import java.security.spec.AlgorithmParameterSpec;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.security.SecureRandom;

public class JcaContentSignerBuilder
{
    private OperatorHelper helper;
    private SecureRandom random;
    private String signatureAlgorithm;
    private AlgorithmIdentifier sigAlgId;
    private AlgorithmParameterSpec sigAlgSpec;
    
    public JcaContentSignerBuilder(final String signatureAlgorithm) {
        this.helper = new OperatorHelper(new DefaultJcaJceHelper());
        this.signatureAlgorithm = signatureAlgorithm;
        this.sigAlgId = new DefaultSignatureAlgorithmIdentifierFinder().find(signatureAlgorithm);
        this.sigAlgSpec = null;
    }
    
    public JcaContentSignerBuilder(final String signatureAlgorithm, final AlgorithmParameterSpec algorithmParameterSpec) {
        this.helper = new OperatorHelper(new DefaultJcaJceHelper());
        this.signatureAlgorithm = signatureAlgorithm;
        if (algorithmParameterSpec instanceof PSSParameterSpec) {
            final PSSParameterSpec sigAlgSpec = (PSSParameterSpec)algorithmParameterSpec;
            this.sigAlgSpec = sigAlgSpec;
            this.sigAlgId = new AlgorithmIdentifier(PKCSObjectIdentifiers.id_RSASSA_PSS, createPSSParams(sigAlgSpec));
        }
        else {
            if (!(algorithmParameterSpec instanceof CompositeAlgorithmSpec)) {
                throw new IllegalArgumentException("unknown sigParamSpec: " + ((algorithmParameterSpec == null) ? "null" : algorithmParameterSpec.getClass().getName()));
            }
            final CompositeAlgorithmSpec sigAlgSpec2 = (CompositeAlgorithmSpec)algorithmParameterSpec;
            this.sigAlgSpec = sigAlgSpec2;
            this.sigAlgId = new AlgorithmIdentifier(MiscObjectIdentifiers.id_alg_composite, createCompParams(sigAlgSpec2));
        }
    }
    
    public JcaContentSignerBuilder setProvider(final Provider provider) {
        this.helper = new OperatorHelper(new ProviderJcaJceHelper(provider));
        return this;
    }
    
    public JcaContentSignerBuilder setProvider(final String s) {
        this.helper = new OperatorHelper(new NamedJcaJceHelper(s));
        return this;
    }
    
    public JcaContentSignerBuilder setSecureRandom(final SecureRandom random) {
        this.random = random;
        return this;
    }
    
    public ContentSigner build(final PrivateKey privateKey) throws OperatorCreationException {
        if (privateKey instanceof CompositePrivateKey) {
            return this.buildComposite((CompositePrivateKey)privateKey);
        }
        try {
            final Signature signature = this.helper.createSignature(this.sigAlgId);
            final AlgorithmIdentifier sigAlgId = this.sigAlgId;
            if (this.random != null) {
                signature.initSign(privateKey, this.random);
            }
            else {
                signature.initSign(privateKey);
            }
            return new ContentSigner() {
                private OutputStream stream = OutputStreamFactory.createStream(signature);
                
                public AlgorithmIdentifier getAlgorithmIdentifier() {
                    return sigAlgId;
                }
                
                public OutputStream getOutputStream() {
                    return this.stream;
                }
                
                public byte[] getSignature() {
                    try {
                        return signature.sign();
                    }
                    catch (final SignatureException ex) {
                        throw new RuntimeOperatorException("exception obtaining signature: " + ex.getMessage(), ex);
                    }
                }
            };
        }
        catch (final GeneralSecurityException ex) {
            throw new OperatorCreationException("cannot create signer: " + ex.getMessage(), ex);
        }
    }
    
    private ContentSigner buildComposite(final CompositePrivateKey compositePrivateKey) throws OperatorCreationException {
        try {
            final List<PrivateKey> privateKeys = compositePrivateKey.getPrivateKeys();
            final ASN1Sequence instance = ASN1Sequence.getInstance(this.sigAlgId.getParameters());
            final Signature[] array = new Signature[instance.size()];
            for (int i = 0; i != instance.size(); ++i) {
                array[i] = this.helper.createSignature(AlgorithmIdentifier.getInstance(instance.getObjectAt(i)));
                if (this.random != null) {
                    array[i].initSign(privateKeys.get(i), this.random);
                }
                else {
                    array[i].initSign(privateKeys.get(i));
                }
            }
            OutputStream stream = OutputStreamFactory.createStream(array[0]);
            for (int j = 1; j != array.length; ++j) {
                stream = new TeeOutputStream(stream, OutputStreamFactory.createStream(array[j]));
            }
            return new ContentSigner() {
                OutputStream stream = stream;
                
                public AlgorithmIdentifier getAlgorithmIdentifier() {
                    return JcaContentSignerBuilder.this.sigAlgId;
                }
                
                public OutputStream getOutputStream() {
                    return this.stream;
                }
                
                public byte[] getSignature() {
                    try {
                        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
                        for (int i = 0; i != array.length; ++i) {
                            asn1EncodableVector.add(new DERBitString(array[i].sign()));
                        }
                        return new DERSequence(asn1EncodableVector).getEncoded("DER");
                    }
                    catch (final IOException ex) {
                        throw new RuntimeOperatorException("exception encoding signature: " + ex.getMessage(), ex);
                    }
                    catch (final SignatureException ex2) {
                        throw new RuntimeOperatorException("exception obtaining signature: " + ex2.getMessage(), ex2);
                    }
                }
            };
        }
        catch (final GeneralSecurityException ex) {
            throw new OperatorCreationException("cannot create signer: " + ex.getMessage(), ex);
        }
    }
    
    private static RSASSAPSSparams createPSSParams(final PSSParameterSpec pssParameterSpec) {
        final DefaultDigestAlgorithmIdentifierFinder defaultDigestAlgorithmIdentifierFinder = new DefaultDigestAlgorithmIdentifierFinder();
        return new RSASSAPSSparams(defaultDigestAlgorithmIdentifierFinder.find(pssParameterSpec.getDigestAlgorithm()), new AlgorithmIdentifier(PKCSObjectIdentifiers.id_mgf1, defaultDigestAlgorithmIdentifierFinder.find(((MGF1ParameterSpec)pssParameterSpec.getMGFParameters()).getDigestAlgorithm())), new ASN1Integer(pssParameterSpec.getSaltLength()), new ASN1Integer(pssParameterSpec.getTrailerField()));
    }
    
    private static ASN1Sequence createCompParams(final CompositeAlgorithmSpec compositeAlgorithmSpec) {
        final DefaultSignatureAlgorithmIdentifierFinder defaultSignatureAlgorithmIdentifierFinder = new DefaultSignatureAlgorithmIdentifierFinder();
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        final List<String> algorithmNames = compositeAlgorithmSpec.getAlgorithmNames();
        final List<AlgorithmParameterSpec> parameterSpecs = compositeAlgorithmSpec.getParameterSpecs();
        for (int i = 0; i != algorithmNames.size(); ++i) {
            final AlgorithmParameterSpec algorithmParameterSpec = parameterSpecs.get(i);
            if (algorithmParameterSpec == null) {
                asn1EncodableVector.add(defaultSignatureAlgorithmIdentifierFinder.find((String)algorithmNames.get(i)));
            }
            else {
                if (!(algorithmParameterSpec instanceof PSSParameterSpec)) {
                    throw new IllegalArgumentException("unrecognized parameterSpec");
                }
                asn1EncodableVector.add(createPSSParams((PSSParameterSpec)algorithmParameterSpec));
            }
        }
        return new DERSequence(asn1EncodableVector);
    }
}
