// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.OriginatorInfo;
import java.util.List;

public class CMSAuthEnvelopedGenerator extends CMSEnvelopedGenerator
{
    final List recipientInfoGenerators;
    protected CMSAttributeTableGenerator authAttrsGenerator;
    protected CMSAttributeTableGenerator unauthAttrsGenerator;
    protected OriginatorInfo originatorInfo;
    
    protected CMSAuthEnvelopedGenerator() {
        this.recipientInfoGenerators = new ArrayList();
        this.authAttrsGenerator = null;
        this.unauthAttrsGenerator = null;
    }
    
    public void setAuthenticatedAttributeGenerator(final CMSAttributeTableGenerator authAttrsGenerator) {
        this.authAttrsGenerator = authAttrsGenerator;
    }
    
    public void setUnauthenticatedAttributeGenerator(final CMSAttributeTableGenerator unauthAttrsGenerator) {
        this.unauthAttrsGenerator = unauthAttrsGenerator;
    }
    
    @Override
    public void setOriginatorInfo(final OriginatorInformation originatorInformation) {
        this.originatorInfo = originatorInformation.toASN1Structure();
    }
    
    @Override
    public void addRecipientInfoGenerator(final RecipientInfoGenerator recipientInfoGenerator) {
        this.recipientInfoGenerators.add(recipientInfoGenerator);
    }
}
