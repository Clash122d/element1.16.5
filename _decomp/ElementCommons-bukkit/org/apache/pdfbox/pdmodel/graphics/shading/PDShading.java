// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.shading;

import java.awt.Paint;
import org.apache.pdfbox.util.Matrix;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class PDShading implements COSObjectable
{
    private final COSDictionary dictionary;
    private COSArray background;
    private PDRectangle bBox;
    private PDColorSpace colorSpace;
    private PDFunction function;
    private PDFunction[] functionArray;
    public static final int SHADING_TYPE1 = 1;
    public static final int SHADING_TYPE2 = 2;
    public static final int SHADING_TYPE3 = 3;
    public static final int SHADING_TYPE4 = 4;
    public static final int SHADING_TYPE5 = 5;
    public static final int SHADING_TYPE6 = 6;
    public static final int SHADING_TYPE7 = 7;
    
    public PDShading() {
        this.background = null;
        this.bBox = null;
        this.colorSpace = null;
        this.function = null;
        this.functionArray = null;
        this.dictionary = new COSDictionary();
    }
    
    public PDShading(final COSDictionary shadingDictionary) {
        this.background = null;
        this.bBox = null;
        this.colorSpace = null;
        this.function = null;
        this.functionArray = null;
        this.dictionary = shadingDictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public String getType() {
        return COSName.SHADING.getName();
    }
    
    public void setShadingType(final int shadingType) {
        this.dictionary.setInt(COSName.SHADING_TYPE, shadingType);
    }
    
    public abstract int getShadingType();
    
    public void setBackground(final COSArray newBackground) {
        this.background = newBackground;
        this.dictionary.setItem(COSName.BACKGROUND, newBackground);
    }
    
    public COSArray getBackground() {
        if (this.background == null) {
            this.background = (COSArray)this.dictionary.getDictionaryObject(COSName.BACKGROUND);
        }
        return this.background;
    }
    
    public PDRectangle getBBox() {
        if (this.bBox == null) {
            final COSArray array = (COSArray)this.dictionary.getDictionaryObject(COSName.BBOX);
            if (array != null) {
                this.bBox = new PDRectangle(array);
            }
        }
        return this.bBox;
    }
    
    public void setBBox(final PDRectangle newBBox) {
        this.bBox = newBBox;
        if (this.bBox == null) {
            this.dictionary.removeItem(COSName.BBOX);
        }
        else {
            this.dictionary.setItem(COSName.BBOX, this.bBox.getCOSArray());
        }
    }
    
    public void setAntiAlias(final boolean antiAlias) {
        this.dictionary.setBoolean(COSName.ANTI_ALIAS, antiAlias);
    }
    
    public boolean getAntiAlias() {
        return this.dictionary.getBoolean(COSName.ANTI_ALIAS, false);
    }
    
    public PDColorSpace getColorSpace() throws IOException {
        if (this.colorSpace == null) {
            final COSBase colorSpaceDictionary = this.dictionary.getDictionaryObject(COSName.CS, COSName.COLORSPACE);
            this.colorSpace = PDColorSpace.create(colorSpaceDictionary);
        }
        return this.colorSpace;
    }
    
    public void setColorSpace(final PDColorSpace colorSpace) {
        this.colorSpace = colorSpace;
        if (colorSpace != null) {
            this.dictionary.setItem(COSName.COLORSPACE, colorSpace.getCOSObject());
        }
        else {
            this.dictionary.removeItem(COSName.COLORSPACE);
        }
    }
    
    public static PDShading create(final COSDictionary shadingDictionary) throws IOException {
        PDShading shading = null;
        final int shadingType = shadingDictionary.getInt(COSName.SHADING_TYPE, 0);
        switch (shadingType) {
            case 1: {
                shading = new PDShadingType1(shadingDictionary);
                break;
            }
            case 2: {
                shading = new PDShadingType2(shadingDictionary);
                break;
            }
            case 3: {
                shading = new PDShadingType3(shadingDictionary);
                break;
            }
            case 4: {
                shading = new PDShadingType4(shadingDictionary);
                break;
            }
            case 5: {
                shading = new PDShadingType5(shadingDictionary);
                break;
            }
            case 6: {
                shading = new PDShadingType6(shadingDictionary);
                break;
            }
            case 7: {
                shading = new PDShadingType7(shadingDictionary);
                break;
            }
            default: {
                throw new IOException("Error: Unknown shading type " + shadingType);
            }
        }
        return shading;
    }
    
    public void setFunction(final PDFunction newFunction) {
        this.functionArray = null;
        this.function = newFunction;
        this.getCOSObject().setItem(COSName.FUNCTION, newFunction);
    }
    
    public void setFunction(final COSArray newFunctions) {
        this.functionArray = null;
        this.function = null;
        this.getCOSObject().setItem(COSName.FUNCTION, newFunctions);
    }
    
    public PDFunction getFunction() throws IOException {
        if (this.function == null) {
            final COSBase dictionaryFunctionObject = this.getCOSObject().getDictionaryObject(COSName.FUNCTION);
            if (dictionaryFunctionObject != null) {
                this.function = PDFunction.create(dictionaryFunctionObject);
            }
        }
        return this.function;
    }
    
    private PDFunction[] getFunctionsArray() throws IOException {
        if (this.functionArray == null) {
            final COSBase functionObject = this.getCOSObject().getDictionaryObject(COSName.FUNCTION);
            if (functionObject instanceof COSDictionary) {
                (this.functionArray = new PDFunction[1])[0] = PDFunction.create(functionObject);
            }
            else {
                if (!(functionObject instanceof COSArray)) {
                    throw new IOException("mandatory /Function element must be a dictionary or an array");
                }
                final COSArray functionCOSArray = (COSArray)functionObject;
                final int numberOfFunctions = functionCOSArray.size();
                this.functionArray = new PDFunction[numberOfFunctions];
                for (int i = 0; i < numberOfFunctions; ++i) {
                    this.functionArray[i] = PDFunction.create(functionCOSArray.get(i));
                }
            }
        }
        return this.functionArray;
    }
    
    public float[] evalFunction(final float inputValue) throws IOException {
        return this.evalFunction(new float[] { inputValue });
    }
    
    public float[] evalFunction(final float[] input) throws IOException {
        final PDFunction[] functions = this.getFunctionsArray();
        final int numberOfFunctions = functions.length;
        float[] returnValues;
        if (numberOfFunctions == 1) {
            returnValues = functions[0].eval(input);
        }
        else {
            returnValues = new float[numberOfFunctions];
            for (int i = 0; i < numberOfFunctions; ++i) {
                final float[] newValue = functions[i].eval(input);
                returnValues[i] = newValue[0];
            }
        }
        for (int i = 0; i < returnValues.length; ++i) {
            if (returnValues[i] < 0.0f) {
                returnValues[i] = 0.0f;
            }
            else if (returnValues[i] > 1.0f) {
                returnValues[i] = 1.0f;
            }
        }
        return returnValues;
    }
    
    public abstract Paint toPaint(final Matrix p0);
}
