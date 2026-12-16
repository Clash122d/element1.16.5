// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.util.zip.InflaterInputStream;
import java.util.zip.Inflater;
import java.awt.image.IndexColorModel;
import java.awt.color.ICC_ColorSpace;
import java.awt.image.ComponentColorModel;
import java.awt.color.ColorSpace;
import java.util.Enumeration;
import java.io.SequenceInputStream;
import java.util.Collection;
import java.util.Collections;
import org.apache.xmlgraphics.image.loader.ImageInfo;
import java.io.IOException;
import java.io.ByteArrayInputStream;
import org.apache.xmlgraphics.image.codec.png.PNGChunk;
import org.apache.xmlgraphics.image.loader.ImageException;
import org.apache.xmlgraphics.image.codec.util.PropertyUtil;
import java.io.DataInputStream;
import java.io.BufferedInputStream;
import java.util.ArrayList;
import java.io.InputStream;
import java.util.List;
import java.awt.color.ICC_Profile;
import java.awt.image.ColorModel;

class PNGFile implements PNGConstants
{
    private ColorModel colorModel;
    private ICC_Profile iccProfile;
    private int sRGBRenderingIntent;
    private int bitDepth;
    private int colorType;
    private boolean isTransparent;
    private int grayTransparentAlpha;
    private int redTransparentAlpha;
    private int greenTransparentAlpha;
    private int blueTransparentAlpha;
    private List<InputStream> streamVec;
    private int paletteEntries;
    private byte[] redPalette;
    private byte[] greenPalette;
    private byte[] bluePalette;
    private byte[] alphaPalette;
    private boolean hasPalette;
    private boolean hasAlphaPalette;
    
    public PNGFile(InputStream stream, final String uri) throws IOException, ImageException {
        this.sRGBRenderingIntent = -1;
        this.streamVec = new ArrayList<InputStream>();
        if (!stream.markSupported()) {
            stream = new BufferedInputStream(stream);
        }
        final DataInputStream distream = new DataInputStream(stream);
        final long magic = distream.readLong();
        if (magic != -8552249625308161526L) {
            final String msg = PropertyUtil.getString("PNGImageDecoder0");
            throw new ImageException(msg);
        }
        Label_0077: {
            break Label_0077;
            try {
                while (true) {
                    final String chunkType = PNGChunk.getChunkType(distream);
                    if (chunkType.equals(PNGChunk.ChunkType.IHDR.name())) {
                        final PNGChunk chunk = PNGChunk.readChunk(distream);
                        this.parse_IHDR_chunk(chunk);
                    }
                    else if (chunkType.equals(PNGChunk.ChunkType.PLTE.name())) {
                        final PNGChunk chunk = PNGChunk.readChunk(distream);
                        this.parse_PLTE_chunk(chunk);
                    }
                    else if (chunkType.equals(PNGChunk.ChunkType.IDAT.name())) {
                        final PNGChunk chunk = PNGChunk.readChunk(distream);
                        this.streamVec.add(new ByteArrayInputStream(chunk.getData()));
                    }
                    else {
                        if (chunkType.equals(PNGChunk.ChunkType.IEND.name())) {
                            PNGChunk.skipChunk(distream);
                            break;
                        }
                        if (chunkType.equals(PNGChunk.ChunkType.tRNS.name())) {
                            final PNGChunk chunk = PNGChunk.readChunk(distream);
                            this.parse_tRNS_chunk(chunk);
                        }
                        else if (chunkType.equals(PNGChunk.ChunkType.iCCP.name())) {
                            final PNGChunk chunk = PNGChunk.readChunk(distream);
                            this.parse_iCCP_chunk(chunk);
                        }
                        else if (chunkType.equals(PNGChunk.ChunkType.sRGB.name())) {
                            final PNGChunk chunk = PNGChunk.readChunk(distream);
                            this.parse_sRGB_chunk(chunk);
                        }
                        else {
                            if (Character.isUpperCase(chunkType.charAt(0))) {
                                throw new ImageException("PNG unknown critical chunk: " + chunkType);
                            }
                            PNGChunk.skipChunk(distream);
                        }
                    }
                }
            }
            catch (final Exception e) {
                final String msg2 = PropertyUtil.getString("PNGImageDecoder2");
                throw new RuntimeException(msg2 + " " + uri, e);
            }
        }
    }
    
