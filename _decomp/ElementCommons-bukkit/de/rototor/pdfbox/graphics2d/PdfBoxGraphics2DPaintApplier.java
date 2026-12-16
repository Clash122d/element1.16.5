// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.awt.Composite;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import java.awt.image.BufferedImage;
import java.awt.Image;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.pdmodel.common.function.PDFunctionType3;
import org.apache.pdfbox.pdmodel.common.function.PDFunction;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSArray;
import java.awt.MultipleGradientPaint;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType3;
import java.awt.geom.Point2D;
import org.apache.pdfbox.cos.COSBase;
import java.awt.AlphaComposite;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import java.lang.reflect.Method;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.graphics.color.PDPattern;
import org.apache.pdfbox.cos.COSStream;
import java.awt.Graphics2D;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDTilingPattern;
import java.awt.geom.Rectangle2D;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.multipdf.PDFCloneUtility;
import org.apache.pdfbox.pdmodel.graphics.shading.ShadingPaint;
import java.awt.TexturePaint;
import java.awt.GradientPaint;
import java.awt.Color;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import java.awt.Paint;

public class PdfBoxGraphics2DPaintApplier implements IPdfBoxGraphics2DPaintApplier
{
    private final ExtGStateCache extGStateCache;
    private final PDShadingCache shadingCache;
    private static final double EPSILON = 1.0E-5;
    private Object BATIK_GRADIENT_NO_CYCLE;
    private Object BATIK_GRADIENT_REFLECT;
    private Object BATIK_GRADIENT_REPEAT;
    private Object BATIK_COLORSPACE_SRGB;
    private Object BATIK_COLORSPACE_LINEAR_RGB;
    
    public PdfBoxGraphics2DPaintApplier() {
        this.extGStateCache = new ExtGStateCache();
        this.shadingCache = new PDShadingCache();
    }
    
    @Override
    public PDShading applyPaint(final Paint paint, final PDPageContentStream contentStream, final AffineTransform tf, final IPaintEnv env) throws IOException {
        final PaintApplierState state = new PaintApplierState();
        state.document = env.getDocument();
        state.resources = env.getResources();
        state.contentStream = contentStream;
        state.colorMapper = env.getColorMapper();
        state.imageEncoder = env.getImageEncoder();
        state.composite = env.getComposite();
        state.pdExtendedGraphicsState = null;
        state.env = env;
        state.tf = tf;
        state.nestedTransform = null;
        final PDShading shading = this.applyPaint(paint, state);
        if (state.pdExtendedGraphicsState != null) {
            contentStream.setGraphicsStateParameters(this.extGStateCache.makeUnqiue(state.pdExtendedGraphicsState));
        }
        return shading;
    }
    
    protected void applyAsStrokingColor(final Color color, final PaintApplierState state) throws IOException {
        final PDPageContentStream contentStream = state.contentStream;
        final IPdfBoxGraphics2DColorMapper colorMapper = state.colorMapper;
        contentStream.setStrokingColor(colorMapper.mapColor(contentStream, color));
        contentStream.setNonStrokingColor(colorMapper.mapColor(contentStream, color));
        final int alpha = color.getAlpha();
        if (alpha < 255) {
            state.ensureExtendedState();
            Float strokingAlphaConstant = state.pdExtendedGraphicsState.getStrokingAlphaConstant();
            if (strokingAlphaConstant == null) {
                strokingAlphaConstant = 1.0f;
            }
            state.pdExtendedGraphicsState.setStrokingAlphaConstant(strokingAlphaConstant * (alpha / 255.0f));
            Float nonStrokingAlphaConstant = state.pdExtendedGraphicsState.getNonStrokingAlphaConstant();
            if (nonStrokingAlphaConstant == null) {
                nonStrokingAlphaConstant = 1.0f;
            }
            state.pdExtendedGraphicsState.setNonStrokingAlphaConstant(nonStrokingAlphaConstant * (alpha / 255.0f));
        }
    }
    
