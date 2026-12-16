// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Extensions;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.Request;

public class Req
{
    private Request req;
    
    public Req(final Request req) {
        this.req = req;
    }
    
    public CertificateID getCertID() {
        return new CertificateID(this.req.getReqCert());
    }
    
    public Extensions getSingleRequestExtensions() {
        return this.req.getSingleRequestExtensions();
    }
}
