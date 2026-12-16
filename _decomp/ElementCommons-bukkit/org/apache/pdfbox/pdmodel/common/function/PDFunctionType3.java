// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRange;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;

public class PDFunctionType3 extends PDFunction
{
    private COSArray functions;
    private COSArray encode;
    private COSArray bounds;
    private PDFunction[] functionsArray;
    private float[] boundsValues;
    
    public PDFunctionType3(final COSBase functionStream) {
        super(functionStream);
        this.functions = null;
        this.encode = null;
        this.bounds = null;
        this.functionsArray = null;
        this.boundsValues = null;
    }
    
    @Override
    public int getFunctionType() {
        return 3;
    }
    
    @Override
    public float[] eval(final float[] input) throws IOException {
        PDFunction function = null;
        float x = input[0];
        final PDRange domain = this.getDomainForInput(0);
        x = this.clipToRange(x, domain.getMin(), domain.getMax());
        if (this.functionsArray == null) {
            final COSArray ar = this.getFunctions();
            this.functionsArray = new PDFunction[ar.size()];
            for (int i = 0; i < ar.size(); ++i) {
                this.functionsArray[i] = PDFunction.create(ar.getObject(i));
            }
        }
        if (this.functionsArray.length == 1) {
            function = this.functionsArray[0];
            final PDRange encRange = this.getEncodeForParameter(0);
            x = this.interpolate(x, domain.getMin(), domain.getMax(), encRange.getMin(), encRange.getMax());
        }
        else {
            if (this.boundsValues == null) {
                this.boundsValues = this.getBounds().toFloatArray();
            }
            final int boundsSize = this.boundsValues.length;
            final float[] partitionValues = new float[boundsSize + 2];
            final int partitionValuesSize = partitionValues.length;
            partitionValues[0] = domain.getMin();
            partitionValues[partitionValuesSize - 1] = domain.getMax();
            System.arraycopy(this.boundsValues, 0, partitionValues, 1, boundsSize);
            for (int j = 0; j < partitionValuesSize - 1; ++j) {
                if (x >= partitionValues[j] && (x < partitionValues[j + 1] || (j == partitionValuesSize - 2 && x == partitionValues[j + 1]))) {
                    function = this.functionsArray[j];
                    final PDRange encRange2 = this.getEncodeForParameter(j);
                    x = this.interpolate(x, partitionValues[j], partitionValues[j + 1], encRange2.getMin(), encRange2.getMax());
                    break;
                }
            }
            if (function == null) {
                throw new IOException("partition not found in type 3 function");
            }
        }
        final float[] functionValues = { x };
        final float[] functionResult = function.eval(functionValues);
        return this.clipToRange(functionResult);
    }
    
    public COSArray getFunctions() {
        if (this.functions == null) {
            this.functions = (COSArray)this.getCOSObject().getDictionaryObject(COSName.FUNCTIONS);
        }
        return this.functions;
    }
    
    public COSArray getBounds() {
        if (this.bounds == null) {
            this.bounds = (COSArray)this.getCOSObject().getDictionaryObject(COSName.BOUNDS);
        }
        return this.bounds;
    }
    
    public COSArray getEncode() {
        if (this.encode == null) {
            this.encode = (COSArray)this.getCOSObject().getDictionaryObject(COSName.ENCODE);
        }
        return this.encode;
    }
    
    private PDRange getEncodeForParameter(final int n) {
        final COSArray encodeValues = this.getEncode();
        return new PDRange(encodeValues, n);
    }
}
