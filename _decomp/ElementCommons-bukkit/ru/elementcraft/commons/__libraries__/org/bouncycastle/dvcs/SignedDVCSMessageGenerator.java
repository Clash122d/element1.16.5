// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSTypedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSProcessableByteArray;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSSignedData;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cms.CMSSignedDataGenerator;

public class SignedDVCSMessageGenerator
{
    private final CMSSignedDataGenerator signedDataGen;
    
    public SignedDVCSMessageGenerator(final CMSSignedDataGenerator signedDataGen) {
        this.signedDataGen = signedDataGen;
    }
    
    public CMSSignedData build(final DVCSMessage dvcsMessage) throws DVCSException {
        try {
            return this.signedDataGen.generate(new CMSProcessableByteArray(dvcsMessage.getContentType(), dvcsMessage.getContent().toASN1Primitive().getEncoded("DER")), true);
        }
        catch (final CMSException ex) {
            throw new DVCSException("Could not sign DVCS request", ex);
        }
        catch (final IOException ex2) {
            throw new DVCSException("Could not encode DVCS request", ex2);
        }
    }
}
