// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp;

import com.twelvemonkeys.imageio.metadata.Directory;
import com.twelvemonkeys.imageio.metadata.xmp.XMPReader;
import javax.imageio.stream.ImageInputStream;
import com.twelvemonkeys.imageio.stream.SubImageInputStream;
import com.twelvemonkeys.imageio.metadata.tiff.TIFFReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.event.IIOReadProgressListener;
import javax.imageio.ImageReader;
import com.twelvemonkeys.imageio.util.ProgressListenerBase;
import com.twelvemonkeys.imageio.plugins.webp.vp8.VP8Frame;
import java.awt.image.ColorModel;
import java.awt.RenderingHints;
import java.awt.image.ColorConvertOp;
import java.awt.color.ICC_ColorSpace;
import java.awt.image.WritableRaster;
import com.twelvemonkeys.imageio.plugins.webp.lossless.VP8LDecoder;
import java.awt.Point;
import java.awt.image.Raster;
import com.twelvemonkeys.imageio.util.RasterUtils;
import java.awt.image.BufferedImage;
import javax.imageio.ImageReadParam;
import java.util.Iterator;
import java.awt.color.ColorSpace;
import com.twelvemonkeys.imageio.util.ImageTypeSpecifiers;
import com.twelvemonkeys.imageio.color.ColorSpaces;
import javax.imageio.ImageTypeSpecifier;
import java.nio.charset.StandardCharsets;
import com.twelvemonkeys.imageio.color.ColorProfiles;
import com.twelvemonkeys.imageio.util.IIOUtil;
import javax.imageio.IIOException;
import java.nio.ByteOrder;
import java.awt.Rectangle;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.spi.ImageReaderSpi;
import java.util.List;
import java.awt.color.ICC_Profile;
import com.twelvemonkeys.imageio.ImageReaderBase;

final class WebPImageReader extends ImageReaderBase
{
    static final boolean DEBUG;
    private LSBBitReader lsbBitReader;
    private long fileSize;
    private VP8xChunk header;
    private ICC_Profile containedICCP;
    private ICC_Profile iccProfile;
    private final List<AnimationFrame> frames;
    
    WebPImageReader(final ImageReaderSpi imageReaderSpi) {
        super(imageReaderSpi);
        this.frames = new ArrayList<AnimationFrame>();
    }
    
    @Override
    protected void resetMembers() {
        this.fileSize = -1L;
        this.header = null;
        this.containedICCP = null;
        this.iccProfile = null;
        this.lsbBitReader = null;
        this.frames.clear();
    }
    
    @Override
    public void setInput(final Object o, final boolean b, final boolean b2) {
        super.setInput(o, b, b2);
        if (this.imageInput != null) {
            this.lsbBitReader = new LSBBitReader(this.imageInput);
        }
    }
    
    private void readHeader(final int n) throws IOException {
        this.checkBounds(n);
        this.readHeader();
        if (this.header.containsANIM) {
            this.readFrame(n);
        }
    }
    
    private void readFrame(final int n) throws IOException {
        if (!this.header.containsANIM) {
            throw new IndexOutOfBoundsException("imageIndex >= 1 for non-animated WebP: " + n);
        }
        if (n < this.frames.size()) {
            return;
        }
        final RIFFChunk riffChunk = this.frames.isEmpty() ? this.header : ((RIFFChunk)this.frames.get(this.frames.size() - 1));
        this.imageInput.seek(riffChunk.offset + riffChunk.length);
        while (this.imageInput.getStreamPosition() < this.fileSize) {
            final int int1 = this.imageInput.readInt();
            final long unsignedInt = this.imageInput.readUnsignedInt();
            final long streamPosition = this.imageInput.getStreamPosition();
            if (WebPImageReader.DEBUG) {
                System.out.printf("chunk: '%s'\n", fourCC(int1));
                System.out.println("chunkStart: " + streamPosition);
                System.out.println("chunkLength: " + unsignedInt);
            }
            switch (int1) {
                case 1179471425: {
                    this.frames.add(new AnimationFrame(unsignedInt, streamPosition, new Rectangle(2 * (int)this.lsbBitReader.readBits(24), 2 * (int)this.lsbBitReader.readBits(24), 1 + (int)this.lsbBitReader.readBits(24), 1 + (int)this.lsbBitReader.readBits(24)), (int)this.lsbBitReader.readBits(24), this.imageInput.readUnsignedByte()));
                    break;
                }
            }
            if (n < this.frames.size()) {
                return;
            }
            this.imageInput.seek(streamPosition + unsignedInt + (unsignedInt & 0x1L));
        }
        throw new IndexOutOfBoundsException(String.format("imageIndex > %d: %d", this.frames.size(), n));
    }
    
