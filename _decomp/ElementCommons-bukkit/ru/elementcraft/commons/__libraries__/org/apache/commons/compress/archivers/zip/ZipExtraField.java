// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip;

import java.util.zip.ZipException;

public interface ZipExtraField
{
    public static final int EXTRAFIELD_HEADER_SIZE = 4;
    
    ZipShort getHeaderId();
    
    ZipShort getLocalFileDataLength();
    
    ZipShort getCentralDirectoryLength();
    
    byte[] getLocalFileDataData();
    
    byte[] getCentralDirectoryData();
    
    void parseFromLocalFileData(final byte[] p0, final int p1, final int p2) throws ZipException;
    
    void parseFromCentralDirectoryData(final byte[] p0, final int p1, final int p2) throws ZipException;
}
