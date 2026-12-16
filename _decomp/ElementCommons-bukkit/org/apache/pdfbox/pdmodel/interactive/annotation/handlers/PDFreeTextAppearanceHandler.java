// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdfparser.PDFStreamParser;
import org.apache.fontbox.util.Charsets;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderEffectDictionary;
import java.util.regex.Matcher;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainText;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.PlainTextFormatter;
import org.apache.pdfbox.pdmodel.interactive.annotation.layout.AppearanceStyle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationMarkup;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.cos.COSName;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDFreeTextAppearanceHandler extends PDAbstractAppearanceHandler
{
    private static final Log LOG;
    private static final Pattern COLOR_PATTERN;
    private float fontSize;
    private COSName fontName;
    
    public PDFreeTextAppearanceHandler(final PDAnnotation annotation) {
        super(annotation);
        this.fontSize = 10.0f;
        this.fontName = COSName.HELV;
    }
    
    public PDFreeTextAppearanceHandler(final PDAnnotation annotation, final PDDocument document) {
        super(annotation, document);
        this.fontSize = 10.0f;
        this.fontName = COSName.HELV;
    }
    
    @Override
    public void generateAppearanceStreams() {
        this.generateNormalAppearance();
        this.generateRolloverAppearance();
        this.generateDownAppearance();
    }
    
    @Override
    public void generateNormalAppearance() {
        final PDAnnotationMarkup annotation = (PDAnnotationMarkup)this.getAnnotation();
        float[] pathsArray = new float[0];
        if ("FreeTextCallout".equals(annotation.getIntent())) {
            pathsArray = annotation.getCallout();
            if (pathsArray == null || (pathsArray.length != 4 && pathsArray.length != 6)) {
                pathsArray = new float[0];
            }
        }
        final AnnotationBorder ab = AnnotationBorder.getAnnotationBorder(annotation, annotation.getBorderStyle());
        PDAppearanceContentStream cs = null;
        try {
            cs = this.getNormalAppearanceAsContentStream(true);
            final boolean hasBackground = cs.setNonStrokingColorOnDemand(annotation.getColor());
            this.setOpacity(cs, annotation.getConstantOpacity());
            final PDColor strokingColor = this.extractNonStrokingColor(annotation);
            final boolean hasStroke = cs.setStrokingColorOnDemand(strokingColor);
            PDColor textColor = strokingColor;
            final String defaultStyleString = annotation.getDefaultStyleString();
            if (defaultStyleString != null) {
                final Matcher m = PDFreeTextAppearanceHandler.COLOR_PATTERN.matcher(defaultStyleString);
                if (m.find()) {
                    final int color = Integer.parseInt(m.group(1), 16);
                    final float r = (color >> 16 & 0xFF) / 255.0f;
                    final float g = (color >> 8 & 0xFF) / 255.0f;
                    final float b = (color & 0xFF) / 255.0f;
                    textColor = new PDColor(new float[] { r, g, b }, PDDeviceRGB.INSTANCE);
                }
            }
            if (ab.dashArray != null) {
                cs.setLineDashPattern(ab.dashArray, 0.0f);
            }
            cs.setLineWidth(ab.width);
            for (int i = 0; i < pathsArray.length / 2; ++i) {
                float x = pathsArray[i * 2];
                float y = pathsArray[i * 2 + 1];
                if (i == 0) {
                    if (PDFreeTextAppearanceHandler.SHORT_STYLES.contains(annotation.getLineEndingStyle())) {
                        final float x2 = pathsArray[2];
                        final float y2 = pathsArray[3];
                        final float len = (float)Math.sqrt(Math.pow(x - x2, 2.0) + Math.pow(y - y2, 2.0));
                        if (Float.compare(len, 0.0f) != 0) {
                            x += (x2 - x) / len * ab.width;
                            y += (y2 - y) / len * ab.width;
                        }
                    }
                    cs.moveTo(x, y);
                }
                else {
                    cs.lineTo(x, y);
                }
            }
            if (pathsArray.length > 0) {
                cs.stroke();
            }
            if ("FreeTextCallout".equals(annotation.getIntent()) && !"None".equals(annotation.getLineEndingStyle()) && pathsArray.length >= 4) {
                final float x3 = pathsArray[2];
                final float y3 = pathsArray[3];
                final float x4 = pathsArray[0];
                final float y4 = pathsArray[1];
                cs.saveGraphicsState();
                if (PDFreeTextAppearanceHandler.ANGLED_STYLES.contains(annotation.getLineEndingStyle())) {
                    final double angle = Math.atan2(y3 - y4, x3 - x4);
                    cs.transform(Matrix.getRotateInstance(angle, x4, y4));
                }
                else {
                    cs.transform(Matrix.getTranslateInstance(x4, y4));
                }
                this.drawStyle(annotation.getLineEndingStyle(), cs, 0.0f, 0.0f, ab.width, hasStroke, hasBackground, false);
                cs.restoreGraphicsState();
            }
            final PDBorderEffectDictionary borderEffect = annotation.getBorderEffect();
            PDRectangle borderBox;
            if (borderEffect != null && borderEffect.getStyle().equals("C")) {
                borderBox = this.applyRectDifferences(this.getRectangle(), annotation.getRectDifferences());
                final CloudyBorder cloudyBorder = new CloudyBorder(cs, borderEffect.getIntensity(), ab.width, this.getRectangle());
                cloudyBorder.createCloudyRectangle(annotation.getRectDifference());
                annotation.setRectangle(cloudyBorder.getRectangle());
                annotation.setRectDifference(cloudyBorder.getRectDifference());
                final PDAppearanceStream appearanceStream = annotation.getNormalAppearanceStream();
                appearanceStream.setBBox(cloudyBorder.getBBox());
                appearanceStream.setMatrix(cloudyBorder.getMatrix());
            }
            else {
                borderBox = this.applyRectDifferences(this.getRectangle(), annotation.getRectDifferences());
                annotation.getNormalAppearanceStream().setBBox(borderBox);
                final PDRectangle paddedRectangle = this.getPaddedRectangle(borderBox, ab.width / 2.0f);
                cs.addRect(paddedRectangle.getLowerLeftX(), paddedRectangle.getLowerLeftY(), paddedRectangle.getWidth(), paddedRectangle.getHeight());
            }
            cs.drawShape(ab.width, hasStroke, hasBackground);
            final int rotation = annotation.getCOSObject().getInt(COSName.ROTATE, 0);
            cs.transform(Matrix.getRotateInstance(Math.toRadians(rotation), 0.0f, 0.0f));
            final float width = (rotation == 90 || rotation == 270) ? borderBox.getHeight() : borderBox.getWidth();
            PDFont font = PDType1Font.HELVETICA;
            final float clipWidth = width - ab.width * 4.0f;
            final float clipHeight = (rotation == 90 || rotation == 270) ? (borderBox.getWidth() - ab.width * 4.0f) : (borderBox.getHeight() - ab.width * 4.0f);
            this.extractFontDetails(annotation);
            if (this.document != null && this.document.getDocumentCatalog().getAcroForm() != null) {
                final PDResources defaultResources = this.document.getDocumentCatalog().getAcroForm().getDefaultResources();
                if (defaultResources != null) {
                    final PDFont defaultResourcesFont = defaultResources.getFont(this.fontName);
                    if (defaultResourcesFont != null) {
                        font = defaultResourcesFont;
                    }
                }
            }
            final float yDelta = 0.7896f;
            float xOffset = 0.0f;
            float yOffset = 0.0f;
            float clipY = 0.0f;
            switch (rotation) {
                case 180: {
                    xOffset = -borderBox.getUpperRightX() + ab.width * 2.0f;
                    yOffset = -borderBox.getLowerLeftY() - ab.width * 2.0f - yDelta * this.fontSize;
                    clipY = -borderBox.getUpperRightY() + ab.width * 2.0f;
                    break;
                }
                case 90: {
                    xOffset = borderBox.getLowerLeftY() + ab.width * 2.0f;
                    yOffset = -borderBox.getLowerLeftX() - ab.width * 2.0f - yDelta * this.fontSize;
                    clipY = -borderBox.getUpperRightX() + ab.width * 2.0f;
                    break;
                }
                case 270: {
                    xOffset = -borderBox.getUpperRightY() + ab.width * 2.0f;
                    yOffset = borderBox.getUpperRightX() - ab.width * 2.0f - yDelta * this.fontSize;
                    clipY = borderBox.getLowerLeftX() + ab.width * 2.0f;
                    break;
                }
                default: {
                    xOffset = borderBox.getLowerLeftX() + ab.width * 2.0f;
                    yOffset = borderBox.getUpperRightY() - ab.width * 2.0f - yDelta * this.fontSize;
                    clipY = borderBox.getLowerLeftY() + ab.width * 2.0f;
                    break;
                }
            }
            cs.addRect(xOffset, clipY, clipWidth, clipHeight);
            cs.clip();
            if (annotation.getContents() != null) {
                cs.beginText();
                cs.setFont(font, this.fontSize);
                cs.setNonStrokingColor(textColor.getComponents());
                final AppearanceStyle appearanceStyle = new AppearanceStyle();
                appearanceStyle.setFont(font);
                appearanceStyle.setFontSize(this.fontSize);
                final PlainTextFormatter formatter = new PlainTextFormatter.Builder(cs).style(appearanceStyle).text(new PlainText(annotation.getContents())).width(width - ab.width * 4.0f).wrapLines(true).initialOffset(xOffset, yOffset).build();
                try {
                    formatter.format();
                }
                catch (final IllegalArgumentException ex) {
                    throw new IOException(ex);
                }
                finally {
                    cs.endText();
                }
            }
            if (pathsArray.length > 0) {
                final PDRectangle rect = this.getRectangle();
                float minX = Float.MAX_VALUE;
                float minY = Float.MAX_VALUE;
                float maxX = Float.MIN_VALUE;
                float maxY = Float.MIN_VALUE;
                for (int j = 0; j < pathsArray.length / 2; ++j) {
                    final float x5 = pathsArray[j * 2];
                    final float y5 = pathsArray[j * 2 + 1];
                    minX = Math.min(minX, x5);
                    minY = Math.min(minY, y5);
                    maxX = Math.max(maxX, x5);
                    maxY = Math.max(maxY, y5);
                }
                rect.setLowerLeftX(Math.min(minX - ab.width * 10.0f, rect.getLowerLeftX()));
                rect.setLowerLeftY(Math.min(minY - ab.width * 10.0f, rect.getLowerLeftY()));
                rect.setUpperRightX(Math.max(maxX + ab.width * 10.0f, rect.getUpperRightX()));
                rect.setUpperRightY(Math.max(maxY + ab.width * 10.0f, rect.getUpperRightY()));
                annotation.setRectangle(rect);
                annotation.getNormalAppearanceStream().setBBox(this.getRectangle());
            }
        }
        catch (final IOException ex2) {
            PDFreeTextAppearanceHandler.LOG.error(ex2);
        }
        finally {
            IOUtils.closeQuietly(cs);
        }
    }
    
    private PDColor extractNonStrokingColor(final PDAnnotationMarkup annotation) {
        PDColor strokingColor = new PDColor(new float[] { 0.0f }, PDDeviceGray.INSTANCE);
        final String defaultAppearance = annotation.getDefaultAppearance();
        if (defaultAppearance == null) {
            return strokingColor;
        }
        try {
            final PDFStreamParser parser = new PDFStreamParser(defaultAppearance.getBytes(Charsets.US_ASCII));
            COSArray arguments = new COSArray();
            COSArray colors = null;
            Operator graphicOp = null;
            for (Object token = parser.parseNextToken(); token != null; token = parser.parseNextToken()) {
                if (token instanceof COSObject) {
                    arguments.add(((COSObject)token).getObject());
                }
                else if (token instanceof Operator) {
                    final Operator op = (Operator)token;
                    final String name = op.getName();
                    if ("g".equals(name) || "rg".equals(name) || "k".equals(name)) {
                        graphicOp = op;
                        colors = arguments;
                    }
                    arguments = new COSArray();
                }
                else {
                    arguments.add((COSBase)token);
                }
            }
            if (graphicOp != null) {
                final String graphicOpName = graphicOp.getName();
                if ("g".equals(graphicOpName)) {
                    strokingColor = new PDColor(colors, PDDeviceGray.INSTANCE);
                }
                else if ("rg".equals(graphicOpName)) {
                    strokingColor = new PDColor(colors, PDDeviceRGB.INSTANCE);
                }
                else if ("k".equals(graphicOpName)) {
                    strokingColor = new PDColor(colors, PDDeviceCMYK.INSTANCE);
                }
            }
        }
        catch (final IOException ex) {
            PDFreeTextAppearanceHandler.LOG.warn("Problem parsing /DA, will use default black", ex);
        }
        return strokingColor;
    }
    
    private void extractFontDetails(final PDAnnotationMarkup annotation) {
        String defaultAppearance = annotation.getDefaultAppearance();
        if (defaultAppearance == null && this.document != null && this.document.getDocumentCatalog().getAcroForm() != null) {
            defaultAppearance = this.document.getDocumentCatalog().getAcroForm().getDefaultAppearance();
        }
        if (defaultAppearance == null) {
            return;
        }
        try {
            final PDFStreamParser parser = new PDFStreamParser(defaultAppearance.getBytes(Charsets.US_ASCII));
            COSArray arguments = new COSArray();
            COSArray fontArguments = new COSArray();
            for (Object token = parser.parseNextToken(); token != null; token = parser.parseNextToken()) {
                if (token instanceof COSObject) {
                    arguments.add(((COSObject)token).getObject());
                }
                else if (token instanceof Operator) {
                    final Operator op = (Operator)token;
                    final String name = op.getName();
                    if ("Tf".equals(name)) {
                        fontArguments = arguments;
                    }
                    arguments = new COSArray();
                }
                else {
                    arguments.add((COSBase)token);
                }
            }
            if (fontArguments.size() >= 2) {
                COSBase base = fontArguments.get(0);
                if (base instanceof COSName) {
                    this.fontName = (COSName)base;
                }
                base = fontArguments.get(1);
                if (base instanceof COSNumber) {
                    this.fontSize = ((COSNumber)base).floatValue();
                }
            }
        }
        catch (final IOException ex) {
            PDFreeTextAppearanceHandler.LOG.warn("Problem parsing /DA, will use default 'Helv 10'", ex);
        }
    }
    
    @Override
    public void generateRolloverAppearance() {
    }
    
    @Override
    public void generateDownAppearance() {
    }
    
    static {
        LOG = LogFactory.getLog(PDFreeTextAppearanceHandler.class);
        COLOR_PATTERN = Pattern.compile(".*color\\:\\s*\\#([0-9a-fA-F][0-9a-fA-F][0-9a-fA-F][0-9a-fA-F][0-9a-fA-F][0-9a-fA-F]).*");
    }
}
