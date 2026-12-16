// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.tar;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TarArchiveSparseEntry implements TarConstants
{
    private final boolean isExtended;
    private List<TarArchiveStructSparse> sparseHeaders;
    
    public TarArchiveSparseEntry(final byte[] headerBuf) throws IOException {
        int offset = 0;
        this.sparseHeaders = new ArrayList<TarArchiveStructSparse>();
        for (int i = 0; i < 21; ++i) {
            final TarArchiveStructSparse sparseHeader = TarUtils.parseSparse(headerBuf, offset + i * 24);
            if (sparseHeader.getOffset() > 0L || sparseHeader.getNumbytes() > 0L) {
                this.sparseHeaders.add(sparseHeader);
            }
        }
        offset += 504;
        this.isExtended = TarUtils.parseBoolean(headerBuf, offset);
    }
    
    public boolean isExtended() {
        return this.isExtended;
    }
    
    public List<TarArchiveStructSparse> getSparseHeaders() {
        return this.sparseHeaders;
    }
}
