// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.image;

import java.awt.color.ColorSpace;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.pdmodel.graphics.color.PDICCBased;
import java.awt.color.ICC_Profile;
import java.awt.color.ICC_ColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import java.awt.image.Raster;
import java.util.Arrays;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Deflater;
import org.apache.pdfbox.filter.Filter;
import org.apache.pdfbox.cos.COSBase;
import java.io.InputStream;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.ByteArrayInputStream;
import org.apache.pdfbox.filter.FilterFactory;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceColorSpace;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import java.io.OutputStream;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import java.awt.image.BufferedImage;
import org.apache.pdfbox.pdmodel.PDDocument;

public final class LosslessFactory
{
    static boolean usePredictorEncoder;
    
    private LosslessFactory() {
    }
    
    public static PDImageXObject createFromImage(final PDDocument document, final BufferedImage image) throws IOException {
        if (isGrayImage(image)) {
            return createFromGrayImage(image, document);
        }
        if (LosslessFactory.usePredictorEncoder) {
            final PDImageXObject pdImageXObject = new PredictorEncoder(document, image).encode();
            if (pdImageXObject != null) {
                if (pdImageXObject.getColorSpace() == PDDeviceRGB.INSTANCE && pdImageXObject.getBitsPerComponent() < 16 && image.getWidth() * image.getHeight() <= 2500) {
                    final PDImageXObject pdImageXObjectClassic = createFromRGBImage(image, document);
                    if (pdImageXObjectClassic.getCOSObject().getLength() < pdImageXObject.getCOSObject().getLength()) {
                        pdImageXObject.getCOSObject().close();
                        return pdImageXObjectClassic;
                    }
                    pdImageXObjectClassic.getCOSObject().close();
                }
                return pdImageXObject;
            }
        }
        return createFromRGBImage(image, document);
    }
    
    private static boolean isGrayImage(final BufferedImage image) {
        return image.getTransparency() == 1 && ((image.getType() == 10 && image.getColorModel().getPixelSize() <= 8) || (image.getType() == 12 && image.getColorModel().getPixelSize() == 1));
    }
    
    private static PDImageXObject createFromGrayImage(final BufferedImage image, final PDDocument document) throws IOException {
        final int height = image.getHeight();
        final int width = image.getWidth();
        final int[] rgbLineBuffer = new int[width];
        final int bpc = image.getColorModel().getPixelSize();
        final ByteArrayOutputStream baos = new ByteArrayOutputStream((width * bpc / 8 + ((width * bpc % 8 != 0) ? 1 : 0)) * height);
        final MemoryCacheImageOutputStream mcios = new MemoryCacheImageOutputStream(baos);
        for (int y = 0; y < height; ++y) {
            for (final int pixel : image.getRGB(0, y, width, 1, rgbLineBuffer, 0, width)) {
                mcios.writeBits(pixel & 0xFF, bpc);
            }
            final int bitOffset = mcios.getBitOffset();
            if (bitOffset != 0) {
                mcios.writeBits(0L, 8 - bitOffset);
            }
        }
        mcios.flush();
        mcios.close();
        return prepareImageXObject(document, baos.toByteArray(), image.getWidth(), image.getHeight(), bpc, PDDeviceGray.INSTANCE);
    }
    
