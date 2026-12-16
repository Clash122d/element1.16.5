// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.crypto.agreement.jpake;

import java.math.BigInteger;

public class JPAKERound3Payload
{
    private final String participantId;
    private final BigInteger macTag;
    
    public JPAKERound3Payload(final String participantId, final BigInteger macTag) {
        this.participantId = participantId;
        this.macTag = macTag;
    }
    
    public String getParticipantId() {
        return this.participantId;
    }
    
    public BigInteger getMacTag() {
        return this.macTag;
    }
}
