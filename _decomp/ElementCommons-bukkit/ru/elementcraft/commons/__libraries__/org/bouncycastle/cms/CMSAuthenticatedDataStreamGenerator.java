// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DEROctetString;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;
import java.util.Iterator;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.TeeOutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSet;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.BERSet;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERTaggedObject;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Integer;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.AuthenticatedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.BERSequenceGenerator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.MacCalculator;

public class CMSAuthenticatedDataStreamGenerator extends CMSAuthenticatedGenerator
{
    private int bufferSize;
    private boolean berEncodeRecipientSet;
    private MacCalculator macCalculator;
    
    public void setBufferSize(final int bufferSize) {
        this.bufferSize = bufferSize;
    }
    
    public void setBEREncodeRecipients(final boolean berEncodeRecipientSet) {
        this.berEncodeRecipientSet = berEncodeRecipientSet;
    }
    
    public OutputStream open(final OutputStream outputStream, final MacCalculator macCalculator) throws CMSException {
        return this.open(CMSObjectIdentifiers.data, outputStream, macCalculator);
    }
    
    public OutputStream open(final OutputStream outputStream, final MacCalculator macCalculator, final DigestCalculator digestCalculator) throws CMSException {
        return this.open(CMSObjectIdentifiers.data, outputStream, macCalculator, digestCalculator);
    }
    
    public OutputStream open(final ASN1ObjectIdentifier asn1ObjectIdentifier, final OutputStream outputStream, final MacCalculator macCalculator) throws CMSException {
        return this.open(asn1ObjectIdentifier, outputStream, macCalculator, null);
    }
    
    public OutputStream open(final ASN1ObjectIdentifier asn1ObjectIdentifier, final OutputStream outputStream, final MacCalculator macCalculator, final DigestCalculator digestCalculator) throws CMSException {
        this.macCalculator = macCalculator;
        try {
            final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
            final Iterator iterator = this.recipientInfoGenerators.iterator();
            while (iterator.hasNext()) {
                asn1EncodableVector.add(((RecipientInfoGenerator)iterator.next()).generate(macCalculator.getKey()));
            }
            final BERSequenceGenerator berSequenceGenerator = new BERSequenceGenerator(outputStream);
            berSequenceGenerator.addObject(CMSObjectIdentifiers.authenticatedData);
            final BERSequenceGenerator berSequenceGenerator2 = new BERSequenceGenerator(berSequenceGenerator.getRawOutputStream(), 0, true);
            berSequenceGenerator2.addObject(new ASN1Integer(AuthenticatedData.calculateVersion(this.originatorInfo)));
            if (this.originatorInfo != null) {
                berSequenceGenerator2.addObject(new DERTaggedObject(false, 0, this.originatorInfo));
            }
            if (this.berEncodeRecipientSet) {
                berSequenceGenerator2.getRawOutputStream().write(new BERSet(asn1EncodableVector).getEncoded());
            }
            else {
                berSequenceGenerator2.getRawOutputStream().write(new DERSet(asn1EncodableVector).getEncoded());
            }
            berSequenceGenerator2.getRawOutputStream().write(macCalculator.getAlgorithmIdentifier().getEncoded());
            if (digestCalculator != null) {
                berSequenceGenerator2.addObject(new DERTaggedObject(false, 1, digestCalculator.getAlgorithmIdentifier()));
            }
            final BERSequenceGenerator berSequenceGenerator3 = new BERSequenceGenerator(berSequenceGenerator2.getRawOutputStream());
            berSequenceGenerator3.addObject(asn1ObjectIdentifier);
            final OutputStream berOctetOutputStream = CMSUtils.createBEROctetOutputStream(berSequenceGenerator3.getRawOutputStream(), 0, false, this.bufferSize);
            TeeOutputStream teeOutputStream;
            if (digestCalculator != null) {
                teeOutputStream = new TeeOutputStream(berOctetOutputStream, digestCalculator.getOutputStream());
            }
            else {
                teeOutputStream = new TeeOutputStream(berOctetOutputStream, macCalculator.getOutputStream());
            }
            return new CmsAuthenticatedDataOutputStream(macCalculator, digestCalculator, asn1ObjectIdentifier, teeOutputStream, berSequenceGenerator, berSequenceGenerator2, berSequenceGenerator3);
        }
        catch (final IOException ex) {
            throw new CMSException("exception decoding algorithm parameters.", ex);
        }
    }
    
    private class CmsAuthenticatedDataOutputStream extends OutputStream
    {
        private OutputStream dataStream;
        private BERSequenceGenerator cGen;
        private BERSequenceGenerator envGen;
        private BERSequenceGenerator eiGen;
        private MacCalculator macCalculator;
        private DigestCalculator digestCalculator;
        private ASN1ObjectIdentifier contentType;
        
        public CmsAuthenticatedDataOutputStream(final MacCalculator macCalculator, final DigestCalculator digestCalculator, final ASN1ObjectIdentifier contentType, final OutputStream dataStream, final BERSequenceGenerator cGen, final BERSequenceGenerator envGen, final BERSequenceGenerator eiGen) {
            this.macCalculator = macCalculator;
            this.digestCalculator = digestCalculator;
            this.contentType = contentType;
            this.dataStream = dataStream;
            this.cGen = cGen;
            this.envGen = envGen;
            this.eiGen = eiGen;
        }
        
        @Override
        public void write(final int n) throws IOException {
            this.dataStream.write(n);
        }
        
        @Override
        public void write(final byte[] b, final int off, final int len) throws IOException {
            this.dataStream.write(b, off, len);
        }
        
        @Override
        public void write(final byte[] b) throws IOException {
            this.dataStream.write(b);
        }
        
        @Override
        public void close() throws IOException {
            this.dataStream.close();
            this.eiGen.close();
            Map<Object, Object> map;
            if (this.digestCalculator != null) {
                map = Collections.unmodifiableMap((Map<?, ?>)CMSAuthenticatedDataStreamGenerator.this.getBaseParameters(this.contentType, this.digestCalculator.getAlgorithmIdentifier(), this.macCalculator.getAlgorithmIdentifier(), this.digestCalculator.getDigest()));
                if (CMSAuthenticatedDataStreamGenerator.this.authGen == null) {
                    CMSAuthenticatedDataStreamGenerator.this.authGen = new DefaultAuthenticatedAttributeTableGenerator();
                }
                final DERSet set = new DERSet(CMSAuthenticatedDataStreamGenerator.this.authGen.getAttributes(map).toASN1EncodableVector());
                final OutputStream outputStream = this.macCalculator.getOutputStream();
                outputStream.write(set.getEncoded("DER"));
                outputStream.close();
                this.envGen.addObject(new DERTaggedObject(false, 2, set));
            }
            else {
                map = Collections.unmodifiableMap((Map<?, ?>)new HashMap<Object, Object>());
            }
            this.envGen.addObject(new DEROctetString(this.macCalculator.getMac()));
            if (CMSAuthenticatedDataStreamGenerator.this.unauthGen != null) {
                this.envGen.addObject(new DERTaggedObject(false, 3, new BERSet(CMSAuthenticatedDataStreamGenerator.this.unauthGen.getAttributes(map).toASN1EncodableVector())));
            }
            this.envGen.close();
            this.cGen.close();
        }
    }
}