    private PDShading applyPaint(final Paint paint, final PaintApplierState state) throws IOException {
        this.applyComposite(state);
        if (paint == null) {
            return null;
        }
        final String simpleName = paint.getClass().getSimpleName();
        if (paint instanceof Color) {
            this.applyAsStrokingColor((Color)paint, state);
        }
        else {
            if (simpleName.equals("LinearGradientPaint")) {
                return this.shadingCache.makeUnqiue(this.buildLinearGradientShading(paint, state));
            }
            if (simpleName.equals("RadialGradientPaint")) {
                return this.shadingCache.makeUnqiue(this.buildRadialGradientShading(paint, state));
            }
            if (simpleName.equals("PatternPaint")) {
                this.applyPatternPaint(paint, state);
            }
            else if (simpleName.equals("TilingPaint")) {
                this.applyPdfBoxTilingPaint(paint, state);
            }
            else {
                if (paint instanceof GradientPaint) {
                    return this.shadingCache.makeUnqiue(this.buildGradientShading((GradientPaint)paint, state));
                }
                if (paint instanceof TexturePaint) {
                    this.applyTexturePaint((TexturePaint)paint, state);
                }
                else {
                    if (paint instanceof ShadingPaint) {
                        return this.shadingCache.makeUnqiue(this.importPDFBoxShadingPaint((ShadingPaint<?>)paint, state));
                    }
                    System.err.printf("Don't know paint %s", paint.getClass().getName());
                }
            }
        }
        return null;
    }
    
    private PDShading importPDFBoxShadingPaint(final ShadingPaint<?> paint, final PaintApplierState state) throws IOException {
        final PDFCloneUtility pdfCloneUtility = new PDFCloneUtility(state.document);
        final Matrix matrix = paint.getMatrix();
        final PDShading shading = (PDShading)paint.getShading();
        state.contentStream.transform(matrix);
        return PDShading.create((COSDictionary)pdfCloneUtility.cloneForNewDocument(shading.getCOSObject()));
    }
    
    private void applyPatternPaint(final Paint paint, final PaintApplierState state) throws IOException {
        final Rectangle2D anchorRect = getPropertyValue(paint, "getPatternRect");
        AffineTransform paintPatternTransform = getPropertyValue(paint, "getPatternTransform");
        final PDTilingPattern pattern = new PDTilingPattern();
        pattern.setPaintType(1);
        pattern.setTilingType(3);
        pattern.setBBox(new PDRectangle((float)anchorRect.getX(), (float)anchorRect.getY(), (float)anchorRect.getWidth(), (float)anchorRect.getHeight()));
        pattern.setXStep((float)anchorRect.getWidth());
        pattern.setYStep((float)anchorRect.getHeight());
        final AffineTransform patternTransform = new AffineTransform();
        if (paintPatternTransform != null) {
            paintPatternTransform = new AffineTransform(paintPatternTransform);
            paintPatternTransform.preConcatenate(state.tf);
            patternTransform.concatenate(paintPatternTransform);
        }
        else {
            patternTransform.concatenate(state.tf);
        }
        patternTransform.scale(1.0, -1.0);
        pattern.setMatrix(patternTransform);
        final PDAppearanceStream appearance = new PDAppearanceStream(state.document);
        appearance.setResources(pattern.getResources());
        appearance.setBBox(pattern.getBBox());
        final Object graphicsNode = getPropertyValue(paint, "getGraphicsNode");
        final PdfBoxGraphics2D pdfBoxGraphics2D = new PdfBoxGraphics2D(state.document, pattern.getBBox(), state.env.getGraphics2D());
        try {
            final Method paintMethod = graphicsNode.getClass().getMethod("paint", Graphics2D.class);
            paintMethod.invoke(graphicsNode, pdfBoxGraphics2D);
        }
        catch (final Exception e) {
            System.err.printf("PdfBoxGraphics2DPaintApplier error while drawing Batik PatternPaint %s", e.getMessage());
            return;
        }
        pdfBoxGraphics2D.dispose();
        final PDFormXObject xFormObject = pdfBoxGraphics2D.getXFormObject();
        final PDPageContentStream imageContentStream = new PDPageContentStream(state.document, appearance, ((COSStream)pattern.getCOSObject()).createOutputStream());
        imageContentStream.drawForm(xFormObject);
        imageContentStream.close();
        final PDColorSpace patternCS1 = new PDPattern(null);
        final COSName tilingPatternName = state.resources.add(pattern);
        final PDColor patternColor = new PDColor(tilingPatternName, patternCS1);
        state.contentStream.setNonStrokingColor(patternColor);
        state.contentStream.setStrokingColor(patternColor);
    }
    
