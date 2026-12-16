// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

public class COSObjectKey implements Comparable<COSObjectKey>
{
    private final long number;
    private int generation;
    
    public COSObjectKey(final COSObject object) {
        this(object.getObjectNumber(), object.getGenerationNumber());
    }
    
    public COSObjectKey(final long num, final int gen) {
        this.number = num;
        this.generation = gen;
    }
    
    @Override
    public boolean equals(final Object obj) {
        final COSObjectKey objToBeCompared = (obj instanceof COSObjectKey) ? ((COSObjectKey)obj) : null;
        return objToBeCompared != null && objToBeCompared.getNumber() == this.getNumber() && objToBeCompared.getGeneration() == this.getGeneration();
    }
    
    public int getGeneration() {
        return this.generation;
    }
    
    public void fixGeneration(final int genNumber) {
        this.generation = genNumber;
    }
    
    public long getNumber() {
        return this.number;
    }
    
    @Override
    public int hashCode() {
        return Long.valueOf((this.number << 4) + this.generation).hashCode();
    }
    
    @Override
    public String toString() {
        return Long.toString(this.number) + " " + Integer.toString(this.generation) + " R";
    }
    
    @Override
    public int compareTo(final COSObjectKey other) {
        if (this.getNumber() < other.getNumber()) {
            return -1;
        }
        if (this.getNumber() > other.getNumber()) {
            return 1;
        }
        if (this.getGeneration() < other.getGeneration()) {
            return -1;
        }
        if (this.getGeneration() > other.getGeneration()) {
            return 1;
        }
        return 0;
    }
}
