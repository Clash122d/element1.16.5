// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.tiff;

import java.io.UnsupportedEncodingException;
import java.awt.image.IndexColorModel;
import java.awt.image.Raster;
import java.util.List;
import java.awt.image.ColorModel;
import java.awt.image.SampleModel;
import java.io.FileInputStream;
import java.awt.image.DataBufferByte;
import java.awt.Rectangle;
import java.awt.image.ComponentSampleModel;
import java.awt.image.MultiPixelPackedSampleModel;
import java.util.zip.Deflater;
import java.io.ByteArrayOutputStream;
import java.io.RandomAccessFile;
import java.io.File;
import org.apache.xmlgraphics.image.codec.util.SeekableOutputStream;
import java.util.SortedSet;
import java.util.ArrayList;
import java.util.TreeSet;
import org.apache.xmlgraphics.image.codec.util.PropertyUtil;
import java.io.IOException;
import java.util.Iterator;
import java.awt.image.RenderedImage;
import org.apache.xmlgraphics.image.codec.util.ImageEncodeParam;
import java.io.OutputStream;
import org.apache.xmlgraphics.image.codec.util.ImageEncoderImpl;

public class TIFFImageEncoder extends ImageEncoderImpl
{
    private static final int TIFF_JPEG_TABLES = 347;
    private static final int TIFF_YCBCR_SUBSAMPLING = 530;
    private static final int TIFF_YCBCR_POSITIONING = 531;
    private static final int TIFF_REF_BLACK_WHITE = 532;
    private static final int[] SIZE_OF_TYPE;
    
    public TIFFImageEncoder(final OutputStream output, final ImageEncodeParam param) {
        super(output, param);
        if (this.param == null) {
            this.param = new TIFFEncodeParam();
        }
    }
    
    @Override
    public void encode(final RenderedImage im) throws IOException {
        this.writeFileHeader();
        final TIFFEncodeParam encodeParam = (TIFFEncodeParam)this.param;
        final Iterator iter = encodeParam.getExtraImages();
        if (iter != null) {
            int ifdOffset = 8;
            RenderedImage nextImage = im;
            TIFFEncodeParam nextParam = encodeParam;
            boolean hasNext;
            do {
                hasNext = iter.hasNext();
                ifdOffset = this.encode(nextImage, nextParam, ifdOffset, !hasNext);
                if (hasNext) {
                    final Object obj = iter.next();
                    if (obj instanceof RenderedImage) {
                        nextImage = (RenderedImage)obj;
                        nextParam = encodeParam;
                    }
                    else {
                        if (!(obj instanceof Object[])) {
                            continue;
                        }
                        final Object[] o = (Object[])obj;
                        nextImage = (RenderedImage)o[0];
                        nextParam = (TIFFEncodeParam)o[1];
                    }
                }
            } while (hasNext);
        }
        else {
            this.encode(im, encodeParam, 8, true);
        }
    }
    
    public Object encodeMultiple(final Object context, final RenderedImage img) throws IOException {
        final TIFFEncodeParam encodeParam = (TIFFEncodeParam)this.param;
        if (encodeParam.getExtraImages() != null) {
            throw new IllegalStateException(PropertyUtil.getString("TIFFImageEncoder11"));
        }
        Context c = (Context)context;
        if (c == null) {
            c = new Context();
            this.writeFileHeader();
        }
        else {
            c.ifdOffset = this.encode(c.nextImage, encodeParam, c.ifdOffset, false);
        }
        c.nextImage = img;
        return c;
    }
    
    public void finishMultiple(final Object context) throws IOException {
        if (context == null) {
            throw new NullPointerException();
        }
        final Context c = (Context)context;
        final TIFFEncodeParam encodeParam = (TIFFEncodeParam)this.param;
        c.ifdOffset = this.encode(c.nextImage, encodeParam, c.ifdOffset, true);
    }
    
