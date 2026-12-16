// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.tar;

import java.util.Objects;

public final class TarArchiveStructSparse
{
    private final long offset;
    private final long numbytes;
    
    public TarArchiveStructSparse(final long offset, final long numbytes) {
        this.offset = offset;
        this.numbytes = numbytes;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TarArchiveStructSparse that = (TarArchiveStructSparse)o;
        return this.offset == that.offset && this.numbytes == that.numbytes;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.offset, this.numbytes);
    }
    
    @Override
    public String toString() {
        return "TarArchiveStructSparse{offset=" + this.offset + ", numbytes=" + this.numbytes + '}';
    }
    
    public long getOffset() {
        return this.offset;
    }
    
    public long getNumbytes() {
        return this.numbytes;
    }
}