    private void readHeader() throws IOException {
        if (this.header != null) {
            return;
        }
        this.imageInput.setByteOrder(ByteOrder.LITTLE_ENDIAN);
        this.imageInput.seek(0L);
        final int int1 = this.imageInput.readInt();
        if (int1 != 1179011410) {
            throw new IIOException(String.format("Not a WebP file, invalid 'RIFF' magic: '%s'", fourCC(int1)));
        }
        this.fileSize = 8L + this.imageInput.readUnsignedInt();
        final int int2 = this.imageInput.readInt();
        if (int2 != 1346520407) {
            throw new IIOException(String.format("Not a WebP file, invalid 'WEBP' magic: '%s'", fourCC(int2)));
        }
        final int int3 = this.imageInput.readInt();
        final long unsignedInt = this.imageInput.readUnsignedInt();
        this.header = new VP8xChunk(int3, unsignedInt, this.imageInput.getStreamPosition());
        switch (int3) {
            case 540561494: {
                final int bit = this.lsbBitReader.readBit();
                if (bit != 0) {
                    throw new IIOException("Unexpected WebP frame type, expected key frame (0): " + bit);
                }
                final int i = (int)this.lsbBitReader.readBits(3);
                final int bit2 = this.lsbBitReader.readBit();
                if (WebPImageReader.DEBUG) {
                    System.out.println("versionNumber: " + i);
                    System.out.println("showFrame: " + bit2);
                }
                this.lsbBitReader.readBits(19);
                this.imageInput.readUnsignedByte();
                this.imageInput.readUnsignedByte();
                this.imageInput.readUnsignedByte();
                this.header.width = (this.imageInput.readUnsignedShort() & 0x3FFF);
                this.header.height = (this.imageInput.readUnsignedShort() & 0x3FFF);
                break;
            }
            case 1278758998: {
                final byte byte1 = this.imageInput.readByte();
                if (byte1 != 47) {
                    throw new IIOException(String.format("Unexpected 'VP8L' signature, expected 0x0x%2x: 0x%2x", 47, byte1));
                }
                this.header.isLossless = true;
                this.header.width = 1 + (int)this.lsbBitReader.readBits(14);
                this.header.height = 1 + (int)this.lsbBitReader.readBits(14);
                this.header.containsALPH = (this.lsbBitReader.readBit() == 1);
                final int j = (int)this.lsbBitReader.readBits(3);
                if (j != 0) {
                    throw new IIOException(String.format("Unexpected 'VP8L' version, expected 0: %d", j));
                }
                break;
            }
            case 1480085590: {
                if (unsignedInt != 10L) {
                    throw new IIOException("Unexpected 'VP8X' chunk length, expected 10: " + unsignedInt);
                }
                final int bit3 = this.lsbBitReader.readBit();
                if (bit3 != 0) {
                    throw new IIOException(String.format("Unexpected 'VP8X' chunk reserved value, expected 0: %d", bit3));
                }
                this.header.containsANIM = (this.lsbBitReader.readBit() == 1);
                this.header.containsXMP_ = (this.lsbBitReader.readBit() == 1);
                this.header.containsEXIF = (this.lsbBitReader.readBit() == 1);
                this.header.containsALPH = (this.lsbBitReader.readBit() == 1);
                this.header.containsICCP = (this.lsbBitReader.readBit() == 1);
                final int k = (int)this.lsbBitReader.readBits(26);
                if (k != 0) {
                    throw new IIOException(String.format("Unexpected 'VP8X' chunk reserved value, expected 0: %d", k));
                }
                this.header.width = 1 + (int)this.lsbBitReader.readBits(24);
                this.header.height = 1 + (int)this.lsbBitReader.readBits(24);
                if (this.header.containsICCP) {
                    while (this.containedICCP == null && this.imageInput.getStreamPosition() < this.fileSize) {
                        final int int4 = this.imageInput.readInt();
                        final long unsignedInt2 = this.imageInput.readUnsignedInt();
                        final long streamPosition = this.imageInput.getStreamPosition();
                        if (int4 == 1346585417) {
                            this.containedICCP = ColorProfiles.readProfile(IIOUtil.createStreamAdapter(this.imageInput, unsignedInt2));
                            if (this.containedICCP.getColorSpaceType() == 5) {
                                this.iccProfile = this.containedICCP;
                            }
                            else {
                                this.processWarningOccurred("Encountered non-RGB ICC Profile, ignoring color profile, colors may appear incorrect");
                            }
                        }
                        else {
                            this.processWarningOccurred(String.format("Expected 'ICCP' chunk, '%s' chunk encountered", fourCC(int4)));
                        }
                        this.imageInput.seek(streamPosition + unsignedInt2 + (unsignedInt2 & 0x1L));
                    }
                    break;
                }
                break;
            }
            default: {
                throw new IIOException(String.format("Unknown WebP chunk: '%s'", fourCC(int3)));
            }
        }
        if (WebPImageReader.DEBUG) {
            System.out.println("file size: " + this.fileSize + " (stream length: " + this.imageInput.length() + ")");
            System.out.println("header: " + this.header);
        }
    }
    