    private void applyPdfBoxTilingPaint(final Paint paint, final PaintApplierState state) {
        try {
            final Paint tilingPaint = PrivateFieldAccessor.getPrivateField(paint, "paint");
            final Matrix patternMatrix = PrivateFieldAccessor.getPrivateField(paint, "patternMatrix");
            state.nestedTransform = patternMatrix.createAffineTransform();
            this.applyPaint(tilingPaint, state);
        }
        catch (final Exception e) {
            System.err.printf("PdfBoxGraphics2DPaintApplier error while drawing Tiling Paint %s", e.getMessage());
        }
    }
    
    private void applyComposite(final PaintApplierState state) {
        if (state.composite == null) {
            return;
        }
        float alpha = 1.0f;
        COSName blendMode = COSName.COMPATIBLE;
        int rule = 2;
        if (state.composite instanceof AlphaComposite) {
            final AlphaComposite composite = (AlphaComposite)state.composite;
            alpha = composite.getAlpha();
            rule = composite.getRule();
        }
        else if (state.composite.getClass().getSimpleName().equals("SVGComposite")) {
            alpha = getPropertyValue(state.composite, "alpha");
            rule = getPropertyValue(state.composite, "rule");
        }
        else {
            System.err.printf("Unknown composite %s", state.composite.getClass().getSimpleName());
        }
        state.ensureExtendedState();
        if (alpha < 1.0f) {
            assert state.pdExtendedGraphicsState != null;
            state.pdExtendedGraphicsState.setStrokingAlphaConstant(alpha);
            state.pdExtendedGraphicsState.setNonStrokingAlphaConstant(alpha);
        }
        switch (rule) {
            case 2: {
                blendMode = COSName.NORMAL;
                break;
            }
            case 3: {
                blendMode = COSName.COMPATIBLE;
                break;
            }
            case 12: {
                blendMode = COSName.EXCLUSION;
            }
            case 9: {}
            case 10: {
                blendMode = COSName.COMPATIBLE;
            }
            case 6: {}
            case 8: {}
            case 5: {}
        }
        state.dictExtendedState.setItem(COSName.BM, blendMode);
    }
    
    private Point2D clonePoint(final Point2D point2D) {
        return new Point2D.Double(point2D.getX(), point2D.getY());
    }
    
    private PDShading buildLinearGradientShading(final Paint paint, final PaintApplierState state) throws IOException {
        final boolean isBatikGradient = paint.getClass().getPackage().getName().equals("org.apache.batik.ext.awt");
        boolean isObjectBoundingBox = false;
        if (isBatikGradient) {
            final AffineTransform gradientTransform = getPropertyValue(paint, "getTransform");
            if (!gradientTransform.isIdentity() && Math.abs(gradientTransform.getScaleX() - gradientTransform.getScaleY()) > 1.0E-5) {
                isObjectBoundingBox = true;
            }
        }
        if (isObjectBoundingBox) {
            return this.linearGradientObjectBoundingBoxShading(paint, state);
        }
        return this.linearGradientUserSpaceOnUseShading(paint, state);
    }
    
