// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import java.util.Iterator;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.HashMap;
import java.awt.Graphics2D;
import java.awt.image.Raster;
import java.awt.Point;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.util.Map;
import java.util.List;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;

public class PDDeviceN extends PDSpecialColorSpace
{
    private static final int COLORANT_NAMES = 1;
    private static final int ALTERNATE_CS = 2;
    private static final int TINT_TRANSFORM = 3;
    private static final int DEVICEN_ATTRIBUTES = 4;
    private PDColorSpace alternateColorSpace;
    private PDFunction tintTransform;
    private PDDeviceNAttributes attributes;
    private PDColor initialColor;
    private int numColorants;
    private int[] colorantToComponent;
    private PDColorSpace processColorSpace;
    private PDSeparation[] spotColorSpaces;
    
    public PDDeviceN() {
        this.alternateColorSpace = null;
        this.tintTransform = null;
        (this.array = new COSArray()).add(COSName.DEVICEN);
        this.array.add(COSNull.NULL);
        this.array.add(COSNull.NULL);
        this.array.add(COSNull.NULL);
    }
    
    public PDDeviceN(final COSArray deviceN) throws IOException {
        this.alternateColorSpace = null;
        this.tintTransform = null;
        this.array = deviceN;
        this.alternateColorSpace = PDColorSpace.create(this.array.getObject(2));
        this.tintTransform = PDFunction.create(this.array.getObject(3));
        if (this.array.size() > 4) {
            this.attributes = new PDDeviceNAttributes((COSDictionary)this.array.getObject(4));
        }
        this.initColorConversionCache();
        final int n = this.getNumberOfComponents();
        final float[] initial = new float[n];
        for (int i = 0; i < n; ++i) {
            initial[i] = 1.0f;
        }
        this.initialColor = new PDColor(initial, this);
    }
    
    private void initColorConversionCache() throws IOException {
        if (this.attributes == null) {
            return;
        }
        final List<String> colorantNames = this.getColorantNames();
        this.numColorants = colorantNames.size();
        this.colorantToComponent = new int[this.numColorants];
        for (int c = 0; c < this.numColorants; ++c) {
            this.colorantToComponent[c] = -1;
        }
        if (this.attributes.getProcess() != null) {
            final List<String> components = this.attributes.getProcess().getComponents();
            for (int c2 = 0; c2 < this.numColorants; ++c2) {
                this.colorantToComponent[c2] = components.indexOf(colorantNames.get(c2));
            }
            this.processColorSpace = this.attributes.getProcess().getColorSpace();
        }
        this.spotColorSpaces = new PDSeparation[this.numColorants];
        final Map<String, PDSeparation> spotColorants = this.attributes.getColorants();
        for (int c2 = 0; c2 < this.numColorants; ++c2) {
            final String name = colorantNames.get(c2);
            final PDSeparation spot = spotColorants.get(name);
            if (spot != null) {
                this.spotColorSpaces[c2] = spot;
                if (!this.isNChannel()) {
                    this.colorantToComponent[c2] = -1;
                }
            }
            else {
                this.spotColorSpaces[c2] = null;
            }
        }
    }
    
    @Override
    public BufferedImage toRGBImage(final WritableRaster raster) throws IOException {
        if (this.attributes != null) {
            return this.toRGBWithAttributes(raster);
        }
        return this.toRGBWithTintTransform(raster);
    }
    
