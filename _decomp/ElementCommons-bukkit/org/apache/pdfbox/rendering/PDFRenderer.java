// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.rendering;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.blend.BlendMode;
import org.apache.pdfbox.cos.COSName;
import java.util.Map;
import java.awt.DisplayMode;
import java.awt.GraphicsDevice;
import java.awt.GraphicsConfiguration;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentGroup;
import java.awt.Graphics2D;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDPage;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Graphics;
import java.awt.Color;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import java.awt.image.BufferedImage;
import java.awt.RenderingHints;
import org.apache.pdfbox.pdmodel.interactive.annotation.AnnotationFilter;
import org.apache.pdfbox.pdmodel.PDDocument;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDFRenderer
{
    private static final Log LOG;
    protected final PDDocument document;
    private AnnotationFilter annotationFilter;
    private boolean subsamplingAllowed;
    private RenderDestination defaultDestination;
    private RenderingHints renderingHints;
    private BufferedImage pageImage;
    private static boolean kcmsLogged;
    private float imageDownscalingOptimizationThreshold;
    
    public PDFRenderer(final PDDocument document) {
        this.annotationFilter = new AnnotationFilter() {
            @Override
            public boolean accept(final PDAnnotation annotation) {
                return true;
            }
        };
        this.subsamplingAllowed = false;
        this.renderingHints = null;
        this.imageDownscalingOptimizationThreshold = 0.5f;
        this.document = document;
        if (!PDFRenderer.kcmsLogged) {
            suggestKCMS();
            PDFRenderer.kcmsLogged = true;
        }
    }
    
    public AnnotationFilter getAnnotationsFilter() {
        return this.annotationFilter;
    }
    
    public void setAnnotationsFilter(final AnnotationFilter annotationsFilter) {
        this.annotationFilter = annotationsFilter;
    }
    
    public boolean isSubsamplingAllowed() {
        return this.subsamplingAllowed;
    }
    
    public void setSubsamplingAllowed(final boolean subsamplingAllowed) {
        this.subsamplingAllowed = subsamplingAllowed;
    }
    
    public RenderDestination getDefaultDestination() {
        return this.defaultDestination;
    }
    
    public void setDefaultDestination(final RenderDestination defaultDestination) {
        this.defaultDestination = defaultDestination;
    }
    
    public RenderingHints getRenderingHints() {
        return this.renderingHints;
    }
    
    public void setRenderingHints(final RenderingHints renderingHints) {
        this.renderingHints = renderingHints;
    }
    
    public float getImageDownscalingOptimizationThreshold() {
        return this.imageDownscalingOptimizationThreshold;
    }
    
    public void setImageDownscalingOptimizationThreshold(final float imageDownscalingOptimizationThreshold) {
        this.imageDownscalingOptimizationThreshold = imageDownscalingOptimizationThreshold;
    }
    
    public BufferedImage renderImage(final int pageIndex) throws IOException {
        return this.renderImage(pageIndex, 1.0f);
    }
    
    public BufferedImage renderImage(final int pageIndex, final float scale) throws IOException {
        return this.renderImage(pageIndex, scale, ImageType.RGB);
    }
    
    public BufferedImage renderImageWithDPI(final int pageIndex, final float dpi) throws IOException {
        return this.renderImage(pageIndex, dpi / 72.0f, ImageType.RGB);
    }
    
    public BufferedImage renderImageWithDPI(final int pageIndex, final float dpi, final ImageType imageType) throws IOException {
        return this.renderImage(pageIndex, dpi / 72.0f, imageType);
    }
    
    public BufferedImage renderImage(final int pageIndex, final float scale, final ImageType imageType) throws IOException {
        return this.renderImage(pageIndex, scale, imageType, (this.defaultDestination == null) ? RenderDestination.EXPORT : this.defaultDestination);
    }
    
    public BufferedImage renderImage(final int pageIndex, final float scale, final ImageType imageType, final RenderDestination destination) throws IOException {
        final PDPage page = this.document.getPage(pageIndex);
        final PDRectangle cropbBox = page.getCropBox();
        final float widthPt = cropbBox.getWidth();
        final float heightPt = cropbBox.getHeight();
        final int widthPx = (int)Math.max(Math.floor(widthPt * scale), 1.0);
        final int heightPx = (int)Math.max(Math.floor(heightPt * scale), 1.0);
        if (widthPx * (long)heightPx > 2147483647L) {
            throw new IOException("Maximum size of image exceeded (w * h * scale) = " + widthPt + " * " + heightPt + " * " + scale + " > " + Integer.MAX_VALUE);
        }
        final int rotationAngle = page.getRotation();
        int bimType = imageType.toBufferedImageType();
        if (imageType != ImageType.ARGB && this.hasBlendMode(page)) {
            bimType = 2;
        }
        BufferedImage image;
        if (rotationAngle == 90 || rotationAngle == 270) {
            image = new BufferedImage(heightPx, widthPx, bimType);
        }
        else {
            image = new BufferedImage(widthPx, heightPx, bimType);
        }
        this.pageImage = image;
        final Graphics2D g = image.createGraphics();
        if (image.getType() == 2) {
            g.setBackground(new Color(0, 0, 0, 0));
        }
        else {
            g.setBackground(Color.WHITE);
        }
        g.clearRect(0, 0, image.getWidth(), image.getHeight());
        this.transform(g, page, scale, scale);
        final RenderingHints actualRenderingHints = (this.renderingHints == null) ? this.createDefaultRenderingHints(g) : this.renderingHints;
        final PageDrawerParameters parameters = new PageDrawerParameters(this, page, this.subsamplingAllowed, destination, actualRenderingHints, this.imageDownscalingOptimizationThreshold);
        final PageDrawer drawer = this.createPageDrawer(parameters);
        drawer.drawPage(g, page.getCropBox());
        g.dispose();
        if (image.getType() != imageType.toBufferedImageType()) {
            final BufferedImage newImage = new BufferedImage(image.getWidth(), image.getHeight(), imageType.toBufferedImageType());
            final Graphics2D dstGraphics = newImage.createGraphics();
            dstGraphics.setBackground(Color.WHITE);
            dstGraphics.clearRect(0, 0, image.getWidth(), image.getHeight());
            dstGraphics.drawImage(image, 0, 0, null);
            dstGraphics.dispose();
            image = newImage;
        }
        return image;
    }
    
    public void renderPageToGraphics(final int pageIndex, final Graphics2D graphics) throws IOException {
        this.renderPageToGraphics(pageIndex, graphics, 1.0f);
    }
    
    public void renderPageToGraphics(final int pageIndex, final Graphics2D graphics, final float scale) throws IOException {
        this.renderPageToGraphics(pageIndex, graphics, scale, scale);
    }
    
    public void renderPageToGraphics(final int pageIndex, final Graphics2D graphics, final float scaleX, final float scaleY) throws IOException {
        this.renderPageToGraphics(pageIndex, graphics, scaleX, scaleY, (this.defaultDestination == null) ? RenderDestination.VIEW : this.defaultDestination);
    }
    
    public void renderPageToGraphics(final int pageIndex, final Graphics2D graphics, final float scaleX, final float scaleY, final RenderDestination destination) throws IOException {
        final PDPage page = this.document.getPage(pageIndex);
        this.transform(graphics, page, scaleX, scaleY);
        final PDRectangle cropBox = page.getCropBox();
        graphics.clearRect(0, 0, (int)cropBox.getWidth(), (int)cropBox.getHeight());
        final RenderingHints actualRenderingHints = (this.renderingHints == null) ? this.createDefaultRenderingHints(graphics) : this.renderingHints;
        final PageDrawerParameters parameters = new PageDrawerParameters(this, page, this.subsamplingAllowed, destination, actualRenderingHints, this.imageDownscalingOptimizationThreshold);
        final PageDrawer drawer = this.createPageDrawer(parameters);
        drawer.drawPage(graphics, cropBox);
    }
    
    public boolean isGroupEnabled(final PDOptionalContentGroup group) {
        final PDOptionalContentProperties ocProperties = this.document.getDocumentCatalog().getOCProperties();
        return ocProperties == null || ocProperties.isGroupEnabled(group);
    }
    
    private void transform(final Graphics2D graphics, final PDPage page, final float scaleX, final float scaleY) {
        graphics.scale(scaleX, scaleY);
        final int rotationAngle = page.getRotation();
        final PDRectangle cropBox = page.getCropBox();
        if (rotationAngle != 0) {
            float translateX = 0.0f;
            float translateY = 0.0f;
            switch (rotationAngle) {
                case 90: {
                    translateX = cropBox.getHeight();
                    break;
                }
                case 270: {
                    translateY = cropBox.getWidth();
                    break;
                }
                case 180: {
                    translateX = cropBox.getWidth();
                    translateY = cropBox.getHeight();
                    break;
                }
            }
            graphics.translate(translateX, translateY);
            graphics.rotate(Math.toRadians(rotationAngle));
        }
    }
    
    private boolean isBitonal(final Graphics2D graphics) {
        final GraphicsConfiguration deviceConfiguration = graphics.getDeviceConfiguration();
        if (deviceConfiguration == null) {
            return false;
        }
        final GraphicsDevice device = deviceConfiguration.getDevice();
        if (device == null) {
            return false;
        }
        final DisplayMode displayMode = device.getDisplayMode();
        return displayMode != null && displayMode.getBitDepth() == 1;
    }
    
    private RenderingHints createDefaultRenderingHints(final Graphics2D graphics) {
        final RenderingHints r = new RenderingHints(null);
        r.put(RenderingHints.KEY_INTERPOLATION, this.isBitonal(graphics) ? RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR : RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        r.put(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        r.put(RenderingHints.KEY_ANTIALIASING, this.isBitonal(graphics) ? RenderingHints.VALUE_ANTIALIAS_OFF : RenderingHints.VALUE_ANTIALIAS_ON);
        return r;
    }
    
    protected PageDrawer createPageDrawer(final PageDrawerParameters parameters) throws IOException {
        final PageDrawer pageDrawer = new PageDrawer(parameters);
        pageDrawer.setAnnotationFilter(this.annotationFilter);
        return pageDrawer;
    }
    
    private boolean hasBlendMode(final PDPage page) {
        final PDResources resources = page.getResources();
        if (resources == null) {
            return false;
        }
        for (final COSName name : resources.getExtGStateNames()) {
            final PDExtendedGraphicsState extGState = resources.getExtGState(name);
            if (extGState == null) {
                continue;
            }
            final BlendMode blendMode = extGState.getBlendMode();
            if (blendMode != BlendMode.NORMAL) {
                return true;
            }
        }
        return false;
    }
    
    BufferedImage getPageImage() {
        return this.pageImage;
    }
    
    private static void suggestKCMS() {
        final String cmmProperty = System.getProperty("sun.java2d.cmm");
        if (isMinJdk8() && !"sun.java2d.cmm.kcms.KcmsServiceProvider".equals(cmmProperty)) {
            try {
                Class.forName("sun.java2d.cmm.kcms.KcmsServiceProvider");
                final String version = System.getProperty("java.version");
                if (version == null || isGoodVersion(version, "1.8.0_(\\d+)", 191) || isGoodVersion(version, "9.0.(\\d+)", 4)) {
                    return;
                }
                PDFRenderer.LOG.info("Your current java version is: " + version);
                PDFRenderer.LOG.info("To get higher rendering speed on old java 1.8 or 9 versions,");
                PDFRenderer.LOG.info("  update to the latest 1.8 or 9 version (>= 1.8.0_191 or >= 9.0.4),");
                PDFRenderer.LOG.info("  or");
                PDFRenderer.LOG.info("  use the option -Dsun.java2d.cmm=sun.java2d.cmm.kcms.KcmsServiceProvider");
                PDFRenderer.LOG.info("  or call System.setProperty(\"sun.java2d.cmm\", \"sun.java2d.cmm.kcms.KcmsServiceProvider\")");
            }
            catch (final ClassNotFoundException ex) {}
        }
    }
    
    private static boolean isGoodVersion(final String version, final String regex, final int min) {
        final Matcher matcher = Pattern.compile(regex).matcher(version);
        if (matcher.matches() && matcher.groupCount() >= 1) {
            try {
                final int v = Integer.parseInt(matcher.group(1));
                if (v >= min) {
                    return true;
                }
            }
            catch (final NumberFormatException ex) {
                return true;
            }
        }
        return false;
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
        LOG = LogFactory.getLog(PDFRenderer.class);
        PDFRenderer.kcmsLogged = false;
    }
}