    private PDShading linearGradientObjectBoundingBoxShading(final Paint paint, final PaintApplierState state) throws IOException {
        final PDShadingType3 shading = this.setupBasicLinearShading(paint, state);
        final Point2D startPoint = this.clonePoint(getPropertyValue(paint, "getStartPoint"));
        final Point2D endPoint = this.clonePoint(getPropertyValue(paint, "getEndPoint"));
        final AffineTransform gradientTransform = getPropertyValue(paint, "getTransform");
        state.tf.concatenate(gradientTransform);
        final MultipleGradientPaint.CycleMethod cycleMethod = this.getCycleMethod(paint);
        final MultipleGradientPaint.ColorSpaceType colorSpaceType = this.getColorSpaceType(paint);
        this.setupShadingCoords(shading, startPoint, endPoint);
        final float calculatedX = (float)Math.min(startPoint.getX(), endPoint.getX());
        final float calculatedY = (float)Math.max(1.0, Math.max(startPoint.getY(), endPoint.getY()));
        final float calculatedWidth = Math.max(1.0f, Math.abs((float)(endPoint.getX() - startPoint.getX())));
        final float negativeHeight = -1.0f * Math.max(1.0f, Math.abs((float)(endPoint.getY() - startPoint.getY())));
        state.contentStream.addRect(calculatedX, calculatedY, calculatedWidth, negativeHeight);
        state.env.getGraphics2D().markPathIsOnStream();
        state.env.getGraphics2D().internalClip(false);
        state.contentStream.transform(new Matrix(state.tf));
        return shading;
    }
    
    private void setupShadingCoords(final PDShadingType3 shading, final Point2D startPoint, final Point2D endPoint) {
        final COSArray coords = new COSArray();
        coords.add(new COSFloat((float)startPoint.getX()));
        coords.add(new COSFloat((float)startPoint.getY()));
        coords.add(new COSFloat((float)endPoint.getX()));
        coords.add(new COSFloat((float)endPoint.getY()));
        shading.setCoords(coords);
    }
    
    private PDShading linearGradientUserSpaceOnUseShading(final Paint paint, final PaintApplierState state) throws IOException {
        final PDShadingType3 shading = this.setupBasicLinearShading(paint, state);
        final Point2D startPoint = this.clonePoint(getPropertyValue(paint, "getStartPoint"));
        final Point2D endPoint = this.clonePoint(getPropertyValue(paint, "getEndPoint"));
        final AffineTransform gradientTransform = getPropertyValue(paint, "getTransform");
        state.tf.concatenate(gradientTransform);
        final MultipleGradientPaint.CycleMethod cycleMethod = this.getCycleMethod(paint);
        final MultipleGradientPaint.ColorSpaceType colorSpaceType = this.getColorSpaceType(paint);
        state.tf.transform(startPoint, startPoint);
        state.tf.transform(endPoint, endPoint);
        this.setupShadingCoords(shading, startPoint, endPoint);
        return shading;
    }
    
    private PDShadingType3 setupBasicLinearShading(final Paint paint, final PaintApplierState state) throws IOException {
        final PDShadingType3 shading = new PDShadingType3(new COSDictionary());
        final Color[] colors = getPropertyValue(paint, "getColors");
        final Color firstColor = colors[0];
        final PDColor firstColorMapped = state.colorMapper.mapColor(state.contentStream, firstColor);
        this.applyAsStrokingColor(firstColor, state);
        final float[] fractions = getPropertyValue(paint, "getFractions");
        final PDFunctionType3 type3 = this.buildType3Function(colors, fractions, state);
        shading.setAntiAlias(true);
        shading.setShadingType(2);
        shading.setColorSpace(firstColorMapped.getColorSpace());
        shading.setFunction(type3);
        shading.setExtend(this.setupExtends());
        return shading;
    }
    
