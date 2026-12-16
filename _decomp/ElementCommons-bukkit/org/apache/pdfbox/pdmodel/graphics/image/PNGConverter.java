// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.image;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Iterator;
import java.awt.color.ICC_Profile;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDICCBased;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.color.PDIndexed;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSArray;
import javax.imageio.stream.ImageInputStream;
import org.apache.pdfbox.filter.Filter;
import java.io.InputStream;
import javax.imageio.stream.MemoryCacheImageInputStream;
import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.filter.FilterFactory;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

final class PNGConverter
{
    private static final Log LOG;
    private static final int CHUNK_IHDR = 1229472850;
    private static final int CHUNK_IDAT = 1229209940;
    private static final int CHUNK_PLTE = 1347179589;
    private static final int CHUNK_IEND = 1229278788;
    private static final int CHUNK_TRNS = 1951551059;
    private static final int CHUNK_CHRM = 1665684045;
    private static final int CHUNK_GAMA = 1732332865;
    private static final int CHUNK_ICCP = 1766015824;
    private static final int CHUNK_SBIT = 1933723988;
    private static final int CHUNK_SRGB = 1934772034;
    private static final int CHUNK_TEXT = 1950701684;
    private static final int CHUNK_ZTXT = 2052348020;
    private static final int CHUNK_ITXT = 1767135348;
    private static final int CHUNK_KBKG = 1799506759;
    private static final int CHUNK_HIST = 1749635924;
    private static final int CHUNK_PHYS = 1883789683;
    private static final int CHUNK_SPLT = 1934642260;
    private static final int CHUNK_TIME = 1950960965;
    private static final int[] CRC_TABLE;
    
    private PNGConverter() {
    }
    
    static PDImageXObject convertPNGImage(final PDDocument doc, final byte[] imageData) throws IOException {
        final PNGConverterState state = parsePNGChunks(imageData);
        if (!checkConverterState(state)) {
            return null;
        }
        return convertPng(doc, state);
    }
    
    private static PDImageXObject convertPng(final PDDocument doc, final PNGConverterState state) throws IOException {
        final Chunk ihdr = state.IHDR;
        final int ihdrStart = ihdr.start;
        final int width = readInt(ihdr.bytes, ihdrStart);
        final int height = readInt(ihdr.bytes, ihdrStart + 4);
        final int bitDepth = ihdr.bytes[ihdrStart + 8] & 0xFF;
        final int colorType = ihdr.bytes[ihdrStart + 9] & 0xFF;
        final int compressionMethod = ihdr.bytes[ihdrStart + 10] & 0xFF;
        final int filterMethod = ihdr.bytes[ihdrStart + 11] & 0xFF;
        final int interlaceMethod = ihdr.bytes[ihdrStart + 12] & 0xFF;
        if (bitDepth != 1 && bitDepth != 2 && bitDepth != 4 && bitDepth != 8 && bitDepth != 16) {
            PNGConverter.LOG.error(String.format("Invalid bit depth %d.", bitDepth));
            return null;
        }
        if (width <= 0 || height <= 0) {
            PNGConverter.LOG.error(String.format("Invalid image size %d x %d", width, height));
            return null;
        }
        if (compressionMethod != 0) {
            PNGConverter.LOG.error(String.format("Unknown PNG compression method %d.", compressionMethod));
            return null;
        }
        if (filterMethod != 0) {
            PNGConverter.LOG.error(String.format("Unknown PNG filtering method %d.", compressionMethod));
            return null;
        }
        if (interlaceMethod != 0) {
            PNGConverter.LOG.debug(String.format("Can't handle interlace method %d.", interlaceMethod));
            return null;
        }
        state.width = width;
        state.height = height;
        state.bitsPerComponent = bitDepth;
        switch (colorType) {
            case 0: {
                PNGConverter.LOG.debug("Can't handle grayscale yet.");
                return null;
            }
            case 2: {
                if (state.tRNS != null) {
                    PNGConverter.LOG.debug("Can't handle images with transparent colors.");
                    return null;
                }
                return buildImageObject(doc, state);
            }
            case 3: {
                return buildIndexImage(doc, state);
            }
            case 4: {
                PNGConverter.LOG.debug("Can't handle grayscale with alpha, would need to separate alpha from image data");
                return null;
            }
            case 6: {
                PNGConverter.LOG.debug("Can't handle truecolor with alpha, would need to separate alpha from image data");
                return null;
            }
            default: {
                PNGConverter.LOG.error("Unknown PNG color type " + colorType);
                return null;
            }
        }
    }
    