    static String fourCC(final int n) {
        return new String(new byte[] { (byte)(n & 0xFF), (byte)((n & 0xFF00) >> 8), (byte)((n & 0xFF0000) >> 16), (byte)((n & 0xFF000000) >>> 24) }, StandardCharsets.US_ASCII);
    }
    
    @Override
    public int getNumImages(final boolean b) throws IOException {
        this.assertInput();
        this.readHeader();
        if (!this.header.containsANIM || !b) {
            return this.header.containsANIM ? -1 : 1;
        }
        if (this.isSeekForwardOnly()) {
            throw new IllegalStateException("Illegal combination of allowSearch with seekForwardOnly");
        }
        this.readAllFrames();
        return this.frames.size();
    }
    
    private void readAllFrames() throws IOException {
        try {
            this.readFrame(Integer.MAX_VALUE);
        }
        catch (final IndexOutOfBoundsException ex) {}
    }
    
    @Override
    public int getWidth(final int n) throws IOException {
        this.readHeader(n);
        return this.header.containsANIM ? this.frames.get(n).bounds.width : this.header.width;
    }
    
    @Override
    public int getHeight(final int n) throws IOException {
        this.readHeader(n);
        return this.header.containsANIM ? this.frames.get(n).bounds.height : this.header.height;
    }
    
    @Override
    public ImageTypeSpecifier getRawImageType(final int n) throws IOException {
        this.readHeader(n);
        if (this.iccProfile != null && !ColorProfiles.isCS_sRGB(this.iccProfile)) {
            return ImageTypeSpecifiers.createInterleaved(ColorSpaces.createColorSpace(this.iccProfile), this.header.containsALPH ? new int[] { 0, 1, 2, 3 } : new int[] { 0, 1, 2 }, 0, this.header.containsALPH, false);
        }
        return ImageTypeSpecifiers.createFromBufferedImageType(this.header.containsALPH ? 6 : 5);
    }
    