    private COSArray setupExtends() {
        final COSArray extend = new COSArray();
        extend.add(COSBoolean.TRUE);
        extend.add(COSBoolean.TRUE);
        return extend;
    }
    
    private MultipleGradientPaint.CycleMethod getCycleMethod(final Paint paint) {
        if (paint instanceof MultipleGradientPaint) {
            return ((MultipleGradientPaint)paint).getCycleMethod();
        }
        if (paint.getClass().getPackage().getName().equals("org.apache.batik.ext.awt")) {
            this.setupBatikReflectionAccess(paint);
            final Object cycleMethod = getPropertyValue(paint, "getCycleMethod");
            if (cycleMethod == this.BATIK_GRADIENT_NO_CYCLE) {
                return MultipleGradientPaint.CycleMethod.NO_CYCLE;
            }
            if (cycleMethod == this.BATIK_GRADIENT_REFLECT) {
                return MultipleGradientPaint.CycleMethod.REFLECT;
            }
            if (cycleMethod == this.BATIK_GRADIENT_REPEAT) {
                return MultipleGradientPaint.CycleMethod.REPEAT;
            }
        }
        return MultipleGradientPaint.CycleMethod.NO_CYCLE;
    }
    
    private MultipleGradientPaint.ColorSpaceType getColorSpaceType(final Paint paint) {
        if (paint instanceof MultipleGradientPaint) {
            return ((MultipleGradientPaint)paint).getColorSpace();
        }
        if (paint.getClass().getPackage().getName().equals("org.apache.batik.ext.awt")) {
            this.setupBatikReflectionAccess(paint);
            final Object cycleMethod = getPropertyValue(paint, "getColorSpace");
            if (cycleMethod == this.BATIK_COLORSPACE_SRGB) {
                return MultipleGradientPaint.ColorSpaceType.SRGB;
            }
            if (cycleMethod == this.BATIK_COLORSPACE_LINEAR_RGB) {
                return MultipleGradientPaint.ColorSpaceType.LINEAR_RGB;
            }
        }
        return MultipleGradientPaint.ColorSpaceType.SRGB;
    }
    
    private void setupBatikReflectionAccess(final Paint paint) {
        if (this.BATIK_GRADIENT_NO_CYCLE != null) {
            return;
        }
        try {
            final Class<?> cls = paint.getClass();
            if (cls.getSimpleName().equals("MultipleGradientPaint")) {
                this.BATIK_GRADIENT_NO_CYCLE = cls.getDeclaredField("NO_CYCLE");
                this.BATIK_GRADIENT_REFLECT = cls.getDeclaredField("REFLECT");
                this.BATIK_GRADIENT_REPEAT = cls.getDeclaredField("REPEAT");
                this.BATIK_COLORSPACE_SRGB = cls.getDeclaredField("SRGB");
                this.BATIK_COLORSPACE_LINEAR_RGB = cls.getDeclaredField("LINEAR_RGB");
            }
        }
        catch (final NoSuchFieldException ex) {}
    }
    
    private PDShading buildRadialGradientShading(final Paint paint, final PaintApplierState state) throws IOException {
        final Color[] colors = getPropertyValue(paint, "getColors");
        final Color firstColor = colors[0];
        final PDColor firstColorMapped = state.colorMapper.mapColor(state.contentStream, firstColor);
        this.applyAsStrokingColor(firstColor, state);
        final PDShadingType3 shading = new PDShadingType3(new COSDictionary());
        shading.setAntiAlias(true);
        shading.setShadingType(3);
        shading.setColorSpace(firstColorMapped.getColorSpace());
        final float[] fractions = getPropertyValue(paint, "getFractions");
        final Point2D centerPoint = this.clonePoint(getPropertyValue(paint, "getCenterPoint"));
        final Point2D focusPoint = this.clonePoint(getPropertyValue(paint, "getFocusPoint"));
        final AffineTransform gradientTransform = getPropertyValue(paint, "getTransform");
        state.tf.concatenate(gradientTransform);
        state.tf.transform(centerPoint, centerPoint);
        state.tf.transform(focusPoint, focusPoint);
        float radius = getPropertyValue(paint, "getRadius");
        radius = (float)Math.abs(radius * state.tf.getScaleX());
        final COSArray coords = new COSArray();
        coords.add(new COSFloat((float)centerPoint.getX()));
        coords.add(new COSFloat((float)centerPoint.getY()));
        coords.add(new COSFloat(0.0f));
        coords.add(new COSFloat((float)focusPoint.getX()));
        coords.add(new COSFloat((float)focusPoint.getY()));
        coords.add(new COSFloat(radius));
        shading.setCoords(coords);
        final PDFunctionType3 type3 = this.buildType3Function(colors, fractions, state);
        shading.setFunction(type3);
        shading.setExtend(this.setupExtends());
        return shading;
    }
    
