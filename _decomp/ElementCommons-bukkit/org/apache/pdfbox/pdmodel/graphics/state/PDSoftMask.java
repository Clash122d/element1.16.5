// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.state;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.form.PDTransparencyGroup;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public final class PDSoftMask implements COSObjectable
{
    private static final Log LOG;
    private final COSDictionary dictionary;
    private COSName subType;
    private PDTransparencyGroup group;
    private COSArray backdropColor;
    private PDFunction transferFunction;
    private Matrix ctm;
    
    public static PDSoftMask create(final COSBase dictionary) {
        if (dictionary instanceof COSName) {
            if (COSName.NONE.equals(dictionary)) {
                return null;
            }
            PDSoftMask.LOG.warn("Invalid SMask " + dictionary);
            return null;
        }
        else {
            if (dictionary instanceof COSDictionary) {
                return new PDSoftMask((COSDictionary)dictionary);
            }
            PDSoftMask.LOG.warn("Invalid SMask " + dictionary);
            return null;
        }
    }
    
    public PDSoftMask(final COSDictionary dictionary) {
        this.subType = null;
        this.group = null;
        this.backdropColor = null;
        this.transferFunction = null;
        this.dictionary = dictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public COSName getSubType() {
        if (this.subType == null) {
            this.subType = (COSName)this.getCOSObject().getDictionaryObject(COSName.S);
        }
        return this.subType;
    }
    
    public PDTransparencyGroup getGroup() throws IOException {
        if (this.group == null) {
            final COSBase cosGroup = this.getCOSObject().getDictionaryObject(COSName.G);
            if (cosGroup != null) {
                final PDXObject x = PDXObject.createXObject(cosGroup, null);
                if (x instanceof PDTransparencyGroup) {
                    this.group = (PDTransparencyGroup)x;
                }
            }
        }
        return this.group;
    }
    
    public COSArray getBackdropColor() {
        if (this.backdropColor == null) {
            this.backdropColor = (COSArray)this.getCOSObject().getDictionaryObject(COSName.BC);
        }
        return this.backdropColor;
    }
    
    public PDFunction getTransferFunction() throws IOException {
        if (this.transferFunction == null) {
            final COSBase cosTF = this.getCOSObject().getDictionaryObject(COSName.TR);
            if (cosTF != null) {
                this.transferFunction = PDFunction.create(cosTF);
            }
        }
        return this.transferFunction;
    }
    
    void setInitialTransformationMatrix(final Matrix ctm) {
        this.ctm = ctm;
    }
    
    public Matrix getInitialTransformationMatrix() {
        return this.ctm;
    }
    
    static {
        LOG = LogFactory.getLog(PDSoftMask.class);
    }
}
