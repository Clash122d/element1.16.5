// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.dsig;

import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.GradientPaint;
import java.awt.Paint;
import java.awt.Composite;
import java.awt.AlphaComposite;
import java.awt.geom.AffineTransform;
import java.awt.font.TextLayout;
import java.awt.Font;
import java.awt.font.LineBreakMeasurer;
import java.awt.Color;
import java.text.AttributedCharacterIterator;
import java.awt.font.TextAttribute;
import java.text.AttributedString;
import java.awt.geom.Dimension2D;
import org.apache.poi.sl.draw.ImageRenderer;
import java.io.OutputStream;
import java.awt.image.RenderedImage;
import javax.imageio.ImageIO;
import java.io.ByteArrayOutputStream;
import java.awt.geom.Rectangle2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import org.apache.poi.sl.draw.DrawPictureShape;
import org.apache.poi.poifs.filesystem.FileMagic;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ooxml.POIXMLException;
import com.microsoft.schemas.vml.STExt;
import java.util.UUID;
import org.apache.poi.common.usermodel.PictureType;
import com.microsoft.schemas.vml.CTGroup;
import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.vml.CTImageData;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import java.io.IOException;
import org.apache.xmlbeans.XmlCursor;
import com.microsoft.schemas.office.office.CTSignatureLine;
import com.microsoft.schemas.vml.CTShape;
import org.apache.poi.hpsf.ClassID;
import javax.xml.namespace.QName;

public abstract class SignatureLine
{
    private static final String MS_OFFICE_URN = "urn:schemas-microsoft-com:office:office";
    protected static final QName QNAME_SIGNATURE_LINE;
    private ClassID setupId;
    private Boolean allowComments;
    private String signingInstructions;
    private String suggestedSigner;
    private String suggestedSigner2;
    private String suggestedSignerEmail;
    private String caption;
    private String invalidStamp;
    private byte[] plainSignature;
    private String contentType;
    private CTShape signatureShape;
    
    public SignatureLine() {
        this.signingInstructions = "Before signing the document, verify that the content you are signing is correct.";
        this.invalidStamp = "invalid";
    }
    
    public ClassID getSetupId() {
        return this.setupId;
    }
    
    public void setSetupId(final ClassID setupId) {
        this.setupId = setupId;
    }
    
    public Boolean getAllowComments() {
        return this.allowComments;
    }
    
    public void setAllowComments(final Boolean allowComments) {
        this.allowComments = allowComments;
    }
    
    public String getSigningInstructions() {
        return this.signingInstructions;
    }
    
    public void setSigningInstructions(final String signingInstructions) {
        this.signingInstructions = signingInstructions;
    }
    
    public String getSuggestedSigner() {
        return this.suggestedSigner;
    }
    
    public void setSuggestedSigner(final String suggestedSigner) {
        this.suggestedSigner = suggestedSigner;
    }
    
    public String getSuggestedSigner2() {
        return this.suggestedSigner2;
    }
    
    public void setSuggestedSigner2(final String suggestedSigner2) {
        this.suggestedSigner2 = suggestedSigner2;
    }
    
    public String getSuggestedSignerEmail() {
        return this.suggestedSignerEmail;
    }
    
    public void setSuggestedSignerEmail(final String suggestedSignerEmail) {
        this.suggestedSignerEmail = suggestedSignerEmail;
    }
    
    public String getDefaultCaption() {
        return this.suggestedSigner + "\n" + this.suggestedSigner2 + "\n" + this.suggestedSignerEmail;
    }
    
    public String getCaption() {
        return this.caption;
    }
    
    public void setCaption(final String caption) {
        this.caption = caption;
    }
    
    public String getInvalidStamp() {
        return this.invalidStamp;
    }
    
    public void setInvalidStamp(final String invalidStamp) {
        this.invalidStamp = invalidStamp;
    }
    
    public byte[] getPlainSignature() {
        return this.plainSignature;
    }
    
    public void setPlainSignature(final byte[] plainSignature) {
        this.plainSignature = plainSignature;
        this.contentType = null;
    }
    
    public String getContentType() {
        return this.contentType;
    }
    
    public void setContentType(final String contentType) {
        this.contentType = contentType;
    }
    
    public CTShape getSignatureShape() {
        return this.signatureShape;
    }
    
    public void setSignatureShape(final CTShape signatureShape) {
        this.signatureShape = signatureShape;
    }
    
    public void setSignatureShape(final CTSignatureLine signatureLine) {
        final XmlCursor cur = signatureLine.newCursor();
        cur.toParent();
        this.signatureShape = (CTShape)cur.getObject();
        cur.dispose();
    }
    
