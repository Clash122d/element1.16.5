// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.image;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.filter.DecodeOptions;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.cos.COSObject;
import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.Paint;
import org.apache.pdfbox.cos.COSArray;
import java.awt.image.WritableRaster;
import java.awt.Rectangle;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.common.PDMetadata;
import java.io.ByteArrayInputStream;
import org.apache.pdfbox.util.filetypedetector.FileType;
import org.apache.pdfbox.util.filetypedetector.FileTypeDetector;
import java.io.BufferedInputStream;
import javax.imageio.ImageIO;
import java.io.FileInputStream;
import java.io.File;
import java.io.OutputStream;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.filter.DecodeResult;
import org.apache.pdfbox.cos.COSInputStream;
import java.util.List;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import java.io.InputStream;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import java.awt.image.BufferedImage;
import java.lang.ref.SoftReference;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;

public final class PDImageXObject extends PDXObject implements PDImage
{
    private static final Log LOG;
    private SoftReference<BufferedImage> cachedImage;
    private PDColorSpace colorSpace;
    private int cachedImageSubsampling;
    private final PDResources resources;
    
    public PDImageXObject(final PDDocument document) throws IOException {
        this(new PDStream(document), (PDResources)null);
    }
    
    public PDImageXObject(final PDDocument document, final InputStream encodedStream, final COSBase cosFilter, final int width, final int height, final int bitsPerComponent, final PDColorSpace initColorSpace) throws IOException {
        super(createRawStream(document, encodedStream), COSName.IMAGE);
        this.cachedImageSubsampling = Integer.MAX_VALUE;
        this.getCOSObject().setItem(COSName.FILTER, cosFilter);
        this.resources = null;
        this.colorSpace = null;
        this.setBitsPerComponent(bitsPerComponent);
        this.setWidth(width);
        this.setHeight(height);
        this.setColorSpace(initColorSpace);
    }
    
    public PDImageXObject(final PDStream stream, final PDResources resources) throws IOException {
        super(stream, COSName.IMAGE);
        this.cachedImageSubsampling = Integer.MAX_VALUE;
        this.resources = resources;
        final List<COSName> filters = stream.getFilters();
        if (filters != null && !filters.isEmpty() && COSName.JPX_DECODE.equals(filters.get(filters.size() - 1))) {
            COSInputStream is = null;
            try {
                is = stream.createInputStream();
                final DecodeResult decodeResult = is.getDecodeResult();
                stream.getCOSObject().addAll(decodeResult.getParameters());
                this.colorSpace = decodeResult.getJPXColorSpace();
            }
            finally {
                IOUtils.closeQuietly(is);
            }
        }
    }
    
    public static PDImageXObject createThumbnail(final COSStream cosStream) throws IOException {
        final PDStream pdStream = new PDStream(cosStream);
        return new PDImageXObject(pdStream, (PDResources)null);
    }
    
    private static COSStream createRawStream(final PDDocument document, final InputStream rawInput) throws IOException {
        final COSStream stream = document.getDocument().createCOSStream();
        OutputStream output = null;
        try {
            output = stream.createRawOutputStream();
            IOUtils.copy(rawInput, output);
        }
        finally {
            if (output != null) {
                output.close();
            }
        }
        return stream;
    }
    
    public static PDImageXObject createFromFile(final String imagePath, final PDDocument doc) throws IOException {
        return createFromFileByExtension(new File(imagePath), doc);
    }
    
    public static PDImageXObject createFromFileByExtension(final File file, final PDDocument doc) throws IOException {
        final String name = file.getName();
        final int dot = file.getName().lastIndexOf(46);
        if (dot == -1) {
            throw new IllegalArgumentException("Image type not supported: " + name);
        }
        final String ext = name.substring(dot + 1).toLowerCase();
        if ("jpg".equals(ext) || "jpeg".equals(ext)) {
            FileInputStream fis = null;
            try {
                fis = new FileInputStream(file);
                return JPEGFactory.createFromStream(doc, fis);
            }
            finally {
                IOUtils.closeQuietly(fis);
            }
        }
        if ("tif".equals(ext) || "tiff".equals(ext)) {
            return CCITTFactory.createFromFile(doc, file);
        }
        if ("gif".equals(ext) || "bmp".equals(ext) || "png".equals(ext)) {
            final BufferedImage bim = ImageIO.read(file);
            return LosslessFactory.createFromImage(doc, bim);
        }
        throw new IllegalArgumentException("Image type not supported: " + name);
    }
    