    private static PDImageXObject createFromRGBImage(final BufferedImage image, final PDDocument document) throws IOException {
        final int height = image.getHeight();
        final int width = image.getWidth();
        final int[] rgbLineBuffer = new int[width];
        final int bpc = 8;
        final PDDeviceColorSpace deviceColorSpace = PDDeviceRGB.INSTANCE;
        final byte[] imageData = new byte[width * height * 3];
        int byteIdx = 0;
        int alphaByteIdx = 0;
        int alphaBitPos = 7;
        final int transparency = image.getTransparency();
        final int apbc = (transparency == 2) ? 1 : 8;
        byte[] alphaImageData;
        if (transparency != 1) {
            alphaImageData = new byte[(width * apbc / 8 + ((width * apbc % 8 != 0) ? 1 : 0)) * height];
        }
        else {
            alphaImageData = new byte[0];
        }
        for (int y = 0; y < height; ++y) {
            for (final int pixel : image.getRGB(0, y, width, 1, rgbLineBuffer, 0, width)) {
                imageData[byteIdx++] = (byte)(pixel >> 16 & 0xFF);
                imageData[byteIdx++] = (byte)(pixel >> 8 & 0xFF);
                imageData[byteIdx++] = (byte)(pixel & 0xFF);
                if (transparency != 1) {
                    if (transparency == 2) {
                        final byte[] array = alphaImageData;
                        final int n = alphaByteIdx;
                        array[n] |= (byte)((pixel >> 24 & 0x1) << alphaBitPos);
                        if (--alphaBitPos < 0) {
                            alphaBitPos = 7;
                            ++alphaByteIdx;
                        }
                    }
                    else {
                        alphaImageData[alphaByteIdx++] = (byte)(pixel >> 24 & 0xFF);
                    }
                }
            }
            if (transparency == 2 && alphaBitPos != 7) {
                alphaBitPos = 7;
                ++alphaByteIdx;
            }
        }
        final PDImageXObject pdImage = prepareImageXObject(document, imageData, image.getWidth(), image.getHeight(), bpc, deviceColorSpace);
        if (transparency != 1) {
            final PDImageXObject pdMask = prepareImageXObject(document, alphaImageData, image.getWidth(), image.getHeight(), apbc, PDDeviceGray.INSTANCE);
            pdImage.getCOSObject().setItem(COSName.SMASK, pdMask);
        }
        return pdImage;
    }
    
    static PDImageXObject prepareImageXObject(final PDDocument document, final byte[] byteArray, final int width, final int height, final int bitsPerComponent, final PDColorSpace initColorSpace) throws IOException {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream(byteArray.length / 2);
        final Filter filter = FilterFactory.INSTANCE.getFilter(COSName.FLATE_DECODE);
        filter.encode(new ByteArrayInputStream(byteArray), baos, new COSDictionary(), 0);
        final ByteArrayInputStream encodedByteStream = new ByteArrayInputStream(baos.toByteArray());
        return new PDImageXObject(document, encodedByteStream, COSName.FLATE_DECODE, width, height, bitsPerComponent, initColorSpace);
    }
    
    static {
        LosslessFactory.usePredictorEncoder = true;
    }
    
    private static class PredictorEncoder
    {
        private final PDDocument document;
        private final BufferedImage image;
        private final int componentsPerPixel;
        private final int transferType;
        private final int bytesPerComponent;
        private final int bytesPerPixel;
        private final int height;
        private final int width;
        private final byte[] dataRawRowNone;
        private final byte[] dataRawRowSub;
        private final byte[] dataRawRowUp;
        private final byte[] dataRawRowAverage;
        private final byte[] dataRawRowPaeth;
        final int imageType;
        final boolean hasAlpha;
        final byte[] alphaImageData;
        final byte[] aValues;
        final byte[] cValues;
        final byte[] bValues;
        final byte[] xValues;
        final byte[] tmpResultValues;
        
        PredictorEncoder(final PDDocument document, final BufferedImage image) {
            this.document = document;
            this.image = image;
            this.componentsPerPixel = image.getColorModel().getNumComponents();
            this.transferType = image.getRaster().getTransferType();
            this.bytesPerComponent = ((this.transferType == 2 || this.transferType == 1) ? 2 : 1);
            this.bytesPerPixel = image.getColorModel().getNumColorComponents() * this.bytesPerComponent;
            this.height = image.getHeight();
            this.width = image.getWidth();
            this.imageType = image.getType();
            this.hasAlpha = (image.getColorModel().getNumComponents() != image.getColorModel().getNumColorComponents());
            this.alphaImageData = (byte[])(this.hasAlpha ? new byte[this.width * this.height * this.bytesPerComponent] : null);
            final int dataRowByteCount = this.width * this.bytesPerPixel + 1;
            this.dataRawRowNone = new byte[dataRowByteCount];
            this.dataRawRowSub = new byte[dataRowByteCount];
            this.dataRawRowUp = new byte[dataRowByteCount];
            this.dataRawRowAverage = new byte[dataRowByteCount];
            this.dataRawRowPaeth = new byte[dataRowByteCount];
            this.dataRawRowNone[0] = 0;
            this.dataRawRowSub[0] = 1;
            this.dataRawRowUp[0] = 2;
            this.dataRawRowAverage[0] = 3;
            this.dataRawRowPaeth[0] = 4;
            this.aValues = new byte[this.bytesPerPixel];
            this.cValues = new byte[this.bytesPerPixel];
            this.bValues = new byte[this.bytesPerPixel];
            this.xValues = new byte[this.bytesPerPixel];
            this.tmpResultValues = new byte[this.bytesPerPixel];
        }
        
