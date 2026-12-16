// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.io.IOException;

public class COSObject extends COSBase implements COSUpdateInfo
{
    private COSBase baseObject;
    private long objectNumber;
    private int generationNumber;
    private boolean needToBeUpdated;
    
    public COSObject(final COSBase object) throws IOException {
        this.setObject(object);
    }
    
    public COSBase getDictionaryObject(final COSName key) {
        COSBase retval = null;
        if (this.baseObject instanceof COSDictionary) {
            retval = ((COSDictionary)this.baseObject).getDictionaryObject(key);
        }
        return retval;
    }
    
    public COSBase getItem(final COSName key) {
        COSBase retval = null;
        if (this.baseObject instanceof COSDictionary) {
            retval = ((COSDictionary)this.baseObject).getItem(key);
        }
        return retval;
    }
    
    public COSBase getObject() {
        return this.baseObject;
    }
    
    public final void setObject(final COSBase object) throws IOException {
        this.baseObject = object;
    }
    
    @Override
    public String toString() {
        return "COSObject{" + Long.toString(this.objectNumber) + ", " + Integer.toString(this.generationNumber) + "}";
    }
    
    public long getObjectNumber() {
        return this.objectNumber;
    }
    
    public void setObjectNumber(final long objectNum) {
        this.objectNumber = objectNum;
    }
    
    public int getGenerationNumber() {
        return this.generationNumber;
    }
    
    public void setGenerationNumber(final int generationNumberValue) {
        this.generationNumber = generationNumberValue;
    }
    
    @Override
    public Object accept(final ICOSVisitor visitor) throws IOException {
        return (this.getObject() != null) ? this.getObject().accept(visitor) : COSNull.NULL.accept(visitor);
    }
    
    @Override
    public boolean isNeedToBeUpdated() {
        return this.needToBeUpdated;
    }
    
    @Override
    public void setNeedToBeUpdated(final boolean flag) {
        this.needToBeUpdated = flag;
    }
}
