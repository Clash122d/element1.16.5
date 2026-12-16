// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.dsig.services;

import org.apache.poi.poifs.crypt.dsig.SignatureInfo;

public interface TimeStampService
{
    byte[] timeStamp(final SignatureInfo p0, final byte[] p1, final RevocationData p2) throws Exception;
}
