// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.graphics.state.RenderingMode;
import org.apache.pdfbox.util.NumberFormatUtil;
import org.apache.pdfbox.util.Charsets;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import java.awt.Color;
import org.apache.pdfbox.pdmodel.graphics.color.PDICCBased;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceN;
import org.apache.pdfbox.pdmodel.graphics.color.PDSeparation;
import org.apache.pdfbox.pdmodel.graphics.color.PDPattern;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.graphics.image.PDInlineImage;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdfwriter.COSWriter;
import java.io.IOException;
import java.util.Locale;
import java.util.ArrayDeque;
import java.text.NumberFormat;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.font.PDFont;
import java.util.Deque;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.io.Closeable;

abstract class PDAbstractContentStream implements Closeable
{
    private static final Log LOG;
    protected final PDDocument document;
    protected final OutputStream outputStream;
    protected final PDResources resources;
    protected boolean inTextMode;
    protected final Deque<PDFont> fontStack;
    protected final Deque<PDColorSpace> nonStrokingColorSpaceStack;
    protected final Deque<PDColorSpace> strokingColorSpaceStack;
    private final NumberFormat formatDecimal;
    private final byte[] formatBuffer;
    
    PDAbstractContentStream(final PDDocument document, final OutputStream outputStream, final PDResources resources) {
        this.inTextMode = false;
        this.fontStack = new ArrayDeque<PDFont>();
        this.nonStrokingColorSpaceStack = new ArrayDeque<PDColorSpace>();
        this.strokingColorSpaceStack = new ArrayDeque<PDColorSpace>();
        this.formatDecimal = NumberFormat.getNumberInstance(Locale.US);
        this.formatBuffer = new byte[32];
        this.document = document;
        this.outputStream = outputStream;
        this.resources = resources;
        this.formatDecimal.setMaximumFractionDigits(4);
        this.formatDecimal.setGroupingUsed(false);
    }
    
    protected void setMaximumFractionDigits(final int fractionDigitsNumber) {
        this.formatDecimal.setMaximumFractionDigits(fractionDigitsNumber);
    }
    
