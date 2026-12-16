// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.RenderingHints;
import java.awt.image.ColorConvertOp;
import java.awt.image.ColorModel;
import java.util.Hashtable;
import java.awt.image.ComponentColorModel;
import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.MissingResourceException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class PDColorSpace implements COSObjectable
{
    protected COSArray array;
    
    public static PDColorSpace create(final COSBase colorSpace) throws IOException {
        return create(colorSpace, null);
    }
    
    public static PDColorSpace create(final COSBase colorSpace, final PDResources resources) throws IOException {
        return create(colorSpace, resources, false);
    }
    
    public static PDColorSpace create(final COSBase colorSpace, final PDResources resources, final boolean wasDefault) throws IOException {
        if (colorSpace instanceof COSObject) {
            return createFromCOSObject((COSObject)colorSpace, resources);
        }
        if (colorSpace instanceof COSName) {
            final COSName name = (COSName)colorSpace;
            if (resources != null) {
                COSName defaultName = null;
                if (name.equals(COSName.DEVICECMYK) && resources.hasColorSpace(COSName.DEFAULT_CMYK)) {
                    defaultName = COSName.DEFAULT_CMYK;
                }
                else if (name.equals(COSName.DEVICERGB) && resources.hasColorSpace(COSName.DEFAULT_RGB)) {
                    defaultName = COSName.DEFAULT_RGB;
                }
                else if (name.equals(COSName.DEVICEGRAY) && resources.hasColorSpace(COSName.DEFAULT_GRAY)) {
                    defaultName = COSName.DEFAULT_GRAY;
                }
                if (resources.hasColorSpace(defaultName) && !wasDefault) {
                    return resources.getColorSpace(defaultName, true);
                }
            }
            if (name == COSName.DEVICECMYK) {
                return PDDeviceCMYK.INSTANCE;
            }
            if (name == COSName.DEVICERGB) {
                return PDDeviceRGB.INSTANCE;
            }
            if (name == COSName.DEVICEGRAY) {
                return PDDeviceGray.INSTANCE;
            }
            if (name == COSName.PATTERN) {
                return new PDPattern(resources);
            }
            if (resources == null) {
                throw new MissingResourceException("Unknown color space: " + name.getName());
            }
            if (!resources.hasColorSpace(name)) {
                throw new MissingResourceException("Missing color space: " + name.getName());
            }
            return resources.getColorSpace(name);
        }
        else if (colorSpace instanceof COSArray) {
            final COSArray array = (COSArray)colorSpace;
            if (array.size() == 0) {
                throw new IOException("Colorspace array is empty");
            }
            final COSBase base = array.getObject(0);
            if (!(base instanceof COSName)) {
                throw new IOException("First element in colorspace array must be a name");
            }
            final COSName name2 = (COSName)base;
            if (name2 == COSName.CALGRAY) {
                return new PDCalGray(array);
            }
            if (name2 == COSName.CALRGB) {
                return new PDCalRGB(array);
            }
            if (name2 == COSName.DEVICEN) {
                return new PDDeviceN(array);
            }
            if (name2 == COSName.INDEXED) {
                return new PDIndexed(array, resources);
            }
            if (name2 == COSName.SEPARATION) {
                return new PDSeparation(array);
            }
            if (name2 == COSName.ICCBASED) {
                return PDICCBased.create(array, resources);
            }
            if (name2 == COSName.LAB) {
                return new PDLab(array);
            }
            if (name2 == COSName.PATTERN) {
                if (array.size() == 1) {
                    return new PDPattern(resources);
                }
                return new PDPattern(resources, create(array.get(1)));
            }
            else {
                if (name2 == COSName.DEVICECMYK || name2 == COSName.DEVICERGB || name2 == COSName.DEVICEGRAY) {
                    return create(name2, resources, wasDefault);
                }
                throw new IOException("Invalid color space kind: " + name2);
            }
        }
        else {
            if (colorSpace instanceof COSDictionary && ((COSDictionary)colorSpace).containsKey(COSName.COLORSPACE)) {
                return create(((COSDictionary)colorSpace).getDictionaryObject(COSName.COLORSPACE), resources, wasDefault);
            }
            throw new IOException("Expected a name or array but got: " + colorSpace);
        }
    }
    
    private static PDColorSpace createFromCOSObject(final COSObject colorSpace, final PDResources resources) throws IOException {
        if (resources != null && resources.getResourceCache() != null) {
            final ResourceCache resourceCache = resources.getResourceCache();
            final PDColorSpace cs = resourceCache.getColorSpace(colorSpace);
            if (cs != null) {
                return cs;
            }
        }
        final PDColorSpace cs = create(colorSpace.getObject(), resources);
        if (resources != null && resources.getResourceCache() != null && cs != null) {
            final ResourceCache resourceCache = resources.getResourceCache();
            resourceCache.put(colorSpace, cs);
        }
        return cs;
    }
    
    public abstract String getName();
    
    public abstract int getNumberOfComponents();
    
    public abstract float[] getDefaultDecode(final int p0);
    
    public abstract PDColor getInitialColor();
    
    public abstract float[] toRGB(final float[] p0) throws IOException;
    
    public abstract BufferedImage toRGBImage(final WritableRaster p0) throws IOException;
    
    public abstract BufferedImage toRawImage(final WritableRaster p0) throws IOException;
    
    protected final BufferedImage toRawImage(final WritableRaster raster, final ColorSpace awtColorSpace) {
        final ColorModel colorModel = new ComponentColorModel(awtColorSpace, false, false, 1, raster.getDataBuffer().getDataType());
        return new BufferedImage(colorModel, raster, false, null);
    }
    
    protected BufferedImage toRGBImageAWT(final WritableRaster raster, final ColorSpace colorSpace) {
        final ColorModel colorModel = new ComponentColorModel(colorSpace, false, false, 1, raster.getDataBuffer().getDataType());
        final BufferedImage src = new BufferedImage(colorModel, raster, false, null);
        final BufferedImage dest = new BufferedImage(raster.getWidth(), raster.getHeight(), 1);
        final ColorConvertOp op = new ColorConvertOp(null);
        op.filter(src, dest);
        return dest;
    }
    
    @Override
    public COSBase getCOSObject() {
        return this.array;
    }
}