    @Override
    public Iterator<ImageTypeSpecifier> getImageTypes(final int n) throws IOException {
        final ImageTypeSpecifier rawImageType = this.getRawImageType(n);
        final ArrayList list = new ArrayList();
        if (rawImageType.getBufferedImageType() == 0) {
            list.add(ImageTypeSpecifiers.createFromBufferedImageType(this.header.containsALPH ? 6 : 5));
        }
        list.add(rawImageType);
        list.add(ImageTypeSpecifiers.createFromBufferedImageType(this.header.containsALPH ? 2 : 1));
        list.add(ImageTypeSpecifiers.createFromBufferedImageType(this.header.containsALPH ? 3 : 4));
        return list.iterator();
    }
    
    @Override
    public BufferedImage read(final int imageIndex, final ImageReadParam imageReadParam) throws IOException {
        final BufferedImage destination = ImageReaderBase.getDestination(imageReadParam, this.getImageTypes(imageIndex), this.getWidth(imageIndex), this.getHeight(imageIndex));
        this.processImageStarted(imageIndex);
        switch (this.header.fourCC) {
            case 540561494: {
                this.imageInput.seek(this.header.offset);
                this.readVP8(RasterUtils.asByteRaster(destination.getRaster()), imageReadParam);
                break;
            }
            case 1278758998: {
                this.imageInput.seek(this.header.offset);
                this.readVP8Lossless(RasterUtils.asByteRaster(destination.getRaster()), imageReadParam);
                break;
            }
            case 1480085590: {
                if (this.header.containsANIM) {
                    final AnimationFrame animationFrame = this.frames.get(imageIndex);
                    this.imageInput.seek(animationFrame.offset + 16L);
                    this.readVP8Extended(destination, imageReadParam, animationFrame.offset + animationFrame.length, animationFrame.bounds.width, animationFrame.bounds.height);
                    break;
                }
                this.imageInput.seek(this.header.offset + this.header.length);
                this.readVP8Extended(destination, imageReadParam, this.fileSize);
                break;
            }
            default: {
                throw new IIOException("Unknown first chunk for WebP: " + fourCC(this.header.fourCC));
            }
        }
        this.applyICCProfileIfNeeded(destination);
        if (this.abortRequested()) {
            this.processReadAborted();
        }
        else {
            this.processImageComplete();
        }
        return destination;
    }
    
    private void readVP8Extended(final BufferedImage bufferedImage, final ImageReadParam imageReadParam, final long n) throws IOException {
        this.readVP8Extended(bufferedImage, imageReadParam, n, this.header.width, this.header.height);
    }
    
