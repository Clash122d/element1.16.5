// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.tiff;

import java.lang.reflect.Array;
import com.twelvemonkeys.lang.Validate;
import com.twelvemonkeys.imageio.metadata.Entry;
import com.twelvemonkeys.imageio.metadata.AbstractEntry;

public final class TIFFEntry extends AbstractEntry
{
    private final short type;
    
    public TIFFEntry(final int n, final Object o) {
        this(n, guessType(o), o);
    }
    
    public TIFFEntry(final int i, final short n, final Object o) {
        super(i, o);
        if (n < 1 || n >= TIFF.TYPE_NAMES.length) {
            throw new IllegalArgumentException(String.format("Illegal TIFF type: %s", n));
        }
        this.type = n;
    }
    
    public short getType() {
        return this.type;
    }
    
    @Override
    public String getFieldName() {
        switch ((int)this.getIdentifier()) {
            case 34665: {
                return "EXIF";
            }
            case 40965: {
                return "Interoperability";
            }
            case 34853: {
                return "GPS";
            }
            case 700: {
                return "XMP";
            }
            case 33723: {
                return "IPTC";
            }
            case 34377: {
                return "Adobe";
            }
            case 37724: {
                return "ImageSourceData";
            }
            case 34675: {
                return "ICCProfile";
            }
            case 256: {
                return "ImageWidth";
            }
            case 257: {
                return "ImageHeight";
            }
            case 258: {
                return "BitsPerSample";
            }
            case 259: {
                return "Compression";
            }
            case 262: {
                return "PhotometricInterpretation";
            }
            case 266: {
                return "FillOrder";
            }
            case 269: {
                return "DocumentName";
            }
            case 270: {
                return "ImageDescription";
            }
            case 271: {
                return "Make";
            }
            case 272: {
                return "Model";
            }
            case 273: {
                return "StripOffsets";
            }
            case 274: {
                return "Orientation";
            }
            case 277: {
                return "SamplesPerPixel";
            }
            case 278: {
                return "RowsPerStrip";
            }
            case 279: {
                return "StripByteCounts";
            }
            case 282: {
                return "XResolution";
            }
            case 283: {
                return "YResolution";
            }
            case 284: {
                return "PlanarConfiguration";
            }
            case 296: {
                return "ResolutionUnit";
            }
            case 285: {
                return "PageName";
            }
            case 297: {
                return "PageNumber";
            }
            case 305: {
                return "Software";
            }
            case 306: {
                return "DateTime";
            }
            case 315: {
                return "Artist";
            }
            case 316: {
                return "HostComputer";
            }
            case 317: {
                return "Predictor";
            }
            case 322: {
                return "TileWidth";
            }
            case 323: {
                return "TileHeight";
            }
            case 324: {
                return "TileOffsets";
            }
            case 325: {
                return "TileByteCounts";
            }
            case 33432: {
                return "Copyright";
            }
            case 529: {
                return "YCbCrCoefficients";
            }
            case 530: {
                return "YCbCrSubSampling";
            }
            case 531: {
                return "YCbCrPositioning";
            }
            case 532: {
                return "ReferenceBlackWhite";
            }
            case 320: {
                return "ColorMap";
            }
            case 332: {
                return "InkSet";
            }
            case 333: {
                return "InkNames";
            }
            case 338: {
                return "ExtraSamples";
            }
            case 339: {
                return "SampleFormat";
            }
            case 347: {
                return "JPEGTables";
            }
            case 513: {
                return "JPEGInterchangeFormat";
            }
            case 514: {
                return "JPEGInterchangeFormatLength";
            }
            case 330: {
                return "SubIFD";
            }
            case 254: {
                return "SubfileType";
            }
            case 33434: {
                return "ExposureTime";
            }
            case 33437: {
                return "FNUmber";
            }
            case 34850: {
                return "ExposureProgram";
            }
            case 34855: {
                return "ISOSpeedRatings";
            }
            case 37377: {
                return "ShutterSpeedValue";
            }
            case 37378: {
                return "ApertureValue";
            }
            case 37379: {
                return "BrightnessValue";
            }
            case 37380: {
                return "ExposureBiasValue";
            }
            case 37381: {
                return "MaxApertureValue";
            }
            case 37382: {
                return "SubjectDistance";
            }
            case 37383: {
                return "MeteringMode";
            }
            case 37384: {
                return "LightSource";
            }
            case 37385: {
                return "Flash";
            }
            case 37386: {
                return "FocalLength";
            }
            case 41495: {
                return "SensingMethod";
            }
            case 41728: {
                return "FileSource";
            }
            case 41729: {
                return "SceneType";
            }
            case 41730: {
                return "CFAPattern";
            }
            case 41985: {
                return "CustomRendered";
            }
            case 41986: {
                return "ExposureMode";
            }
            case 41987: {
                return "WhiteBalance";
            }
            case 41988: {
                return "DigitalZoomRatio";
            }
            case 41989: {
                return "FocalLengthIn35mmFilm";
            }
            case 41990: {
                return "SceneCaptureType";
            }
            case 41991: {
                return "GainControl";
            }
            case 41992: {
                return "Contrast";
            }
            case 41993: {
                return "Saturation";
            }
            case 41994: {
                return "Sharpness";
            }
            case 42016: {
                return "ImageUniqueID";
            }
            case 40960: {
                return "FlashpixVersion";
            }
            case 36864: {
                return "ExifVersion";
            }
            case 36867: {
                return "DateTimeOriginal";
            }
            case 36868: {
                return "DateTimeDigitized";
            }
            case 37393: {
                return "ImageNumber";
            }
            case 37500: {
                return "MakerNote";
            }
            case 37510: {
                return "UserComment";
            }
            case 37121: {
                return "ComponentsConfiguration";
            }
            case 37122: {
                return "CompressedBitsPerPixel";
            }
            case 40961: {
                return "ColorSpace";
            }
            case 40962: {
                return "PixelXDimension";
            }
            case 40963: {
                return "PixelYDimension";
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public String getTypeName() {
        return TIFF.TYPE_NAMES[this.type];
    }
    
    static short getType(final Entry entry) {
        if (entry instanceof TIFFEntry) {
            return ((TIFFEntry)entry).getType();
        }
        Validate.notNull(entry, "entry");
        final String typeName = entry.getTypeName();
        if (typeName != null) {
            for (int i = 1; i < TIFF.TYPE_NAMES.length; ++i) {
                if (typeName.equals(TIFF.TYPE_NAMES[i])) {
                    return (short)i;
                }
            }
        }
        return guessType(entry.getValue());
    }
    
    private static short guessType(final Object o) {
        Object o2 = Validate.notNull(o);
        final boolean array = ((Short)o2).getClass().isArray();
        if (array) {
            o2 = Array.get(o2, 0);
        }
        if (o2 instanceof Byte) {
            return 1;
        }
        if (o2 instanceof Short) {
            if (!array && (short)o2 < 127) {
                return 1;
            }
            return 3;
        }
        else if (o2 instanceof Integer) {
            if (!array && (int)o2 < 32767) {
                return 3;
            }
            return 4;
        }
        else {
            if (o2 instanceof Long && !array && (long)o2 < 2147483647L) {
                return 4;
            }
            if (o2 instanceof Rational) {
                return 5;
            }
            if (o2 instanceof String) {
                return 2;
            }
            throw new UnsupportedOperationException(String.format("Method guessType not implemented for type %s", ((Long)o2).getClass()));
        }
    }
    
    static long getValueLength(final int n, final long n2) {
        if (n > 0 && n < TIFF.TYPE_LENGTHS.length) {
            return TIFF.TYPE_LENGTHS[n] * n2;
        }
        return -1L;
    }
}
