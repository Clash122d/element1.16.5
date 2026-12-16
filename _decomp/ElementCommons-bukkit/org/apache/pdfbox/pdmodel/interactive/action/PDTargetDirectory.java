// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDTargetDirectory implements COSObjectable
{
    private final COSDictionary dict;
    
    public PDTargetDirectory() {
        this.dict = new COSDictionary();
    }
    
    public PDTargetDirectory(final COSDictionary dictionary) {
        this.dict = dictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dict;
    }
    
    public COSName getRelationship() {
        final COSBase base = this.dict.getItem(COSName.R);
        if (base instanceof COSName) {
            return (COSName)base;
        }
        return null;
    }
    
    public void setRelationship(final COSName relationship) {
        if (!COSName.P.equals(relationship) && !COSName.C.equals(relationship)) {
            throw new IllegalArgumentException("The only valid are P or C, not " + relationship.getName());
        }
        this.dict.setItem(COSName.R, relationship);
    }
    
    public String getFilename() {
        return this.dict.getString(COSName.N);
    }
    
    public void setFilename(final String filename) {
        this.dict.setString(COSName.N, filename);
    }
    
    public PDTargetDirectory getTargetDirectory() {
        final COSBase base = this.dict.getDictionaryObject(COSName.T);
        if (base instanceof COSDictionary) {
            return new PDTargetDirectory((COSDictionary)base);
        }
        return null;
    }
    
    public void setTargetDirectory(final PDTargetDirectory targetDirectory) {
        this.dict.setItem(COSName.T, targetDirectory);
    }
    
    public int getPageNumber() {
        final COSBase base = this.dict.getDictionaryObject(COSName.P);
        if (base instanceof COSInteger) {
            return ((COSInteger)base).intValue();
        }
        return -1;
    }
    
    public void setPageNumber(final int pageNumber) {
        if (pageNumber < 0) {
            this.dict.removeItem(COSName.P);
        }
        else {
            this.dict.setInt(COSName.P, pageNumber);
        }
    }
    
    public PDNamedDestination getNamedDestination() {
        final COSBase base = this.dict.getDictionaryObject(COSName.P);
        if (base instanceof COSString) {
            return new PDNamedDestination((COSString)base);
        }
        return null;
    }
    
    public void setNamedDestination(final PDNamedDestination dest) {
        if (dest == null) {
            this.dict.removeItem(COSName.P);
        }
        else {
            this.dict.setItem(COSName.P, dest);
        }
    }
    
    public int getAnnotationIndex() {
        final COSBase base = this.dict.getDictionaryObject(COSName.A);
        if (base instanceof COSInteger) {
            return ((COSInteger)base).intValue();
        }
        return -1;
    }
    
    public void setAnnotationIndex(final int index) {
        if (index < 0) {
            this.dict.removeItem(COSName.A);
        }
        else {
            this.dict.setInt(COSName.A, index);
        }
    }
    
    public String getAnnotationName() {
        final COSBase base = this.dict.getDictionaryObject(COSName.A);
        if (base instanceof COSString) {
            return ((COSString)base).getString();
        }
        return null;
    }
    
    public void setAnnotationName(final String name) {
        this.dict.setString(COSName.A, name);
    }
}