    public ImageRawPNG getImageRawPNG(final ImageInfo info) throws ImageException {
        final InputStream seqStream = new SequenceInputStream(Collections.enumeration(this.streamVec));
        ColorSpace rgbCS = null;
        switch (this.colorType) {
            case 0: {
                if (this.hasPalette) {
                    throw new ImageException("Corrupt PNG: color palette is not allowed!");
                }
                this.colorModel = new ComponentColorModel(ColorSpace.getInstance(1003), false, false, 1, 0);
                break;
            }
            case 2: {
                if (this.iccProfile != null) {
                    rgbCS = new ICC_ColorSpace(this.iccProfile);
                }
                else if (this.sRGBRenderingIntent != -1) {
                    rgbCS = ColorSpace.getInstance(1000);
                }
                else {
                    rgbCS = ColorSpace.getInstance(1004);
                }
                this.colorModel = new ComponentColorModel(rgbCS, false, false, 1, 0);
                break;
            }
            case 3: {
                if (this.hasAlphaPalette) {
                    this.colorModel = new IndexColorModel(this.bitDepth, this.paletteEntries, this.redPalette, this.greenPalette, this.bluePalette, this.alphaPalette);
                    break;
                }
                this.colorModel = new IndexColorModel(this.bitDepth, this.paletteEntries, this.redPalette, this.greenPalette, this.bluePalette);
                break;
            }
            case 4: {
                if (this.hasPalette) {
                    throw new ImageException("Corrupt PNG: color palette is not allowed!");
                }
                this.colorModel = new ComponentColorModel(ColorSpace.getInstance(1003), true, false, 3, 0);
                break;
            }
            case 6: {
                if (this.iccProfile != null) {
                    rgbCS = new ICC_ColorSpace(this.iccProfile);
                }
                else if (this.sRGBRenderingIntent != -1) {
                    rgbCS = ColorSpace.getInstance(1000);
                }
                else {
                    rgbCS = ColorSpace.getInstance(1004);
                }
                this.colorModel = new ComponentColorModel(rgbCS, true, false, 3, 0);
                break;
            }
            default: {
                throw new ImageException("Unsupported color type: " + this.colorType);
            }
        }
        final ImageRawPNG rawImage = new ImageRawPNG(info, seqStream, this.colorModel, this.bitDepth, this.iccProfile);
        if (this.isTransparent) {
            if (this.colorType == 0) {
                rawImage.setGrayTransparentAlpha(this.grayTransparentAlpha);
            }
            else if (this.colorType == 2) {
                rawImage.setRGBTransparentAlpha(this.redTransparentAlpha, this.greenTransparentAlpha, this.blueTransparentAlpha);
            }
            else if (this.colorType == 3) {
                rawImage.setTransparent();
            }
        }
        if (this.sRGBRenderingIntent != -1) {
            rawImage.setRenderingIntent(this.sRGBRenderingIntent);
        }
        return rawImage;
    }
    
    private void parse_IHDR_chunk(final PNGChunk chunk) {
        this.bitDepth = chunk.getInt1(8);
        this.colorType = chunk.getInt1(9);
        final int compressionMethod = chunk.getInt1(10);
        if (compressionMethod != 0) {
            throw new RuntimeException("Unsupported PNG compression method: " + compressionMethod);
        }
        final int filterMethod = chunk.getInt1(11);
        if (filterMethod != 0) {
            throw new RuntimeException("Unsupported PNG filter method: " + filterMethod);
        }
        final int interlaceMethod = chunk.getInt1(12);
        if (interlaceMethod != 0) {
            throw new RuntimeException("Unsupported PNG interlace method: " + interlaceMethod);
        }
    }
    
    private void parse_PLTE_chunk(final PNGChunk chunk) {
        this.paletteEntries = chunk.getLength() / 3;
        this.redPalette = new byte[this.paletteEntries];
        this.greenPalette = new byte[this.paletteEntries];
        this.bluePalette = new byte[this.paletteEntries];
        this.hasPalette = true;
        int pltIndex = 0;
        for (int i = 0; i < this.paletteEntries; ++i) {
            this.redPalette[i] = chunk.getByte(pltIndex++);
            this.greenPalette[i] = chunk.getByte(pltIndex++);
            this.bluePalette[i] = chunk.getByte(pltIndex++);
        }
    }
    
    private void parse_tRNS_chunk(final PNGChunk chunk) {
        if (this.colorType == 3) {
            final int entries = chunk.getLength();
            if (entries > this.paletteEntries) {
                final String msg = PropertyUtil.getString("PNGImageDecoder14");
                throw new RuntimeException(msg);
            }
            this.alphaPalette = new byte[this.paletteEntries];
            for (int i = 0; i < entries; ++i) {
                this.alphaPalette[i] = chunk.getByte(i);
            }
            for (int i = entries; i < this.paletteEntries; ++i) {
                this.alphaPalette[i] = -1;
            }
            this.hasAlphaPalette = true;
        }
        else if (this.colorType == 0) {
            this.grayTransparentAlpha = chunk.getInt2(0);
        }
        else if (this.colorType == 2) {
            this.redTransparentAlpha = chunk.getInt2(0);
            this.greenTransparentAlpha = chunk.getInt2(2);
            this.blueTransparentAlpha = chunk.getInt2(4);
        }
        else if (this.colorType == 4 || this.colorType == 6) {
            final String msg2 = PropertyUtil.getString("PNGImageDecoder15");
            throw new RuntimeException(msg2);
        }
        this.isTransparent = true;
    }
    
    private void parse_iCCP_chunk(final PNGChunk chunk) {
        final int length = chunk.getLength();
        int textIndex = 0;
        while (chunk.getByte(textIndex++) != 0) {}
        ++textIndex;
        final byte[] profile = new byte[length - textIndex];
        System.arraycopy(chunk.getData(), textIndex, profile, 0, length - textIndex);
        final ByteArrayInputStream bais = new ByteArrayInputStream(profile);
        final InflaterInputStream iis = new InflaterInputStream(bais, new Inflater());
        try {
            this.iccProfile = ICC_Profile.getInstance(iis);
        }
        catch (final IOException ex) {}
    }
    
    private void parse_sRGB_chunk(final PNGChunk chunk) {
        this.sRGBRenderingIntent = chunk.getByte(0);
    }
}