    public void beginText() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: Nested beginText() calls are not allowed.");
        }
        this.writeOperator("BT");
        this.inTextMode = true;
    }
    
    public void endText() throws IOException {
        if (!this.inTextMode) {
            throw new IllegalStateException("Error: You must call beginText() before calling endText.");
        }
        this.writeOperator("ET");
        this.inTextMode = false;
    }
    
    public void setFont(final PDFont font, final float fontSize) throws IOException {
        if (this.fontStack.isEmpty()) {
            this.fontStack.add(font);
        }
        else {
            this.fontStack.pop();
            this.fontStack.push(font);
        }
        if (font.willBeSubset()) {
            if (this.document != null) {
                this.document.getFontsToSubset().add(font);
            }
            else {
                PDAbstractContentStream.LOG.warn("attempting to use subset font " + font.getName() + " without proper context");
            }
        }
        this.writeOperand(this.resources.add(font));
        this.writeOperand(fontSize);
        this.writeOperator("Tf");
    }
    
    public void showTextWithPositioning(final Object[] textWithPositioningArray) throws IOException {
        this.write("[");
        for (final Object obj : textWithPositioningArray) {
            if (obj instanceof String) {
                this.showTextInternal((String)obj);
            }
            else {
                if (!(obj instanceof Float)) {
                    throw new IllegalArgumentException("Argument must consist of array of Float and String types");
                }
                this.writeOperand((float)obj);
            }
        }
        this.write("] ");
        this.writeOperator("TJ");
    }
    
    public void showText(final String text) throws IOException {
        this.showTextInternal(text);
        this.write(" ");
        this.writeOperator("Tj");
    }
    
    protected void showTextInternal(final String text) throws IOException {
        if (!this.inTextMode) {
            throw new IllegalStateException("Must call beginText() before showText()");
        }
        if (this.fontStack.isEmpty()) {
            throw new IllegalStateException("Must call setFont() before showText()");
        }
        final PDFont font = this.fontStack.peek();
        byte[] encodedText = null;
        if (encodedText == null) {
            encodedText = font.encode(text);
        }
        if (font.willBeSubset()) {
            int codePoint;
            for (int offset = 0; offset < text.length(); offset += Character.charCount(codePoint)) {
                codePoint = text.codePointAt(offset);
                font.addToSubset(codePoint);
            }
        }
        COSWriter.writeString(encodedText, this.outputStream);
    }
    
    public void setLeading(final float leading) throws IOException {
        this.writeOperand(leading);
        this.writeOperator("TL");
    }
    
    public void newLine() throws IOException {
        if (!this.inTextMode) {
            throw new IllegalStateException("Must call beginText() before newLine()");
        }
        this.writeOperator("T*");
    }
    
    public void newLineAtOffset(final float tx, final float ty) throws IOException {
        if (!this.inTextMode) {
            throw new IllegalStateException("Error: must call beginText() before newLineAtOffset()");
        }
        this.writeOperand(tx);
        this.writeOperand(ty);
        this.writeOperator("Td");
    }
    
    public void setTextMatrix(final Matrix matrix) throws IOException {
        if (!this.inTextMode) {
            throw new IllegalStateException("Error: must call beginText() before setTextMatrix");
        }
        this.writeAffineTransform(matrix.createAffineTransform());
        this.writeOperator("Tm");
    }
    
    public void drawImage(final PDImageXObject image, final float x, final float y) throws IOException {
        this.drawImage(image, x, y, (float)image.getWidth(), (float)image.getHeight());
    }
    
    public void drawImage(final PDImageXObject image, final float x, final float y, final float width, final float height) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: drawImage is not allowed within a text block.");
        }
        this.saveGraphicsState();
        final AffineTransform transform = new AffineTransform(width, 0.0f, 0.0f, height, x, y);
        this.transform(new Matrix(transform));
        this.writeOperand(this.resources.add(image));
        this.writeOperator("Do");
        this.restoreGraphicsState();
    }
    
    public void drawImage(final PDImageXObject image, final Matrix matrix) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: drawImage is not allowed within a text block.");
        }
        this.saveGraphicsState();
        final AffineTransform transform = matrix.createAffineTransform();
        this.transform(new Matrix(transform));
        this.writeOperand(this.resources.add(image));
        this.writeOperator("Do");
        this.restoreGraphicsState();
    }
    
    public void drawImage(final PDInlineImage inlineImage, final float x, final float y) throws IOException {
        this.drawImage(inlineImage, x, y, (float)inlineImage.getWidth(), (float)inlineImage.getHeight());
    }
    
    public void drawImage(final PDInlineImage inlineImage, final float x, final float y, final float width, final float height) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: drawImage is not allowed within a text block.");
        }
        this.saveGraphicsState();
        this.transform(new Matrix(width, 0.0f, 0.0f, height, x, y));
        final StringBuilder sb = new StringBuilder();
        sb.append("BI");
        sb.append("\n /W ");
        sb.append(inlineImage.getWidth());
        sb.append("\n /H ");
        sb.append(inlineImage.getHeight());
        sb.append("\n /CS ");
        sb.append("/");
        sb.append(inlineImage.getColorSpace().getName());
        if (inlineImage.getDecode() != null && inlineImage.getDecode().size() > 0) {
            sb.append("\n /D ");
            sb.append("[");
            for (final COSBase base : inlineImage.getDecode()) {
                sb.append(((COSNumber)base).intValue());
                sb.append(" ");
            }
            sb.append("]");
        }
        if (inlineImage.isStencil()) {
            sb.append("\n /IM true");
        }
        sb.append("\n /BPC ");
        sb.append(inlineImage.getBitsPerComponent());
        this.write(sb.toString());
        this.writeLine();
        this.writeOperator("ID");
        this.writeBytes(inlineImage.getData());
        this.writeLine();
        this.writeOperator("EI");
        this.restoreGraphicsState();
    }
    
    public void drawForm(final PDFormXObject form) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: drawForm is not allowed within a text block.");
        }
        this.writeOperand(this.resources.add(form));
        this.writeOperator("Do");
    }
    
    public void transform(final Matrix matrix) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: Modifying the current transformation matrix is not allowed within text objects.");
        }
        this.writeAffineTransform(matrix.createAffineTransform());
        this.writeOperator("cm");
    }
    
    public void saveGraphicsState() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: Saving the graphics state is not allowed within text objects.");
        }
        if (!this.fontStack.isEmpty()) {
            this.fontStack.push(this.fontStack.peek());
        }
        if (!this.strokingColorSpaceStack.isEmpty()) {
            this.strokingColorSpaceStack.push(this.strokingColorSpaceStack.peek());
        }
        if (!this.nonStrokingColorSpaceStack.isEmpty()) {
            this.nonStrokingColorSpaceStack.push(this.nonStrokingColorSpaceStack.peek());
        }
        this.writeOperator("q");
    }
    
    public void restoreGraphicsState() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: Restoring the graphics state is not allowed within text objects.");
        }
        if (!this.fontStack.isEmpty()) {
            this.fontStack.pop();
        }
        if (!this.strokingColorSpaceStack.isEmpty()) {
            this.strokingColorSpaceStack.pop();
        }
        if (!this.nonStrokingColorSpaceStack.isEmpty()) {
            this.nonStrokingColorSpaceStack.pop();
        }
        this.writeOperator("Q");
    }
    
    protected COSName getName(final PDColorSpace colorSpace) {
        if (colorSpace instanceof PDDeviceGray || colorSpace instanceof PDDeviceRGB || colorSpace instanceof PDDeviceCMYK) {
            return COSName.getPDFName(colorSpace.getName());
        }
        return this.resources.add(colorSpace);
    }
    
    public void setStrokingColor(final PDColor color) throws IOException {
        if (this.strokingColorSpaceStack.isEmpty() || this.strokingColorSpaceStack.peek() != color.getColorSpace()) {
            this.writeOperand(this.getName(color.getColorSpace()));
            this.writeOperator("CS");
            this.setStrokingColorSpaceStack(color.getColorSpace());
        }
        for (final float value : color.getComponents()) {
            this.writeOperand(value);
        }
        if (color.getColorSpace() instanceof PDPattern) {
            this.writeOperand(color.getPatternName());
        }
        if (color.getColorSpace() instanceof PDPattern || color.getColorSpace() instanceof PDSeparation || color.getColorSpace() instanceof PDDeviceN || color.getColorSpace() instanceof PDICCBased) {
            this.writeOperator("SCN");
        }
        else {
            this.writeOperator("SC");
        }
    }
    
    public void setStrokingColor(final Color color) throws IOException {
        final float[] components = { color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f };
        final PDColor pdColor = new PDColor(components, PDDeviceRGB.INSTANCE);
        this.setStrokingColor(pdColor);
    }
    
    public void setStrokingColor(final float r, final float g, final float b) throws IOException {
        if (this.isOutsideOneInterval(r) || this.isOutsideOneInterval(g) || this.isOutsideOneInterval(b)) {
            throw new IllegalArgumentException("Parameters must be within 0..1, but are " + String.format("(%.2f,%.2f,%.2f)", r, g, b));
        }
        this.writeOperand(r);
        this.writeOperand(g);
        this.writeOperand(b);
        this.writeOperator("RG");
        this.setStrokingColorSpaceStack(PDDeviceRGB.INSTANCE);
    }
    
    @Deprecated
    public void setStrokingColor(final int r, final int g, final int b) throws IOException {
        if (this.isOutside255Interval(r) || this.isOutside255Interval(g) || this.isOutside255Interval(b)) {
            throw new IllegalArgumentException("Parameters must be within 0..255, but are " + String.format("(%d,%d,%d)", r, g, b));
        }
        this.setStrokingColor(r / 255.0f, g / 255.0f, b / 255.0f);
    }
    
    public void setStrokingColor(final float c, final float m, final float y, final float k) throws IOException {
        if (this.isOutsideOneInterval(c) || this.isOutsideOneInterval(m) || this.isOutsideOneInterval(y) || this.isOutsideOneInterval(k)) {
            throw new IllegalArgumentException("Parameters must be within 0..1, but are " + String.format("(%.2f,%.2f,%.2f,%.2f)", c, m, y, k));
        }
        this.writeOperand(c);
        this.writeOperand(m);
        this.writeOperand(y);
        this.writeOperand(k);
        this.writeOperator("K");
        this.setStrokingColorSpaceStack(PDDeviceCMYK.INSTANCE);
    }
    
    public void setStrokingColor(final float g) throws IOException {
        if (this.isOutsideOneInterval(g)) {
            throw new IllegalArgumentException("Parameter must be within 0..1, but is " + g);
        }
        this.writeOperand(g);
        this.writeOperator("G");
        this.setStrokingColorSpaceStack(PDDeviceGray.INSTANCE);
    }
    
    public void setNonStrokingColor(final PDColor color) throws IOException {
        if (this.nonStrokingColorSpaceStack.isEmpty() || this.nonStrokingColorSpaceStack.peek() != color.getColorSpace()) {
            this.writeOperand(this.getName(color.getColorSpace()));
            this.writeOperator("cs");
            this.setNonStrokingColorSpaceStack(color.getColorSpace());
        }
        for (final float value : color.getComponents()) {
            this.writeOperand(value);
        }
        if (color.getColorSpace() instanceof PDPattern) {
            this.writeOperand(color.getPatternName());
        }
        if (color.getColorSpace() instanceof PDPattern || color.getColorSpace() instanceof PDSeparation || color.getColorSpace() instanceof PDDeviceN || color.getColorSpace() instanceof PDICCBased) {
            this.writeOperator("scn");
        }
        else {
            this.writeOperator("sc");
        }
    }
    
    public void setNonStrokingColor(final Color color) throws IOException {
        final float[] components = { color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f };
        final PDColor pdColor = new PDColor(components, PDDeviceRGB.INSTANCE);
        this.setNonStrokingColor(pdColor);
    }
    
    public void setNonStrokingColor(final float r, final float g, final float b) throws IOException {
        if (this.isOutsideOneInterval(r) || this.isOutsideOneInterval(g) || this.isOutsideOneInterval(b)) {
            throw new IllegalArgumentException("Parameters must be within 0..1, but are " + String.format("(%.2f,%.2f,%.2f)", r, g, b));
        }
        this.writeOperand(r);
        this.writeOperand(g);
        this.writeOperand(b);
        this.writeOperator("rg");
        this.setNonStrokingColorSpaceStack(PDDeviceRGB.INSTANCE);
    }
    
    @Deprecated
    public void setNonStrokingColor(final int r, final int g, final int b) throws IOException {
        if (this.isOutside255Interval(r) || this.isOutside255Interval(g) || this.isOutside255Interval(b)) {
            throw new IllegalArgumentException("Parameters must be within 0..255, but are " + String.format("(%d,%d,%d)", r, g, b));
        }
        this.setNonStrokingColor(r / 255.0f, g / 255.0f, b / 255.0f);
    }
    
    public void setNonStrokingColor(final int c, final int m, final int y, final int k) throws IOException {
        if (this.isOutside255Interval(c) || this.isOutside255Interval(m) || this.isOutside255Interval(y) || this.isOutside255Interval(k)) {
            throw new IllegalArgumentException("Parameters must be within 0..255, but are " + String.format("(%d,%d,%d,%d)", c, m, y, k));
        }
        this.setNonStrokingColor(c / 255.0f, m / 255.0f, y / 255.0f, k / 255.0f);
    }
    
    public void setNonStrokingColor(final float c, final float m, final float y, final float k) throws IOException {
        if (this.isOutsideOneInterval(c) || this.isOutsideOneInterval(m) || this.isOutsideOneInterval(y) || this.isOutsideOneInterval(k)) {
            throw new IllegalArgumentException("Parameters must be within 0..1, but are " + String.format("(%.2f,%.2f,%.2f,%.2f)", c, m, y, k));
        }
        this.writeOperand(c);
        this.writeOperand(m);
        this.writeOperand(y);
        this.writeOperand(k);
        this.writeOperator("k");
        this.setNonStrokingColorSpaceStack(PDDeviceCMYK.INSTANCE);
    }
    
    @Deprecated
    public void setNonStrokingColor(final int g) throws IOException {
        if (this.isOutside255Interval(g)) {
            throw new IllegalArgumentException("Parameter must be within 0..255, but is " + g);
        }
        this.setNonStrokingColor(g / 255.0f);
    }
    
    public void setNonStrokingColor(final float g) throws IOException {
        if (this.isOutsideOneInterval(g)) {
            throw new IllegalArgumentException("Parameter must be within 0..1, but is " + g);
        }
        this.writeOperand(g);
        this.writeOperator("g");
        this.setNonStrokingColorSpaceStack(PDDeviceGray.INSTANCE);
    }
    
    public void addRect(final float x, final float y, final float width, final float height) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: addRect is not allowed within a text block.");
        }
        this.writeOperand(x);
        this.writeOperand(y);
        this.writeOperand(width);
        this.writeOperand(height);
        this.writeOperator("re");
    }
    
    public void curveTo(final float x1, final float y1, final float x2, final float y2, final float x3, final float y3) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: curveTo is not allowed within a text block.");
        }
        this.writeOperand(x1);
        this.writeOperand(y1);
        this.writeOperand(x2);
        this.writeOperand(y2);
        this.writeOperand(x3);
        this.writeOperand(y3);
        this.writeOperator("c");
    }
    
    public void curveTo2(final float x2, final float y2, final float x3, final float y3) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: curveTo2 is not allowed within a text block.");
        }
        this.writeOperand(x2);
        this.writeOperand(y2);
        this.writeOperand(x3);
        this.writeOperand(y3);
        this.writeOperator("v");
    }
    
    public void curveTo1(final float x1, final float y1, final float x3, final float y3) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: curveTo1 is not allowed within a text block.");
        }
        this.writeOperand(x1);
        this.writeOperand(y1);
        this.writeOperand(x3);
        this.writeOperand(y3);
        this.writeOperator("y");
    }
    
    public void moveTo(final float x, final float y) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: moveTo is not allowed within a text block.");
        }
        this.writeOperand(x);
        this.writeOperand(y);
        this.writeOperator("m");
    }
    
    public void lineTo(final float x, final float y) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: lineTo is not allowed within a text block.");
        }
        this.writeOperand(x);
        this.writeOperand(y);
        this.writeOperator("l");
    }
    
    public void stroke() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: stroke is not allowed within a text block.");
        }
        this.writeOperator("S");
    }
    
    public void closeAndStroke() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: closeAndStroke is not allowed within a text block.");
        }
        this.writeOperator("s");
    }
    
    public void fill() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: fill is not allowed within a text block.");
        }
        this.writeOperator("f");
    }
    
    public void fillEvenOdd() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: fillEvenOdd is not allowed within a text block.");
        }
        this.writeOperator("f*");
    }
    
    public void fillAndStroke() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: fillAndStroke is not allowed within a text block.");
        }
        this.writeOperator("B");
    }
    
    public void fillAndStrokeEvenOdd() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: fillAndStrokeEvenOdd is not allowed within a text block.");
        }
        this.writeOperator("B*");
    }
    
    public void closeAndFillAndStroke() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: closeAndFillAndStroke is not allowed within a text block.");
        }
        this.writeOperator("b");
    }
    
    public void closeAndFillAndStrokeEvenOdd() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: closeAndFillAndStrokeEvenOdd is not allowed within a text block.");
        }
        this.writeOperator("b*");
    }
    
    public void shadingFill(final PDShading shading) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: shadingFill is not allowed within a text block.");
        }
        this.writeOperand(this.resources.add(shading));
        this.writeOperator("sh");
    }
    
    public void closePath() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: closePath is not allowed within a text block.");
        }
        this.writeOperator("h");
    }
    
    public void clip() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: clip is not allowed within a text block.");
        }
        this.writeOperator("W");
        this.writeOperator("n");
    }
    
    public void clipEvenOdd() throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: clipEvenOdd is not allowed within a text block.");
        }
        this.writeOperator("W*");
        this.writeOperator("n");
    }
    
    public void setLineWidth(final float lineWidth) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: setLineWidth is not allowed within a text block.");
        }
        this.writeOperand(lineWidth);
        this.writeOperator("w");
    }
    
    public void setLineJoinStyle(final int lineJoinStyle) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: setLineJoinStyle is not allowed within a text block.");
        }
        if (lineJoinStyle >= 0 && lineJoinStyle <= 2) {
            this.writeOperand(lineJoinStyle);
            this.writeOperator("j");
            return;
        }
        throw new IllegalArgumentException("Error: unknown value for line join style");
    }
    
    public void setLineCapStyle(final int lineCapStyle) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: setLineCapStyle is not allowed within a text block.");
        }
        if (lineCapStyle >= 0 && lineCapStyle <= 2) {
            this.writeOperand(lineCapStyle);
            this.writeOperator("J");
            return;
        }
        throw new IllegalArgumentException("Error: unknown value for line cap style");
    }
    
    public void setLineDashPattern(final float[] pattern, final float phase) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: setLineDashPattern is not allowed within a text block.");
        }
        this.write("[");
        for (final float value : pattern) {
            this.writeOperand(value);
        }
        this.write("] ");
        this.writeOperand(phase);
        this.writeOperator("d");
    }
    
    public void setMiterLimit(final float miterLimit) throws IOException {
        if (this.inTextMode) {
            throw new IllegalStateException("Error: setMiterLimit is not allowed within a text block.");
        }
        if (miterLimit <= 0.0) {
            throw new IllegalArgumentException("A miter limit <= 0 is invalid and will not render in Acrobat Reader");
        }
        this.writeOperand(miterLimit);
        this.writeOperator("M");
    }
    
    public void beginMarkedContent(final COSName tag) throws IOException {
        this.writeOperand(tag);
        this.writeOperator("BMC");
    }
    
    public void beginMarkedContent(final COSName tag, final PDPropertyList propertyList) throws IOException {
        this.writeOperand(tag);
        this.writeOperand(this.resources.add(propertyList));
        this.writeOperator("BDC");
    }
    
    public void endMarkedContent() throws IOException {
        this.writeOperator("EMC");
    }
    
    public void setGraphicsStateParameters(final PDExtendedGraphicsState state) throws IOException {
        this.writeOperand(this.resources.add(state));
        this.writeOperator("gs");
    }
    
    public void addComment(final String comment) throws IOException {
        if (comment.indexOf(10) >= 0 || comment.indexOf(13) >= 0) {
            throw new IllegalArgumentException("comment should not include a newline");
        }
        this.outputStream.write(37);
        this.outputStream.write(comment.getBytes(Charsets.US_ASCII));
        this.outputStream.write(10);
    }
    
    protected void writeOperand(final float real) throws IOException {
        if (Float.isInfinite(real) || Float.isNaN(real)) {
            throw new IllegalArgumentException(real + " is not a finite number");
        }
        final int byteCount = NumberFormatUtil.formatFloatFast(real, this.formatDecimal.getMaximumFractionDigits(), this.formatBuffer);
        if (byteCount == -1) {
            this.write(this.formatDecimal.format(real));
        }
        else {
            this.outputStream.write(this.formatBuffer, 0, byteCount);
        }
        this.outputStream.write(32);
    }
    
    protected void writeOperand(final int integer) throws IOException {
        this.write(this.formatDecimal.format(integer));
        this.outputStream.write(32);
    }
    
    protected void writeOperand(final COSName name) throws IOException {
        name.writePDF(this.outputStream);
        this.outputStream.write(32);
    }
    
    protected void writeOperator(final String text) throws IOException {
        this.outputStream.write(text.getBytes(Charsets.US_ASCII));
        this.outputStream.write(10);
    }
    
    protected void write(final String text) throws IOException {
        this.outputStream.write(text.getBytes(Charsets.US_ASCII));
    }
    
    protected void write(final byte[] data) throws IOException {
        this.outputStream.write(data);
    }
    
    protected void writeLine() throws IOException {
        this.outputStream.write(10);
    }
    
    protected void writeBytes(final byte[] data) throws IOException {
        this.outputStream.write(data);
    }
    
    private void writeAffineTransform(final AffineTransform transform) throws IOException {
        final double[] values = new double[6];
        transform.getMatrix(values);
        for (final double v : values) {
            this.writeOperand((float)v);
        }
    }
    
    @Override
    public void close() throws IOException {
        if (this.inTextMode) {
            PDAbstractContentStream.LOG.warn("You did not call endText(), some viewers won't display your text");
        }
        this.outputStream.close();
    }
    
    protected boolean isOutside255Interval(final int val) {
        return val < 0 || val > 255;
    }
    
    private boolean isOutsideOneInterval(final double val) {
        return val < 0.0 || val > 1.0;
    }
    
    protected void setStrokingColorSpaceStack(final PDColorSpace colorSpace) {
        if (this.strokingColorSpaceStack.isEmpty()) {
            this.strokingColorSpaceStack.add(colorSpace);
        }
        else {
            this.strokingColorSpaceStack.pop();
            this.strokingColorSpaceStack.push(colorSpace);
        }
    }
    
    protected void setNonStrokingColorSpaceStack(final PDColorSpace colorSpace) {
        if (this.nonStrokingColorSpaceStack.isEmpty()) {
            this.nonStrokingColorSpaceStack.add(colorSpace);
        }
        else {
            this.nonStrokingColorSpaceStack.pop();
            this.nonStrokingColorSpaceStack.push(colorSpace);
        }
    }
    
    public void setCharacterSpacing(final float spacing) throws IOException {
        this.writeOperand(spacing);
        this.writeOperator("Tc");
    }
    
    public void setWordSpacing(final float spacing) throws IOException {
        this.writeOperand(spacing);
        this.writeOperator("Tw");
    }
    
    public void setHorizontalScaling(final float scale) throws IOException {
        this.writeOperand(scale);
        this.writeOperator("Tz");
    }
    
    public void setRenderingMode(final RenderingMode rm) throws IOException {
        this.writeOperand(rm.intValue());
        this.writeOperator("Tr");
    }
    
    public void setTextRise(final float rise) throws IOException {
        this.writeOperand(rise);
        this.writeOperator("Ts");
    }
    
    static {
        LOG = LogFactory.getLog(PDAbstractContentStream.class);
    }
}
