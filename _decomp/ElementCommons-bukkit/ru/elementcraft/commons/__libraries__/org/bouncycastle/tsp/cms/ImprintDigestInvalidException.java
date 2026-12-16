// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.tsp.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.tsp.TimeStampToken;

public class ImprintDigestInvalidException extends Exception
{
    private TimeStampToken token;
    
    public ImprintDigestInvalidException(final String message, final TimeStampToken token) {
        super(message);
        this.token = token;
    }
    
    public TimeStampToken getTimeStampToken() {
        return this.token;
    }
}
