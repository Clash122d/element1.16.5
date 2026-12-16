// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio;

import java.util.List;
import javax.imageio.metadata.IIOMetadata;
import java.util.Arrays;
import java.util.Map;
import java.util.ArrayList;
import java.util.Iterator;
import java.awt.image.ComponentSampleModel;
import java.awt.image.SampleModel;
import java.awt.image.BandedSampleModel;
import java.awt.color.ColorSpace;
import java.awt.image.ColorModel;
import org.w3c.dom.Node;
import javax.imageio.metadata.IIOMetadataNode;
import com.twelvemonkeys.lang.Validate;
import java.util.Collection;
import java.util.Calendar;
import java.awt.image.IndexColorModel;
import javax.imageio.ImageTypeSpecifier;

public class StandardImageMetadataSupport extends AbstractMetadata
{
    private final ImageTypeSpecifier type;
    protected final ColorSpaceType colorSpaceType;
    protected final boolean blackIsZero;
    private final IndexColorModel palette;
    protected final String compressionName;
    protected final boolean compressionLossless;
    protected final PlanarConfiguration planarConfiguration;
    private final int[] bitsPerSample;
    private final int[] significantBits;
    private final int[] sampleMSB;
    protected final Double pixelAspectRatio;
    protected final ImageOrientation orientation;
    protected final String formatVersion;
    protected final SubimageInterpretation subimageInterpretation;
    private final Calendar documentCreationTime;
    private final Collection<TextEntry> textEntries;
    
    protected StandardImageMetadataSupport(final Builder builder) {
        Validate.notNull(builder, "builder");
        this.type = builder.type;
        this.colorSpaceType = builder.colorSpaceType;
        this.blackIsZero = builder.blackIsZero;
        this.palette = builder.palette;
        this.compressionName = builder.compressionName;
        this.compressionLossless = builder.compressionLossless;
        this.planarConfiguration = builder.planarConfiguration;
        this.bitsPerSample = builder.bitsPerSample;
        this.significantBits = builder.significantBits;
        this.sampleMSB = builder.sampleMSB;
        this.orientation = builder.orientation;
        this.pixelAspectRatio = builder.pixelAspectRatio;
        this.formatVersion = builder.formatVersion;
        this.documentCreationTime = builder.documentCreationTime;
        this.subimageInterpretation = builder.subimageInterpretation;
        this.textEntries = builder.textEntries;
    }
    
    public static Builder builder(final ImageTypeSpecifier imageTypeSpecifier) {
        return new Builder(imageTypeSpecifier);
    }
    
    @Override
    protected IIOMetadataNode getStandardChromaNode() {
        final IIOMetadataNode iioMetadataNode = new IIOMetadataNode("Chroma");
        final ColorModel colorModel = (this.colorSpaceType != null) ? null : this.type.getColorModel();
        final ColorSpaceType colorSpaceType = (this.colorSpaceType != null) ? this.colorSpaceType : colorSpaceType(colorModel.getColorSpace());
        final int i = (this.colorSpaceType != null) ? this.colorSpaceType.numChannels : colorModel.getNumComponents();
        final IIOMetadataNode newChild = new IIOMetadataNode("ColorSpaceType");
        iioMetadataNode.appendChild(newChild);
        newChild.setAttribute("name", colorSpaceType.toString());
        final IIOMetadataNode newChild2 = new IIOMetadataNode("NumChannels");
        newChild2.setAttribute("value", String.valueOf(i));
        iioMetadataNode.appendChild(newChild2);
        final IIOMetadataNode newChild3 = new IIOMetadataNode("BlackIsZero");
        newChild3.setAttribute("value", booleanString(this.blackIsZero));
        iioMetadataNode.appendChild(newChild3);
        if (colorModel instanceof IndexColorModel || this.palette != null) {
            final IndexColorModel indexColorModel = (IndexColorModel)((this.palette != null) ? this.palette : colorModel);
            final IIOMetadataNode newChild4 = new IIOMetadataNode("Palette");
            iioMetadataNode.appendChild(newChild4);
            for (int j = 0; j < indexColorModel.getMapSize(); ++j) {
                final IIOMetadataNode newChild5 = new IIOMetadataNode("PaletteEntry");
                newChild4.appendChild(newChild5);
                newChild5.setAttribute("index", Integer.toString(j));
                newChild5.setAttribute("red", Integer.toString(indexColorModel.getRed(j)));
                newChild5.setAttribute("green", Integer.toString(indexColorModel.getGreen(j)));
                newChild5.setAttribute("blue", Integer.toString(indexColorModel.getBlue(j)));
                if (indexColorModel.getTransparency() == 3) {
                    newChild5.setAttribute("alpha", Integer.toString(indexColorModel.getAlpha(j)));
                }
            }
            if (indexColorModel.getTransparentPixel() != -1) {
                final IIOMetadataNode newChild6 = new IIOMetadataNode("BackgroundIndex");
                iioMetadataNode.appendChild(newChild6);
                newChild6.setAttribute("value", Integer.toString(indexColorModel.getTransparentPixel()));
            }
        }
        return iioMetadataNode;
    }
    