    private void readVP8Extended(final BufferedImage bufferedImage, final ImageReadParam imageReadParam, final long n, final int n2, final int n3) throws IOException {
        boolean b = false;
        while (this.imageInput.getStreamPosition() < n) {
            final int int1 = this.imageInput.readInt();
            final long unsignedInt = this.imageInput.readUnsignedInt();
            final long streamPosition = this.imageInput.getStreamPosition();
            if (WebPImageReader.DEBUG) {
                System.out.printf("chunk: '%s'\n", fourCC(int1));
                System.out.println("chunkStart: " + streamPosition);
                System.out.println("chunkLength: " + unsignedInt);
            }
            switch (int1) {
                case 1213221953: {
                    b = true;
                    this.readAlpha(bufferedImage, imageReadParam, n2, n3);
                    break;
                }
                case 540561494: {
                    this.readVP8(RasterUtils.asByteRaster(bufferedImage.getRaster()).createWritableChild(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), 0, 0, new int[] { 0, 1, 2 }), imageReadParam);
                    if (this.header.containsALPH && !b) {
                        this.opaqueAlpha(bufferedImage.getAlphaRaster());
                        break;
                    }
                    break;
                }
                case 1278758998: {
                    this.readVP8Lossless(RasterUtils.asByteRaster(bufferedImage.getRaster()), imageReadParam, n2, n3);
                    break;
                }
                case 1179471425:
                case 1296649793: {
                    if (!this.header.containsANIM) {
                        this.processWarningOccurred("Ignoring unsupported chunk: " + fourCC(int1));
                        break;
                    }
                    break;
                }
                case 542133592:
                case 1179211845:
                case 1346585417: {
                    break;
                }
                default: {
                    this.processWarningOccurred("Ignoring unexpected chunk: " + fourCC(int1));
                    break;
                }
            }
            this.imageInput.seek(streamPosition + unsignedInt + (unsignedInt & 0x1L));
        }
    }
    
    private void readAlpha(final BufferedImage bufferedImage, final ImageReadParam imageReadParam, final int w, final int h) throws IOException {
        final int n = (int)this.lsbBitReader.readBits(2);
        final int i = (int)this.lsbBitReader.readBits(2);
        final int j = (int)this.lsbBitReader.readBits(2);
        final int k = (int)this.lsbBitReader.readBits(2);
        if (k != 0) {
            this.processWarningOccurred(String.format("Unexpected 'ALPH' chunk reserved value, expected 0: %d", k));
        }
        if (WebPImageReader.DEBUG) {
            System.out.println("preProcessing: " + j);
            System.out.println("filtering: " + i);
            System.out.println("compression: " + n);
        }
        final WritableRaster alphaRaster = bufferedImage.getAlphaRaster();
        switch (n) {
            case 0: {
                this.readUncompressedAlpha(alphaRaster);
                break;
            }
            case 1: {
                this.imageInput.seek(this.imageInput.getStreamPosition() - 5L);
                final WritableRaster interleavedRaster = Raster.createInterleavedRaster(0, w, h, 4, null);
                this.readVP8Lossless(interleavedRaster, null, w, h);
                final WritableRaster writableChild = interleavedRaster.createWritableChild(0, 0, interleavedRaster.getWidth(), interleavedRaster.getHeight(), 0, 0, new int[] { 1 });
                this.alphaFilter(writableChild, i);
                VP8LDecoder.copyIntoRasterWithParams(writableChild, alphaRaster, imageReadParam);
                break;
            }
            default: {
                this.processWarningOccurred("Unknown WebP alpha compression: " + n);
                this.opaqueAlpha(alphaRaster);
                break;
            }
        }
    }
    
    private void alphaFilter(final WritableRaster writableRaster, final int n) {
        if (n != 0) {
            for (int i = 0; i < writableRaster.getHeight(); ++i) {
                for (int j = 0; j < writableRaster.getWidth(); ++j) {
                    writableRaster.setSample(j, i, 0, writableRaster.getSample(j, i, 0) + this.getPredictorAlpha(writableRaster, n, i, j) % 256);
                }
            }
        }
    }
    
    private int getPredictorAlpha(final WritableRaster writableRaster, final int i, final int n, final int n2) {
        switch (i) {
            case 0: {
                return 0;
            }
            case 1: {
                if (n2 == 0) {
                    return (n == 0) ? 0 : writableRaster.getSample(0, n - 1, 0);
                }
                return writableRaster.getSample(n2 - 1, n, 0);
            }
            case 2: {
                if (n == 0) {
                    return (n2 == 0) ? 0 : writableRaster.getSample(n2 - 1, 0, 0);
                }
                return writableRaster.getSample(n2, n - 1, 0);
            }
            case 3: {
                if (n2 == 0) {
                    return (n == 0) ? 0 : writableRaster.getSample(0, n - 1, 0);
                }
                if (n == 0) {
                    return writableRaster.getSample(n2 - 1, 0, 0);
                }
                return Math.max(0, Math.min(writableRaster.getSample(n2 - 1, n, 0) + writableRaster.getSample(n2, n - 1, 0) - writableRaster.getSample(n2 - 1, n - 1, 0), 255));
            }
            default: {
                this.processWarningOccurred("Unknown WebP alpha filtering: " + i);
                return 0;
            }
        }
    }
    
    private void applyICCProfileIfNeeded(final BufferedImage bufferedImage) {
        if (this.iccProfile != null) {
            final ColorModel colorModel = bufferedImage.getColorModel();
            final ICC_Profile profile = ((ICC_ColorSpace)colorModel.getColorSpace()).getProfile();
            if (!this.iccProfile.equals(profile)) {
                if (WebPImageReader.DEBUG) {
                    System.err.println("Converting from " + this.iccProfile + " to " + (ColorProfiles.isCS_sRGB(profile) ? "sRGB" : profile));
                }
                final WritableRaster writableRaster = colorModel.hasAlpha() ? bufferedImage.getRaster().createWritableChild(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), 0, 0, new int[] { 0, 1, 2 }) : bufferedImage.getRaster();
                new ColorConvertOp(new ICC_Profile[] { this.iccProfile, profile }, null).filter(writableRaster, writableRaster);
            }
        }
    }
    
    private void opaqueAlpha(final WritableRaster writableRaster) {
        final int height = writableRaster.getHeight();
        final int width = writableRaster.getWidth();
        for (int i = 0; i < height; ++i) {
            for (int j = 0; j < width; ++j) {
                writableRaster.setSample(j, i, 0, 255);
            }
        }
    }
    
    private void readUncompressedAlpha(final WritableRaster writableRaster) throws IOException {
        this.processWarningOccurred("Uncompressed WebP alpha not implemented");
        this.opaqueAlpha(writableRaster);
    }
    
    private void readVP8Lossless(final WritableRaster writableRaster, final ImageReadParam imageReadParam) throws IOException {
        this.readVP8Lossless(writableRaster, imageReadParam, this.header.width, this.header.height);
    }
    
    private void readVP8Lossless(final WritableRaster writableRaster, final ImageReadParam imageReadParam, final int n, final int n2) throws IOException {
        new VP8LDecoder(this.imageInput, WebPImageReader.DEBUG).readVP8Lossless(writableRaster, true, imageReadParam, n, n2);
    }
    
    private void readVP8(final WritableRaster writableRaster, final ImageReadParam imageReadParam) throws IOException {
        final VP8Frame vp8Frame = new VP8Frame(this.imageInput, WebPImageReader.DEBUG);
        vp8Frame.setProgressListener(new ProgressListenerBase() {
            @Override
            public void imageProgress(final ImageReader imageReader, final float n) {
                ImageReader.this.processImageProgress(n);
            }
        });
        if (!vp8Frame.decode(writableRaster, imageReadParam)) {
            this.processWarningOccurred("Nothing to decode");
        }
    }
    
    @Override
    public IIOMetadata getImageMetadata(final int n) throws IOException {
        return new WebPImageMetadata(this.getRawImageType(n), this.header);
    }
    
    private void readMeta() throws IOException {
        if (this.header.containsEXIF || this.header.containsXMP_) {
            this.imageInput.seek(this.header.offset + this.header.length);
            while (this.imageInput.getStreamPosition() < this.fileSize) {
                final int int1 = this.imageInput.readInt();
                final long unsignedInt = this.imageInput.readUnsignedInt();
                final long streamPosition = this.imageInput.getStreamPosition();
                switch (int1) {
                    case 1179211845: {
                        int n = 0;
                        final byte[] array = new byte[6];
                        this.imageInput.readFully(array);
                        if (array[0] == 69 && array[1] == 120 && array[2] == 105 && array[3] == 102 && array[4] == 0 && array[5] == 0) {
                            n = 6;
                        }
                        else {
                            this.imageInput.seek(streamPosition);
                        }
                        final Directory read = new TIFFReader().read(new SubImageInputStream(this.imageInput, unsignedInt - n));
                        if (WebPImageReader.DEBUG) {
                            System.out.println("exif: " + read);
                            break;
                        }
                        break;
                    }
                    case 542133592: {
                        final Directory read2 = new XMPReader().read(new SubImageInputStream(this.imageInput, unsignedInt));
                        if (WebPImageReader.DEBUG) {
                            System.out.println("xmp: " + read2);
                            break;
                        }
                        break;
                    }
                }
                this.imageInput.seek(streamPosition + unsignedInt + (unsignedInt & 0x1L));
            }
        }
    }
    
    static {
        DEBUG = "true".equalsIgnoreCase(System.getProperty("com.twelvemonkeys.imageio.plugins.webp.debug"));
    }
}