    public void updateSignatureConfig(final SignatureConfig config) throws IOException {
        if (this.plainSignature == null) {
            throw new IllegalStateException("Plain signature not initialized");
        }
        if (this.contentType == null) {
            this.determineContentType();
        }
        final byte[] signValid = this.generateImage(true, false);
        final byte[] signInvalid = this.generateImage(true, true);
        config.setSignatureImageSetupId(this.getSetupId());
        config.setSignatureImage(this.plainPng());
        config.setSignatureImageValid(signValid);
        config.setSignatureImageInvalid(signInvalid);
    }
    
    protected void parse() {
        if (this.signatureShape == null) {
            return;
        }
        final CTSignatureLine signatureLine = this.signatureShape.getSignaturelineArray(0);
        this.setSetupId(new ClassID(signatureLine.getId()));
        this.setAllowComments(signatureLine.isSetAllowcomments() ? Boolean.valueOf(STTrueFalse.TRUE.equals(signatureLine.getAllowcomments())) : null);
        this.setSuggestedSigner(signatureLine.getSuggestedsigner());
        this.setSuggestedSigner2(signatureLine.getSuggestedsigner2());
        this.setSuggestedSignerEmail(signatureLine.getSuggestedsigneremail());
        final XmlCursor cur = signatureLine.newCursor();
        try {
            this.setSigningInstructions(cur.getAttributeText(new QName("urn:schemas-microsoft-com:office:office", "signinginstructions")));
        }
        finally {
            cur.dispose();
        }
    }
    
    protected abstract void setRelationId(final CTImageData p0, final String p1);
    
    protected void add(final XmlObject signatureContainer, final AddPictureData addPictureData) {
        try {
            final byte[] inputImage = this.generateImage(false, false);
            final CTGroup grp = CTGroup.Factory.newInstance();
            grp.addNewShape();
            final XmlCursor contCur = signatureContainer.newCursor();
            contCur.toEndToken();
            final XmlCursor otherC = grp.newCursor();
            otherC.copyXmlContents(contCur);
            otherC.dispose();
            contCur.toPrevSibling();
            this.signatureShape = (CTShape)contCur.getObject();
            contCur.dispose();
            this.signatureShape.setAlt("Microsoft Office Signature Line...");
            this.signatureShape.setStyle("width:191.95pt;height:96.05pt");
            this.signatureShape.setType("rect");
            final String relationId = addPictureData.addPictureData(inputImage, PictureType.PNG);
            final CTImageData imgData = this.signatureShape.addNewImagedata();
            this.setRelationId(imgData, relationId);
            imgData.setTitle("");
            final CTSignatureLine xsl = this.signatureShape.addNewSignatureline();
            if (this.suggestedSigner != null) {
                xsl.setSuggestedsigner(this.suggestedSigner);
            }
            if (this.suggestedSigner2 != null) {
                xsl.setSuggestedsigner2(this.suggestedSigner2);
            }
            if (this.suggestedSignerEmail != null) {
                xsl.setSuggestedsigneremail(this.suggestedSignerEmail);
            }
            if (this.setupId == null) {
                this.setupId = new ClassID("{" + UUID.randomUUID().toString() + "}");
            }
            xsl.setId(this.setupId.toString());
            xsl.setAllowcomments(STTrueFalse.T);
            xsl.setIssignatureline(STTrueFalse.T);
            xsl.setProvid("{00000000-0000-0000-0000-000000000000}");
            xsl.setExt(STExt.EDIT);
            xsl.setSigninginstructionsset(STTrueFalse.T);
            final XmlCursor cur = xsl.newCursor();
            cur.setAttributeText(new QName("urn:schemas-microsoft-com:office:office", "signinginstructions"), this.signingInstructions);
            cur.dispose();
        }
        catch (final IOException | InvalidFormatException e) {
            throw new POIXMLException("Can't generate signature line image", e);
        }
    }
    
    protected void update() {
    }
    
    protected byte[] plainPng() throws IOException {
        final byte[] plain = this.getPlainSignature();
        final PictureType pictureType = PictureType.valueOf(FileMagic.valueOf(plain));
        if (pictureType == PictureType.UNKNOWN) {
            throw new IllegalArgumentException("Unsupported picture format");
        }
        final ImageRenderer rnd = DrawPictureShape.getImageRenderer(null, pictureType.contentType);
        if (rnd == null) {
            throw new UnsupportedOperationException(pictureType + " can't be rendered - did you provide poi-scratchpad and its dependencies (batik et al.)");
        }
        rnd.loadImage(this.getPlainSignature(), pictureType.contentType);
        final Dimension2D dim = rnd.getDimension();
        final int defaultWidth = 300;
        final int defaultHeight = (int)(defaultWidth * dim.getHeight() / dim.getWidth());
        final BufferedImage bi = new BufferedImage(defaultWidth, defaultHeight, 2);
        final Graphics2D gfx = bi.createGraphics();
        gfx.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        gfx.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
        gfx.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        gfx.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        rnd.drawImage(gfx, new Rectangle2D.Double(0.0, 0.0, defaultWidth, defaultHeight));
        gfx.dispose();
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ImageIO.write(bi, "PNG", bos);
        return bos.toByteArray();
    }
    