    public static PDImageXObject createFromFileByContent(final File file, final PDDocument doc) throws IOException {
        FileInputStream fileInputStream = null;
        BufferedInputStream bufferedInputStream = null;
        FileType fileType = null;
        try {
            fileInputStream = new FileInputStream(file);
            bufferedInputStream = new BufferedInputStream(fileInputStream);
            fileType = FileTypeDetector.detectFileType(bufferedInputStream);
        }
        catch (final IOException e) {
            throw new IOException("Could not determine file type: " + file.getName(), e);
        }
        finally {
            IOUtils.closeQuietly(fileInputStream);
            IOUtils.closeQuietly(bufferedInputStream);
        }
        if (fileType == null) {
            throw new IllegalArgumentException("Image type not supported: " + file.getName());
        }
        if (fileType.equals(FileType.JPEG)) {
            final FileInputStream fis = new FileInputStream(file);
            final PDImageXObject imageXObject = JPEGFactory.createFromStream(doc, fis);
            fis.close();
            return imageXObject;
        }
        if (fileType.equals(FileType.TIFF)) {
            try {
                return CCITTFactory.createFromFile(doc, file);
            }
            catch (final IOException ex) {
                PDImageXObject.LOG.debug("Reading as TIFF failed, setting fileType to PNG", ex);
                fileType = FileType.PNG;
            }
        }
        if (fileType.equals(FileType.BMP) || fileType.equals(FileType.GIF) || fileType.equals(FileType.PNG)) {
            final BufferedImage bim = ImageIO.read(file);
            return LosslessFactory.createFromImage(doc, bim);
        }
        throw new IllegalArgumentException("Image type " + fileType + " not supported: " + file.getName());
    }
    
    public static PDImageXObject createFromByteArray(final PDDocument document, final byte[] byteArray, final String name) throws IOException {
        FileType fileType;
        try {
            fileType = FileTypeDetector.detectFileType(byteArray);
        }
        catch (final IOException e) {
            throw new IOException("Could not determine file type: " + name, e);
        }
        if (fileType == null) {
            throw new IllegalArgumentException("Image type not supported: " + name);
        }
        if (fileType.equals(FileType.JPEG)) {
            return JPEGFactory.createFromByteArray(document, byteArray);
        }
        if (fileType.equals(FileType.PNG)) {
            final PDImageXObject image = PNGConverter.convertPNGImage(document, byteArray);
            if (image != null) {
                return image;
            }
        }
        if (fileType.equals(FileType.TIFF)) {
            try {
                return CCITTFactory.createFromByteArray(document, byteArray);
            }
            catch (final IOException ex) {
                PDImageXObject.LOG.debug("Reading as TIFF failed, setting fileType to PNG", ex);
                fileType = FileType.PNG;
            }
        }
        if (fileType.equals(FileType.BMP) || fileType.equals(FileType.GIF) || fileType.equals(FileType.PNG)) {
            final ByteArrayInputStream bais = new ByteArrayInputStream(byteArray);
            final BufferedImage bim = ImageIO.read(bais);
            return LosslessFactory.createFromImage(document, bim);
        }
        throw new IllegalArgumentException("Image type " + fileType + " not supported: " + name);
    }
    
    public PDMetadata getMetadata() {
        final COSStream cosStream = this.getCOSObject().getCOSStream(COSName.METADATA);
        if (cosStream != null) {
            return new PDMetadata(cosStream);
        }
        return null;
    }
    
    public void setMetadata(final PDMetadata meta) {
        this.getCOSObject().setItem(COSName.METADATA, meta);
    }
    
    public int getStructParent() {
        return this.getCOSObject().getInt(COSName.STRUCT_PARENT);
    }
    
    public void setStructParent(final int key) {
        this.getCOSObject().setInt(COSName.STRUCT_PARENT, key);
    }
    
    @Override
    public BufferedImage getImage() throws IOException {
        return this.getImage(null, 1);
    }
    
    @Override
    public BufferedImage getImage(final Rectangle region, final int subsampling) throws IOException {
        if (region == null && subsampling == this.cachedImageSubsampling && this.cachedImage != null) {
            final BufferedImage cached = this.cachedImage.get();
            if (cached != null) {
                return cached;
            }
        }
        BufferedImage image = SampledImageReader.getRGBImage(this, region, subsampling, this.getColorKeyMask());
        final PDImageXObject softMask = this.getSoftMask();
        if (softMask != null) {
            final float[] matte = this.extractMatte(softMask);
            image = this.applyMask(image, softMask.getOpaqueImage(), true, matte);
        }
        else {
            final PDImageXObject mask = this.getMask();
            if (mask != null && mask.isStencil()) {
                image = this.applyMask(image, mask.getOpaqueImage(), false, null);
            }
        }
        if (region == null && subsampling <= this.cachedImageSubsampling) {
            this.cachedImageSubsampling = subsampling;
            this.cachedImage = new SoftReference<BufferedImage>(image);
        }
        return image;
    }
    
    @Override
    public BufferedImage getRawImage() throws IOException {
        return this.getColorSpace().toRawImage(this.getRawRaster());
    }
    
