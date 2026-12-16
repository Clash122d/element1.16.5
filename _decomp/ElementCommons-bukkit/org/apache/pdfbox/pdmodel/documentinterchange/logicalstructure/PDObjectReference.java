// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.apache.pdfbox.cos.COSBase;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationUnknown;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDObjectReference implements COSObjectable
{
    public static final String TYPE = "OBJR";
    private final COSDictionary dictionary;
    
    public PDObjectReference() {
        (this.dictionary = new COSDictionary()).setName(COSName.TYPE, "OBJR");
    }
    
    public PDObjectReference(final COSDictionary theDictionary) {
        this.dictionary = theDictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public COSObjectable getReferencedObject() {
        final COSBase obj = this.getCOSObject().getDictionaryObject(COSName.OBJ);
        if (!(obj instanceof COSDictionary)) {
            return null;
        }
        try {
            if (obj instanceof COSStream) {
                final PDXObject xobject = PDXObject.createXObject(obj, null);
                if (xobject != null) {
                    return xobject;
                }
            }
            final COSDictionary objDictionary = (COSDictionary)obj;
            final PDAnnotation annotation = PDAnnotation.createAnnotation(obj);
            if (!(annotation instanceof PDAnnotationUnknown) || COSName.ANNOT.equals(objDictionary.getDictionaryObject(COSName.TYPE))) {
                return annotation;
            }
        }
        catch (final IOException ex) {}
        return null;
    }
    
    public void setReferencedObject(final PDAnnotation annotation) {
        this.getCOSObject().setItem(COSName.OBJ, annotation);
    }
    
    public void setReferencedObject(final PDXObject xobject) {
        this.getCOSObject().setItem(COSName.OBJ, xobject);
    }
}