        PDImageXObject encode() throws IOException {
            final Raster imageRaster = this.image.getRaster();
            int elementsInRowPerPixel = 0;
            Object prevRow = null;
            Object transferRow = null;
            Label_0197: {
                switch (this.imageType) {
                    case 0: {
                        switch (imageRaster.getTransferType()) {
                            case 1: {
                                elementsInRowPerPixel = this.componentsPerPixel;
                                prevRow = new short[this.width * elementsInRowPerPixel];
                                transferRow = new short[this.width * elementsInRowPerPixel];
                                break Label_0197;
                            }
                            case 0: {
                                elementsInRowPerPixel = this.componentsPerPixel;
                                prevRow = new byte[this.width * elementsInRowPerPixel];
                                transferRow = new byte[this.width * elementsInRowPerPixel];
                                break Label_0197;
                            }
                            default: {
                                return null;
                            }
                        }
                        break;
                    }
                    case 5:
                    case 6: {
                        elementsInRowPerPixel = this.componentsPerPixel;
                        prevRow = new byte[this.width * elementsInRowPerPixel];
                        transferRow = new byte[this.width * elementsInRowPerPixel];
                        break;
                    }
                    case 1:
                    case 2:
                    case 4: {
                        elementsInRowPerPixel = 1;
                        prevRow = new int[this.width * elementsInRowPerPixel];
                        transferRow = new int[this.width * elementsInRowPerPixel];
                        break;
                    }
                    default: {
                        return null;
                    }
                }
            }
            final int elementsInTransferRow = this.width * elementsInRowPerPixel;
            final ByteArrayOutputStream stream = new ByteArrayOutputStream(this.height * this.width * this.bytesPerPixel / 2);
            final Deflater deflater = new Deflater(Filter.getCompressionLevel());
            final DeflaterOutputStream zip = new DeflaterOutputStream(stream, deflater);
            int alphaPtr = 0;
            for (int rowNum = 0; rowNum < this.height; ++rowNum) {
                imageRaster.getDataElements(0, rowNum, this.width, 1, transferRow);
                int writerPtr = 1;
                Arrays.fill(this.aValues, (byte)0);
                Arrays.fill(this.cValues, (byte)0);
                byte[] transferRowByte;
                byte[] prevRowByte;
                int[] transferRowInt;
                int[] prevRowInt;
                short[] transferRowShort;
                short[] prevRowShort;
                if (transferRow instanceof byte[]) {
                    transferRowByte = (byte[])transferRow;
                    prevRowByte = (byte[])prevRow;
                    prevRowInt = (transferRowInt = null);
                    prevRowShort = (transferRowShort = null);
                }
                else if (transferRow instanceof int[]) {
                    transferRowInt = (int[])transferRow;
                    prevRowInt = (int[])prevRow;
                    prevRowShort = (transferRowShort = null);
                    prevRowByte = (transferRowByte = null);
                }
                else {
                    transferRowShort = (short[])transferRow;
                    prevRowShort = (short[])prevRow;
                    prevRowInt = (transferRowInt = null);
                    prevRowByte = (transferRowByte = null);
                }
                for (int indexInTransferRow = 0; indexInTransferRow < elementsInTransferRow; indexInTransferRow += elementsInRowPerPixel, alphaPtr += this.bytesPerComponent) {
                    if (transferRowByte != null) {
                        this.copyImageBytes(transferRowByte, indexInTransferRow, this.xValues, this.alphaImageData, alphaPtr);
                        this.copyImageBytes(prevRowByte, indexInTransferRow, this.bValues, null, 0);
                    }
                    else if (transferRowInt != null) {
                        this.copyIntToBytes(transferRowInt, indexInTransferRow, this.xValues, this.alphaImageData, alphaPtr);
                        this.copyIntToBytes(prevRowInt, indexInTransferRow, this.bValues, null, 0);
                    }
                    else {
                        copyShortsToBytes(transferRowShort, indexInTransferRow, this.xValues, this.alphaImageData, alphaPtr);
                        copyShortsToBytes(prevRowShort, indexInTransferRow, this.bValues, null, 0);
                    }
                    for (int length = this.xValues.length, bytePtr = 0; bytePtr < length; ++bytePtr) {
                        final int x = this.xValues[bytePtr] & 0xFF;
                        final int a = this.aValues[bytePtr] & 0xFF;
                        final int b = this.bValues[bytePtr] & 0xFF;
                        final int c = this.cValues[bytePtr] & 0xFF;
                        this.dataRawRowNone[writerPtr] = (byte)x;
                        this.dataRawRowSub[writerPtr] = pngFilterSub(x, a);
                        this.dataRawRowUp[writerPtr] = pngFilterUp(x, b);
                        this.dataRawRowAverage[writerPtr] = pngFilterAverage(x, a, b);
                        this.dataRawRowPaeth[writerPtr] = pngFilterPaeth(x, a, b, c);
                        ++writerPtr;
                    }
                    System.arraycopy(this.xValues, 0, this.aValues, 0, this.bytesPerPixel);
                    System.arraycopy(this.bValues, 0, this.cValues, 0, this.bytesPerPixel);
                }
                final byte[] rowToWrite = this.chooseDataRowToWrite();
                zip.write(rowToWrite, 0, rowToWrite.length);
                final Object temp = prevRow;
                prevRow = transferRow;
                transferRow = temp;
            }
            zip.close();
            deflater.end();
            return this.preparePredictorPDImage(stream, this.bytesPerComponent * 8);
        }
        