    private static PDImageXObject buildIndexImage(final PDDocument doc, final PNGConverterState state) throws IOException {
        final Chunk plte = state.PLTE;
        if (plte == null) {
            PNGConverter.LOG.error("Indexed image without PLTE chunk.");
            return null;
        }
        if (plte.length % 3 != 0) {
            PNGConverter.LOG.error("PLTE table corrupted, last (r,g,b) tuple is not complete.");
            return null;
        }
        if (state.bitsPerComponent > 8) {
            PNGConverter.LOG.debug(String.format("Can only convert indexed images with bit depth <= 8, not %d.", state.bitsPerComponent));
            return null;
        }
        final PDImageXObject image = buildImageObject(doc, state);
        if (image == null) {
            return null;
        }
        final int highVal = plte.length / 3 - 1;
        if (highVal > 255) {
            PNGConverter.LOG.error(String.format("To much colors in PLTE, only 256 allowed, found %d colors.", highVal + 1));
            return null;
        }
        setupIndexedColorSpace(doc, plte, image, highVal);
        if (state.tRNS != null) {
            image.getCOSObject().setItem(COSName.SMASK, buildTransparencyMaskFromIndexedData(doc, image, state));
        }
        return image;
    }
    
    private static PDImageXObject buildTransparencyMaskFromIndexedData(final PDDocument doc, final PDImageXObject image, final PNGConverterState state) throws IOException {
        final Filter flateDecode = FilterFactory.INSTANCE.getFilter(COSName.FLATE_DECODE);
        final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        final COSDictionary decodeParams = buildDecodeParams(state, PDDeviceGray.INSTANCE);
        final COSDictionary imageDict = new COSDictionary();
        imageDict.setItem(COSName.FILTER, COSName.FLATE_DECODE);
        imageDict.setItem(COSName.DECODE_PARMS, decodeParams);
        flateDecode.decode(getIDATInputStream(state), outputStream, imageDict, 0);
        final int length = image.getWidth() * image.getHeight();
        final byte[] bytes = new byte[length];
        final byte[] transparencyTable = state.tRNS.getData();
        final byte[] decodedIDAT = outputStream.toByteArray();
        final ImageInputStream iis = new MemoryCacheImageInputStream(new ByteArrayInputStream(decodedIDAT));
        try {
            final int bitsPerComponent = state.bitsPerComponent;
            int w = 0;
            final int neededBits = bitsPerComponent * state.width;
            final int bitPadding = neededBits % 8;
            for (int i = 0; i < bytes.length; ++i) {
                final int idx = (int)iis.readBits(bitsPerComponent);
                byte v;
                if (idx < transparencyTable.length) {
                    v = transparencyTable[idx];
                }
                else {
                    v = -1;
                }
                bytes[i] = v;
                if (++w == state.width) {
                    w = 0;
                    iis.readBits(bitPadding);
                }
            }
        }
        finally {
            iis.close();
        }
        return LosslessFactory.prepareImageXObject(doc, bytes, image.getWidth(), image.getHeight(), 8, PDDeviceGray.INSTANCE);
    }
    
    private static void setupIndexedColorSpace(final PDDocument doc, final Chunk lookupTable, final PDImageXObject image, final int highVal) throws IOException {
        final COSArray indexedArray = new COSArray();
        indexedArray.add(COSName.INDEXED);
        indexedArray.add(image.getColorSpace());
        ((COSDictionary)image.getCOSObject().getItem(COSName.DECODE_PARMS)).setItem(COSName.COLORS, COSInteger.ONE);
        indexedArray.add(COSInteger.get(highVal));
        final PDStream colorTable = new PDStream(doc);
        final OutputStream colorTableStream = colorTable.createOutputStream(COSName.FLATE_DECODE);
        try {
            colorTableStream.write(lookupTable.bytes, lookupTable.start, lookupTable.length);
        }
        finally {
            colorTableStream.close();
        }
        indexedArray.add(colorTable);
        final PDIndexed indexed = new PDIndexed(indexedArray);
        image.setColorSpace(indexed);
    }
    
