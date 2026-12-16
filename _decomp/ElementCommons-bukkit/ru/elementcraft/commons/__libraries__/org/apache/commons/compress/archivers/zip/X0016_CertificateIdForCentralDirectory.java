// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipException;

public class X0016_CertificateIdForCentralDirectory extends PKWareExtraHeader
{
    private int rcount;
    private HashAlgorithm hashAlg;
    
    public X0016_CertificateIdForCentralDirectory() {
        super(new ZipShort(22));
    }
    
    public int getRecordCount() {
        return this.rcount;
    }
    
    public HashAlgorithm getHashAlgorithm() {
        return this.hashAlg;
    }
    
    @Override
    public void parseFromCentralDirectoryData(final byte[] data, final int offset, final int length) throws ZipException {
        this.assertMinimalLength(4, length);
        this.rcount = ZipShort.getValue(data, offset);
        this.hashAlg = HashAlgorithm.getAlgorithmByCode(ZipShort.getValue(data, offset + 2));
    }
}