    private int encode(final RenderedImage im, final TIFFEncodeParam encodeParam, final int ifdOffset, final boolean isLast) throws IOException {
        final CompressionValue compression = encodeParam.getCompression();
        if (compression == CompressionValue.JPEG_TTN2) {
            throw new IllegalArgumentException(PropertyUtil.getString("TIFFImageEncoder12"));
        }
        final boolean isTiled = encodeParam.getWriteTiled();
        final int minX = im.getMinX();
        final int minY = im.getMinY();
        final int width = im.getWidth();
        final int height = im.getHeight();
        final SampleModel sampleModel = im.getSampleModel();
        final ColorModel colorModel = im.getColorModel();
        final int[] sampleSize = sampleModel.getSampleSize();
        final int dataTypeSize = sampleSize[0];
        final int numBands = sampleModel.getNumBands();
        final int dataType = sampleModel.getDataType();
        this.validateImage(dataTypeSize, sampleSize, numBands, dataType, colorModel);
        final boolean dataTypeIsShort = dataType == 2 || dataType == 1;
        final ImageInfo imageInfo = ImageInfo.newInstance(im, dataTypeSize, numBands, colorModel, encodeParam);
        if (imageInfo.getType() == ImageType.UNSUPPORTED) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImageEncoder8"));
        }
        final int numTiles = imageInfo.getNumTiles();
        final long bytesPerTile = imageInfo.getBytesPerTile();
        final long bytesPerRow = imageInfo.getBytesPerRow();
        final int tileHeight = imageInfo.getTileHeight();
        final int tileWidth = imageInfo.getTileWidth();
        final long[] tileByteCounts = new long[numTiles];
        for (int i = 0; i < numTiles; ++i) {
            tileByteCounts[i] = bytesPerTile;
        }
        if (!isTiled) {
            final long lastStripRows = height - tileHeight * (numTiles - 1);
            tileByteCounts[numTiles - 1] = lastStripRows * bytesPerRow;
        }
        final long totalBytesOfData = bytesPerTile * (numTiles - 1) + tileByteCounts[numTiles - 1];
        final long[] tileOffsets = new long[numTiles];
        final SortedSet<TIFFField> fields = new TreeSet<TIFFField>();
        fields.add(new TIFFField(256, 4, 1, new long[] { width }));
        fields.add(new TIFFField(257, 4, 1, new long[] { height }));
        final char[] shortSampleSize = new char[numBands];
        for (int j = 0; j < numBands; ++j) {
            shortSampleSize[j] = (char)dataTypeSize;
        }
        fields.add(new TIFFField(258, 3, numBands, shortSampleSize));
        fields.add(new TIFFField(259, 3, 1, new char[] { (char)compression.getValue() }));
        fields.add(new TIFFField(262, 3, 1, new char[] { (char)imageInfo.getType().getPhotometricInterpretation() }));
        if (!isTiled) {
            fields.add(new TIFFField(273, 4, numTiles, tileOffsets));
        }
        fields.add(new TIFFField(277, 3, 1, new char[] { (char)numBands }));
        if (!isTiled) {
            fields.add(new TIFFField(278, 4, 1, new long[] { tileHeight }));
            fields.add(new TIFFField(279, 4, numTiles, tileByteCounts));
        }
        if (imageInfo.getColormap() != null) {
            fields.add(new TIFFField(320, 3, imageInfo.getColormapSize(), imageInfo.getColormap()));
        }
        if (isTiled) {
            fields.add(new TIFFField(322, 4, 1, new long[] { tileWidth }));
            fields.add(new TIFFField(323, 4, 1, new long[] { tileHeight }));
            fields.add(new TIFFField(324, 4, numTiles, tileOffsets));
            fields.add(new TIFFField(325, 4, numTiles, tileByteCounts));
        }
        if (imageInfo.getNumberOfExtraSamples() > 0) {
            final char[] extraSamples = new char[imageInfo.getNumberOfExtraSamples()];
            for (int k = 0; k < imageInfo.getNumberOfExtraSamples(); ++k) {
                extraSamples[k] = (char)imageInfo.getExtraSamplesType().getValue();
            }
            fields.add(new TIFFField(338, 3, imageInfo.getNumberOfExtraSamples(), extraSamples));
        }
        if (dataType != 0) {
            final char[] sampleFormat = new char[numBands];
            if (dataType == 4) {
                sampleFormat[0] = '\u0003';
            }
            else if (dataType == 1) {
                sampleFormat[0] = '\u0001';
            }
            else {
                sampleFormat[0] = '\u0002';
            }
            for (int b = 1; b < numBands; ++b) {
                sampleFormat[b] = sampleFormat[0];
            }
            fields.add(new TIFFField(339, 3, numBands, sampleFormat));
        }
        if (imageInfo.getType() == ImageType.YCBCR) {
            final char subsampleH = '\u0001';
            final char subsampleV = '\u0001';
            fields.add(new TIFFField(530, 3, 2, new char[] { subsampleH, subsampleV }));
            fields.add(new TIFFField(531, 3, 1, new char[] { (char)((compression == CompressionValue.JPEG_TTN2) ? 1 : 2) }));
            final long[][] refbw = { { 15L, 1L }, { 235L, 1L }, { 128L, 1L }, { 240L, 1L }, { 128L, 1L }, { 240L, 1L } };
            fields.add(new TIFFField(532, 5, 6, refbw));
        }
        final TIFFField[] extraFields = encodeParam.getExtraFields();
        final List extantTags = new ArrayList(fields.size());
        for (final TIFFField fld : fields) {
            extantTags.add(fld.getTag());
        }
        for (final TIFFField fld2 : extraFields) {
            final Integer tagValue = fld2.getTag();
            if (!extantTags.contains(tagValue)) {
                fields.add(fld2);
                extantTags.add(tagValue);
            }
        }
        final int dirSize = this.getDirectorySize(fields);
        tileOffsets[0] = ifdOffset + dirSize;
        OutputStream outCache = null;
        byte[] compressBuf = null;
        File tempFile = null;
        int nextIFDOffset = 0;
        boolean skipByte = false;
        Deflater deflater = null;
        final boolean jpegRGBToYCbCr = false;
        if (compression == CompressionValue.NONE) {
            int numBytesPadding = 0;
            if (dataTypeSize == 16 && tileOffsets[0] % 2L != 0L) {
                numBytesPadding = 1;
                final long[] array2 = tileOffsets;
                final int n2 = 0;
                ++array2[n2];
            }
            else if (dataTypeSize == 32 && tileOffsets[0] % 4L != 0L) {
                numBytesPadding = (int)(4L - tileOffsets[0] % 4L);
                final long[] array3 = tileOffsets;
                final int n3 = 0;
                array3[n3] += numBytesPadding;
            }
            for (int l = 1; l < numTiles; ++l) {
                tileOffsets[l] = tileOffsets[l - 1] + tileByteCounts[l - 1];
            }
            if (!isLast) {
                nextIFDOffset = (int)(tileOffsets[0] + totalBytesOfData);
                if ((nextIFDOffset & 0x1) != 0x0) {
                    ++nextIFDOffset;
                    skipByte = true;
                }
            }
            this.writeDirectory(ifdOffset, fields, nextIFDOffset);
            if (numBytesPadding != 0) {
                for (int padding = 0; padding < numBytesPadding; ++padding) {
                    this.output.write(0);
                }
            }
        }
        else {
            if (this.output instanceof SeekableOutputStream) {
                ((SeekableOutputStream)this.output).seek(tileOffsets[0]);
            }
            else {
                outCache = this.output;
                try {
                    tempFile = File.createTempFile("jai-SOS-", ".tmp");
                    tempFile.deleteOnExit();
                    final RandomAccessFile raFile = new RandomAccessFile(tempFile, "rw");
                    this.output = new SeekableOutputStream(raFile);
                }
                catch (final IOException e) {
                    this.output = new ByteArrayOutputStream((int)totalBytesOfData);
                }
            }
            int bufSize = 0;
            switch (compression) {
                case PACKBITS: {
                    bufSize = (int)(bytesPerTile + (bytesPerRow + 127L) / 128L * tileHeight);
                    break;
                }
                case DEFLATE: {
                    bufSize = (int)bytesPerTile;
                    deflater = new Deflater(encodeParam.getDeflateLevel());
                    break;
                }
                default: {
                    bufSize = 0;
                    break;
                }
            }
            if (bufSize != 0) {
                compressBuf = new byte[bufSize];
            }
        }
        int[] pixels = null;
        float[] fpixels = null;
        final boolean checkContiguous = (dataTypeSize == 1 && sampleModel instanceof MultiPixelPackedSampleModel && dataType == 0) || (dataTypeSize == 8 && sampleModel instanceof ComponentSampleModel);
        byte[] bpixels = null;
        if (compression != CompressionValue.JPEG_TTN2) {
            if (dataType == 0) {
                bpixels = new byte[tileHeight * tileWidth * numBands];
            }
            else if (dataTypeIsShort) {
                bpixels = new byte[2 * tileHeight * tileWidth * numBands];
            }
            else if (dataType == 3 || dataType == 4) {
                bpixels = new byte[4 * tileHeight * tileWidth * numBands];
            }
        }
        final int lastRow = minY + height;
        final int lastCol = minX + width;
        int tileNum = 0;
        for (int row = minY; row < lastRow; row += tileHeight) {
            final int rows = isTiled ? tileHeight : Math.min(tileHeight, lastRow - row);
            final int size = rows * tileWidth * numBands;
            for (int col = minX; col < lastCol; col += tileWidth) {
                final Raster src = im.getData(new Rectangle(col, row, tileWidth, rows));
                boolean useDataBuffer = false;
                if (compression != CompressionValue.JPEG_TTN2) {
                    if (checkContiguous) {
                        if (dataTypeSize == 8) {
                            final ComponentSampleModel csm = (ComponentSampleModel)src.getSampleModel();
                            final int[] bankIndices = csm.getBankIndices();
                            final int[] bandOffsets = csm.getBandOffsets();
                            final int pixelStride = csm.getPixelStride();
                            final int lineStride = csm.getScanlineStride();
                            if (pixelStride != numBands || lineStride != bytesPerRow) {
                                useDataBuffer = false;
                            }
                            else {
                                useDataBuffer = true;
                                for (int m = 0; useDataBuffer && m < numBands; ++m) {
                                    if (bankIndices[m] != 0 || bandOffsets[m] != m) {
                                        useDataBuffer = false;
                                    }
                                }
                            }
                        }
                        else {
                            final MultiPixelPackedSampleModel mpp = (MultiPixelPackedSampleModel)src.getSampleModel();
                            if (mpp.getNumBands() == 1 && mpp.getDataBitOffset() == 0 && mpp.getPixelBitStride() == 1) {
                                useDataBuffer = true;
                            }
                        }
                    }
                    if (!useDataBuffer) {
                        if (dataType == 4) {
                            fpixels = src.getPixels(col, row, tileWidth, rows, fpixels);
                        }
                        else {
                            pixels = src.getPixels(col, row, tileWidth, rows, pixels);
                        }
                    }
                }
                int pixel = 0;
                int k2 = 0;
                switch (dataTypeSize) {
                    case 1: {
                        if (useDataBuffer) {
                            final byte[] btmp = ((DataBufferByte)src.getDataBuffer()).getData();
                            final MultiPixelPackedSampleModel mpp2 = (MultiPixelPackedSampleModel)src.getSampleModel();
                            final int lineStride2 = mpp2.getScanlineStride();
                            int inOffset = mpp2.getOffset(col - src.getSampleModelTranslateX(), row - src.getSampleModelTranslateY());
                            if (lineStride2 == bytesPerRow) {
                                System.arraycopy(btmp, inOffset, bpixels, 0, (int)bytesPerRow * rows);
                            }
                            else {
                                int outOffset = 0;
                                for (int j2 = 0; j2 < rows; ++j2) {
                                    System.arraycopy(btmp, inOffset, bpixels, outOffset, (int)bytesPerRow);
                                    inOffset += lineStride2;
                                    outOffset += (int)bytesPerRow;
                                }
                            }
                        }
                        else {
                            int index = 0;
                            for (int i2 = 0; i2 < rows; ++i2) {
                                for (int j3 = 0; j3 < tileWidth / 8; ++j3) {
                                    pixel = (pixels[index++] << 7 | pixels[index++] << 6 | pixels[index++] << 5 | pixels[index++] << 4 | pixels[index++] << 3 | pixels[index++] << 2 | pixels[index++] << 1 | pixels[index++]);
                                    bpixels[k2++] = (byte)pixel;
                                }
                                if (tileWidth % 8 > 0) {
                                    pixel = 0;
                                    for (int j3 = 0; j3 < tileWidth % 8; ++j3) {
                                        pixel |= pixels[index++] << 7 - j3;
                                    }
                                    bpixels[k2++] = (byte)pixel;
                                }
                            }
                        }
                        if (compression == CompressionValue.NONE) {
                            this.output.write(bpixels, 0, rows * ((tileWidth + 7) / 8));
                            break;
                        }
                        if (compression == CompressionValue.PACKBITS) {
                            final int numCompressedBytes = compressPackBits(bpixels, rows, bytesPerRow, compressBuf);
                            tileByteCounts[tileNum++] = numCompressedBytes;
                            this.output.write(compressBuf, 0, numCompressedBytes);
                            break;
                        }
                        if (compression == CompressionValue.DEFLATE) {
                            final int numCompressedBytes = deflate(deflater, bpixels, compressBuf);
                            tileByteCounts[tileNum++] = numCompressedBytes;
                            this.output.write(compressBuf, 0, numCompressedBytes);
                            break;
                        }
                        break;
                    }
                    case 4: {
                        int index = 0;
                        for (int i2 = 0; i2 < rows; ++i2) {
                            for (int j3 = 0; j3 < tileWidth / 2; ++j3) {
                                pixel = (pixels[index++] << 4 | pixels[index++]);
                                bpixels[k2++] = (byte)pixel;
                            }
                            if ((tileWidth & 0x1) == 0x1) {
                                pixel = pixels[index++] << 4;
                                bpixels[k2++] = (byte)pixel;
                            }
                        }
                        if (compression == CompressionValue.NONE) {
                            this.output.write(bpixels, 0, rows * ((tileWidth + 1) / 2));
                            break;
                        }
                        if (compression == CompressionValue.PACKBITS) {
                            final int numCompressedBytes = compressPackBits(bpixels, rows, bytesPerRow, compressBuf);
                            tileByteCounts[tileNum++] = numCompressedBytes;
                            this.output.write(compressBuf, 0, numCompressedBytes);
                            break;
                        }
                        if (compression == CompressionValue.DEFLATE) {
                            final int numCompressedBytes = deflate(deflater, bpixels, compressBuf);
                            tileByteCounts[tileNum++] = numCompressedBytes;
                            this.output.write(compressBuf, 0, numCompressedBytes);
                            break;
                        }
                        break;
                    }
                    case 8: {
                        if (compression != CompressionValue.JPEG_TTN2) {
                            if (useDataBuffer) {
                                final byte[] btmp = ((DataBufferByte)src.getDataBuffer()).getData();
                                final ComponentSampleModel csm2 = (ComponentSampleModel)src.getSampleModel();
                                int inOffset2 = csm2.getOffset(col - src.getSampleModelTranslateX(), row - src.getSampleModelTranslateY());
                                final int lineStride3 = csm2.getScanlineStride();
                                if (lineStride3 == bytesPerRow) {
                                    System.arraycopy(btmp, inOffset2, bpixels, 0, (int)bytesPerRow * rows);
                                }
                                else {
                                    int outOffset = 0;
                                    for (int j2 = 0; j2 < rows; ++j2) {
                                        System.arraycopy(btmp, inOffset2, bpixels, outOffset, (int)bytesPerRow);
                                        inOffset2 += lineStride3;
                                        outOffset += (int)bytesPerRow;
                                    }
                                }
                            }
                            else {
                                for (int i2 = 0; i2 < size; ++i2) {
                                    bpixels[i2] = (byte)pixels[i2];
                                }
                            }
                        }
                        if (compression == CompressionValue.NONE) {
                            this.output.write(bpixels, 0, size);
                            break;
                        }
                        if (compression == CompressionValue.PACKBITS) {
                            final int numCompressedBytes = compressPackBits(bpixels, rows, bytesPerRow, compressBuf);
                            tileByteCounts[tileNum++] = numCompressedBytes;
                            this.output.write(compressBuf, 0, numCompressedBytes);
                            break;
                        }
                        if (compression == CompressionValue.DEFLATE) {
                            final int numCompressedBytes = deflate(deflater, bpixels, compressBuf);
                            tileByteCounts[tileNum++] = numCompressedBytes;
                            this.output.write(compressBuf, 0, numCompressedBytes);
                            break;
                        }
                        break;
                    }
                    case 16: {
                        int ls = 0;
                        for (final int value : pixels) {
                            bpixels[ls++] = (byte)((value & 0xFF00) >> 8);
                            bpixels[ls++] = (byte)(value & 0xFF);
                        }
                        if (compression == CompressionValue.NONE) {
                            this.output.write(bpixels, 0, size * 2);
                            break;
                        }
                        if (compression == CompressionValue.PACKBITS) {
                            final int numCompressedBytes2 = compressPackBits(bpixels, rows, bytesPerRow, compressBuf);
                            tileByteCounts[tileNum++] = numCompressedBytes2;
                            this.output.write(compressBuf, 0, numCompressedBytes2);
                            break;
                        }
                        if (compression == CompressionValue.DEFLATE) {
                            final int numCompressedBytes2 = deflate(deflater, bpixels, compressBuf);
                            tileByteCounts[tileNum++] = numCompressedBytes2;
                            this.output.write(compressBuf, 0, numCompressedBytes2);
                            break;
                        }
                        break;
                    }
                    case 32: {
                        if (dataType == 3) {
                            int li = 0;
                            for (final int value2 : pixels) {
                                bpixels[li++] = (byte)((value2 & 0xFF000000) >>> 24);
                                bpixels[li++] = (byte)((value2 & 0xFF0000) >>> 16);
                                bpixels[li++] = (byte)((value2 & 0xFF00) >>> 8);
                                bpixels[li++] = (byte)(value2 & 0xFF);
                            }
                        }
                        else {
                            int lf = 0;
                            for (int m = 0; m < size; ++m) {
                                final int value2 = Float.floatToIntBits(fpixels[m]);
                                bpixels[lf++] = (byte)((value2 & 0xFF000000) >>> 24);
                                bpixels[lf++] = (byte)((value2 & 0xFF0000) >>> 16);
                                bpixels[lf++] = (byte)((value2 & 0xFF00) >>> 8);
                                bpixels[lf++] = (byte)(value2 & 0xFF);
                            }
                        }
                        if (compression == CompressionValue.NONE) {
                            this.output.write(bpixels, 0, size * 4);
                            break;
                        }
                        if (compression == CompressionValue.PACKBITS) {
                            final int numCompressedBytes2 = compressPackBits(bpixels, rows, bytesPerRow, compressBuf);
                            tileByteCounts[tileNum++] = numCompressedBytes2;
                            this.output.write(compressBuf, 0, numCompressedBytes2);
                            break;
                        }
                        if (compression == CompressionValue.DEFLATE) {
                            final int numCompressedBytes2 = deflate(deflater, bpixels, compressBuf);
                            tileByteCounts[tileNum++] = numCompressedBytes2;
                            this.output.write(compressBuf, 0, numCompressedBytes2);
                            break;
                        }
                        break;
                    }
                }
            }
        }
        if (compression == CompressionValue.NONE) {
            if (skipByte) {
                this.output.write(0);
            }
        }
        else {
            int totalBytes = 0;
            for (int i4 = 1; i4 < numTiles; ++i4) {
                final int numBytes = (int)tileByteCounts[i4 - 1];
                totalBytes += numBytes;
                tileOffsets[i4] = tileOffsets[i4 - 1] + numBytes;
            }
            totalBytes += (int)tileByteCounts[numTiles - 1];
            nextIFDOffset = (isLast ? 0 : (ifdOffset + dirSize + totalBytes));
            if ((nextIFDOffset & 0x1) != 0x0) {
                ++nextIFDOffset;
                skipByte = true;
            }
            if (outCache == null) {
                if (skipByte) {
                    this.output.write(0);
                }
                final SeekableOutputStream sos = (SeekableOutputStream)this.output;
                final long savePos = sos.getFilePointer();
                sos.seek(ifdOffset);
                this.writeDirectory(ifdOffset, fields, nextIFDOffset);
                sos.seek(savePos);
            }
            else if (tempFile != null) {
                final FileInputStream fileStream = new FileInputStream(tempFile);
                try {
                    this.output.close();
                    this.output = outCache;
                    this.writeDirectory(ifdOffset, fields, nextIFDOffset);
                    final byte[] copyBuffer = new byte[8192];
                    int bytesRead;
                    for (int bytesCopied = 0; bytesCopied < totalBytes; bytesCopied += bytesRead) {
                        bytesRead = fileStream.read(copyBuffer);
                        if (bytesRead == -1) {
                            break;
                        }
                        this.output.write(copyBuffer, 0, bytesRead);
                    }
                }
                finally {
                    fileStream.close();
                }
                final boolean isDeleted = tempFile.delete();
                assert isDeleted;
                if (skipByte) {
                    this.output.write(0);
                }
            }
            else {
                if (!(this.output instanceof ByteArrayOutputStream)) {
                    throw new IllegalStateException(PropertyUtil.getString("TIFFImageEncoder13"));
                }
                final ByteArrayOutputStream memoryStream = (ByteArrayOutputStream)this.output;
                this.output = outCache;
                this.writeDirectory(ifdOffset, fields, nextIFDOffset);
                memoryStream.writeTo(this.output);
                if (skipByte) {
                    this.output.write(0);
                }
            }
        }
        return nextIFDOffset;
    }
    
    private void validateImage(final int dataTypeSize, final int[] sampleSize, final int numBands, final int dataType, final ColorModel colorModel) {
        for (int i = 1; i < sampleSize.length; ++i) {
            if (sampleSize[i] != dataTypeSize) {
                throw new RuntimeException(PropertyUtil.getString("TIFFImageEncoder0"));
            }
        }
        if ((dataTypeSize == 1 || dataTypeSize == 4) && numBands != 1) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImageEncoder1"));
        }
        switch (dataType) {
            case 0: {
                if (dataTypeSize == 4) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFImageEncoder2"));
                }
                break;
            }
            case 1:
            case 2: {
                if (dataTypeSize != 16) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFImageEncoder3"));
                }
                break;
            }
            case 3:
            case 4: {
                if (dataTypeSize != 32) {
                    throw new RuntimeException(PropertyUtil.getString("TIFFImageEncoder4"));
                }
                break;
            }
            default: {
                throw new RuntimeException(PropertyUtil.getString("TIFFImageEncoder5"));
            }
        }
        if (colorModel instanceof IndexColorModel && dataType != 0) {
            throw new RuntimeException(PropertyUtil.getString("TIFFImageEncoder6"));
        }
    }
    
    private int getDirectorySize(final SortedSet fields) {
        final int numEntries = fields.size();
        int dirSize = 2 + numEntries * 12 + 4;
        for (final Object field1 : fields) {
            final TIFFField field2 = (TIFFField)field1;
            final int valueSize = field2.getCount() * TIFFImageEncoder.SIZE_OF_TYPE[field2.getType()];
            if (valueSize > 4) {
                dirSize += valueSize;
            }
        }
        return dirSize;
    }
    
    private void writeFileHeader() throws IOException {
        this.output.write(77);
        this.output.write(77);
        this.output.write(0);
        this.output.write(42);
        this.writeLong(8L);
    }
    
    private void writeDirectory(final int thisIFDOffset, final SortedSet fields, final int nextIFDOffset) throws IOException {
        final int numEntries = fields.size();
        long offsetBeyondIFD = thisIFDOffset + 12 * numEntries + 4 + 2;
        final List tooBig = new ArrayList();
        this.writeUnsignedShort(numEntries);
        for (final Object field1 : fields) {
            final TIFFField field2 = (TIFFField)field1;
            final int tag = field2.getTag();
            this.writeUnsignedShort(tag);
            final int type = field2.getType();
            this.writeUnsignedShort(type);
            final int count = field2.getCount();
            final int valueSize = getValueSize(field2);
            this.writeLong((type == 2) ? ((long)valueSize) : ((long)count));
            if (valueSize > 4) {
                this.writeLong(offsetBeyondIFD);
                offsetBeyondIFD += valueSize;
                tooBig.add(field2);
            }
            else {
                this.writeValuesAsFourBytes(field2);
            }
        }
        this.writeLong(nextIFDOffset);
        for (final Object aTooBig : tooBig) {
            this.writeValues((TIFFField)aTooBig);
        }
    }
    
    private static int getValueSize(final TIFFField field) throws UnsupportedEncodingException {
        final int type = field.getType();
        final int count = field.getCount();
        int valueSize = 0;
        if (type == 2) {
            for (int i = 0; i < count; ++i) {
                final byte[] stringBytes = field.getAsString(i).getBytes("UTF-8");
                valueSize += stringBytes.length;
                if (stringBytes[stringBytes.length - 1] != 0) {
                    ++valueSize;
                }
            }
        }
        else {
            valueSize = count * TIFFImageEncoder.SIZE_OF_TYPE[type];
        }
        return valueSize;
    }
    
    private void writeValuesAsFourBytes(final TIFFField field) throws IOException {
        final int dataType = field.getType();
        int count = field.getCount();
        switch (dataType) {
            case 1: {
                final byte[] bytes = field.getAsBytes();
                if (count > 4) {
                    count = 4;
                }
                for (int i = 0; i < count; ++i) {
                    this.output.write(bytes[i]);
                }
                for (int i = 0; i < 4 - count; ++i) {
                    this.output.write(0);
                }
                break;
            }
            case 3: {
                final char[] chars = field.getAsChars();
                if (count > 2) {
                    count = 2;
                }
                for (int j = 0; j < count; ++j) {
                    this.writeUnsignedShort(chars[j]);
                }
                for (int j = 0; j < 2 - count; ++j) {
                    this.writeUnsignedShort(0);
                }
                break;
            }
            case 4: {
                final long[] longs = field.getAsLongs();
                for (int k = 0; k < count; ++k) {
                    this.writeLong(longs[k]);
                }
                break;
            }
        }
    }
    
    private void writeValues(final TIFFField field) throws IOException {
        final int dataType = field.getType();
        final int count = field.getCount();
        switch (dataType) {
            case 1:
            case 6:
            case 7: {
                final byte[] bytes = field.getAsBytes();
                for (int i = 0; i < count; ++i) {
                    this.output.write(bytes[i]);
                }
                break;
            }
            case 3: {
                final char[] chars = field.getAsChars();
                for (int j = 0; j < count; ++j) {
                    this.writeUnsignedShort(chars[j]);
                }
                break;
            }
            case 8: {
                final short[] shorts = field.getAsShorts();
                for (int k = 0; k < count; ++k) {
                    this.writeUnsignedShort(shorts[k]);
                }
                break;
            }
            case 4:
            case 9: {
                final long[] longs = field.getAsLongs();
                for (int l = 0; l < count; ++l) {
                    this.writeLong(longs[l]);
                }
                break;
            }
            case 11: {
                final float[] floats = field.getAsFloats();
                for (int m = 0; m < count; ++m) {
                    final int intBits = Float.floatToIntBits(floats[m]);
                    this.writeLong(intBits);
                }
                break;
            }
            case 12: {
                final double[] doubles = field.getAsDoubles();
                for (int i2 = 0; i2 < count; ++i2) {
                    final long longBits = Double.doubleToLongBits(doubles[i2]);
                    this.writeLong(longBits >>> 32);
                    this.writeLong(longBits & 0xFFFFFFFFL);
                }
                break;
            }
            case 5:
            case 10: {
                final long[][] rationals = field.getAsRationals();
                for (int i3 = 0; i3 < count; ++i3) {
                    this.writeLong(rationals[i3][0]);
                    this.writeLong(rationals[i3][1]);
                }
                break;
            }
            case 2: {
                for (int i3 = 0; i3 < count; ++i3) {
                    final byte[] stringBytes = field.getAsString(i3).getBytes("UTF-8");
                    this.output.write(stringBytes);
                    if (stringBytes[stringBytes.length - 1] != 0) {
                        this.output.write(0);
                    }
                }
                break;
            }
            default: {
                throw new RuntimeException(PropertyUtil.getString("TIFFImageEncoder10"));
            }
        }
    }
    
    private void writeUnsignedShort(final int s) throws IOException {
        this.output.write((s & 0xFF00) >>> 8);
        this.output.write(s & 0xFF);
    }
    
    private void writeLong(final long l) throws IOException {
        this.output.write((int)((l & 0xFFFFFFFFFF000000L) >>> 24));
        this.output.write((int)((l & 0xFF0000L) >>> 16));
        this.output.write((int)((l & 0xFF00L) >>> 8));
        this.output.write((int)(l & 0xFFL));
    }
    
    private static int compressPackBits(final byte[] data, final int numRows, final long bytesPerRow, final byte[] compData) {
        int inOffset = 0;
        int outOffset = 0;
        for (int i = 0; i < numRows; ++i) {
            outOffset = packBits(data, inOffset, (int)bytesPerRow, compData, outOffset);
            inOffset += (int)bytesPerRow;
        }
        return outOffset;
    }
    
    private static int packBits(final byte[] input, int inOffset, final int inCount, final byte[] output, int outOffset) {
        final int inMax = inOffset + inCount - 1;
        final int inMaxMinus1 = inMax - 1;
        while (inOffset <= inMax) {
            int run = 1;
            final byte replicate = input[inOffset];
            while (run < 127 && inOffset < inMax && input[inOffset] == input[inOffset + 1]) {
                ++run;
                ++inOffset;
            }
            if (run > 1) {
                ++inOffset;
                output[outOffset++] = (byte)(-(run - 1));
                output[outOffset++] = replicate;
            }
            run = 0;
            final int saveOffset = outOffset;
            while (run < 128 && ((inOffset < inMax && input[inOffset] != input[inOffset + 1]) || (inOffset < inMaxMinus1 && input[inOffset] != input[inOffset + 2]))) {
                ++run;
                output[++outOffset] = input[inOffset++];
            }
            if (run > 0) {
                output[saveOffset] = (byte)(run - 1);
                ++outOffset;
            }
            if (inOffset == inMax) {
                if (run > 0 && run < 128) {
                    final int n = saveOffset;
                    ++output[n];
                    output[outOffset++] = input[inOffset++];
                }
                else {
                    output[outOffset++] = 0;
                    output[outOffset++] = input[inOffset++];
                }
            }
        }
        return outOffset;
    }
    
    private static int deflate(final Deflater deflater, final byte[] inflated, final byte[] deflated) {
        deflater.setInput(inflated);
        deflater.finish();
        final int numCompressedBytes = deflater.deflate(deflated);
        deflater.reset();
        return numCompressedBytes;
    }
    
    static {
        SIZE_OF_TYPE = new int[] { 0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8 };
    }
    
    private static class Context
    {
        private RenderedImage nextImage;
        private int ifdOffset;
        
        private Context() {
            this.ifdOffset = 8;
        }
    }
}