    private static ColorSpaceType colorSpaceType(final ColorSpace obj) {
        switch (obj.getType()) {
            case 0: {
                return ColorSpaceType.XYZ;
            }
            case 1: {
                return ColorSpaceType.Lab;
            }
            case 2: {
                return ColorSpaceType.Luv;
            }
            case 3: {
                return ColorSpaceType.YCbCr;
            }
            case 4: {
                return ColorSpaceType.Yxy;
            }
            case 5: {
                return ColorSpaceType.RGB;
            }
            case 6: {
                return ColorSpaceType.GRAY;
            }
            case 7: {
                return ColorSpaceType.HSV;
            }
            case 8: {
                return ColorSpaceType.HLS;
            }
            case 9: {
                return ColorSpaceType.CMYK;
            }
            case 11: {
                return ColorSpaceType.CMY;
            }
            default: {
                final int numComponents = obj.getNumComponents();
                if (numComponents == 1) {
                    return ColorSpaceType.GRAY;
                }
                if (numComponents < 16) {
                    return ColorSpaceType.valueOf("GENERIC_" + Integer.toHexString(numComponents) + "CLR");
                }
                throw new IllegalArgumentException("Unknown ColorSpace type: " + obj);
            }
        }
    }
    
    @Override
    protected IIOMetadataNode getStandardCompressionNode() {
        if (this.compressionName == null) {
            return null;
        }
        final IIOMetadataNode iioMetadataNode = new IIOMetadataNode("Compression");
        final IIOMetadataNode newChild = new IIOMetadataNode("CompressionTypeName");
        newChild.setAttribute("value", this.compressionName);
        iioMetadataNode.appendChild(newChild);
        final IIOMetadataNode newChild2 = new IIOMetadataNode("Lossless");
        newChild2.setAttribute("value", booleanString(this.compressionLossless));
        iioMetadataNode.appendChild(newChild2);
        return iioMetadataNode;
    }
    
    protected static String booleanString(final boolean b) {
        return b ? "TRUE" : "FALSE";
    }
    
    @Override
    protected IIOMetadataNode getStandardDataNode() {
        final IIOMetadataNode iioMetadataNode = new IIOMetadataNode("Data");
        final IIOMetadataNode newChild = new IIOMetadataNode("PlanarConfiguration");
        iioMetadataNode.appendChild(newChild);
        newChild.setAttribute("value", (this.planarConfiguration != null) ? this.planarConfiguration.toString() : ((this.type.getSampleModel() instanceof BandedSampleModel) ? "PlaneInterleaved" : "PixelInterleaved"));
        final String value = (this.colorSpaceType == null && this.type.getColorModel() instanceof IndexColorModel) ? "Index" : sampleFormat(this.type.getSampleModel());
        if (value != null) {
            final IIOMetadataNode newChild2 = new IIOMetadataNode("SampleFormat");
            newChild2.setAttribute("value", value);
            iioMetadataNode.appendChild(newChild2);
        }
        final int[] array = (this.bitsPerSample != null) ? this.bitsPerSample : this.type.getSampleModel().getSampleSize();
        final IIOMetadataNode newChild3 = new IIOMetadataNode("BitsPerSample");
        newChild3.setAttribute("value", createListValue(array.length, array));
        iioMetadataNode.appendChild(newChild3);
        if (this.significantBits != null) {
            final String listValue = createListValue(this.type.getNumBands(), this.significantBits);
            if (!listValue.equals(newChild3.getAttribute("value"))) {
                final IIOMetadataNode newChild4 = new IIOMetadataNode("SignificantBitsPerSample");
                newChild4.setAttribute("value", listValue);
                iioMetadataNode.appendChild(newChild4);
            }
        }
        if (this.sampleMSB != null) {
            final IIOMetadataNode newChild5 = new IIOMetadataNode("SampleMSB");
            newChild5.setAttribute("value", createListValue(this.type.getNumBands(), this.sampleMSB));
            iioMetadataNode.appendChild(newChild5);
        }
        return iioMetadataNode;
    }
    
