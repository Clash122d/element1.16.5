// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cmap;

public class CodespaceRange
{
    private byte[] startBytes;
    private byte[] endBytes;
    private int[] start;
    private int[] end;
    private int codeLength;
    
    public CodespaceRange(final byte[] startBytes, final byte[] endBytes) {
        this.codeLength = 0;
        byte[] correctedStartBytes = startBytes;
        if (startBytes.length != endBytes.length && startBytes.length == 1 && startBytes[0] == 0) {
            correctedStartBytes = new byte[endBytes.length];
        }
        else if (startBytes.length != endBytes.length) {
            throw new IllegalArgumentException("The start and the end values must not have different lengths.");
        }
        this.start = new int[correctedStartBytes.length];
        this.end = new int[endBytes.length];
        for (int i = 0; i < correctedStartBytes.length; ++i) {
            this.start[i] = (correctedStartBytes[i] & 0xFF);
            this.end[i] = (endBytes[i] & 0xFF);
        }
        this.codeLength = endBytes.length;
    }
    
    @Deprecated
    public CodespaceRange() {
        this.codeLength = 0;
    }
    
    public int getCodeLength() {
        return this.codeLength;
    }
    
    @Deprecated
    public byte[] getEnd() {
        return this.endBytes;
    }
    
    @Deprecated
    void setEnd(final byte[] endBytes) {
        this.endBytes = endBytes;
        this.end = new int[endBytes.length];
        for (int i = 0; i < endBytes.length; ++i) {
            this.end[i] = (endBytes[i] & 0xFF);
        }
    }
    
    @Deprecated
    public byte[] getStart() {
        return this.startBytes;
    }
    
    @Deprecated
    void setStart(final byte[] startBytes) {
        this.startBytes = startBytes;
        this.start = new int[startBytes.length];
        for (int i = 0; i < startBytes.length; ++i) {
            this.start[i] = (startBytes[i] & 0xFF);
        }
        this.codeLength = startBytes.length;
    }
    
    public boolean matches(final byte[] code) {
        return this.isFullMatch(code, code.length);
    }
    
    public boolean isFullMatch(final byte[] code, final int codeLen) {
        if (this.codeLength != codeLen) {
            return false;
        }
        for (int i = 0; i < this.codeLength; ++i) {
            final int codeAsInt = code[i] & 0xFF;
            if (codeAsInt < this.start[i] || codeAsInt > this.end[i]) {
                return false;
            }
        }
        return true;
    }
}
