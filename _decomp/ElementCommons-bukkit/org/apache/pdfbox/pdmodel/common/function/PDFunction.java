// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.pdmodel.common.PDRange;
import java.io.IOException;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class PDFunction implements COSObjectable
{
    private PDStream functionStream;
    private COSDictionary functionDictionary;
    private COSArray domain;
    private COSArray range;
    private int numberOfInputValues;
    private int numberOfOutputValues;
    
    public PDFunction(final COSBase function) {
        this.functionStream = null;
        this.functionDictionary = null;
        this.domain = null;
        this.range = null;
        this.numberOfInputValues = -1;
        this.numberOfOutputValues = -1;
        if (function instanceof COSStream) {
            this.functionStream = new PDStream((COSStream)function);
            this.functionStream.getCOSObject().setItem(COSName.TYPE, COSName.FUNCTION);
        }
        else if (function instanceof COSDictionary) {
            this.functionDictionary = (COSDictionary)function;
        }
    }
    
    public abstract int getFunctionType();
    
    @Override
    public COSDictionary getCOSObject() {
        if (this.functionStream != null) {
            return this.functionStream.getCOSObject();
        }
        return this.functionDictionary;
    }
    
    protected PDStream getPDStream() {
        return this.functionStream;
    }
    
    public static PDFunction create(final COSBase function) throws IOException {
        if (function == COSName.IDENTITY) {
            return new PDFunctionTypeIdentity(null);
        }
        COSBase base = function;
        if (function instanceof COSObject) {
            base = ((COSObject)function).getObject();
        }
        if (!(base instanceof COSDictionary)) {
            throw new IOException("Error: Function must be a Dictionary, but is " + base.getClass().getSimpleName());
        }
        final COSDictionary functionDictionary = (COSDictionary)base;
        final int functionType = functionDictionary.getInt(COSName.FUNCTION_TYPE);
        switch (functionType) {
            case 0: {
                return new PDFunctionType0(functionDictionary);
            }
            case 2: {
                return new PDFunctionType2(functionDictionary);
            }
            case 3: {
                return new PDFunctionType3(functionDictionary);
            }
            case 4: {
                return new PDFunctionType4(functionDictionary);
            }
            default: {
                throw new IOException("Error: Unknown function type " + functionType);
            }
        }
    }
    
    public int getNumberOfOutputParameters() {
        if (this.numberOfOutputValues == -1) {
            final COSArray rangeValues = this.getRangeValues();
            this.numberOfOutputValues = rangeValues.size() / 2;
        }
        return this.numberOfOutputValues;
    }
    
    public PDRange getRangeForOutput(final int n) {
        final COSArray rangeValues = this.getRangeValues();
        return new PDRange(rangeValues, n);
    }
    
    public void setRangeValues(final COSArray rangeValues) {
        this.range = rangeValues;
        this.getCOSObject().setItem(COSName.RANGE, rangeValues);
    }
    
    public int getNumberOfInputParameters() {
        if (this.numberOfInputValues == -1) {
            final COSArray array = this.getDomainValues();
            this.numberOfInputValues = array.size() / 2;
        }
        return this.numberOfInputValues;
    }
    
    public PDRange getDomainForInput(final int n) {
        final COSArray domainValues = this.getDomainValues();
        return new PDRange(domainValues, n);
    }
    
    public void setDomainValues(final COSArray domainValues) {
        this.domain = domainValues;
        this.getCOSObject().setItem(COSName.DOMAIN, domainValues);
    }
    
    @Deprecated
    public COSArray eval(final COSArray input) throws IOException {
        final float[] outputValues = this.eval(input.toFloatArray());
        final COSArray array = new COSArray();
        array.setFloatArray(outputValues);
        return array;
    }
    
    public abstract float[] eval(final float[] p0) throws IOException;
    
    protected COSArray getRangeValues() {
        if (this.range == null) {
            this.range = (COSArray)this.getCOSObject().getDictionaryObject(COSName.RANGE);
        }
        return this.range;
    }
    
    private COSArray getDomainValues() {
        if (this.domain == null) {
            this.domain = (COSArray)this.getCOSObject().getDictionaryObject(COSName.DOMAIN);
        }
        return this.domain;
    }
    
    protected float[] clipToRange(final float[] inputValues) {
        final COSArray rangesArray = this.getRangeValues();
        float[] result;
        if (rangesArray != null && rangesArray.size() > 0) {
            final float[] rangeValues = rangesArray.toFloatArray();
            final int numberOfRanges = rangeValues.length / 2;
            result = new float[numberOfRanges];
            for (int i = 0; i < numberOfRanges; ++i) {
                final int index = i << 1;
                result[i] = this.clipToRange(inputValues[i], rangeValues[index], rangeValues[index + 1]);
            }
        }
        else {
            result = inputValues;
        }
        return result;
    }
    
    protected float clipToRange(final float x, final float rangeMin, final float rangeMax) {
        if (x < rangeMin) {
            return rangeMin;
        }
        if (x > rangeMax) {
            return rangeMax;
        }
        return x;
    }
    
    protected float interpolate(final float x, final float xRangeMin, final float xRangeMax, final float yRangeMin, final float yRangeMax) {
        return yRangeMin + (x - xRangeMin) * (yRangeMax - yRangeMin) / (xRangeMax - xRangeMin);
    }
    
    @Override
    public String toString() {
        return "FunctionType" + this.getFunctionType();
    }
}
