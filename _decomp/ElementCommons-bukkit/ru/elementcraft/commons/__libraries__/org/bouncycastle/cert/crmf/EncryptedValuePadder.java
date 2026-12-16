// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.crmf;

public interface EncryptedValuePadder
{
    byte[] getPaddedData(final byte[] p0);
    
    byte[] getUnpaddedData(final byte[] p0);
}