        private void copyIntToBytes(final int[] transferRow, final int indexInTranferRow, final byte[] targetValues, final byte[] alphaImageData, final int alphaPtr) {
            final int val = transferRow[indexInTranferRow];
            final byte b0 = (byte)(val & 0xFF);
            final byte b2 = (byte)(val >> 8 & 0xFF);
            final byte b3 = (byte)(val >> 16 & 0xFF);
            switch (this.imageType) {
                case 4: {
                    targetValues[0] = b0;
                    targetValues[1] = b2;
                    targetValues[2] = b3;
                    break;
                }
                case 2: {
                    targetValues[0] = b3;
                    targetValues[1] = b2;
                    targetValues[2] = b0;
                    if (alphaImageData != null) {
                        final byte b4 = (byte)(val >> 24 & 0xFF);
                        alphaImageData[alphaPtr] = b4;
                        break;
                    }
                    break;
                }
                case 1: {
                    targetValues[0] = b3;
                    targetValues[1] = b2;
                    targetValues[2] = b0;
                    break;
                }
            }
        }
        
        private void copyImageBytes(final byte[] transferRow, final int indexInTranferRow, final byte[] targetValues, final byte[] alphaImageData, final int alphaPtr) {
            System.arraycopy(transferRow, indexInTranferRow, targetValues, 0, targetValues.length);
            if (alphaImageData != null) {
                alphaImageData[alphaPtr] = transferRow[indexInTranferRow + targetValues.length];
            }
        }
        
        private static void copyShortsToBytes(final short[] transferRow, final int indexInTranferRow, final byte[] targetValues, final byte[] alphaImageData, final int alphaPtr) {
            int itr = indexInTranferRow;
            for (int i = 0; i < targetValues.length; i += 2) {
                final short val = transferRow[itr++];
                targetValues[i] = (byte)(val >> 8 & 0xFF);
                targetValues[i + 1] = (byte)(val & 0xFF);
            }
            if (alphaImageData != null) {
                final short alpha = transferRow[itr];
                alphaImageData[alphaPtr] = (byte)(alpha >> 8 & 0xFF);
                alphaImageData[alphaPtr + 1] = (byte)(alpha & 0xFF);
            }
        }
        