    private PDShading buildGradientShading(final GradientPaint gradientPaint, final PaintApplierState state) throws IOException {
        final Color[] colors = { gradientPaint.getColor1(), gradientPaint.getColor2() };
        final Color firstColor = colors[0];
        final PDColor firstColorMapped = state.colorMapper.mapColor(state.contentStream, firstColor);
        this.applyAsStrokingColor(firstColor, state);
        final PDShadingType3 shading = new PDShadingType3(new COSDictionary());
        shading.setShadingType(2);
        shading.setColorSpace(firstColorMapped.getColorSpace());
        final float[] fractions = { 0.0f, 1.0f };
        final PDFunctionType3 type3 = this.buildType3Function(colors, fractions, state);
        final Point2D startPoint = gradientPaint.getPoint1();
        final Point2D endPoint = gradientPaint.getPoint2();
        state.tf.transform(startPoint, startPoint);
        state.tf.transform(endPoint, endPoint);
        this.setupShadingCoords(shading, startPoint, endPoint);
        shading.setFunction(type3);
        shading.setExtend(this.setupExtends());
        return shading;
    }
    
    private void applyTexturePaint(final TexturePaint texturePaint, final PaintApplierState state) throws IOException {
        final Rectangle2D anchorRect = texturePaint.getAnchorRect();
        final PDTilingPattern pattern = new PDTilingPattern();
        pattern.setPaintType(1);
        pattern.setTilingType(3);
        pattern.setBBox(new PDRectangle((float)anchorRect.getX(), (float)anchorRect.getY(), (float)anchorRect.getWidth(), (float)anchorRect.getHeight()));
        pattern.setXStep((float)anchorRect.getWidth());
        pattern.setYStep((float)anchorRect.getHeight());
        final AffineTransform patternTransform = new AffineTransform();
        patternTransform.translate(0.0, anchorRect.getHeight());
        patternTransform.scale(1.0, -1.0);
        pattern.setMatrix(patternTransform);
        final PDAppearanceStream appearance = new PDAppearanceStream(state.document);
        appearance.setResources(pattern.getResources());
        appearance.setBBox(pattern.getBBox());
        final PDPageContentStream imageContentStream = new PDPageContentStream(state.document, appearance, ((COSStream)pattern.getCOSObject()).createOutputStream());
        final BufferedImage texturePaintImage = texturePaint.getImage();
        final PDImageXObject imageXObject = state.imageEncoder.encodeImage(state.document, imageContentStream, texturePaintImage);
        final float ratioW = (float)(anchorRect.getWidth() / texturePaintImage.getWidth());
        final float ratioH = (float)(anchorRect.getHeight() / texturePaintImage.getHeight());
        final float paintHeight = texturePaintImage.getHeight() * ratioH;
        if (state.nestedTransform != null) {
            imageContentStream.transform(new Matrix(state.nestedTransform));
        }
        imageContentStream.drawImage(imageXObject, (float)anchorRect.getX(), (float)(paintHeight + anchorRect.getY()), texturePaintImage.getWidth() * ratioW, -paintHeight);
        imageContentStream.close();
        final PDColorSpace patternCS1 = new PDPattern(null, imageXObject.getColorSpace());
        final COSName tilingPatternName = state.resources.add(pattern);
        final PDColor patternColor = new PDColor(tilingPatternName, patternCS1);
        state.contentStream.setNonStrokingColor(patternColor);
        state.contentStream.setStrokingColor(patternColor);
    }
    