    private static PDImageXObject buildImageObject(final PDDocument document, final PNGConverterState state) throws IOException {
        final InputStream encodedByteStream = getIDATInputStream(state);
        final PDColorSpace colorSpace = PDDeviceRGB.INSTANCE;
        final PDImageXObject imageXObject = new PDImageXObject(document, encodedByteStream, COSName.FLATE_DECODE, state.width, state.height, state.bitsPerComponent, colorSpace);
        final COSDictionary decodeParams = buildDecodeParams(state, colorSpace);
        imageXObject.getCOSObject().setItem(COSName.DECODE_PARMS, decodeParams);
        final boolean hasICCColorProfile = state.sRGB != null || state.iCCP != null;
        if (state.gAMA != null && !hasICCColorProfile) {
            if (state.gAMA.length != 4) {
                PNGConverter.LOG.error("Invalid gAMA chunk length " + state.gAMA.length);
                return null;
            }
            final float gamma = readPNGFloat(state.gAMA.bytes, state.gAMA.start);
            if (Math.abs(gamma - 0.45454544f) > 1.0E-5) {
                PNGConverter.LOG.debug(String.format("We can't handle gamma of %f yet.", gamma));
                return null;
            }
        }
        if (state.sRGB != null) {
            if (state.sRGB.length != 1) {
                PNGConverter.LOG.error(String.format("sRGB chunk has an invalid length of %d", state.sRGB.length));
                return null;
            }
            final int renderIntent = state.sRGB.bytes[state.sRGB.start];
            final COSName value = mapPNGRenderIntent(renderIntent);
            imageXObject.getCOSObject().setItem(COSName.INTENT, value);
        }
        if (state.cHRM == null || hasICCColorProfile) {
            if (state.iCCP != null || state.sRGB != null) {
                final COSStream cosStream = createCOSStreamwithIccProfile(document, colorSpace, state);
                if (cosStream == null) {
                    return null;
                }
                final COSArray array = new COSArray();
                array.add(COSName.ICCBASED);
                array.add(cosStream);
                final PDICCBased profile = PDICCBased.create(array, null);
                imageXObject.setColorSpace(profile);
            }
            return imageXObject;
        }
        if (state.cHRM.length != 32) {
            PNGConverter.LOG.error("Invalid cHRM chunk length " + state.cHRM.length);
            return null;
        }
        PNGConverter.LOG.debug("We can not handle cHRM chunks yet.");
        return null;
    }
    
    private static COSStream createCOSStreamwithIccProfile(final PDDocument document, final PDColorSpace colorSpace, final PNGConverterState state) throws IOException {
        final COSStream cosStream = document.getDocument().createCOSStream();
        cosStream.setInt(COSName.N, colorSpace.getNumberOfComponents());
        cosStream.setItem(COSName.ALTERNATE, (colorSpace.getNumberOfComponents() == 1) ? COSName.DEVICEGRAY : COSName.DEVICERGB);
        cosStream.setItem(COSName.FILTER, COSName.FLATE_DECODE);
        if (state.iCCP != null) {
            int iccProfileDataStart;
            for (iccProfileDataStart = 0; iccProfileDataStart < 80 && iccProfileDataStart < state.iCCP.length && state.iCCP.bytes[state.iCCP.start + iccProfileDataStart] != 0; ++iccProfileDataStart) {}
            if (++iccProfileDataStart >= state.iCCP.length) {
                PNGConverter.LOG.error("Invalid iCCP chunk, to few bytes");
                return null;
            }
            final byte compressionMethod = state.iCCP.bytes[state.iCCP.start + iccProfileDataStart];
            if (compressionMethod != 0) {
                PNGConverter.LOG.error(String.format("iCCP chunk: invalid compression method %d", compressionMethod));
                return null;
            }
            ++iccProfileDataStart;
            final OutputStream rawOutputStream = cosStream.createRawOutputStream();
            try {
                rawOutputStream.write(state.iCCP.bytes, state.iCCP.start + iccProfileDataStart, state.iCCP.length - iccProfileDataStart);
            }
            finally {
                rawOutputStream.close();
            }
        }
        else {
            final ICC_Profile rgbProfile = ICC_Profile.getInstance(1000);
            final OutputStream outputStream = cosStream.createOutputStream();
            try {
                outputStream.write(rgbProfile.getData());
            }
            finally {
                outputStream.close();
            }
        }
        return cosStream;
    }
    
    private static COSDictionary buildDecodeParams(final PNGConverterState state, final PDColorSpace colorSpace) {
        final COSDictionary decodeParms = new COSDictionary();
        decodeParms.setItem(COSName.BITS_PER_COMPONENT, COSInteger.get(state.bitsPerComponent));
        decodeParms.setItem(COSName.PREDICTOR, COSInteger.get(15L));
        decodeParms.setItem(COSName.COLUMNS, COSInteger.get(state.width));
        decodeParms.setItem(COSName.COLORS, COSInteger.get(colorSpace.getNumberOfComponents()));
        return decodeParms;
    }
    
    private static InputStream getIDATInputStream(final PNGConverterState state) {
        final MultipleInputStream inputStream = new MultipleInputStream();
        for (final Chunk idat : state.IDATs) {
            inputStream.inputStreams.add(new ByteArrayInputStream(idat.bytes, idat.start, idat.length));
        }
        return inputStream;
    }
    