        private PDImageXObject preparePredictorPDImage(final ByteArrayOutputStream stream, final int bitsPerComponent) throws IOException {
            final int h = this.image.getHeight();
            final int w = this.image.getWidth();
            final ColorSpace srcCspace = this.image.getColorModel().getColorSpace();
            final int srcCspaceType = srcCspace.getType();
            PDColorSpace pdColorSpace = (srcCspaceType == 9) ? PDDeviceCMYK.INSTANCE : ((srcCspaceType == 6) ? PDDeviceGray.INSTANCE : PDDeviceRGB.INSTANCE);
            if (srcCspace instanceof ICC_ColorSpace) {
                final ICC_Profile profile = ((ICC_ColorSpace)srcCspace).getProfile();
                if (profile != ICC_Profile.getInstance(1000)) {
                    final PDICCBased pdProfile = new PDICCBased(this.document);
                    final OutputStream outputStream = pdProfile.getPDStream().createOutputStream(COSName.FLATE_DECODE);
                    outputStream.write(profile.getData());
                    outputStream.close();
                    pdProfile.getPDStream().getCOSObject().setInt(COSName.N, srcCspace.getNumComponents());
                    pdProfile.getPDStream().getCOSObject().setItem(COSName.ALTERNATE, (srcCspaceType == 6) ? COSName.DEVICEGRAY : ((srcCspaceType == 9) ? COSName.DEVICECMYK : COSName.DEVICERGB));
                    pdColorSpace = pdProfile;
                }
            }
            final PDImageXObject imageXObject = new PDImageXObject(this.document, new ByteArrayInputStream(stream.toByteArray()), COSName.FLATE_DECODE, w, h, bitsPerComponent, pdColorSpace);
            final COSDictionary decodeParms = new COSDictionary();
            decodeParms.setItem(COSName.BITS_PER_COMPONENT, COSInteger.get(bitsPerComponent));
            decodeParms.setItem(COSName.PREDICTOR, COSInteger.get(15L));
            decodeParms.setItem(COSName.COLUMNS, COSInteger.get(w));
            decodeParms.setItem(COSName.COLORS, COSInteger.get(srcCspace.getNumComponents()));
            imageXObject.getCOSObject().setItem(COSName.DECODE_PARMS, decodeParms);
            if (this.image.getTransparency() != 1) {
                final PDImageXObject pdMask = LosslessFactory.prepareImageXObject(this.document, this.alphaImageData, this.image.getWidth(), this.image.getHeight(), 8 * this.bytesPerComponent, PDDeviceGray.INSTANCE);
                imageXObject.getCOSObject().setItem(COSName.SMASK, pdMask);
            }
            return imageXObject;
        }
        
        private byte[] chooseDataRowToWrite() {
            byte[] rowToWrite = this.dataRawRowNone;
            long estCompressSum = estCompressSum(this.dataRawRowNone);
            final long estCompressSumSub = estCompressSum(this.dataRawRowSub);
            final long estCompressSumUp = estCompressSum(this.dataRawRowUp);
            final long estCompressSumAvg = estCompressSum(this.dataRawRowAverage);
            final long estCompressSumPaeth = estCompressSum(this.dataRawRowPaeth);
            if (estCompressSum > estCompressSumSub) {
                rowToWrite = this.dataRawRowSub;
                estCompressSum = estCompressSumSub;
            }
            if (estCompressSum > estCompressSumUp) {
                rowToWrite = this.dataRawRowUp;
                estCompressSum = estCompressSumUp;
            }
            if (estCompressSum > estCompressSumAvg) {
                rowToWrite = this.dataRawRowAverage;
                estCompressSum = estCompressSumAvg;
            }
            if (estCompressSum > estCompressSumPaeth) {
                rowToWrite = this.dataRawRowPaeth;
            }
            return rowToWrite;
        }
        
        private static byte pngFilterSub(final int x, final int a) {
            return (byte)((x & 0xFF) - (a & 0xFF));
        }
        
        private static byte pngFilterUp(final int x, final int b) {
            return pngFilterSub(x, b);
        }
        
        private static byte pngFilterAverage(final int x, final int a, final int b) {
            return (byte)(x - (b + a) / 2);
        }
        
        private static byte pngFilterPaeth(final int x, final int a, final int b, final int c) {
            final int p = a + b - c;
            final int pa = Math.abs(p - a);
            final int pb = Math.abs(p - b);
            final int pc = Math.abs(p - c);
            int pr;
            if (pa <= pb && pa <= pc) {
                pr = a;
            }
            else if (pb <= pc) {
                pr = b;
            }
            else {
                pr = c;
            }
            final int r = x - pr;
            return (byte)r;
        }
        
        private static long estCompressSum(final byte[] dataRawRowSub) {
            long sum = 0L;
            for (final byte aDataRawRowSub : dataRawRowSub) {
                sum += Math.abs(aDataRawRowSub);
            }
            return sum;
        }
    }
}
