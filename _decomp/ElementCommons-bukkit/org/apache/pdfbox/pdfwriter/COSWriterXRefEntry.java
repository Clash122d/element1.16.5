// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfwriter;

import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.pdfbox.cos.COSBase;

public class COSWriterXRefEntry implements Comparable<COSWriterXRefEntry>
{
    private long offset;
    private COSBase object;
    private COSObjectKey key;
    private boolean free;
    private static final COSWriterXRefEntry NULLENTRY;
    
    public COSWriterXRefEntry(final long start, final COSBase obj, final COSObjectKey keyValue) {
        this.free = false;
        this.setOffset(start);
        this.setObject(obj);
        this.setKey(keyValue);
    }
    
    @Override
    public int compareTo(final COSWriterXRefEntry obj) {
        if (obj == null) {
            return -1;
        }
        if (this.getKey().getNumber() < obj.getKey().getNumber()) {
            return -1;
        }
        if (this.getKey().getNumber() > obj.getKey().getNumber()) {
            return 1;
        }
        return 0;
    }
    
    public static COSWriterXRefEntry getNullEntry() {
        return COSWriterXRefEntry.NULLENTRY;
    }
    
    public COSObjectKey getKey() {
        return this.key;
    }
    
    public long getOffset() {
        return this.offset;
    }
    
    public boolean isFree() {
        return this.free;
    }
    
    public void setFree(final boolean newFree) {
        this.free = newFree;
    }
    
    private void setKey(final COSObjectKey newKey) {
        this.key = newKey;
    }
    
    public final void setOffset(final long newOffset) {
        this.offset = newOffset;
    }
    
    public COSBase getObject() {
        return this.object;
    }
    
    private void setObject(final COSBase newObject) {
        this.object = newObject;
    }
    
    static {
        (NULLENTRY = new COSWriterXRefEntry(0L, null, new COSObjectKey(0L, 65535))).setFree(true);
    }
}
