// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.color;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.StringTokenizer;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.PDRange;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import org.apache.pdfbox.util.Charsets;
import java.util.Arrays;
import java.io.InputStream;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.awt.color.CMMException;
import java.awt.color.ProfileDataException;
import java.awt.image.ComponentColorModel;
import java.awt.color.ColorSpace;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.PDResources;
import java.io.IOException;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.awt.color.ICC_ColorSpace;
import java.awt.color.ICC_Profile;
import org.apache.pdfbox.pdmodel.common.PDStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public final class PDICCBased extends PDCIEBasedColorSpace
{
    private static final Log LOG;
    private final PDStream stream;
    private int numberOfComponents;
    private ICC_Profile iccProfile;
    private PDColorSpace alternateColorSpace;
    private ICC_ColorSpace awtColorSpace;
    private PDColor initialColor;
    private boolean isRGB;
    private boolean useOnlyAlternateColorSpace;
    private static final boolean IS_KCMS;
    
    public PDICCBased(final PDDocument doc) {
        this.numberOfComponents = -1;
        this.isRGB = false;
        this.useOnlyAlternateColorSpace = false;
        (this.array = new COSArray()).add(COSName.ICCBASED);
        this.stream = new PDStream(doc);
        this.array.add(this.stream);
    }
    
    @Deprecated
    public PDICCBased(final COSArray iccArray) throws IOException {
        this.numberOfComponents = -1;
        this.isRGB = false;
        this.useOnlyAlternateColorSpace = false;
        checkArray(iccArray);
        this.useOnlyAlternateColorSpace = (System.getProperty("org.apache.pdfbox.rendering.UseAlternateInsteadOfICCColorSpace") != null);
        this.array = iccArray;
        this.stream = new PDStream((COSStream)iccArray.getObject(1));
        this.loadICCProfile();
    }
    
    public static PDICCBased create(final COSArray iccArray, final PDResources resources) throws IOException {
        checkArray(iccArray);
        final COSBase base = iccArray.get(1);
        COSObject indirect = null;
        if (base instanceof COSObject) {
            indirect = (COSObject)base;
        }
        if (indirect != null && resources != null && resources.getResourceCache() != null) {
            final PDColorSpace space = resources.getResourceCache().getColorSpace(indirect);
            if (space instanceof PDICCBased) {
                return (PDICCBased)space;
            }
        }
        final PDICCBased space2 = new PDICCBased(iccArray);
        if (indirect != null && resources != null && resources.getResourceCache() != null) {
            resources.getResourceCache().put(indirect, space2);
        }
        return space2;
    }
    
    private static void checkArray(final COSArray iccArray) throws IOException {
        if (iccArray.size() < 2) {
            throw new IOException("ICCBased colorspace array must have two elements");
        }
        if (!(iccArray.getObject(1) instanceof COSStream)) {
            throw new IOException("ICCBased colorspace array must have a stream as second element");
        }
    }
    
    @Override
    public String getName() {
        return COSName.ICCBASED.getName();
    }
    
    public PDStream getPDStream() {
        return this.stream;
    }
    
    private void loadICCProfile() throws IOException {
        if (this.useOnlyAlternateColorSpace) {
            try {
                this.fallbackToAlternateColorSpace(null);
                return;
            }
            catch (final IOException e) {
                PDICCBased.LOG.warn("Error initializing alternate color space: " + e.getLocalizedMessage());
            }
        }
        InputStream input = null;
        try {
            input = this.stream.createInputStream();
            synchronized (PDICCBased.LOG) {
                ICC_Profile profile = ICC_Profile.getInstance(input);
                if (this.is_sRGB(profile)) {
                    this.isRGB = true;
                    this.awtColorSpace = (ICC_ColorSpace)ColorSpace.getInstance(1000);
                    this.iccProfile = this.awtColorSpace.getProfile();
                }
                else {
                    profile = ensureDisplayProfile(profile);
                    this.awtColorSpace = new ICC_ColorSpace(profile);
                    this.iccProfile = profile;
                }
                final float[] initial = new float[this.getNumberOfComponents()];
                for (int c = 0; c < this.getNumberOfComponents(); ++c) {
                    initial[c] = Math.max(0.0f, this.getRangeForComponent(c).getMin());
                }
                this.initialColor = new PDColor(initial, this);
                if (PDICCBased.IS_KCMS) {
                    this.awtColorSpace.toRGB(new float[this.getNumberOfComponents()]);
                }
                else {
                    new ComponentColorModel(this.awtColorSpace, false, false, 1, 0);
                }
            }
        }
        catch (final ProfileDataException e2) {
            this.fallbackToAlternateColorSpace(e2);
        }
        catch (final CMMException e3) {
            this.fallbackToAlternateColorSpace(e3);
        }
        catch (final IllegalArgumentException e4) {
            this.fallbackToAlternateColorSpace(e4);
        }
        catch (final ArrayIndexOutOfBoundsException e5) {
            this.fallbackToAlternateColorSpace(e5);
        }
        catch (final IOException e6) {
            this.fallbackToAlternateColorSpace(e6);
        }
        finally {
            IOUtils.closeQuietly(input);
        }
    }
    
    private void fallbackToAlternateColorSpace(final Exception e) throws IOException {
        this.awtColorSpace = null;
        this.alternateColorSpace = this.getAlternateColorSpace();
        if (this.alternateColorSpace.equals(PDDeviceRGB.INSTANCE)) {
            this.isRGB = true;
        }
        if (e != null) {
            PDICCBased.LOG.warn("Can't read embedded ICC profile (" + e.getLocalizedMessage() + "), using alternate color space: " + this.alternateColorSpace.getName());
        }
        this.initialColor = this.alternateColorSpace.getInitialColor();
    }
    
    private boolean is_sRGB(final ICC_Profile profile) {
        final byte[] bytes = Arrays.copyOfRange(profile.getData(1751474532), 52, 59);
        final String deviceModel = new String(bytes, Charsets.US_ASCII).trim();
        return deviceModel.equals("sRGB");
    }
    
    private static ICC_Profile ensureDisplayProfile(final ICC_Profile profile) {
        if (profile.getProfileClass() != 1) {
            final byte[] profileData = profile.getData();
            if (profileData[64] == 0) {
                PDICCBased.LOG.warn("ICC profile is Perceptual, ignoring, treating as Display class");
                intToBigEndian(1835955314, profileData, 12);
                return ICC_Profile.getInstance(profileData);
            }
        }
        return profile;
    }
    
    private static void intToBigEndian(final int value, final byte[] array, final int index) {
        array[index] = (byte)(value >> 24);
        array[index + 1] = (byte)(value >> 16);
        array[index + 2] = (byte)(value >> 8);
        array[index + 3] = (byte)value;
    }
    
    @Override
    public float[] toRGB(final float[] value) throws IOException {
        if (this.isRGB) {
            return value;
        }
        if (this.awtColorSpace != null) {
            return this.awtColorSpace.toRGB(this.clampColors(this.awtColorSpace, value));
        }
        return this.alternateColorSpace.toRGB(value);
    }
    
    private float[] clampColors(final ICC_ColorSpace cs, final float[] value) {
        final float[] result = new float[value.length];
        for (int i = 0; i < value.length; ++i) {
            final float minValue = cs.getMinValue(i);
            final float maxValue = cs.getMaxValue(i);
            result[i] = ((value[i] < minValue) ? minValue : ((value[i] > maxValue) ? maxValue : value[i]));
        }
        return result;
    }
    
    @Override
    public BufferedImage toRGBImage(final WritableRaster raster) throws IOException {
        if (this.awtColorSpace != null) {
            return this.toRGBImageAWT(raster, this.awtColorSpace);
        }
        return this.alternateColorSpace.toRGBImage(raster);
    }
    
    @Override
    public BufferedImage toRawImage(final WritableRaster raster) throws IOException {
        if (this.awtColorSpace == null) {
            return this.alternateColorSpace.toRawImage(raster);
        }
        return this.toRawImage(raster, this.awtColorSpace);
    }
    
    @Override
    public int getNumberOfComponents() {
        if (this.numberOfComponents < 0) {
            this.numberOfComponents = this.stream.getCOSObject().getInt(COSName.N);
            if (this.iccProfile != null) {
                final int numIccComponents = this.iccProfile.getNumComponents();
                if (numIccComponents != this.numberOfComponents) {
                    PDICCBased.LOG.warn("Using " + numIccComponents + " components from ICC profile info instead of " + this.numberOfComponents + " components from /N entry");
                    this.numberOfComponents = numIccComponents;
                }
            }
        }
        return this.numberOfComponents;
    }
    
    @Override
    public float[] getDefaultDecode(final int bitsPerComponent) {
        if (this.awtColorSpace != null) {
            final int n = this.getNumberOfComponents();
            final float[] decode = new float[n * 2];
            for (int i = 0; i < n; ++i) {
                decode[i * 2] = this.awtColorSpace.getMinValue(i);
                decode[i * 2 + 1] = this.awtColorSpace.getMaxValue(i);
            }
            return decode;
        }
        return this.alternateColorSpace.getDefaultDecode(bitsPerComponent);
    }
    
    @Override
    public PDColor getInitialColor() {
        return this.initialColor;
    }
    
    public PDColorSpace getAlternateColorSpace() throws IOException {
        final COSBase alternate = this.stream.getCOSObject().getDictionaryObject(COSName.ALTERNATE);
        COSArray alternateArray;
        if (alternate == null) {
            alternateArray = new COSArray();
            final int numComponents = this.getNumberOfComponents();
            COSName csName = null;
            switch (numComponents) {
                case 1: {
                    csName = COSName.DEVICEGRAY;
                    break;
                }
                case 3: {
                    csName = COSName.DEVICERGB;
                    break;
                }
                case 4: {
                    csName = COSName.DEVICECMYK;
                    break;
                }
                default: {
                    throw new IOException("Unknown color space number of components:" + numComponents);
                }
            }
            alternateArray.add(csName);
        }
        else if (alternate instanceof COSArray) {
            alternateArray = (COSArray)alternate;
        }
        else {
            if (!(alternate instanceof COSName)) {
                throw new IOException("Error: expected COSArray or COSName and not " + alternate.getClass().getName());
            }
            alternateArray = new COSArray();
            alternateArray.add(alternate);
        }
        return PDColorSpace.create(alternateArray);
    }
    
    public PDRange getRangeForComponent(final int n) {
        final COSArray rangeArray = (COSArray)this.stream.getCOSObject().getDictionaryObject(COSName.RANGE);
        if (rangeArray == null || rangeArray.size() < this.getNumberOfComponents() * 2) {
            return new PDRange();
        }
        return new PDRange(rangeArray, n);
    }
    
    public COSStream getMetadata() {
        return (COSStream)this.stream.getCOSObject().getDictionaryObject(COSName.METADATA);
    }
    
    public int getColorSpaceType() {
        if (this.iccProfile != null) {
            return this.iccProfile.getColorSpaceType();
        }
        switch (this.alternateColorSpace.getNumberOfComponents()) {
            case 1: {
                return 6;
            }
            case 3: {
                return 5;
            }
            case 4: {
                return 9;
            }
            default: {
                return -1;
            }
        }
    }
    
    @Deprecated
    public void setNumberOfComponents(final int n) {
        this.numberOfComponents = n;
        this.stream.getCOSObject().setInt(COSName.N, n);
    }
    
    public void setAlternateColorSpaces(final List<PDColorSpace> list) {
        COSArray altArray = null;
        if (list != null) {
            altArray = COSArrayList.converterToCOSArray(list);
        }
        this.stream.getCOSObject().setItem(COSName.ALTERNATE, altArray);
    }
    
    public void setRangeForComponent(final PDRange range, final int n) {
        COSArray rangeArray = (COSArray)this.stream.getCOSObject().getDictionaryObject(COSName.RANGE);
        if (rangeArray == null) {
            rangeArray = new COSArray();
            this.stream.getCOSObject().setItem(COSName.RANGE, rangeArray);
        }
        while (rangeArray.size() < (n + 1) * 2) {
            rangeArray.add(new COSFloat(0.0f));
            rangeArray.add(new COSFloat(1.0f));
        }
        rangeArray.set(n * 2, new COSFloat(range.getMin()));
        rangeArray.set(n * 2 + 1, new COSFloat(range.getMax()));
    }
    
    public void setMetadata(final COSStream metadata) {
        this.stream.getCOSObject().setItem(COSName.METADATA, metadata);
    }
    
    boolean isSRGB() {
        return this.isRGB;
    }
    
    @Override
    public String toString() {
        return this.getName() + "{numberOfComponents: " + this.getNumberOfComponents() + "}";
    }
    
    private static boolean isMinJdk8() {
        final String version = System.getProperty("java.specification.version");
        final StringTokenizer st = new StringTokenizer(version, ".");
        try {
            final int major = Integer.parseInt(st.nextToken());
            int minor = 0;
            if (st.hasMoreTokens()) {
                minor = Integer.parseInt(st.nextToken());
            }
            return major > 1 || (major == 1 && minor >= 8);
        }
        catch (final NumberFormatException nfe) {
            return true;
        }
    }
    
    static {
        LOG = LogFactory.getLog(PDICCBased.class);
        final String cmmProperty = System.getProperty("sun.java2d.cmm");
        boolean result = false;
        if (!isMinJdk8()) {
            result = true;
        }
        else if ("sun.java2d.cmm.kcms.KcmsServiceProvider".equals(cmmProperty)) {
            try {
                Class.forName("sun.java2d.cmm.kcms.KcmsServiceProvider");
                result = true;
            }
            catch (final ClassNotFoundException ex) {}
        }
        IS_KCMS = result;
    }
}