    private PDFunctionType3 buildType3Function(final Color[] colors, final float[] fractions, final PaintApplierState state) {
        final COSDictionary function = new COSDictionary();
        function.setInt(COSName.FUNCTION_TYPE, 3);
        final COSArray domain = new COSArray();
        domain.add(new COSFloat(0.0f));
        domain.add(new COSFloat(1.0f));
        final COSArray encode = new COSArray();
        final COSArray range = new COSArray();
        range.add(new COSFloat(0.0f));
        range.add(new COSFloat(1.0f));
        final List<Color> colorList = new ArrayList<Color>(Arrays.asList(colors));
        final COSArray bounds = new COSArray();
        if (Math.abs(fractions[0]) > 1.0E-5) {
            colorList.add(0, colors[0]);
            bounds.add(new COSFloat(fractions[0]));
        }
        for (int i = 1; i < fractions.length - 1; ++i) {
            final float fraction = fractions[i];
            bounds.add(new COSFloat(fraction));
        }
        if (Math.abs(fractions[fractions.length - 1] - 1.0f) > 1.0E-5) {
            colorList.add(colors[colors.length - 1]);
            bounds.add(new COSFloat(fractions[fractions.length - 1]));
        }
        final COSArray type2Functions = this.buildType2Functions(colorList, domain, encode, state);
        function.setItem(COSName.FUNCTIONS, type2Functions);
        function.setItem(COSName.BOUNDS, bounds);
        function.setItem(COSName.ENCODE, encode);
        final PDFunctionType3 type3 = new PDFunctionType3(function);
        type3.setDomainValues(domain);
        return type3;
    }
    
    private COSArray buildType2Functions(final List<Color> colors, final COSArray domain, final COSArray encode, final PaintApplierState state) {
        Color prevColor = colors.get(0);
        final COSArray functions = new COSArray();
        for (int i = 1; i < colors.size(); ++i) {
            final Color color = colors.get(i);
            final PDColor prevPdColor = state.colorMapper.mapColor(state.contentStream, prevColor);
            final PDColor pdColor = state.colorMapper.mapColor(state.contentStream, color);
            final COSArray c0 = new COSArray();
            final COSArray c2 = new COSArray();
            for (final float component : prevPdColor.getComponents()) {
                c0.add(new COSFloat(component));
            }
            for (final float component : pdColor.getComponents()) {
                c2.add(new COSFloat(component));
            }
            final COSDictionary type2Function = new COSDictionary();
            type2Function.setInt(COSName.FUNCTION_TYPE, 2);
            type2Function.setItem(COSName.C0, c0);
            type2Function.setItem(COSName.C1, c2);
            type2Function.setInt(COSName.N, 1);
            type2Function.setItem(COSName.DOMAIN, domain);
            functions.add(type2Function);
            encode.add(new COSFloat(0.0f));
            encode.add(new COSFloat(1.0f));
            prevColor = color;
        }
        return functions;
    }
    
