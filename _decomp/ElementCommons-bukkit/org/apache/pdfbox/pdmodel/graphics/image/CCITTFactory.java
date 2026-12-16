// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.io.RandomAccessFile;
import java.io.File;
import org.apache.pdfbox.filter.Filter;
import org.apache.pdfbox.cos.COSBase;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.filter.FilterFactory;
import org.apache.pdfbox.io.RandomAccess;
import org.apache.pdfbox.io.RandomAccessBuffer;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import java.io.OutputStream;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import java.io.ByteArrayOutputStream;
import java.awt.image.BufferedImage;
import org.apache.pdfbox.pdmodel.PDDocument;

public final class CCITTFactory
{
    private CCITTFactory() {
    }
    
    public static PDImageXObject createFromImage(final PDDocument document, final BufferedImage image) throws IOException {
        if (image.getType() != 12 && image.getColorModel().getPixelSize() != 1) {
            throw new IllegalArgumentException("Only 1-bit b/w images supported");
        }
        final int height = image.getHeight();
        final int width = image.getWidth();
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        final MemoryCacheImageOutputStream mcios = new MemoryCacheImageOutputStream(bos);
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                mcios.writeBits(~(image.getRGB(x, y) & 0x1), 1);
            }
            if (mcios.getBitOffset() != 0) {
                mcios.writeBits(0L, 8 - mcios.getBitOffset());
            }
        }
        mcios.flush();
        mcios.close();
        return prepareImageXObject(document, bos.toByteArray(), width, height, PDDeviceGray.INSTANCE);
    }
    
    public static PDImageXObject createFromByteArray(final PDDocument document, final byte[] byteArray) throws IOException {
        return createFromByteArray(document, byteArray, 0);
    }
    
    public static PDImageXObject createFromByteArray(final PDDocument document, final byte[] byteArray, final int number) throws IOException {
        final RandomAccess raf = new RandomAccessBuffer(byteArray);
        try {
            return createFromRandomAccessImpl(document, raf, number);
        }
        finally {
            raf.close();
        }
    }
    
    private static PDImageXObject prepareImageXObject(final PDDocument document, final byte[] byteArray, final int width, final int height, final PDColorSpace initColorSpace) throws IOException {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        final Filter filter = FilterFactory.INSTANCE.getFilter(COSName.CCITTFAX_DECODE);
        final COSDictionary dict = new COSDictionary();
        dict.setInt(COSName.COLUMNS, width);
        dict.setInt(COSName.ROWS, height);
        filter.encode(new ByteArrayInputStream(byteArray), baos, dict, 0);
        final ByteArrayInputStream encodedByteStream = new ByteArrayInputStream(baos.toByteArray());
        final PDImageXObject image = new PDImageXObject(document, encodedByteStream, COSName.CCITTFAX_DECODE, width, height, 1, initColorSpace);
        dict.setInt(COSName.K, -1);
        image.getCOSObject().setItem(COSName.DECODE_PARMS, dict);
        return image;
    }
    
    @Deprecated
    public static PDImageXObject createFromRandomAccess(final PDDocument document, final RandomAccess reader) throws IOException {
        return createFromRandomAccessImpl(document, reader, 0);
    }
    
    @Deprecated
    public static PDImageXObject createFromRandomAccess(final PDDocument document, final RandomAccess reader, final int number) throws IOException {
        return createFromRandomAccessImpl(document, reader, number);
    }
    
    public static PDImageXObject createFromFile(final PDDocument document, final File file) throws IOException {
        return createFromFile(document, file, 0);
    }
    
    public static PDImageXObject createFromFile(final PDDocument document, final File file, final int number) throws IOException {
        final RandomAccessFile raf = new RandomAccessFile(file, "r");
        try {
            return createFromRandomAccessImpl(document, raf, number);
        }
        finally {
            raf.close();
        }
    }
    
    private static PDImageXObject createFromRandomAccessImpl(final PDDocument document, final RandomAccess reader, final int number) throws IOException {
        final COSDictionary decodeParms = new COSDictionary();
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        extractFromTiff(reader, bos, decodeParms, number);
        if (bos.size() == 0) {
            return null;
        }
        final ByteArrayInputStream encodedByteStream = new ByteArrayInputStream(bos.toByteArray());
        final PDImageXObject pdImage = new PDImageXObject(document, encodedByteStream, COSName.CCITTFAX_DECODE, decodeParms.getInt(COSName.COLUMNS), decodeParms.getInt(COSName.ROWS), 1, PDDeviceGray.INSTANCE);
        final COSDictionary dict = pdImage.getCOSObject();
        dict.setItem(COSName.DECODE_PARMS, decodeParms);
        return pdImage;
    }
    
    private static void extractFromTiff(final RandomAccess reader, final OutputStream os, final COSDictionary params, final int number) throws IOException {
        try {
            reader.seek(0L);
            final char endianess = (char)reader.read();
            if ((char)reader.read() != endianess) {
                throw new IOException("Not a valid tiff file");
            }
            if (endianess != 'M' && endianess != 'I') {
                throw new IOException("Not a valid tiff file");
            }
            final int magicNumber = readshort(endianess, reader);
            if (magicNumber != 42) {
                throw new IOException("Not a valid tiff file");
            }
            int address = readlong(endianess, reader);
            reader.seek(address);
            for (int i = 0; i < number; ++i) {
                final int numtags = readshort(endianess, reader);
                if (numtags > 50) {
                    throw new IOException("Not a valid tiff file");
                }
                reader.seek(address + 2 + numtags * 12);
                address = readlong(endianess, reader);
                if (address == 0) {
                    return;
                }
                reader.seek(address);
            }
            final int numtags2 = readshort(endianess, reader);
            if (numtags2 > 50) {
                throw new IOException("Not a valid tiff file");
            }
            int k = -1000;
            int dataoffset = 0;
            int datalength = 0;
            for (int j = 0; j < numtags2; ++j) {
                final int tag = readshort(endianess, reader);
                final int type = readshort(endianess, reader);
                final int count = readlong(endianess, reader);
                int val = 0;
                switch (type) {
                    case 1: {
                        val = reader.read();
                        reader.read();
                        reader.read();
                        reader.read();
                        break;
                    }
                    case 3: {
                        val = readshort(endianess, reader);
                        reader.read();
                        reader.read();
                        break;
                    }
                    default: {
                        val = readlong(endianess, reader);
                        break;
                    }
                }
                switch (tag) {
                    case 256: {
                        params.setInt(COSName.COLUMNS, val);
                        break;
                    }
                    case 257: {
                        params.setInt(COSName.ROWS, val);
                        break;
                    }
                    case 259: {
                        if (val == 4) {
                            k = -1;
                        }
                        if (val == 3) {
                            k = 0;
                            break;
                        }
                        break;
                    }
                    case 262: {
                        if (val == 1) {
                            params.setBoolean(COSName.BLACK_IS_1, true);
                            break;
                        }
                        break;
                    }
                    case 266: {
                        if (val != 1) {
                            throw new IOException("FillOrder " + val + " is not supported");
                        }
                        break;
                    }
                    case 273: {
                        if (count == 1) {
                            dataoffset = val;
                            break;
                        }
                        break;
                    }
                    case 274: {
                        if (val != 1) {
                            throw new IOException("Orientation " + val + " is not supported");
                        }
                        break;
                    }
                    case 279: {
                        if (count == 1) {
                            datalength = val;
                            break;
                        }
                        break;
                    }
                    case 292: {
                        if ((val & 0x1) != 0x0) {
                            k = 50;
                        }
                        if ((val & 0x4) != 0x0) {
                            throw new IOException("CCITT Group 3 'uncompressed mode' is not supported");
                        }
                        if ((val & 0x2) != 0x0) {
                            throw new IOException("CCITT Group 3 'fill bits before EOL' is not supported");
                        }
                        break;
                    }
                    case 324: {
                        if (count == 1) {
                            dataoffset = val;
                            break;
                        }
                        break;
                    }
                    case 325: {
                        if (count == 1) {
                            datalength = val;
                            break;
                        }
                        break;
                    }
                }
            }
            if (k == -1000) {
                throw new IOException("First image in tiff is not CCITT T4 or T6 compressed");
            }
            if (dataoffset == 0) {
                throw new IOException("First image in tiff is not a single tile/strip");
            }
            params.setInt(COSName.K, k);
            reader.seek(dataoffset);
            final byte[] buf = new byte[8192];
            int amountRead;
            while ((amountRead = reader.read(buf, 0, Math.min(8192, datalength))) > 0) {
                datalength -= amountRead;
                os.write(buf, 0, amountRead);
            }
        }
        finally {
            os.close();
        }
    }
    
    private static int readshort(final char endianess, final RandomAccess raf) throws IOException {
        if (endianess == 'I') {
            return raf.read() | raf.read() << 8;
        }
        return raf.read() << 8 | raf.read();
    }
    
    private static int readlong(final char endianess, final RandomAccess raf) throws IOException {
        if (endianess == 'I') {
            return raf.read() | raf.read() << 8 | raf.read() << 16 | raf.read() << 24;
        }
        return raf.read() << 24 | raf.read() << 16 | raf.read() << 8 | raf.read();
    }
}