    static COSName mapPNGRenderIntent(final int renderIntent) {
        COSName value = null;
        switch (renderIntent) {
            case 0: {
                value = COSName.PERCEPTUAL;
                break;
            }
            case 1: {
                value = COSName.RELATIVE_COLORIMETRIC;
                break;
            }
            case 2: {
                value = COSName.SATURATION;
                break;
            }
            case 3: {
                value = COSName.ABSOLUTE_COLORIMETRIC;
                break;
            }
            default: {
                value = null;
                break;
            }
        }
        return value;
    }
    
    static boolean checkConverterState(final PNGConverterState state) {
        if (state == null) {
            return false;
        }
        if (state.IHDR == null || !checkChunkSane(state.IHDR)) {
            PNGConverter.LOG.error("Invalid IHDR chunk.");
            return false;
        }
        if (!checkChunkSane(state.PLTE)) {
            PNGConverter.LOG.error("Invalid PLTE chunk.");
            return false;
        }
        if (!checkChunkSane(state.iCCP)) {
            PNGConverter.LOG.error("Invalid iCCP chunk.");
            return false;
        }
        if (!checkChunkSane(state.tRNS)) {
            PNGConverter.LOG.error("Invalid tRNS chunk.");
            return false;
        }
        if (!checkChunkSane(state.sRGB)) {
            PNGConverter.LOG.error("Invalid sRGB chunk.");
            return false;
        }
        if (!checkChunkSane(state.cHRM)) {
            PNGConverter.LOG.error("Invalid cHRM chunk.");
            return false;
        }
        if (!checkChunkSane(state.gAMA)) {
            PNGConverter.LOG.error("Invalid gAMA chunk.");
            return false;
        }
        if (state.IDATs.isEmpty()) {
            PNGConverter.LOG.error("No IDAT chunks.");
            return false;
        }
        for (final Chunk idat : state.IDATs) {
            if (!checkChunkSane(idat)) {
                PNGConverter.LOG.error("Invalid IDAT chunk.");
                return false;
            }
        }
        return true;
    }
    
    static boolean checkChunkSane(final Chunk chunk) {
        if (chunk == null) {
            return true;
        }
        if (chunk.start + chunk.length > chunk.bytes.length) {
            return false;
        }
        if (chunk.start < 4) {
            return false;
        }
        final int ourCRC = crc(chunk.bytes, chunk.start - 4, chunk.length + 4);
        if (ourCRC != chunk.crc) {
            PNGConverter.LOG.error(String.format("Invalid CRC %08X on chunk %08X, expected %08X.", ourCRC, chunk.chunkType, chunk.crc));
            return false;
        }
        return true;
    }
    
    private static int readInt(final byte[] data, final int offset) {
        final int b1 = (data[offset] & 0xFF) << 24;
        final int b2 = (data[offset + 1] & 0xFF) << 16;
        final int b3 = (data[offset + 2] & 0xFF) << 8;
        final int b4 = data[offset + 3] & 0xFF;
        return b1 | b2 | b3 | b4;
    }
    
    private static float readPNGFloat(final byte[] bytes, final int offset) {
        final int v = readInt(bytes, offset);
        return v / 100000.0f;
    }
    
