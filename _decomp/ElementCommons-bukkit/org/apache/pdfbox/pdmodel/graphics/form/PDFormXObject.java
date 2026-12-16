// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.form;

import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.cos.COSFloat;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.PDResources;
import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.contentstream.PDContentStream;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;

public class PDFormXObject extends PDXObject implements PDContentStream
{
    private PDTransparencyGroupAttributes group;
    private final ResourceCache cache;
    
    public PDFormXObject(final PDStream stream) {
        super(stream, COSName.FORM);
        this.cache = null;
    }
    
    public PDFormXObject(final COSStream stream) {
        super(stream, COSName.FORM);
        this.cache = null;
    }
    
    public PDFormXObject(final COSStream stream, final ResourceCache cache) {
        super(stream, COSName.FORM);
        this.cache = cache;
    }
    
    public PDFormXObject(final PDDocument document) {
        super(document, COSName.FORM);
        this.cache = null;
    }
    
    public int getFormType() {
        return this.getCOSObject().getInt(COSName.FORMTYPE, 1);
    }
    
    public void setFormType(final int formType) {
        this.getCOSObject().setInt(COSName.FORMTYPE, formType);
    }
    
    public PDTransparencyGroupAttributes getGroup() {
        if (this.group == null) {
            final COSDictionary dic = (COSDictionary)this.getCOSObject().getDictionaryObject(COSName.GROUP);
            if (dic != null) {
                this.group = new PDTransparencyGroupAttributes(dic);
            }
        }
        return this.group;
    }
    
    public PDStream getContentStream() {
        return new PDStream(this.getCOSObject());
    }
    
    @Override
    public InputStream getContents() throws IOException {
        return this.getCOSObject().createInputStream();
    }
    
    @Override
    public PDResources getResources() {
        final COSDictionary resources = this.getCOSObject().getCOSDictionary(COSName.RESOURCES);
        if (resources != null) {
            return new PDResources(resources, this.cache);
        }
        if (this.getCOSObject().containsKey(COSName.RESOURCES)) {
            return new PDResources();
        }
        return null;
    }
    
    public void setResources(final PDResources resources) {
        this.getCOSObject().setItem(COSName.RESOURCES, resources);
    }
    
    @Override
    public PDRectangle getBBox() {
        PDRectangle retval = null;
        final COSArray array = (COSArray)this.getCOSObject().getDictionaryObject(COSName.BBOX);
        if (array != null) {
            retval = new PDRectangle(array);
        }
        return retval;
    }
    
    public void setBBox(final PDRectangle bbox) {
        if (bbox == null) {
            this.getCOSObject().removeItem(COSName.BBOX);
        }
        else {
            this.getCOSObject().setItem(COSName.BBOX, bbox.getCOSArray());
        }
    }
    
    @Override
    public Matrix getMatrix() {
        return Matrix.createMatrix(this.getCOSObject().getDictionaryObject(COSName.MATRIX));
    }
    
    public void setMatrix(final AffineTransform transform) {
        final COSArray matrix = new COSArray();
        final double[] values = new double[6];
        transform.getMatrix(values);
        for (final double v : values) {
            matrix.add(new COSFloat((float)v));
        }
        this.getCOSObject().setItem(COSName.MATRIX, matrix);
    }
    
    public int getStructParents() {
        return this.getCOSObject().getInt(COSName.STRUCT_PARENTS);
    }
    
    public void setStructParents(final int structParent) {
        this.getCOSObject().setInt(COSName.STRUCT_PARENTS, structParent);
    }
    
    public PDPropertyList getOptionalContent() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.OC);
        if (base instanceof COSDictionary) {
            return PDPropertyList.create((COSDictionary)base);
        }
        return null;
    }
    
    public void setOptionalContent(final PDPropertyList oc) {
        this.getCOSObject().setItem(COSName.OC, oc);
    }
}
