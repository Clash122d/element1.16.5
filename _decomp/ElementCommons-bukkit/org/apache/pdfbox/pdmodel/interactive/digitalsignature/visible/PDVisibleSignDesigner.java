// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import javax.imageio.ImageIO;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDPage;
import java.io.File;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.io.IOException;
import java.io.InputStream;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class PDVisibleSignDesigner
{
    private Float imageWidth;
    private Float imageHeight;
    private float xAxis;
    private float yAxis;
    private float pageHeight;
    private float pageWidth;
    private BufferedImage image;
    private String signatureFieldName;
    private byte[] formatterRectangleParams;
    private int[] formatterRectangleParameters;
    private AffineTransform affineTransform;
    private float imageSizeInPercents;
    private int rotation;
    
    public PDVisibleSignDesigner(final String filename, final InputStream imageStream, final int page) throws IOException {
        this.signatureFieldName = "sig";
        this.formatterRectangleParams = new byte[] { 0, 0, 100, 50 };
        this.formatterRectangleParameters = new int[] { 0, 0, 100, 50 };
        this.affineTransform = new AffineTransform();
        this.rotation = 0;
        this.readImageStream(imageStream);
        this.calculatePageSizeFromFile(filename, page);
    }
    
    public PDVisibleSignDesigner(final InputStream documentStream, final InputStream imageStream, final int page) throws IOException {
        this.signatureFieldName = "sig";
        this.formatterRectangleParams = new byte[] { 0, 0, 100, 50 };
        this.formatterRectangleParameters = new int[] { 0, 0, 100, 50 };
        this.affineTransform = new AffineTransform();
        this.rotation = 0;
        this.readImageStream(imageStream);
        this.calculatePageSizeFromStream(documentStream, page);
    }
    
    public PDVisibleSignDesigner(final PDDocument document, final InputStream imageStream, final int page) throws IOException {
        this.signatureFieldName = "sig";
        this.formatterRectangleParams = new byte[] { 0, 0, 100, 50 };
        this.formatterRectangleParameters = new int[] { 0, 0, 100, 50 };
        this.affineTransform = new AffineTransform();
        this.rotation = 0;
        this.readImageStream(imageStream);
        this.calculatePageSize(document, page);
    }
    
    public PDVisibleSignDesigner(final String filename, final BufferedImage image, final int page) throws IOException {
        this.signatureFieldName = "sig";
        this.formatterRectangleParams = new byte[] { 0, 0, 100, 50 };
        this.formatterRectangleParameters = new int[] { 0, 0, 100, 50 };
        this.affineTransform = new AffineTransform();
        this.rotation = 0;
        this.setImage(image);
        this.calculatePageSizeFromFile(filename, page);
    }
    
    public PDVisibleSignDesigner(final InputStream documentStream, final BufferedImage image, final int page) throws IOException {
        this.signatureFieldName = "sig";
        this.formatterRectangleParams = new byte[] { 0, 0, 100, 50 };
        this.formatterRectangleParameters = new int[] { 0, 0, 100, 50 };
        this.affineTransform = new AffineTransform();
        this.rotation = 0;
        this.setImage(image);
        this.calculatePageSizeFromStream(documentStream, page);
    }
    
    public PDVisibleSignDesigner(final PDDocument document, final BufferedImage image, final int page) {
        this.signatureFieldName = "sig";
        this.formatterRectangleParams = new byte[] { 0, 0, 100, 50 };
        this.formatterRectangleParameters = new int[] { 0, 0, 100, 50 };
        this.affineTransform = new AffineTransform();
        this.rotation = 0;
        this.setImage(image);
        this.calculatePageSize(document, page);
    }
    
    public PDVisibleSignDesigner(final InputStream imageStream) throws IOException {
        this.signatureFieldName = "sig";
        this.formatterRectangleParams = new byte[] { 0, 0, 100, 50 };
        this.formatterRectangleParameters = new int[] { 0, 0, 100, 50 };
        this.affineTransform = new AffineTransform();
        this.rotation = 0;
        this.readImageStream(imageStream);
    }
    
    private void calculatePageSizeFromFile(final String filename, final int page) throws IOException {
        final PDDocument document = PDDocument.load(new File(filename));
        this.calculatePageSize(document, page);
        document.close();
    }
    
    private void calculatePageSizeFromStream(final InputStream documentStream, final int page) throws IOException {
        final PDDocument document = PDDocument.load(documentStream);
        this.calculatePageSize(document, page);
        document.close();
    }
    
    private void calculatePageSize(final PDDocument document, final int page) {
        if (page < 1) {
            throw new IllegalArgumentException("First page of pdf is 1, not " + page);
        }
        final PDPage firstPage = document.getPage(page - 1);
        final PDRectangle mediaBox = firstPage.getMediaBox();
        this.pageHeight(mediaBox.getHeight());
        this.pageWidth = mediaBox.getWidth();
        this.imageSizeInPercents = 100.0f;
        this.rotation = firstPage.getRotation() % 360;
    }
    
    public PDVisibleSignDesigner adjustForRotation() {
        switch (this.rotation) {
            case 90: {
                float temp = this.yAxis;
                this.yAxis = this.pageHeight - this.xAxis - this.imageWidth;
                this.xAxis = temp;
                this.affineTransform = new AffineTransform(0.0f, this.imageHeight / this.imageWidth, -this.imageWidth / this.imageHeight, 0.0f, this.imageWidth, 0.0f);
                temp = this.imageHeight;
                this.imageHeight = this.imageWidth;
                this.imageWidth = temp;
                break;
            }
            case 180: {
                final float newX = this.pageWidth - this.xAxis - this.imageWidth;
                final float newY = this.pageHeight - this.yAxis - this.imageHeight;
                this.xAxis = newX;
                this.yAxis = newY;
                this.affineTransform = new AffineTransform(-1.0f, 0.0f, 0.0f, -1.0f, this.imageWidth, this.imageHeight);
                break;
            }
            case 270: {
                float temp = this.xAxis;
                this.xAxis = this.pageWidth - this.yAxis - this.imageHeight;
                this.yAxis = temp;
                this.affineTransform = new AffineTransform(0.0f, -this.imageHeight / this.imageWidth, this.imageWidth / this.imageHeight, 0.0f, 0.0f, this.imageHeight);
                temp = this.imageHeight;
                this.imageHeight = this.imageWidth;
                this.imageWidth = temp;
                break;
            }
        }
        return this;
    }
    
    public PDVisibleSignDesigner signatureImage(final String path) throws IOException {
        InputStream in = null;
        try {
            in = new BufferedInputStream(new FileInputStream(path));
            this.readImageStream(in);
        }
        finally {
            IOUtils.closeQuietly(in);
        }
        return this;
    }
    
    public PDVisibleSignDesigner zoom(final float percent) {
        this.imageHeight += this.imageHeight * percent / 100.0f;
        this.imageWidth += this.imageWidth * percent / 100.0f;
        this.formatterRectangleParameters[2] = (int)(float)this.imageWidth;
        this.formatterRectangleParameters[3] = (int)(float)this.imageHeight;
        return this;
    }
    
    public PDVisibleSignDesigner coordinates(final float x, final float y) {
        this.xAxis(x);
        this.yAxis(y);
        return this;
    }
    
    public float getxAxis() {
        return this.xAxis;
    }
    
    public PDVisibleSignDesigner xAxis(final float xAxis) {
        this.xAxis = xAxis;
        return this;
    }
    
    public float getyAxis() {
        return this.yAxis;
    }
    
    public PDVisibleSignDesigner yAxis(final float yAxis) {
        this.yAxis = yAxis;
        return this;
    }
    
    public float getWidth() {
        return this.imageWidth;
    }
    
    public PDVisibleSignDesigner width(final float width) {
        this.imageWidth = width;
        this.formatterRectangleParameters[2] = (int)width;
        return this;
    }
    
    public float getHeight() {
        return this.imageHeight;
    }
    
    public PDVisibleSignDesigner height(final float height) {
        this.imageHeight = height;
        this.formatterRectangleParameters[3] = (int)height;
        return this;
    }
    
    protected float getTemplateHeight() {
        return this.getPageHeight();
    }
    
    private PDVisibleSignDesigner pageHeight(final float templateHeight) {
        this.pageHeight = templateHeight;
        return this;
    }
    
    public String getSignatureFieldName() {
        return this.signatureFieldName;
    }
    
    public PDVisibleSignDesigner signatureFieldName(final String signatureFieldName) {
        this.signatureFieldName = signatureFieldName;
        return this;
    }
    
    public BufferedImage getImage() {
        return this.image;
    }
    
    private void readImageStream(final InputStream stream) throws IOException {
        ImageIO.setUseCache(false);
        this.setImage(ImageIO.read(stream));
    }
    
    private void setImage(final BufferedImage image) {
        this.image = image;
        this.imageHeight = Float.valueOf(image.getHeight());
        this.imageWidth = Float.valueOf(image.getWidth());
        this.formatterRectangleParameters[2] = image.getWidth();
        this.formatterRectangleParameters[3] = image.getHeight();
    }
    
    @Deprecated
    public byte[] getAffineTransformParams() {
        return new byte[] { (byte)this.affineTransform.getScaleX(), (byte)this.affineTransform.getShearY(), (byte)this.affineTransform.getShearX(), (byte)this.affineTransform.getScaleY(), (byte)this.affineTransform.getTranslateX(), (byte)this.affineTransform.getTranslateY() };
    }
    
    public AffineTransform getTransform() {
        return this.affineTransform;
    }
    
    @Deprecated
    public PDVisibleSignDesigner affineTransformParams(final byte[] affineTransformParams) {
        this.affineTransform = new AffineTransform(affineTransformParams[0], affineTransformParams[1], affineTransformParams[2], affineTransformParams[3], affineTransformParams[4], affineTransformParams[5]);
        return this;
    }
    
    public PDVisibleSignDesigner transform(final AffineTransform affineTransform) {
        this.affineTransform = new AffineTransform(affineTransform);
        return this;
    }
    
    @Deprecated
    public byte[] getFormatterRectangleParams() {
        return this.formatterRectangleParams;
    }
    
    public int[] getFormatterRectangleParameters() {
        return this.formatterRectangleParameters;
    }
    
    @Deprecated
    public PDVisibleSignDesigner formatterRectangleParams(final byte[] formatterRectangleParams) {
        this.formatterRectangleParams = formatterRectangleParams;
        return this;
    }
    
    public PDVisibleSignDesigner formatterRectangleParameters(final int[] formatterRectangleParameters) {
        this.formatterRectangleParameters = formatterRectangleParameters;
        return this;
    }
    
    public float getPageWidth() {
        return this.pageWidth;
    }
    
    public PDVisibleSignDesigner pageWidth(final float pageWidth) {
        this.pageWidth = pageWidth;
        return this;
    }
    
    public float getPageHeight() {
        return this.pageHeight;
    }
    
    public float getImageSizeInPercents() {
        return this.imageSizeInPercents;
    }
    
    public void imageSizeInPercents(final float imageSizeInPercents) {
        this.imageSizeInPercents = imageSizeInPercents;
    }
    
    public String getSignatureText() {
        throw new UnsupportedOperationException("That method is not yet implemented");
    }
    
    public PDVisibleSignDesigner signatureText(final String signatureText) {
        throw new UnsupportedOperationException("That method is not yet implemented");
    }
}
