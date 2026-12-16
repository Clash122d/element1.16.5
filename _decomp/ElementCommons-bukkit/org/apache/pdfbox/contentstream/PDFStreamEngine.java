// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.awt.geom.Point2D;
import org.apache.pdfbox.pdmodel.graphics.PDLineDashPattern;
import org.apache.pdfbox.contentstream.operator.state.EmptyGraphicsStackException;
import org.apache.pdfbox.filter.MissingImageReaderException;
import org.apache.pdfbox.pdmodel.MissingResourceException;
import org.apache.pdfbox.contentstream.operator.MissingOperandException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.font.PDType3Font;
import org.apache.pdfbox.util.Vector;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.graphics.state.PDTextState;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import java.awt.geom.GeneralPath;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdfparser.PDFStreamParser;
import org.apache.pdfbox.cos.COSBase;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDTilingPattern;
import java.awt.geom.Rectangle2D;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.font.PDType3CharProc;
import org.apache.pdfbox.pdmodel.graphics.state.PDSoftMask;
import org.apache.pdfbox.pdmodel.graphics.blend.BlendMode;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.form.PDTransparencyGroup;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.state.PDGraphicsState;
import java.util.Deque;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public abstract class PDFStreamEngine
{
    private static final Log LOG;
    private final Map<String, OperatorProcessor> operators;
    private Matrix textMatrix;
    private Matrix textLineMatrix;
    private Deque<PDGraphicsState> graphicsStack;
    private PDResources resources;
    private PDPage currentPage;
    private boolean isProcessingPage;
    private Matrix initialMatrix;
    private int level;
    
    protected PDFStreamEngine() {
        this.operators = new HashMap<String, OperatorProcessor>(80);
        this.graphicsStack = new ArrayDeque<PDGraphicsState>();
        this.level = 0;
    }
    
    @Deprecated
    public void registerOperatorProcessor(final String operator, final OperatorProcessor op) {
        op.setContext(this);
        this.operators.put(operator, op);
    }
    
    public final void addOperator(final OperatorProcessor op) {
        op.setContext(this);
        this.operators.put(op.getName(), op);
    }
    
    private void initPage(final PDPage page) {
        if (page == null) {
            throw new IllegalArgumentException("Page cannot be null");
        }
        this.currentPage = page;
        this.graphicsStack.clear();
        this.graphicsStack.push(new PDGraphicsState(page.getCropBox()));
        this.textMatrix = null;
        this.textLineMatrix = null;
        this.resources = null;
        this.initialMatrix = page.getMatrix();
    }
    
    public void processPage(final PDPage page) throws IOException {
        this.initPage(page);
        if (page.hasContents()) {
            this.isProcessingPage = true;
            this.processStream(page);
            this.isProcessingPage = false;
        }
    }
    
    public void showTransparencyGroup(final PDTransparencyGroup form) throws IOException {
        this.processTransparencyGroup(form);
    }
    
    public void showForm(final PDFormXObject form) throws IOException {
        if (this.currentPage == null) {
            throw new IllegalStateException("No current page, call #processChildStream(PDContentStream, PDPage) instead");
        }
        if (form.getCOSObject().getLength() > 0L) {
            this.processStream(form);
        }
    }
    
    protected void processSoftMask(final PDTransparencyGroup group) throws IOException {
        this.saveGraphicsState();
        final Matrix softMaskCTM = this.getGraphicsState().getSoftMask().getInitialTransformationMatrix();
        this.getGraphicsState().setCurrentTransformationMatrix(softMaskCTM);
        this.processTransparencyGroup(group);
        this.restoreGraphicsState();
    }
    
    protected void processTransparencyGroup(final PDTransparencyGroup group) throws IOException {
        if (this.currentPage == null) {
            throw new IllegalStateException("No current page, call #processChildStream(PDContentStream, PDPage) instead");
        }
        final PDResources parent = this.pushResources(group);
        final Deque<PDGraphicsState> savedStack = this.saveGraphicsStack();
        final Matrix parentMatrix = this.initialMatrix;
        this.initialMatrix = this.getGraphicsState().getCurrentTransformationMatrix().clone();
        this.getGraphicsState().getCurrentTransformationMatrix().concatenate(group.getMatrix());
        this.getGraphicsState().setBlendMode(BlendMode.NORMAL);
        this.getGraphicsState().setAlphaConstant(1.0);
        this.getGraphicsState().setNonStrokeAlphaConstant(1.0);
        this.getGraphicsState().setSoftMask(null);
        this.clipToRect(group.getBBox());
        this.processStreamOperators(group);
        this.initialMatrix = parentMatrix;
        this.restoreGraphicsStack(savedStack);
        this.popResources(parent);
    }
    
    protected void processType3Stream(final PDType3CharProc charProc, final Matrix textRenderingMatrix) throws IOException {
        if (this.currentPage == null) {
            throw new IllegalStateException("No current page, call #processChildStream(PDContentStream, PDPage) instead");
        }
        final PDResources parent = this.pushResources(charProc);
        final Deque<PDGraphicsState> savedStack = this.saveGraphicsStack();
        this.getGraphicsState().setCurrentTransformationMatrix(textRenderingMatrix);
        this.getGraphicsState().getCurrentTransformationMatrix().concatenate(charProc.getMatrix());
        final Matrix textMatrixOld = this.textMatrix;
        this.textMatrix = new Matrix();
        final Matrix textLineMatrixOld = this.textLineMatrix;
        this.textLineMatrix = new Matrix();
        this.processStreamOperators(charProc);
        this.textMatrix = textMatrixOld;
        this.textLineMatrix = textLineMatrixOld;
        this.restoreGraphicsStack(savedStack);
        this.popResources(parent);
    }
    
    protected void processAnnotation(final PDAnnotation annotation, final PDAppearanceStream appearance) throws IOException {
        final PDResources parent = this.pushResources(appearance);
        final Deque<PDGraphicsState> savedStack = this.saveGraphicsStack();
        final PDRectangle bbox = appearance.getBBox();
        final PDRectangle rect = annotation.getRectangle();
        final Matrix matrix = appearance.getMatrix();
        if (rect != null && rect.getWidth() > 0.0f && rect.getHeight() > 0.0f && bbox != null && bbox.getWidth() > 0.0f && bbox.getHeight() > 0.0f) {
            final Rectangle2D transformedBox = bbox.transform(matrix).getBounds2D();
            final Matrix a = Matrix.getTranslateInstance(rect.getLowerLeftX(), rect.getLowerLeftY());
            a.concatenate(Matrix.getScaleInstance((float)(rect.getWidth() / transformedBox.getWidth()), (float)(rect.getHeight() / transformedBox.getHeight())));
            a.concatenate(Matrix.getTranslateInstance((float)(-transformedBox.getX()), (float)(-transformedBox.getY())));
            final Matrix aa = Matrix.concatenate(a, matrix);
            this.getGraphicsState().setCurrentTransformationMatrix(aa);
            this.clipToRect(bbox);
            this.initialMatrix = aa.clone();
            this.processStreamOperators(appearance);
        }
        this.restoreGraphicsStack(savedStack);
        this.popResources(parent);
    }
    
    protected final void processTilingPattern(final PDTilingPattern tilingPattern, final PDColor color, final PDColorSpace colorSpace) throws IOException {
        this.processTilingPattern(tilingPattern, color, colorSpace, tilingPattern.getMatrix());
    }
    
    protected final void processTilingPattern(final PDTilingPattern tilingPattern, PDColor color, final PDColorSpace colorSpace, final Matrix patternMatrix) throws IOException {
        final PDResources parent = this.pushResources(tilingPattern);
        final Matrix parentMatrix = this.initialMatrix;
        this.initialMatrix = Matrix.concatenate(this.initialMatrix, patternMatrix);
        final Deque<PDGraphicsState> savedStack = this.saveGraphicsStack();
        final Rectangle2D bbox = tilingPattern.getBBox().transform(patternMatrix).getBounds2D();
        final PDRectangle rect = new PDRectangle((float)bbox.getX(), (float)bbox.getY(), (float)bbox.getWidth(), (float)bbox.getHeight());
        this.graphicsStack.push(new PDGraphicsState(rect));
        if (colorSpace != null) {
            color = new PDColor(color.getComponents(), colorSpace);
            this.getGraphicsState().setNonStrokingColorSpace(colorSpace);
            this.getGraphicsState().setNonStrokingColor(color);
            this.getGraphicsState().setStrokingColorSpace(colorSpace);
            this.getGraphicsState().setStrokingColor(color);
        }
        this.getGraphicsState().getCurrentTransformationMatrix().concatenate(patternMatrix);
        this.clipToRect(tilingPattern.getBBox());
        final Matrix textMatrixSave = this.textMatrix;
        final Matrix textLineMatrixSave = this.textLineMatrix;
        this.processStreamOperators(tilingPattern);
        this.textMatrix = textMatrixSave;
        this.textLineMatrix = textLineMatrixSave;
        this.initialMatrix = parentMatrix;
        this.restoreGraphicsStack(savedStack);
        this.popResources(parent);
    }
    
    public void showAnnotation(final PDAnnotation annotation) throws IOException {
        final PDAppearanceStream appearanceStream = this.getAppearance(annotation);
        if (appearanceStream != null) {
            this.processAnnotation(annotation, appearanceStream);
        }
    }
    
    public PDAppearanceStream getAppearance(final PDAnnotation annotation) {
        return annotation.getNormalAppearanceStream();
    }
    
    protected void processChildStream(final PDContentStream contentStream, final PDPage page) throws IOException {
        if (this.isProcessingPage) {
            throw new IllegalStateException("Current page has already been set via  #processPage(PDPage) call #processChildStream(PDContentStream) instead");
        }
        this.initPage(page);
        this.processStream(contentStream);
        this.currentPage = null;
    }
    
    private void processStream(final PDContentStream contentStream) throws IOException {
        final PDResources parent = this.pushResources(contentStream);
        final Deque<PDGraphicsState> savedStack = this.saveGraphicsStack();
        final Matrix parentMatrix = this.initialMatrix;
        this.getGraphicsState().getCurrentTransformationMatrix().concatenate(contentStream.getMatrix());
        this.initialMatrix = this.getGraphicsState().getCurrentTransformationMatrix().clone();
        final PDRectangle bbox = contentStream.getBBox();
        this.clipToRect(bbox);
        this.processStreamOperators(contentStream);
        this.initialMatrix = parentMatrix;
        this.restoreGraphicsStack(savedStack);
        this.popResources(parent);
    }
    
    private void processStreamOperators(final PDContentStream contentStream) throws IOException {
        List<COSBase> arguments = new ArrayList<COSBase>();
        final PDFStreamParser parser = new PDFStreamParser(contentStream);
        for (Object token = parser.parseNextToken(); token != null; token = parser.parseNextToken()) {
            if (token instanceof COSObject) {
                arguments.add(((COSObject)token).getObject());
            }
            else if (token instanceof Operator) {
                this.processOperator((Operator)token, arguments);
                arguments = new ArrayList<COSBase>();
            }
            else {
                arguments.add((COSBase)token);
            }
        }
    }
    
    private PDResources pushResources(final PDContentStream contentStream) {
        final PDResources parentResources = this.resources;
        final PDResources streamResources = contentStream.getResources();
        if (streamResources != null) {
            this.resources = streamResources;
        }
        else if (this.resources == null) {
            this.resources = this.currentPage.getResources();
        }
        if (this.resources == null) {
            this.resources = new PDResources();
        }
        return parentResources;
    }
    
    private void popResources(final PDResources parentResources) {
        this.resources = parentResources;
    }
    
    private void clipToRect(final PDRectangle rectangle) {
        if (rectangle != null) {
            final GeneralPath clip = rectangle.transform(this.getGraphicsState().getCurrentTransformationMatrix());
            this.getGraphicsState().intersectClippingPath(clip);
        }
    }
    
    public void beginText() throws IOException {
    }
    
    public void endText() throws IOException {
    }
    
    public void showTextString(final byte[] string) throws IOException {
        this.showText(string);
    }
    
    public void showTextStrings(final COSArray array) throws IOException {
        final PDTextState textState = this.getGraphicsState().getTextState();
        final float fontSize = textState.getFontSize();
        final float horizontalScaling = textState.getHorizontalScaling() / 100.0f;
        final PDFont font = textState.getFont();
        boolean isVertical = false;
        if (font != null) {
            isVertical = font.isVertical();
        }
        for (final COSBase obj : array) {
            if (obj instanceof COSNumber) {
                final float tj = ((COSNumber)obj).floatValue();
                float tx;
                float ty;
                if (isVertical) {
                    tx = 0.0f;
                    ty = -tj / 1000.0f * fontSize;
                }
                else {
                    tx = -tj / 1000.0f * fontSize * horizontalScaling;
                    ty = 0.0f;
                }
                this.applyTextAdjustment(tx, ty);
            }
            else {
                if (!(obj instanceof COSString)) {
                    throw new IOException("Unknown type in array for TJ operation:" + obj);
                }
                final byte[] string = ((COSString)obj).getBytes();
                this.showText(string);
            }
        }
    }
    
    protected void applyTextAdjustment(final float tx, final float ty) throws IOException {
        this.textMatrix.concatenate(Matrix.getTranslateInstance(tx, ty));
    }
    
    protected void showText(final byte[] string) throws IOException {
        final PDGraphicsState state = this.getGraphicsState();
        final PDTextState textState = state.getTextState();
        PDFont font = textState.getFont();
        if (font == null) {
            PDFStreamEngine.LOG.warn("No current font, will use default");
            font = PDType1Font.HELVETICA;
        }
        final float fontSize = textState.getFontSize();
        final float horizontalScaling = textState.getHorizontalScaling() / 100.0f;
        final float charSpacing = textState.getCharacterSpacing();
        final Matrix parameters = new Matrix(fontSize * horizontalScaling, 0.0f, 0.0f, fontSize, 0.0f, textState.getRise());
        final InputStream in = new ByteArrayInputStream(string);
        while (in.available() > 0) {
            final int before = in.available();
            final int code = font.readCode(in);
            final int codeLength = before - in.available();
            float wordSpacing = 0.0f;
            if (codeLength == 1 && code == 32) {
                wordSpacing += textState.getWordSpacing();
            }
            final Matrix ctm = state.getCurrentTransformationMatrix();
            final Matrix textRenderingMatrix = parameters.multiply(this.textMatrix).multiply(ctm);
            if (font.isVertical()) {
                final Vector v = font.getPositionVector(code);
                textRenderingMatrix.translate(v);
            }
            final Vector w = font.getDisplacement(code);
            this.showGlyph(textRenderingMatrix, font, code, w);
            float tx;
            float ty;
            if (font.isVertical()) {
                tx = 0.0f;
                ty = w.getY() * fontSize + charSpacing + wordSpacing;
            }
            else {
                tx = (w.getX() * fontSize + charSpacing + wordSpacing) * horizontalScaling;
                ty = 0.0f;
            }
            this.textMatrix.concatenate(Matrix.getTranslateInstance(tx, ty));
        }
    }
    
    @Deprecated
    protected void showGlyph(final Matrix textRenderingMatrix, final PDFont font, final int code, final String unicode, final Vector displacement) throws IOException {
        if (font instanceof PDType3Font) {
            this.showType3Glyph(textRenderingMatrix, (PDType3Font)font, code, displacement);
        }
        else {
            this.showFontGlyph(textRenderingMatrix, font, code, displacement);
        }
    }
    
    protected void showGlyph(final Matrix textRenderingMatrix, final PDFont font, final int code, final Vector displacement) throws IOException {
        this.showGlyph(textRenderingMatrix, font, code, font.toUnicode(code), displacement);
    }
    
    @Deprecated
    protected void showFontGlyph(final Matrix textRenderingMatrix, final PDFont font, final int code, final String unicode, final Vector displacement) throws IOException {
    }
    
    protected void showFontGlyph(final Matrix textRenderingMatrix, final PDFont font, final int code, final Vector displacement) throws IOException {
        this.showFontGlyph(textRenderingMatrix, font, code, font.toUnicode(code), displacement);
    }
    
    @Deprecated
    protected void showType3Glyph(final Matrix textRenderingMatrix, final PDType3Font font, final int code, final String unicode, final Vector displacement) throws IOException {
        final PDType3CharProc charProc = font.getCharProc(code);
        if (charProc != null) {
            this.processType3Stream(charProc, textRenderingMatrix);
        }
    }
    
    protected void showType3Glyph(final Matrix textRenderingMatrix, final PDType3Font font, final int code, final Vector displacement) throws IOException {
        this.showType3Glyph(textRenderingMatrix, font, code, font.toUnicode(code), displacement);
    }
    
    public void beginMarkedContentSequence(final COSName tag, final COSDictionary properties) {
    }
    
    public void endMarkedContentSequence() {
    }
    
    public void processOperator(final String operation, final List<COSBase> arguments) throws IOException {
        final Operator operator = Operator.getOperator(operation);
        this.processOperator(operator, arguments);
    }
    
    protected void processOperator(final Operator operator, final List<COSBase> operands) throws IOException {
        final String name = operator.getName();
        final OperatorProcessor processor = this.operators.get(name);
        if (processor != null) {
            processor.setContext(this);
            try {
                processor.process(operator, operands);
            }
            catch (final IOException e) {
                this.operatorException(operator, operands, e);
            }
        }
        else {
            this.unsupportedOperator(operator, operands);
        }
    }
    
    protected void unsupportedOperator(final Operator operator, final List<COSBase> operands) throws IOException {
    }
    
    protected void operatorException(final Operator operator, final List<COSBase> operands, final IOException e) throws IOException {
        if (e instanceof MissingOperandException || e instanceof MissingResourceException || e instanceof MissingImageReaderException) {
            PDFStreamEngine.LOG.error(e.getMessage());
        }
        else if (e instanceof EmptyGraphicsStackException) {
            PDFStreamEngine.LOG.warn(e.getMessage());
        }
        else {
            if (!operator.getName().equals("Do")) {
                throw e;
            }
            PDFStreamEngine.LOG.warn(e.getMessage());
        }
    }
    
    public void saveGraphicsState() {
        this.graphicsStack.push(this.graphicsStack.peek().clone());
    }
    
    public void restoreGraphicsState() {
        this.graphicsStack.pop();
    }
    
    protected final Deque<PDGraphicsState> saveGraphicsStack() {
        final Deque<PDGraphicsState> savedStack = this.graphicsStack;
        (this.graphicsStack = new ArrayDeque<PDGraphicsState>()).add(savedStack.peek().clone());
        return savedStack;
    }
    
    protected final void restoreGraphicsStack(final Deque<PDGraphicsState> snapshot) {
        this.graphicsStack = snapshot;
    }
    
    public int getGraphicsStackSize() {
        return this.graphicsStack.size();
    }
    
    public PDGraphicsState getGraphicsState() {
        return this.graphicsStack.peek();
    }
    
    public Matrix getTextLineMatrix() {
        return this.textLineMatrix;
    }
    
    public void setTextLineMatrix(final Matrix value) {
        this.textLineMatrix = value;
    }
    
    public Matrix getTextMatrix() {
        return this.textMatrix;
    }
    
    public void setTextMatrix(final Matrix value) {
        this.textMatrix = value;
    }
    
    public void setLineDashPattern(final COSArray array, int phase) {
        if (phase < 0) {
            PDFStreamEngine.LOG.warn("Dash phase has negative value " + phase + ", set to 0");
            phase = 0;
        }
        final PDLineDashPattern lineDash = new PDLineDashPattern(array, phase);
        this.getGraphicsState().setLineDashPattern(lineDash);
    }
    
    public PDResources getResources() {
        return this.resources;
    }
    
    public PDPage getCurrentPage() {
        return this.currentPage;
    }
    
    public Matrix getInitialMatrix() {
        return this.initialMatrix;
    }
    
    public Point2D.Float transformedPoint(final float x, final float y) {
        final float[] position = { x, y };
        this.getGraphicsState().getCurrentTransformationMatrix().createAffineTransform().transform(position, 0, position, 0, 1);
        return new Point2D.Float(position[0], position[1]);
    }
    
    protected float transformWidth(final float width) {
        final Matrix ctm = this.getGraphicsState().getCurrentTransformationMatrix();
        final float x = ctm.getScaleX() + ctm.getShearX();
        final float y = ctm.getScaleY() + ctm.getShearY();
        return width * (float)Math.sqrt((x * x + y * y) * 0.5);
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public void increaseLevel() {
        ++this.level;
    }
    
    public void decreaseLevel() {
        --this.level;
        if (this.level < 0) {
            PDFStreamEngine.LOG.error("level is " + this.level);
        }
    }
    
    static {
        LOG = LogFactory.getLog(PDFStreamEngine.class);
    }
}
