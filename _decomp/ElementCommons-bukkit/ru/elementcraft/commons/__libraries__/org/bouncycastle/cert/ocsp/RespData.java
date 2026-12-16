// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Extensions;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.SingleResponse;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.ResponseData;

public class RespData
{
    private ResponseData data;
    
    public RespData(final ResponseData data) {
        this.data = data;
    }
    
    public int getVersion() {
        return this.data.getVersion().intValueExact() + 1;
    }
    
    public RespID getResponderId() {
        return new RespID(this.data.getResponderID());
    }
    
    public Date getProducedAt() {
        return OCSPUtils.extractDate(this.data.getProducedAt());
    }
    
    public SingleResp[] getResponses() {
        final ASN1Sequence responses = this.data.getResponses();
        final SingleResp[] array = new SingleResp[responses.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = new SingleResp(SingleResponse.getInstance(responses.getObjectAt(i)));
        }
        return array;
    }
    
    public Extensions getResponseExtensions() {
        return this.data.getResponseExtensions();
    }
}
