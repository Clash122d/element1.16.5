// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.dvcs;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.DigestInfo;

public class MessageImprint
{
    private final DigestInfo messageImprint;
    
    public MessageImprint(final DigestInfo messageImprint) {
        this.messageImprint = messageImprint;
    }
    
    public DigestInfo toASN1Structure() {
        return this.messageImprint;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof MessageImprint && this.messageImprint.equals(((MessageImprint)o).messageImprint));
    }
    
    @Override
    public int hashCode() {
        return this.messageImprint.hashCode();
    }
}