    private static String createListValue(final int n, final int... array) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(array[i % array.length]);
        }
        return sb.toString();
    }
    
    private static String sampleFormat(final SampleModel sampleModel) {
        switch (sampleModel.getDataType()) {
            case 2:
            case 3: {
                if (sampleModel instanceof ComponentSampleModel) {
                    return "SignedIntegral";
                }
                return "UnsignedIntegral";
            }
            case 0:
            case 1: {
                return "UnsignedIntegral";
            }
            case 4:
            case 5: {
                return "Real";
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    protected IIOMetadataNode getStandardDimensionNode() {
        final IIOMetadataNode iioMetadataNode = new IIOMetadataNode("Dimension");
        if (this.pixelAspectRatio != null) {
            final IIOMetadataNode newChild = new IIOMetadataNode("PixelAspectRatio");
            newChild.setAttribute("value", String.valueOf(this.pixelAspectRatio));
            iioMetadataNode.appendChild(newChild);
        }
        final IIOMetadataNode newChild2 = new IIOMetadataNode("ImageOrientation");
        newChild2.setAttribute("value", this.orientation.toString());
        iioMetadataNode.appendChild(newChild2);
        return iioMetadataNode.hasChildNodes() ? iioMetadataNode : null;
    }
    
    @Override
    protected IIOMetadataNode getStandardDocumentNode() {
        final IIOMetadataNode iioMetadataNode = new IIOMetadataNode("Document");
        if (this.formatVersion != null) {
            final IIOMetadataNode newChild = new IIOMetadataNode("FormatVersion");
            iioMetadataNode.appendChild(newChild);
            newChild.setAttribute("value", this.formatVersion);
        }
        if (this.subimageInterpretation != null) {
            final IIOMetadataNode newChild2 = new IIOMetadataNode("SubimageInterpretation");
            iioMetadataNode.appendChild(newChild2);
            newChild2.setAttribute("value", this.subimageInterpretation.toString());
        }
        if (this.documentCreationTime != null) {
            final IIOMetadataNode newChild3 = new IIOMetadataNode("ImageCreationTime");
            iioMetadataNode.appendChild(newChild3);
            newChild3.setAttribute("year", String.valueOf(this.documentCreationTime.get(1)));
            newChild3.setAttribute("month", String.valueOf(this.documentCreationTime.get(2) + 1));
            newChild3.setAttribute("day", String.valueOf(this.documentCreationTime.get(5)));
            newChild3.setAttribute("hour", String.valueOf(this.documentCreationTime.get(11)));
            newChild3.setAttribute("minute", String.valueOf(this.documentCreationTime.get(12)));
            newChild3.setAttribute("second", String.valueOf(this.documentCreationTime.get(13)));
        }
        return iioMetadataNode.hasChildNodes() ? iioMetadataNode : null;
    }
    
    @Override
    protected IIOMetadataNode getStandardTextNode() {
        if (this.textEntries.isEmpty()) {
            return null;
        }
        final IIOMetadataNode iioMetadataNode = new IIOMetadataNode("Text");
        for (final TextEntry textEntry : this.textEntries) {
            final IIOMetadataNode newChild = new IIOMetadataNode("TextEntry");
            iioMetadataNode.appendChild(newChild);
            if (textEntry.keyword != null) {
                newChild.setAttribute("keyword", textEntry.keyword);
            }
            newChild.setAttribute("value", textEntry.value);
            if (textEntry.language != null) {
                newChild.setAttribute("language", textEntry.language);
            }
            if (textEntry.encoding != null) {
                newChild.setAttribute("encoding", textEntry.encoding);
            }
            if (textEntry.compression != null) {
                newChild.setAttribute("compression", textEntry.compression);
            }
        }
        return iioMetadataNode;
    }
    
    @Override
    protected IIOMetadataNode getStandardTransparencyNode() {
        final IIOMetadataNode iioMetadataNode = new IIOMetadataNode("Transparency");
        final ColorModel colorModel = this.type.getColorModel();
        final IIOMetadataNode newChild = new IIOMetadataNode("Alpha");
        iioMetadataNode.appendChild(newChild);
        newChild.setAttribute("value", colorModel.hasAlpha() ? (colorModel.isAlphaPremultiplied() ? "premultiplied" : "nonpremultiplied") : "none");
        if (colorModel instanceof IndexColorModel) {
            final IndexColorModel indexColorModel = (IndexColorModel)colorModel;
            if (indexColorModel.getTransparentPixel() != -1) {
                final IIOMetadataNode newChild2 = new IIOMetadataNode("TransparentIndex");
                iioMetadataNode.appendChild(newChild2);
                newChild2.setAttribute("value", Integer.toString(indexColorModel.getTransparentPixel()));
            }
        }
        return iioMetadataNode;
    }
    
    public static class Builder
    {
        private final ImageTypeSpecifier type;
        private ColorSpaceType colorSpaceType;
        private boolean blackIsZero;
        private IndexColorModel palette;
        private String compressionName;
        private boolean compressionLossless;
        private PlanarConfiguration planarConfiguration;
        public int[] bitsPerSample;
        private int[] significantBits;
        private int[] sampleMSB;
        private Double pixelAspectRatio;
        private ImageOrientation orientation;
        private String formatVersion;
        private SubimageInterpretation subimageInterpretation;
        private Calendar documentCreationTime;
        private final Collection<TextEntry> textEntries;
        
        protected Builder(final ImageTypeSpecifier imageTypeSpecifier) {
            this.blackIsZero = true;
            this.compressionLossless = true;
            this.orientation = ImageOrientation.Normal;
            this.textEntries = new ArrayList<TextEntry>();
            this.type = Validate.notNull(imageTypeSpecifier, "type");
        }
        
        public Builder withColorSpaceType(final ColorSpaceType colorSpaceType) {
            this.colorSpaceType = colorSpaceType;
            return this;
        }
        
        public Builder withBlackIsZero(final boolean blackIsZero) {
            this.blackIsZero = blackIsZero;
            return this;
        }
        
        public Builder withPalette(final IndexColorModel palette) {
            this.palette = palette;
            return this;
        }
        
        public Builder withCompressionTypeName(final String s) {
            this.compressionName = (Validate.notNull(s, "compressionName").equalsIgnoreCase("none") ? null : s);
            return this;
        }
        
        public Builder withCompressionLossless(final boolean b) {
            this.compressionLossless = Validate.isTrue(b || this.compressionName != null, b, "Lossy compression requires compression name");
            return this;
        }
        
        public Builder withPlanarConfiguration(final PlanarConfiguration planarConfiguration) {
            this.planarConfiguration = planarConfiguration;
            return this;
        }
        
        public Builder withBitsPerSample(final int... bitsPerSample) {
            this.bitsPerSample = bitsPerSample;
            return this;
        }
        
        public Builder withSignificantBitsPerSample(final int... array) {
            this.significantBits = Validate.isTrue(array.length == 1 || array.length == this.type.getNumBands(), array, String.format("single value or %d values expected", this.type.getNumBands()));
            return this;
        }
        
        public Builder withSampleMSB(final int... array) {
            this.sampleMSB = Validate.isTrue(array.length == 1 || array.length == this.type.getNumBands(), array, String.format("single value or %d values expected", this.type.getNumBands()));
            return this;
        }
        
        public Builder withPixelAspectRatio(final Double pixelAspectRatio) {
            this.pixelAspectRatio = pixelAspectRatio;
            return this;
        }
        
        public Builder withOrientation(final ImageOrientation imageOrientation) {
            this.orientation = Validate.notNull(imageOrientation, "orientation");
            return this;
        }
        
        public Builder withFormatVersion(final String s) {
            this.formatVersion = Validate.notNull(s, "formatVersion");
            return this;
        }
        
        public Builder withSubimageInterpretation(final SubimageInterpretation subimageInterpretation) {
            this.subimageInterpretation = subimageInterpretation;
            return this;
        }
        
        public Builder withDocumentCreationTime(final Calendar documentCreationTime) {
            this.documentCreationTime = documentCreationTime;
            return this;
        }
        
        public Builder withTextEntries(final Map<String, String> map) {
            return this.withTextEntries(this.toTextEntries(Validate.notNull(map, "entries").entrySet()));
        }
        
        private Collection<TextEntry> toTextEntries(final Collection<Map.Entry<String, String>> collection) {
            final TextEntry[] a = new TextEntry[collection.size()];
            int n = 0;
            for (final Map.Entry entry : collection) {
                a[n++] = new TextEntry((String)entry.getKey(), (String)entry.getValue());
            }
            return Arrays.asList(a);
        }
        
        public Builder withTextEntries(final Collection<TextEntry> collection) {
            this.textEntries.addAll(Validate.notNull(collection, "entries"));
            return this;
        }
        
        public Builder withTextEntry(final String s, final String s2) {
            if (s2 != null && !s2.isEmpty()) {
                this.textEntries.add(new TextEntry(Validate.notNull(s, "keyword"), s2));
            }
            return this;
        }
        
        public IIOMetadata build() {
            return new StandardImageMetadataSupport(this);
        }
    }
    
    protected enum ColorSpaceType
    {
        XYZ(3), 
        Lab(3), 
        Luv(3), 
        YCbCr(3), 
        Yxy(3), 
        YCCK(4), 
        PhotoYCC(3), 
        RGB(3), 
        GRAY(1), 
        HSV(3), 
        HLS(3), 
        CMYK(3), 
        CMY(3), 
        GENERIC_2CLR(2, "2CLR"), 
        GENERIC_3CLR(3, "3CLR"), 
        GENERIC_4CLR(4, "4CLR"), 
        GENERIC_5CLR(5, "5CLR"), 
        GENERIC_6CLR(6, "6CLR"), 
        GENERIC_7CLR(7, "7CLR"), 
        GENERIC_8CLR(8, "8CLR"), 
        GENERIC_9CLR(9, "9CLR"), 
        GENERIC_ACLR(10, "ACLR"), 
        GENERIC_BCLR(11, "BCLR"), 
        GENERIC_CCLR(12, "CCLR"), 
        GENERIC_DCLR(13, "DCLR"), 
        GENERIC_ECLR(14, "ECLR"), 
        GENERIC_FCLR(15, "FCLR");
        
        final int numChannels;
        private final String nameOverride;
        
        private ColorSpaceType(final int n2) {
            this(n2, null);
        }
        
        private ColorSpaceType(final int numChannels, final String nameOverride) {
            this.numChannels = numChannels;
            this.nameOverride = nameOverride;
        }
        
        @Override
        public String toString() {
            return (this.nameOverride != null) ? this.nameOverride : super.toString();
        }
    }
    
    protected enum PlanarConfiguration
    {
        PixelInterleaved, 
        PlaneInterleaved, 
        LineInterleaved, 
        TileInterleaved;
    }
    
    protected enum ImageOrientation
    {
        Normal, 
        Rotate90, 
        Rotate180, 
        Rotate270, 
        FlipH, 
        FlipV, 
        FlipHRotate90, 
        FlipVRotate90;
    }
    
    protected enum SubimageInterpretation
    {
        Standalone, 
        SinglePage, 
        FullResolution, 
        ReducedResolution, 
        PyramidLayer, 
        Preview, 
        VolumeSlice, 
        ObjectView, 
        Panorama, 
        AnimationFrame, 
        TransparencyMask, 
        CompositingLayer, 
        SpectralSlice, 
        Unknown;
    }
    
    protected static final class TextEntry
    {
        static final List<String> COMPRESSIONS;
        final String keyword;
        final String value;
        final String language;
        final String encoding;
        final String compression;
        
        public TextEntry(final String s, final String s2) {
            this(s, s2, null, null, null);
        }
        
        public TextEntry(final String keyword, final String s, final String language, final String encoding, final String s2) {
            this.keyword = keyword;
            this.value = Validate.notNull(s, "value");
            this.language = language;
            this.encoding = encoding;
            this.compression = Validate.isTrue(s2 == null || TextEntry.COMPRESSIONS.contains(s2), s2, String.format("Unknown compression: %s (expected: %s)", s2, TextEntry.COMPRESSIONS));
        }
        
        static {
            COMPRESSIONS = Arrays.asList("none", "lzw", "zip", "bzip", "other");
        }
    }
}
