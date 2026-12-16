// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common.function;

import javax.imageio.stream.ImageInputStream;
import java.io.InputStream;
import javax.imageio.stream.MemoryCacheImageInputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDFunctionType0 extends PDFunction
{
    private static final Log LOG;
    private COSArray encode;
    private COSArray decode;
    private COSArray size;
    private int[][] samples;
    
    public PDFunctionType0(final COSBase function) {
        super(function);
        this.encode = null;
        this.decode = null;
        this.size = null;
        this.samples = null;
    }
    
    @Override
    public int getFunctionType() {
        return 0;
    }
    
    public COSArray getSize() {
        if (this.size == null) {
            this.size = (COSArray)this.getCOSObject().getDictionaryObject(COSName.SIZE);
        }
        return this.size;
    }
    
    public int getBitsPerSample() {
        return this.getCOSObject().getInt(COSName.BITS_PER_SAMPLE);
    }
    
    public int getOrder() {
        return this.getCOSObject().getInt(COSName.ORDER, 1);
    }
    
    public void setBitsPerSample(final int bps) {
        this.getCOSObject().setInt(COSName.BITS_PER_SAMPLE, bps);
    }
    
    private COSArray getEncodeValues() {
        if (this.encode == null) {
            this.encode = (COSArray)this.getCOSObject().getDictionaryObject(COSName.ENCODE);
            if (this.encode == null) {
                this.encode = new COSArray();
                final COSArray sizeValues = this.getSize();
                for (int sizeValuesSize = sizeValues.size(), i = 0; i < sizeValuesSize; ++i) {
                    this.encode.add(COSInteger.ZERO);
                    this.encode.add(COSInteger.get(sizeValues.getInt(i) - 1));
                }
            }
        }
        return this.encode;
    }
    
    private COSArray getDecodeValues() {
        if (this.decode == null) {
            this.decode = (COSArray)this.getCOSObject().getDictionaryObject(COSName.DECODE);
            if (this.decode == null) {
                this.decode = this.getRangeValues();
            }
        }
        return this.decode;
    }
    
    public PDRange getEncodeForParameter(final int paramNum) {
        PDRange retval = null;
        final COSArray encodeValues = this.getEncodeValues();
        if (encodeValues != null && encodeValues.size() >= paramNum * 2 + 1) {
            retval = new PDRange(encodeValues, paramNum);
        }
        return retval;
    }
    
    public void setEncodeValues(final COSArray encodeValues) {
        this.encode = encodeValues;
        this.getCOSObject().setItem(COSName.ENCODE, encodeValues);
    }
    
    public PDRange getDecodeForParameter(final int paramNum) {
        PDRange retval = null;
        final COSArray decodeValues = this.getDecodeValues();
        if (decodeValues != null && decodeValues.size() >= paramNum * 2 + 1) {
            retval = new PDRange(decodeValues, paramNum);
        }
        return retval;
    }
    
    public void setDecodeValues(final COSArray decodeValues) {
        this.decode = decodeValues;
        this.getCOSObject().setItem(COSName.DECODE, decodeValues);
    }
    
    @Override
    public float[] eval(float[] input) throws IOException {
        final float[] sizeValues = this.getSize().toFloatArray();
        final int bitsPerSample = this.getBitsPerSample();
        final float maxSample = (float)(Math.pow(2.0, bitsPerSample) - 1.0);
        final int numberOfInputValues = input.length;
        final int numberOfOutputValues = this.getNumberOfOutputParameters();
        final int[] inputPrev = new int[numberOfInputValues];
        final int[] inputNext = new int[numberOfInputValues];
        input = input.clone();
        for (int i = 0; i < numberOfInputValues; ++i) {
            final PDRange domain = this.getDomainForInput(i);
            final PDRange encodeValues = this.getEncodeForParameter(i);
            input[i] = this.clipToRange(input[i], domain.getMin(), domain.getMax());
            input[i] = this.interpolate(input[i], domain.getMin(), domain.getMax(), encodeValues.getMin(), encodeValues.getMax());
            input[i] = this.clipToRange(input[i], 0.0f, sizeValues[i] - 1.0f);
            inputPrev[i] = (int)Math.floor(input[i]);
            inputNext[i] = (int)Math.ceil(input[i]);
        }
        final float[] outputValues = new Rinterpol(input, inputPrev, inputNext).rinterpolate();
        for (int j = 0; j < numberOfOutputValues; ++j) {
            final PDRange range = this.getRangeForOutput(j);
            final PDRange decodeValues = this.getDecodeForParameter(j);
            outputValues[j] = this.interpolate(outputValues[j], 0.0f, maxSample, decodeValues.getMin(), decodeValues.getMax());
            outputValues[j] = this.clipToRange(outputValues[j], range.getMin(), range.getMax());
        }
        return outputValues;
    }
    
    static {
        LOG = LogFactory.getLog(PDFunctionType0.class);
    }
    
    private class Rinterpol
    {
        private final float[] in;
        private final int[] inPrev;
        private final int[] inNext;
        private final int numberOfInputValues;
        private final int numberOfOutputValues;
        
        Rinterpol(final float[] input, final int[] inputPrev, final int[] inputNext) {
            this.numberOfOutputValues = PDFunctionType0.this.getNumberOfOutputParameters();
            this.in = input;
            this.inPrev = inputPrev;
            this.inNext = inputNext;
            this.numberOfInputValues = input.length;
        }
        
        float[] rinterpolate() {
            return this.rinterpol(new int[this.numberOfInputValues], 0);
        }
        
        private float[] rinterpol(final int[] coord, final int step) {
            final float[] resultSample = new float[this.numberOfOutputValues];
            if (step == this.in.length - 1) {
                if (this.inPrev[step] == this.inNext[step]) {
                    coord[step] = this.inPrev[step];
                    final int[] tmpSample = this.getSamples()[this.calcSampleIndex(coord)];
                    for (int i = 0; i < this.numberOfOutputValues; ++i) {
                        resultSample[i] = (float)tmpSample[i];
                    }
                    return resultSample;
                }
                coord[step] = this.inPrev[step];
                final int[] sample1 = this.getSamples()[this.calcSampleIndex(coord)];
                coord[step] = this.inNext[step];
                final int[] sample2 = this.getSamples()[this.calcSampleIndex(coord)];
                for (int j = 0; j < this.numberOfOutputValues; ++j) {
                    resultSample[j] = PDFunctionType0.this.interpolate(this.in[step], (float)this.inPrev[step], (float)this.inNext[step], (float)sample1[j], (float)sample2[j]);
                }
                return resultSample;
            }
            else {
                if (this.inPrev[step] == this.inNext[step]) {
                    coord[step] = this.inPrev[step];
                    return this.rinterpol(coord, step + 1);
                }
                coord[step] = this.inPrev[step];
                final float[] sample3 = this.rinterpol(coord, step + 1);
                coord[step] = this.inNext[step];
                final float[] sample4 = this.rinterpol(coord, step + 1);
                for (int j = 0; j < this.numberOfOutputValues; ++j) {
                    resultSample[j] = PDFunctionType0.this.interpolate(this.in[step], (float)this.inPrev[step], (float)this.inNext[step], sample3[j], sample4[j]);
                }
                return resultSample;
            }
        }
        
        private int calcSampleIndex(final int[] vector) {
            final float[] sizeValues = PDFunctionType0.this.getSize().toFloatArray();
            int index = 0;
            int sizeProduct = 1;
            final int dimension = vector.length;
            for (int i = dimension - 2; i >= 0; --i) {
                sizeProduct *= (int)sizeValues[i];
            }
            for (int i = dimension - 1; i >= 0; --i) {
                index += sizeProduct * vector[i];
                if (i - 1 >= 0) {
                    sizeProduct /= (int)sizeValues[i - 1];
                }
            }
            return index;
        }
        
        private int[][] getSamples() {
            if (PDFunctionType0.this.samples == null) {
                int arraySize = 1;
                final int nIn = PDFunctionType0.this.getNumberOfInputParameters();
                final int nOut = PDFunctionType0.this.getNumberOfOutputParameters();
                final COSArray sizes = PDFunctionType0.this.getSize();
                for (int i = 0; i < nIn; ++i) {
                    arraySize *= sizes.getInt(i);
                }
                PDFunctionType0.this.samples = new int[arraySize][nOut];
                final int bitsPerSample = PDFunctionType0.this.getBitsPerSample();
                int index = 0;
                try {
                    final InputStream inputStream = PDFunctionType0.this.getPDStream().createInputStream();
                    final ImageInputStream mciis = new MemoryCacheImageInputStream(inputStream);
                    for (int j = 0; j < arraySize; ++j) {
                        for (int k = 0; k < nOut; ++k) {
                            PDFunctionType0.this.samples[index][k] = (int)mciis.readBits(bitsPerSample);
                        }
                        ++index;
                    }
                    mciis.close();
                    inputStream.close();
                }
                catch (final IOException exception) {
                    PDFunctionType0.LOG.error("IOException while reading the sample values of this function.", exception);
                }
            }
            return PDFunctionType0.this.samples;
        }
    }
}
