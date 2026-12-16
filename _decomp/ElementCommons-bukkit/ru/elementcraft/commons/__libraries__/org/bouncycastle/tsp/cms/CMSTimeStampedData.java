// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.tsp.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.OperatorCreationException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculatorProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.AttributeTable;
import java.net.URISyntaxException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERIA5String;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.Evidence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.TimeStampTokenEvidence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.TimeStampAndCRL;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.tsp.TimeStampToken;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1InputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.ContentInfo;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.TimeStampedData;

public class CMSTimeStampedData
{
    private TimeStampedData timeStampedData;
    private ContentInfo contentInfo;
    private TimeStampDataUtil util;
    
    public CMSTimeStampedData(final ContentInfo contentInfo) {
        this.initialize(contentInfo);
    }
    
    public CMSTimeStampedData(final InputStream inputStream) throws IOException {
        try {
            this.initialize(ContentInfo.getInstance(new ASN1InputStream(inputStream).readObject()));
        }
        catch (final ClassCastException obj) {
            throw new IOException("Malformed content: " + obj);
        }
        catch (final IllegalArgumentException obj2) {
            throw new IOException("Malformed content: " + obj2);
        }
    }
    
    public CMSTimeStampedData(final byte[] buf) throws IOException {
        this(new ByteArrayInputStream(buf));
    }
    
    private void initialize(final ContentInfo contentInfo) {
        this.contentInfo = contentInfo;
        if (CMSObjectIdentifiers.timestampedData.equals(contentInfo.getContentType())) {
            this.timeStampedData = TimeStampedData.getInstance(contentInfo.getContent());
            this.util = new TimeStampDataUtil(this.timeStampedData);
            return;
        }
        throw new IllegalArgumentException("Malformed content - type must be " + CMSObjectIdentifiers.timestampedData.getId());
    }
    
    public byte[] calculateNextHash(final DigestCalculator digestCalculator) throws CMSException {
        return this.util.calculateNextHash(digestCalculator);
    }
    
    public CMSTimeStampedData addTimeStamp(final TimeStampToken timeStampToken) throws CMSException {
        final TimeStampAndCRL[] timeStamps = this.util.getTimeStamps();
        final TimeStampAndCRL[] array = new TimeStampAndCRL[timeStamps.length + 1];
        System.arraycopy(timeStamps, 0, array, 0, timeStamps.length);
        array[timeStamps.length] = new TimeStampAndCRL(timeStampToken.toCMSSignedData().toASN1Structure());
        return new CMSTimeStampedData(new ContentInfo(CMSObjectIdentifiers.timestampedData, new TimeStampedData(this.timeStampedData.getDataUri(), this.timeStampedData.getMetaData(), this.timeStampedData.getContent(), new Evidence(new TimeStampTokenEvidence(array)))));
    }
    
    public byte[] getContent() {
        if (this.timeStampedData.getContent() != null) {
            return this.timeStampedData.getContent().getOctets();
        }
        return null;
    }
    
    public URI getDataUri() throws URISyntaxException {
        final DERIA5String dataUri = this.timeStampedData.getDataUri();
        if (dataUri != null) {
            return new URI(dataUri.getString());
        }
        return null;
    }
    
    public String getFileName() {
        return this.util.getFileName();
    }
    
    public String getMediaType() {
        return this.util.getMediaType();
    }
    
    public AttributeTable getOtherMetaData() {
        return this.util.getOtherMetaData();
    }
    
    public TimeStampToken[] getTimeStampTokens() throws CMSException {
        return this.util.getTimeStampTokens();
    }
    
    public void initialiseMessageImprintDigestCalculator(final DigestCalculator digestCalculator) throws CMSException {
        this.util.initialiseMessageImprintDigestCalculator(digestCalculator);
    }
    
    public DigestCalculator getMessageImprintDigestCalculator(final DigestCalculatorProvider digestCalculatorProvider) throws OperatorCreationException {
        return this.util.getMessageImprintDigestCalculator(digestCalculatorProvider);
    }
    
    public void validate(final DigestCalculatorProvider digestCalculatorProvider, final byte[] array) throws ImprintDigestInvalidException, CMSException {
        this.util.validate(digestCalculatorProvider, array);
    }
    
    public void validate(final DigestCalculatorProvider digestCalculatorProvider, final byte[] array, final TimeStampToken timeStampToken) throws ImprintDigestInvalidException, CMSException {
        this.util.validate(digestCalculatorProvider, array, timeStampToken);
    }
    
    public byte[] getEncoded() throws IOException {
        return this.contentInfo.getEncoded();
    }
}