    protected static <T> T getPropertyValue(final Object obj, final String propertyGetter) {
        try {
            Class<?> c = obj.getClass();
            while (c != null) {
                try {
                    final Method m = c.getMethod(propertyGetter, (Class<?>[])null);
                    return (T)m.invoke(obj, new Object[0]);
                }
                catch (final NoSuchMethodException ex) {
                    c = c.getSuperclass();
                    continue;
                }
                break;
            }
            throw new NullPointerException("Method " + propertyGetter + " not found!");
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    protected static class PaintApplierState
    {
        protected PDDocument document;
        protected PDPageContentStream contentStream;
        protected IPdfBoxGraphics2DColorMapper colorMapper;
        protected IPdfBoxGraphics2DImageEncoder imageEncoder;
        protected PDResources resources;
        protected PDExtendedGraphicsState pdExtendedGraphicsState;
        protected Composite composite;
        private COSDictionary dictExtendedState;
        private IPaintEnv env;
        public AffineTransform tf;
        protected AffineTransform nestedTransform;
        
        private void ensureExtendedState() {
            if (this.pdExtendedGraphicsState == null) {
                (this.dictExtendedState = new COSDictionary()).setItem(COSName.TYPE, COSName.EXT_G_STATE);
                this.pdExtendedGraphicsState = new PDExtendedGraphicsState(this.dictExtendedState);
            }
            assert this.pdExtendedGraphicsState != null;
        }
    }
    
    private abstract static class COSResourceCacheBase<TObject extends COSObjectable>
    {
        private final Map<Integer, List<TObject>> states;
        
        private COSResourceCacheBase() {
            this.states = new HashMap<Integer, List<TObject>>();
        }
        
        private static boolean equalsCOSDictionary(final COSDictionary cosDictionary, final COSDictionary cosDictionary1) {
            if (cosDictionary.size() != cosDictionary1.size()) {
                return false;
            }
            for (final COSName name : cosDictionary.keySet()) {
                final COSBase item = cosDictionary.getItem(name);
                final COSBase item2 = cosDictionary1.getItem(name);
                if (!equalsCOSBase(item, item2)) {
                    return false;
                }
            }
            return true;
        }
        
        private static boolean equalsCOSBase(final COSBase item, final COSBase item2) {
            if (item == item2) {
                return true;
            }
            if (item == null) {
                return false;
            }
            if (item2 == null) {
                return false;
            }
            if (item.equals(item2)) {
                return true;
            }
            if (item instanceof COSDictionary && item2 instanceof COSDictionary) {
                return equalsCOSDictionary((COSDictionary)item, (COSDictionary)item2);
            }
            return item instanceof COSArray && item2 instanceof COSArray && equalsCOSArray((COSArray)item, (COSArray)item2);
        }
        
        private static boolean equalsCOSArray(final COSArray item, final COSArray item2) {
            if (item.size() != item2.size()) {
                return false;
            }
            for (int i = 0; i < item.size(); ++i) {
                final COSBase i2 = item.getObject(i);
                final COSBase i3 = item2.getObject(i);
                if (!equalsCOSBase(i2, i3)) {
                    return false;
                }
            }
            return true;
        }
        
        protected abstract int getKey(final TObject p0);
        
        TObject makeUnqiue(final TObject state) {
            final int key = this.getKey(state);
            List<TObject> pdExtendedGraphicsStates = this.states.get(key);
            if (pdExtendedGraphicsStates == null) {
                pdExtendedGraphicsStates = new ArrayList<TObject>();
                this.states.put(key, pdExtendedGraphicsStates);
            }
            for (final TObject s : pdExtendedGraphicsStates) {
                if (this.stateEquals(s, state)) {
                    return s;
                }
            }
            pdExtendedGraphicsStates.add(state);
            return state;
        }
        
        private boolean stateEquals(final TObject s, final TObject state) {
            final COSBase base1 = s.getCOSObject();
            final COSBase base2 = state.getCOSObject();
            return equalsCOSBase(base1, base2);
        }
    }
    
    private static class ExtGStateCache extends COSResourceCacheBase<PDExtendedGraphicsState>
    {
        @Override
        protected int getKey(final PDExtendedGraphicsState obj) {
            return obj.getCOSObject().size();
        }
    }
    
    private static class PDShadingCache extends COSResourceCacheBase<PDShading>
    {
        @Override
        protected int getKey(final PDShading obj) {
            return obj.getCOSObject().size();
        }
    }
}
