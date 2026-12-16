// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.pqc.crypto.lms;

public interface LMSContextBasedSigner
{
    LMSContext generateLMSContext();
    
    byte[] generateSignature(final LMSContext p0);
    
    long getUsagesRemaining();
}
