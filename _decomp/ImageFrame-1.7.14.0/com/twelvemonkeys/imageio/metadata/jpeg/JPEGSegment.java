// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.jpeg;

import java.util.Arrays;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.Serializable;

public final class JPEGSegment implements Serializable
{
    final int marker;
    final byte[] data;
    private final int length;
    private transient String id;
    
    JPEGSegment(final int marker, final byte[] data, final int length) {
        this.marker = marker;
        this.data = data;
        this.length = length;
    }
    
    public int segmentLength() {
        return this.length;
    }
    
    public InputStream segmentData() {
        return (this.data != null) ? new ByteArrayInputStream(this.data) : null;
    }
    
    public int marker() {
        return this.marker;
    }
    
    public String identifier() {
        if (this.id == null && isAppSegmentMarker(this.marker)) {
            this.id = JPEGSegmentUtil.asNullTerminatedAsciiString(this.data, 0);
        }
        return this.id;
    }
    
    static boolean isAppSegmentMarker(final int n) {
        return n >= 65504 && n <= 65519;
    }
    
    public InputStream data() {
        return (this.data != null) ? new ByteArrayInputStream(this.data, this.offset(), this.length()) : null;
    }
    
    public int length() {
        return (this.data != null) ? (this.data.length - this.offset()) : 0;
    }
    
    int offset() {
        final String identifier = this.identifier();
        return (identifier == null) ? 0 : (identifier.length() + 1);
    }
    
    @Override
    public String toString() {
        final String identifier = this.identifier();
        if (identifier != null) {
            return String.format("JPEGSegment[%04x/%s size: %d]", this.marker, identifier, this.segmentLength());
        }
        return String.format("JPEGSegment[%04x size: %d]", this.marker, this.segmentLength());
    }
    
    @Override
    public int hashCode() {
        final String identifier = this.identifier();
        return this.marker() << 16 | (((identifier != null) ? identifier.hashCode() : 0) & 0xFFFF);
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof JPEGSegment && ((JPEGSegment)o).marker == this.marker && Arrays.equals(((JPEGSegment)o).data, this.data);
    }
}