    @Override
    public WritableRaster getRawRaster() throws IOException {
        return SampledImageReader.getRawRaster(this);
    }
    
    private float[] extractMatte(final PDImageXObject softMask) throws IOException {
        final COSBase base = softMask.getCOSObject().getItem(COSName.MATTE);
        float[] matte = null;
        if (base instanceof COSArray) {
            matte = ((COSArray)base).toFloatArray();
            if (matte.length < this.getColorSpace().getNumberOfComponents()) {
                PDImageXObject.LOG.error("Image /Matte entry not long enough for colorspace, skipped");
                return null;
            }
            matte = this.getColorSpace().toRGB(matte);
        }
        return matte;
    }
    
    @Override
    public BufferedImage getStencilImage(final Paint paint) throws IOException {
        if (!this.isStencil()) {
            throw new IllegalStateException("Image is not a stencil");
        }
        return SampledImageReader.getStencilImage(this, paint);
    }
    
    public BufferedImage getOpaqueImage() throws IOException {
        return SampledImageReader.getRGBImage(this, null);
    }
    
    private BufferedImage applyMask(BufferedImage image, BufferedImage mask, final boolean isSoft, final float[] matte) {
        if (mask == null) {
            return image;
        }
        int width = image.getWidth();
        int height = image.getHeight();
        if (mask.getWidth() < width || mask.getHeight() < height) {
            mask = this.scaleImage(mask, width, height);
        }
        else if (mask.getWidth() > width || mask.getHeight() > height) {
            width = mask.getWidth();
            height = mask.getHeight();
            image = this.scaleImage(image, width, height);
        }
        else if (image.getRaster().getPixel(0, 0, (int[])null).length < 3) {
            image = this.scaleImage(image, width, height);
        }
        final BufferedImage masked = new BufferedImage(width, height, 2);
        final WritableRaster src = image.getRaster();
        final WritableRaster dest = masked.getRaster();
        final WritableRaster alpha = mask.getRaster();
        final float[] rgb = new float[4];
        final float[] rgba = new float[4];
        float[] alphaPixel = null;
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                src.getPixel(x, y, rgb);
                rgba[0] = rgb[0];
                rgba[1] = rgb[1];
                rgba[2] = rgb[2];
                alphaPixel = alpha.getPixel(x, y, alphaPixel);
                if (isSoft) {
                    rgba[3] = alphaPixel[0];
                    if (matte != null && Float.compare(alphaPixel[0], 0.0f) != 0) {
                        rgba[0] = this.clampColor(((rgba[0] / 255.0f - matte[0]) / (alphaPixel[0] / 255.0f) + matte[0]) * 255.0f);
                        rgba[1] = this.clampColor(((rgba[1] / 255.0f - matte[1]) / (alphaPixel[0] / 255.0f) + matte[1]) * 255.0f);
                        rgba[2] = this.clampColor(((rgba[2] / 255.0f - matte[2]) / (alphaPixel[0] / 255.0f) + matte[2]) * 255.0f);
                    }
                }
                else {
                    rgba[3] = 255.0f - alphaPixel[0];
                }
                dest.setPixel(x, y, rgba);
            }
        }
        return masked;
    }
    
    private float clampColor(final float color) {
        return (color < 0.0f) ? 0.0f : ((color > 255.0f) ? 255.0f : color);
    }
    
    private BufferedImage scaleImage(final BufferedImage image, final int width, final int height) {
        final BufferedImage image2 = new BufferedImage(width, height, 1);
        final Graphics2D g = image2.createGraphics();
        if (this.getInterpolate()) {
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        }
        g.drawImage(image, 0, 0, width, height, 0, 0, image.getWidth(), image.getHeight(), null);
        g.dispose();
        return image2;
    }
    
    public PDImageXObject getMask() throws IOException {
        final COSBase mask = this.getCOSObject().getDictionaryObject(COSName.MASK);
        if (mask instanceof COSArray) {
            return null;
        }
        final COSStream cosStream = this.getCOSObject().getCOSStream(COSName.MASK);
        if (cosStream != null) {
            return new PDImageXObject(new PDStream(cosStream), (PDResources)null);
        }
        return null;
    }
    
    public COSArray getColorKeyMask() {
        final COSBase mask = this.getCOSObject().getDictionaryObject(COSName.MASK);
        if (mask instanceof COSArray) {
            return (COSArray)mask;
        }
        return null;
    }
    
    public PDImageXObject getSoftMask() throws IOException {
        final COSStream cosStream = this.getCOSObject().getCOSStream(COSName.SMASK);
        if (cosStream != null) {
            return new PDImageXObject(new PDStream(cosStream), (PDResources)null);
        }
        return null;
    }
    
    @Override
    public int getBitsPerComponent() {
        if (this.isStencil()) {
            return 1;
        }
        return this.getCOSObject().getInt(COSName.BITS_PER_COMPONENT, COSName.BPC);
    }
    
    @Override
    public void setBitsPerComponent(final int bpc) {
        this.getCOSObject().setInt(COSName.BITS_PER_COMPONENT, bpc);
    }
    
    @Override
    public PDColorSpace getColorSpace() throws IOException {
        if (this.colorSpace == null) {
            final COSBase cosBase = this.getCOSObject().getItem(COSName.COLORSPACE, COSName.CS);
            if (cosBase != null) {
                COSObject indirect = null;
                if (cosBase instanceof COSObject && this.resources != null && this.resources.getResourceCache() != null) {
                    indirect = (COSObject)cosBase;
                    this.colorSpace = this.resources.getResourceCache().getColorSpace(indirect);
                    if (this.colorSpace != null) {
                        return this.colorSpace;
                    }
                }
                this.colorSpace = PDColorSpace.create(cosBase, this.resources);
                if (indirect != null) {
                    this.resources.getResourceCache().put(indirect, this.colorSpace);
                }
            }
            else {
                if (this.isStencil()) {
                    return PDDeviceGray.INSTANCE;
                }
                throw new IOException("could not determine color space");
            }
        }
        return this.colorSpace;
    }
    
    @Override
    public InputStream createInputStream() throws IOException {
        return this.getStream().createInputStream();
    }
    
    @Override
    public InputStream createInputStream(final DecodeOptions options) throws IOException {
        return this.getStream().createInputStream(options);
    }
    
    @Override
    public InputStream createInputStream(final List<String> stopFilters) throws IOException {
        return this.getStream().createInputStream(stopFilters);
    }
    
    @Override
    public boolean isEmpty() {
        return this.getStream().getCOSObject().getLength() == 0L;
    }
    
    @Override
    public void setColorSpace(final PDColorSpace cs) {
        this.getCOSObject().setItem(COSName.COLORSPACE, (cs != null) ? cs.getCOSObject() : null);
        this.colorSpace = null;
        this.cachedImage = null;
    }
    
    @Override
    public int getHeight() {
        return this.getCOSObject().getInt(COSName.HEIGHT);
    }
    
    @Override
    public void setHeight(final int h) {
        this.getCOSObject().setInt(COSName.HEIGHT, h);
    }
    
    @Override
    public int getWidth() {
        return this.getCOSObject().getInt(COSName.WIDTH);
    }
    
    @Override
    public void setWidth(final int w) {
        this.getCOSObject().setInt(COSName.WIDTH, w);
    }
    
    @Override
    public boolean getInterpolate() {
        return this.getCOSObject().getBoolean(COSName.INTERPOLATE, false);
    }
    
    @Override
    public void setInterpolate(final boolean value) {
        this.getCOSObject().setBoolean(COSName.INTERPOLATE, value);
    }
    
    @Override
    public void setDecode(final COSArray decode) {
        this.getCOSObject().setItem(COSName.DECODE, decode);
    }
    
    @Override
    public COSArray getDecode() {
        final COSBase decode = this.getCOSObject().getDictionaryObject(COSName.DECODE);
        if (decode instanceof COSArray) {
            return (COSArray)decode;
        }
        return null;
    }
    
    @Override
    public boolean isStencil() {
        return this.getCOSObject().getBoolean(COSName.IMAGE_MASK, false);
    }
    
    @Override
    public void setStencil(final boolean isStencil) {
        this.getCOSObject().setBoolean(COSName.IMAGE_MASK, isStencil);
    }
    
    @Override
    public String getSuffix() {
        final List<COSName> filters = this.getStream().getFilters();
        if (filters == null) {
            return "png";
        }
        if (filters.contains(COSName.DCT_DECODE)) {
            return "jpg";
        }
        if (filters.contains(COSName.JPX_DECODE)) {
            return "jpx";
        }
        if (filters.contains(COSName.CCITTFAX_DECODE)) {
            return "tiff";
        }
        if (filters.contains(COSName.FLATE_DECODE) || filters.contains(COSName.LZW_DECODE) || filters.contains(COSName.RUN_LENGTH_DECODE)) {
            return "png";
        }
        if (filters.contains(COSName.JBIG2_DECODE)) {
            return "jb2";
        }
        PDImageXObject.LOG.warn("getSuffix() returns null, filters: " + filters);
        return null;
    }
    
    public PDPropertyList getOptionalContent() {
        final COSBase base = this.getCOSObject().getDictionaryObject(COSName.OC);
        if (base instanceof COSDictionary) {
            return PDPropertyList.create((COSDictionary)base);
        }
        return null;
    }
    
    public void setOptionalContent(final PDPropertyList oc) {
        this.getCOSObject().setItem(COSName.OC, oc);
    }
    
    static {
        LOG = LogFactory.getLog(PDImageXObject.class);
    }
}