    protected byte[] generateImage(final boolean showSignature, final boolean showInvalidStamp) throws IOException {
        final BufferedImage bi = new BufferedImage(400, 150, 2);
        final Graphics2D gfx = bi.createGraphics();
        gfx.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        gfx.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
        gfx.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        gfx.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        final String markX = "X\n";
        final String lineX = new String(new char[500]).replace("\u0000", " ") + "\n";
        final String cap = (this.getCaption() == null) ? this.getDefaultCaption() : this.getCaption();
        final String text = markX + lineX + cap.replaceAll("(?m)^", "    ");
        final AttributedString as = new AttributedString(text);
        as.addAttribute(TextAttribute.FAMILY, "SansSerif");
        as.addAttribute(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON, markX.length(), text.indexOf(10, markX.length()));
        as.addAttribute(TextAttribute.SIZE, 15, 0, markX.length());
        as.addAttribute(TextAttribute.SIZE, 12, markX.length(), text.length());
        gfx.setColor(Color.BLACK);
        final AttributedCharacterIterator chIter = as.getIterator();
        final FontRenderContext frc = gfx.getFontRenderContext();
        final LineBreakMeasurer measurer = new LineBreakMeasurer(chIter, frc);
        float y = 80.0f;
        float x = 5.0f;
        int lineNr = 0;
        while (measurer.getPosition() < chIter.getEndIndex()) {
            final int mpos = measurer.getPosition();
            int limit = text.indexOf(10, mpos);
            limit = ((limit == -1) ? text.length() : (limit + 1));
            final TextLayout textLayout = measurer.nextLayout(bi.getWidth() - 10.0f, limit, false);
            if (lineNr != 1) {
                y += textLayout.getAscent();
            }
            textLayout.draw(gfx, x, y);
            y += textLayout.getDescent() + textLayout.getLeading();
            ++lineNr;
        }
        if (showSignature && this.plainSignature != null && this.contentType != null) {
            final ImageRenderer renderer = DrawPictureShape.getImageRenderer(gfx, this.contentType);
            renderer.loadImage(this.plainSignature, this.contentType);
            final double targetX = 10.0;
            final double targetY = 100.0;
            final double targetWidth = bi.getWidth() - targetX;
            final double targetHeight = targetY - 5.0;
            final Dimension2D dim = renderer.getDimension();
            final double scale = Math.min(targetWidth / dim.getWidth(), targetHeight / dim.getHeight());
            final double effWidth = dim.getWidth() * scale;
            final double effHeight = dim.getHeight() * scale;
            renderer.drawImage(gfx, new Rectangle2D.Double(targetX + (bi.getWidth() - effWidth) / 2.0, targetY - effHeight, effWidth, effHeight));
        }
        if (showInvalidStamp && this.invalidStamp != null && !this.invalidStamp.isEmpty()) {
            gfx.setFont(new Font("Lucida Bright", 2, 60));
            gfx.rotate(Math.toRadians(-15.0), bi.getWidth() / 2.0, bi.getHeight() / 2.0);
            final TextLayout tl = new TextLayout(this.invalidStamp, gfx.getFont(), gfx.getFontRenderContext());
            final Rectangle2D bounds = tl.getBounds();
            x = (float)((bi.getWidth() - bounds.getWidth()) / 2.0 - bounds.getX());
            y = (float)((bi.getHeight() - bounds.getHeight()) / 2.0 - bounds.getY());
            final Shape outline = tl.getOutline(AffineTransform.getTranslateInstance(x + 2.0f, y + 1.0f));
            gfx.setComposite(AlphaComposite.getInstance(3, 0.3f));
            gfx.setPaint(Color.RED);
            gfx.draw(outline);
            gfx.setPaint(new GradientPaint(0.0f, 0.0f, Color.RED, 30.0f, 20.0f, new Color(128, 128, 255), true));
            tl.draw(gfx, x, y);
        }
        gfx.dispose();
        final ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ImageIO.write(bi, "PNG", bos);
        return bos.toByteArray();
    }
    
    private void determineContentType() {
        final FileMagic fm = FileMagic.valueOf(this.plainSignature);
        final PictureType type = PictureType.valueOf(fm);
        if (type == PictureType.UNKNOWN) {
            throw new IllegalArgumentException("unknown image type");
        }
        this.contentType = type.contentType;
    }
    
    static {
        QNAME_SIGNATURE_LINE = new QName("urn:schemas-microsoft-com:office:office", "signatureline");
    }
    
    protected interface AddPictureData
    {
        String addPictureData(final byte[] p0, final PictureType p1) throws InvalidFormatException;
    }
}
