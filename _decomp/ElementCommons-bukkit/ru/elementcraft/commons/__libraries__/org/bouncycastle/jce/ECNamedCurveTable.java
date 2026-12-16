// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.jce;

import java.util.Enumeration;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.X9ECParameters;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.ec.CustomNamedCurves;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;

public class ECNamedCurveTable
{
    public static ECNamedCurveParameterSpec getParameterSpec(final String s) {
        X9ECParameters x9ECParameters = CustomNamedCurves.getByName(s);
        if (x9ECParameters == null) {
            try {
                x9ECParameters = CustomNamedCurves.getByOID(new ASN1ObjectIdentifier(s));
            }
            catch (final IllegalArgumentException ex) {}
            if (x9ECParameters == null) {
                x9ECParameters = ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.ECNamedCurveTable.getByName(s);
                if (x9ECParameters == null) {
                    try {
                        x9ECParameters = ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.ECNamedCurveTable.getByOID(new ASN1ObjectIdentifier(s));
                    }
                    catch (final IllegalArgumentException ex2) {}
                }
            }
        }
        if (x9ECParameters == null) {
            return null;
        }
        return new ECNamedCurveParameterSpec(s, x9ECParameters.getCurve(), x9ECParameters.getG(), x9ECParameters.getN(), x9ECParameters.getH(), x9ECParameters.getSeed());
    }
    
    public static Enumeration getNames() {
        return ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x9.ECNamedCurveTable.getNames();
    }
}