    private BufferedImage toRGBWithAttributes(final WritableRaster raster) throws IOException {
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        final BufferedImage rgbImage = new BufferedImage(width, height, 1);
        final WritableRaster rgbRaster = rgbImage.getRaster();
        final Graphics2D g = rgbImage.createGraphics();
        g.setBackground(Color.WHITE);
        g.clearRect(0, 0, width, height);
        g.dispose();
        for (int c = 0; c < this.numColorants; ++c) {
            PDColorSpace componentColorSpace;
            if (this.colorantToComponent[c] >= 0) {
                componentColorSpace = this.processColorSpace;
            }
            else {
                if (this.spotColorSpaces[c] == null) {
                    return this.toRGBWithTintTransform(raster);
                }
                componentColorSpace = this.spotColorSpaces[c];
            }
            final WritableRaster componentRaster = Raster.createBandedRaster(0, width, height, componentColorSpace.getNumberOfComponents(), new Point(0, 0));
            final int[] samples = new int[this.numColorants];
            final int[] componentSamples = new int[componentColorSpace.getNumberOfComponents()];
            final boolean isProcessColorant = this.colorantToComponent[c] >= 0;
            final int componentIndex = this.colorantToComponent[c];
            for (int y = 0; y < height; ++y) {
                for (int x = 0; x < width; ++x) {
                    raster.getPixel(x, y, samples);
                    if (isProcessColorant) {
                        componentSamples[componentIndex] = samples[c];
                    }
                    else {
                        componentSamples[0] = samples[c];
                    }
                    componentRaster.setPixel(x, y, componentSamples);
                }
            }
            final BufferedImage rgbComponentImage = componentColorSpace.toRGBImage(componentRaster);
            final WritableRaster rgbComponentRaster = rgbComponentImage.getRaster();
            final int[] rgbChannel = new int[3];
            final int[] rgbComposite = new int[3];
            for (int y2 = 0; y2 < height; ++y2) {
                for (int x2 = 0; x2 < width; ++x2) {
                    rgbComponentRaster.getPixel(x2, y2, rgbChannel);
                    rgbRaster.getPixel(x2, y2, rgbComposite);
                    rgbChannel[0] = rgbChannel[0] * rgbComposite[0] >> 8;
                    rgbChannel[1] = rgbChannel[1] * rgbComposite[1] >> 8;
                    rgbChannel[2] = rgbChannel[2] * rgbComposite[2] >> 8;
                    rgbRaster.setPixel(x2, y2, rgbChannel);
                }
            }
        }
        return rgbImage;
    }
    
