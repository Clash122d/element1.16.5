// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;

public class PDCalRGB extends PDCIEDictionaryBasedColorSpace
{
    private final PDColor initialColor;
    
    public PDCalRGB() {
        super(COSName.CALRGB);
        this.initialColor = new PDColor(new float[] { 0.0f, 0.0f, 0.0f }, this);
    }
    
    public PDCalRGB(final COSArray rgb) {
        super(rgb);
        this.initialColor = new PDColor(new float[] { 0.0f, 0.0f, 0.0f }, this);
    }
    
    @Override
    public String getName() {
        return COSName.CALRGB.getName();
    }
    
    @Override
    public int getNumberOfComponents() {
        return 3;
    }
    
    @Override
    public float[] getDefaultDecode(final int bitsPerComponent) {
        return new float[] { 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f };
    }
    
    @Override
    public PDColor getInitialColor() {
        return this.initialColor;
    }
    
    @Override
    public float[] toRGB(final float[] value) {
        if (this.wpX == 1.0f && this.wpY == 1.0f && this.wpZ == 1.0f) {
            final float a = value[0];
            final float b = value[1];
            final float c = value[2];
            final PDGamma gamma = this.getGamma();
            final float powAR = (float)Math.pow(a, gamma.getR());
            final float powBG = (float)Math.pow(b, gamma.getG());
            final float powCB = (float)Math.pow(c, gamma.getB());
            final float[] matrix = this.getMatrix();
            final float mXA = matrix[0];
            final float mYA = matrix[1];
            final float mZA = matrix[2];
            final float mXB = matrix[3];
            final float mYB = matrix[4];
            final float mZB = matrix[5];
            final float mXC = matrix[6];
            final float mYC = matrix[7];
            final float mZC = matrix[8];
            final float x = mXA * powAR + mXB * powBG + mXC * powCB;
            final float y = mYA * powAR + mYB * powBG + mYC * powCB;
            final float z = mZA * powAR + mZB * powBG + mZC * powCB;
            return this.convXYZtoRGB(x, y, z);
        }
        return new float[] { value[0], value[1], value[2] };
    }
    
    public final PDGamma getGamma() {
        COSArray gammaArray = (COSArray)this.dictionary.getDictionaryObject(COSName.GAMMA);
        if (gammaArray == null) {
            gammaArray = new COSArray();
            gammaArray.add(new COSFloat(1.0f));
            gammaArray.add(new COSFloat(1.0f));
            gammaArray.add(new COSFloat(1.0f));
            this.dictionary.setItem(COSName.GAMMA, gammaArray);
        }
        return new PDGamma(gammaArray);
    }
    
    public final float[] getMatrix() {
        final COSArray matrix = (COSArray)this.dictionary.getDictionaryObject(COSName.MATRIX);
        if (matrix == null) {
            return new float[] { 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f };
        }
        return matrix.toFloatArray();
    }
    
    public final void setGamma(final PDGamma gamma) {
        COSArray gammaArray = null;
        if (gamma != null) {
            gammaArray = gamma.getCOSArray();
        }
        this.dictionary.setItem(COSName.GAMMA, gammaArray);
    }
    
    public final void setMatrix(final Matrix matrix) {
        COSArray matrixArray = null;
        if (matrix != null) {
            final float[][] values = matrix.getValues();
            matrixArray = new COSArray();
            matrixArray.add(new COSFloat(values[0][0]));
            matrixArray.add(new COSFloat(values[0][1]));
            matrixArray.add(new COSFloat(values[0][2]));
            matrixArray.add(new COSFloat(values[1][0]));
            matrixArray.add(new COSFloat(values[1][1]));
            matrixArray.add(new COSFloat(values[1][2]));
            matrixArray.add(new COSFloat(values[2][0]));
            matrixArray.add(new COSFloat(values[2][1]));
            matrixArray.add(new COSFloat(values[2][2]));
        }
        this.dictionary.setItem(COSName.MATRIX, matrixArray);
    }
}
