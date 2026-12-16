// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.crmf.CRMFObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERUTF8String;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class AuthenticatorControl implements Control
{
    private static final ASN1ObjectIdentifier type;
    private final DERUTF8String token;
    
    public AuthenticatorControl(final DERUTF8String token) {
        this.token = token;
    }
    
    public AuthenticatorControl(final String s) {
        this.token = new DERUTF8String(s);
    }
    
    public ASN1ObjectIdentifier getType() {
        return AuthenticatorControl.type;
    }
    
    public ASN1Encodable getValue() {
        return this.token;
    }
    
    static {
        type = CRMFObjectIdentifiers.id_regCtrl_authenticator;
    }
}