    private static PNGConverterState parsePNGChunks(final byte[] imageData) {
        if (imageData.length < 20) {
            PNGConverter.LOG.error("ByteArray way to small: " + imageData.length);
            return null;
        }
        final PNGConverterState state = new PNGConverterState();
        int ptr = 8;
        final int firstChunkType = readInt(imageData, ptr + 4);
        if (firstChunkType != 1229472850) {
            PNGConverter.LOG.error(String.format("First Chunktype was %08X, not IHDR", firstChunkType));
            return null;
        }
        while (ptr + 12 <= imageData.length) {
            final int chunkLength = readInt(imageData, ptr);
            final int chunkType = readInt(imageData, ptr + 4);
            ptr += 8;
            if (ptr + chunkLength + 4 > imageData.length) {
                PNGConverter.LOG.error("Not enough bytes. At offset " + ptr + " are " + chunkLength + " bytes expected. Overall length is " + imageData.length);
                return null;
            }
            final Chunk chunk = new Chunk();
            chunk.chunkType = chunkType;
            chunk.bytes = imageData;
            chunk.start = ptr;
            chunk.length = chunkLength;
            switch (chunkType) {
                case 1229472850: {
                    if (state.IHDR != null) {
                        PNGConverter.LOG.error("Two IHDR chunks? There is something wrong.");
                        return null;
                    }
                    state.IHDR = chunk;
                    break;
                }
                case 1229209940: {
                    state.IDATs.add(chunk);
                    break;
                }
                case 1347179589: {
                    if (state.PLTE != null) {
                        PNGConverter.LOG.error("Two PLTE chunks? There is something wrong.");
                        return null;
                    }
                    state.PLTE = chunk;
                    break;
                }
                case 1229278788: {
                    return state;
                }
                case 1951551059: {
                    if (state.tRNS != null) {
                        PNGConverter.LOG.error("Two tRNS chunks? There is something wrong.");
                        return null;
                    }
                    state.tRNS = chunk;
                    break;
                }
                case 1732332865: {
                    state.gAMA = chunk;
                    break;
                }
                case 1665684045: {
                    state.cHRM = chunk;
                    break;
                }
                case 1766015824: {
                    state.iCCP = chunk;
                    break;
                }
                case 1933723988: {
                    PNGConverter.LOG.debug("Can't convert PNGs with sBIT chunk.");
                    break;
                }
                case 1934772034: {
                    state.sRGB = chunk;
                    break;
                }
                case 1767135348:
                case 1950701684:
                case 2052348020: {
                    break;
                }
                case 1799506759: {
                    break;
                }
                case 1749635924: {
                    break;
                }
                case 1883789683: {
                    break;
                }
                case 1934642260: {
                    break;
                }
                case 1950960965: {
                    break;
                }
                default: {
                    PNGConverter.LOG.debug(String.format("Unknown chunk type %08X, skipping.", chunkType));
                    break;
                }
            }
            ptr += chunkLength;
            chunk.crc = readInt(imageData, ptr);
            ptr += 4;
        }
        PNGConverter.LOG.error("No IEND chunk found.");
        return null;
    }
    
    private static void makeCrcTable() {
        for (int n = 0; n < 256; ++n) {
            int c = n;
            for (int k = 0; k < 8; ++k) {
                if ((c & 0x1) != 0x0) {
                    c = (0xEDB88320 ^ c >>> 1);
                }
                else {
                    c >>>= 1;
                }
            }
            PNGConverter.CRC_TABLE[n] = c;
        }
    }
    
    private static int updateCrc(final byte[] buf, final int offset, final int len) {
        int c = -1;
        for (int end = offset + len, n = offset; n < end; ++n) {
            c = (PNGConverter.CRC_TABLE[(c ^ buf[n]) & 0xFF] ^ c >>> 8);
        }
        return c;
    }
    
    static int crc(final byte[] buf, final int offset, final int len) {
        return ~updateCrc(buf, offset, len);
    }
    
    static {
        LOG = LogFactory.getLog(PNGConverter.class);
        CRC_TABLE = new int[256];
        makeCrcTable();
    }
    
    private static class MultipleInputStream extends InputStream
    {
        List<InputStream> inputStreams;
        int currentStreamIdx;
        InputStream currentStream;
        
        private MultipleInputStream() {
            this.inputStreams = new ArrayList<InputStream>();
        }
        
        private boolean ensureStream() {
            if (this.currentStream == null) {
                if (this.currentStreamIdx >= this.inputStreams.size()) {
                    return false;
                }
                this.currentStream = this.inputStreams.get(this.currentStreamIdx++);
            }
            return true;
        }
        
        @Override
        public int read() throws IOException {
            if (!this.ensureStream()) {
                return -1;
            }
            final int ret = this.currentStream.read();
            if (ret == -1) {
                this.currentStream = null;
                return this.read();
            }
            return ret;
        }
        
        @Override
        public int available() throws IOException {
            if (!this.ensureStream()) {
                return 0;
            }
            return 1;
        }
        
        @Override
        public int read(final byte[] b, final int off, final int len) throws IOException {
            if (!this.ensureStream()) {
                return -1;
            }
            final int ret = this.currentStream.read(b, off, len);
            if (ret == -1) {
                this.currentStream = null;
                return this.read(b, off, len);
            }
            return ret;
        }
    }
    
    static final class Chunk
    {
        byte[] bytes;
        int chunkType;
        int crc;
        int start;
        int length;
        
        byte[] getData() {
            return Arrays.copyOfRange(this.bytes, this.start, this.start + this.length);
        }
    }
    
    static final class PNGConverterState
    {
        List<Chunk> IDATs;
        Chunk IHDR;
        Chunk PLTE;
        Chunk iCCP;
        Chunk tRNS;
        Chunk sRGB;
        Chunk gAMA;
        Chunk cHRM;
        int width;
        int height;
        int bitsPerComponent;
        
        PNGConverterState() {
            this.IDATs = new ArrayList<Chunk>();
        }
    }
}
