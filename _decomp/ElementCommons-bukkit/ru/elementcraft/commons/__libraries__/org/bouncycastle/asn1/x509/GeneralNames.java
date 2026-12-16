// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Strings;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Primitive;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1TaggedObject;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Object;

public class GeneralNames extends ASN1Object
{
    private final GeneralName[] names;
    
    private static GeneralName[] copy(final GeneralName[] array) {
        final GeneralName[] array2 = new GeneralName[array.length];
        System.arraycopy(array, 0, array2, 0, array.length);
        return array2;
    }
    
    public static GeneralNames getInstance(final Object o) {
        if (o instanceof GeneralNames) {
            return (GeneralNames)o;
        }
        if (o != null) {
            return new GeneralNames(ASN1Sequence.getInstance(o));
        }
        return null;
    }
    
    public static GeneralNames getInstance(final ASN1TaggedObject asn1TaggedObject, final boolean b) {
        return new GeneralNames(ASN1Sequence.getInstance(asn1TaggedObject, b));
    }
    
    public static GeneralNames fromExtensions(final Extensions extensions, final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        return getInstance(Extensions.getExtensionParsedValue(extensions, asn1ObjectIdentifier));
    }
    
    public GeneralNames(final GeneralName generalName) {
        this.names = new GeneralName[] { generalName };
    }
    
    public GeneralNames(final GeneralName[] array) {
        this.names = copy(array);
    }
    
    private GeneralNames(final ASN1Sequence asn1Sequence) {
        this.names = new GeneralName[asn1Sequence.size()];
        for (int i = 0; i != asn1Sequence.size(); ++i) {
            this.names[i] = GeneralName.getInstance(asn1Sequence.getObjectAt(i));
        }
    }
    
    public GeneralName[] getNames() {
        return copy(this.names);
    }
    
    @Override
    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(this.names);
    }
    
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer();
        final String lineSeparator = Strings.lineSeparator();
        sb.append("GeneralNames:");
        sb.append(lineSeparator);
        for (int i = 0; i != this.names.length; ++i) {
            sb.append("    ");
            sb.append(this.names[i]);
            sb.append(lineSeparator);
        }
        return sb.toString();
    }
}