    private BufferedImage toRGBWithTintTransform(final WritableRaster raster) throws IOException {
        final Map<String, int[]> map1 = new HashMap<String, int[]>();
        String key = null;
        final int width = raster.getWidth();
        final int height = raster.getHeight();
        final BufferedImage rgbImage = new BufferedImage(width, height, 1);
        final WritableRaster rgbRaster = rgbImage.getRaster();
        final int[] rgb = new int[3];
        final int numSrcComponents = this.getColorantNames().size();
        final float[] src = new float[numSrcComponents];
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                raster.getPixel(x, y, src);
                key = Float.toString(src[0]);
                for (int s = 1; s < numSrcComponents; ++s) {
                    key = key + "#" + Float.toString(src[s]);
                }
                final int[] pxl = map1.get(key);
                if (pxl != null) {
                    rgbRaster.setPixel(x, y, pxl);
                }
                else {
                    for (int s2 = 0; s2 < numSrcComponents; ++s2) {
                        src[s2] /= 255.0f;
                    }
                    final float[] result = this.tintTransform.eval(src);
                    final float[] rgbFloat = this.alternateColorSpace.toRGB(result);
                    for (int s3 = 0; s3 < 3; ++s3) {
                        rgb[s3] = (int)(rgbFloat[s3] * 255.0f);
                    }
                    map1.put(key, rgb.clone());
                    rgbRaster.setPixel(x, y, rgb);
                }
            }
        }
        return rgbImage;
    }
    
    @Override
    public float[] toRGB(final float[] value) throws IOException {
        if (this.attributes != null) {
            return this.toRGBWithAttributes(value);
        }
        return this.toRGBWithTintTransform(value);
    }
    
    private float[] toRGBWithAttributes(final float[] value) throws IOException {
        final float[] rgbValue = { 1.0f, 1.0f, 1.0f };
        for (int c = 0; c < this.numColorants; ++c) {
            PDColorSpace componentColorSpace;
            if (this.colorantToComponent[c] >= 0) {
                componentColorSpace = this.processColorSpace;
            }
            else {
                if (this.spotColorSpaces[c] == null) {
                    return this.toRGBWithTintTransform(value);
                }
                componentColorSpace = this.spotColorSpaces[c];
            }
            final boolean isProcessColorant = this.colorantToComponent[c] >= 0;
            final float[] componentSamples = new float[componentColorSpace.getNumberOfComponents()];
            final int componentIndex = this.colorantToComponent[c];
            if (isProcessColorant) {
                componentSamples[componentIndex] = value[c];
            }
            else {
                componentSamples[0] = value[c];
            }
            final float[] rgbComponent = componentColorSpace.toRGB(componentSamples);
            final float[] array = rgbValue;
            final int n = 0;
            array[n] *= rgbComponent[0];
            final float[] array2 = rgbValue;
            final int n2 = 1;
            array2[n2] *= rgbComponent[1];
            final float[] array3 = rgbValue;
            final int n3 = 2;
            array3[n3] *= rgbComponent[2];
        }
        return rgbValue;
    }
    
    private float[] toRGBWithTintTransform(final float[] value) throws IOException {
        final float[] altValue = this.tintTransform.eval(value);
        return this.alternateColorSpace.toRGB(altValue);
    }
    
    @Override
    public BufferedImage toRawImage(final WritableRaster raster) {
        return null;
    }
    
    public boolean isNChannel() {
        return this.attributes != null && this.attributes.isNChannel();
    }
    
    @Override
    public String getName() {
        return COSName.DEVICEN.getName();
    }
    
    @Override
    public final int getNumberOfComponents() {
        return this.getColorantNames().size();
    }
    
    @Override
    public float[] getDefaultDecode(final int bitsPerComponent) {
        final int n = this.getNumberOfComponents();
        final float[] decode = new float[n * 2];
        for (int i = 0; i < n; ++i) {
            decode[i * 2 + 1] = 1.0f;
        }
        return decode;
    }
    
    @Override
    public PDColor getInitialColor() {
        return this.initialColor;
    }
    
    public List<String> getColorantNames() {
        final COSArray names = (COSArray)this.array.getObject(1);
        return COSArrayList.convertCOSNameCOSArrayToList(names);
    }
    
    public PDDeviceNAttributes getAttributes() {
        return this.attributes;
    }
    
    public void setColorantNames(final List<String> names) {
        final COSArray namesArray = COSArrayList.convertStringListToCOSNameCOSArray(names);
        this.array.set(1, namesArray);
    }
    
    public void setAttributes(final PDDeviceNAttributes attributes) {
        this.attributes = attributes;
        if (attributes == null) {
            this.array.remove(4);
        }
        else {
            while (this.array.size() <= 4) {
                this.array.add(COSNull.NULL);
            }
            this.array.set(4, attributes.getCOSDictionary());
        }
    }
    
    public PDColorSpace getAlternateColorSpace() throws IOException {
        if (this.alternateColorSpace == null) {
            this.alternateColorSpace = PDColorSpace.create(this.array.getObject(2));
        }
        return this.alternateColorSpace;
    }
    
    public void setAlternateColorSpace(final PDColorSpace cs) {
        this.alternateColorSpace = cs;
        COSBase space = null;
        if (cs != null) {
            space = cs.getCOSObject();
        }
        this.array.set(2, space);
    }
    
    public PDFunction getTintTransform() throws IOException {
        if (this.tintTransform == null) {
            this.tintTransform = PDFunction.create(this.array.getObject(3));
        }
        return this.tintTransform;
    }
    
    public void setTintTransform(final PDFunction tint) {
        this.tintTransform = tint;
        this.array.set(3, tint);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder(this.getName());
        sb.append('{');
        for (final String col : this.getColorantNames()) {
            sb.append('\"');
            sb.append(col);
            sb.append("\" ");
        }
        sb.append(this.alternateColorSpace.getName());
        sb.append(' ');
        sb.append(this.tintTransform);
        sb.append(' ');
        if (this.attributes != null) {
            sb.append(this.attributes);
        }
        sb.append('}');
        return sb.toString();
    }
}
