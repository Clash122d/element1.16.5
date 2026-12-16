// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationSquareCircle;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.PDResources;
import java.util.Collections;
import java.util.HashSet;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceEntry;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import java.util.Set;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;

public abstract class PDAbstractAppearanceHandler implements PDAppearanceHandler
{
    private final PDAnnotation annotation;
    protected PDDocument document;
    protected static final Set<String> SHORT_STYLES;
    static final double ARROW_ANGLE;
    protected static final Set<String> INTERIOR_COLOR_STYLES;
    protected static final Set<String> ANGLED_STYLES;
    
    public PDAbstractAppearanceHandler(final PDAnnotation annotation) {
        this(annotation, null);
    }
    
    public PDAbstractAppearanceHandler(final PDAnnotation annotation, final PDDocument document) {
        this.annotation = annotation;
        this.document = document;
    }
    
    PDAnnotation getAnnotation() {
        return this.annotation;
    }
    
    PDColor getColor() {
        return this.annotation.getColor();
    }
    
    PDRectangle getRectangle() {
        return this.annotation.getRectangle();
    }
    
    protected COSStream createCOSStream() {
        return (this.document == null) ? new COSStream() : this.document.getDocument().createCOSStream();
    }
    
    PDAppearanceDictionary getAppearance() {
        PDAppearanceDictionary appearanceDictionary = this.annotation.getAppearance();
        if (appearanceDictionary == null) {
            appearanceDictionary = new PDAppearanceDictionary();
            this.annotation.setAppearance(appearanceDictionary);
        }
        return appearanceDictionary;
    }
    
    PDAppearanceContentStream getNormalAppearanceAsContentStream() throws IOException {
        return this.getNormalAppearanceAsContentStream(false);
    }
    
    PDAppearanceContentStream getNormalAppearanceAsContentStream(final boolean compress) throws IOException {
        final PDAppearanceEntry appearanceEntry = this.getNormalAppearance();
        return this.getAppearanceEntryAsContentStream(appearanceEntry, compress);
    }
    
    PDAppearanceEntry getDownAppearance() {
        final PDAppearanceDictionary appearanceDictionary = this.getAppearance();
        PDAppearanceEntry downAppearanceEntry = appearanceDictionary.getDownAppearance();
        if (downAppearanceEntry.isSubDictionary()) {
            downAppearanceEntry = new PDAppearanceEntry(this.createCOSStream());
            appearanceDictionary.setDownAppearance(downAppearanceEntry);
        }
        return downAppearanceEntry;
    }
    
    PDAppearanceEntry getRolloverAppearance() {
        final PDAppearanceDictionary appearanceDictionary = this.getAppearance();
        PDAppearanceEntry rolloverAppearanceEntry = appearanceDictionary.getRolloverAppearance();
        if (rolloverAppearanceEntry.isSubDictionary()) {
            rolloverAppearanceEntry = new PDAppearanceEntry(this.createCOSStream());
            appearanceDictionary.setRolloverAppearance(rolloverAppearanceEntry);
        }
        return rolloverAppearanceEntry;
    }
    
    PDRectangle getPaddedRectangle(final PDRectangle rectangle, final float padding) {
        return new PDRectangle(rectangle.getLowerLeftX() + padding, rectangle.getLowerLeftY() + padding, rectangle.getWidth() - 2.0f * padding, rectangle.getHeight() - 2.0f * padding);
    }
    
    PDRectangle addRectDifferences(final PDRectangle rectangle, final float[] differences) {
        if (differences == null || differences.length != 4) {
            return rectangle;
        }
        return new PDRectangle(rectangle.getLowerLeftX() - differences[0], rectangle.getLowerLeftY() - differences[1], rectangle.getWidth() + differences[0] + differences[2], rectangle.getHeight() + differences[1] + differences[3]);
    }
    
    PDRectangle applyRectDifferences(final PDRectangle rectangle, final float[] differences) {
        if (differences == null || differences.length != 4) {
            return rectangle;
        }
        return new PDRectangle(rectangle.getLowerLeftX() + differences[0], rectangle.getLowerLeftY() + differences[1], rectangle.getWidth() - differences[0] - differences[2], rectangle.getHeight() - differences[1] - differences[3]);
    }
    
    void setOpacity(final PDAppearanceContentStream contentStream, final float opacity) throws IOException {
        if (opacity < 1.0f) {
            final PDExtendedGraphicsState gs = new PDExtendedGraphicsState();
            gs.setStrokingAlphaConstant(opacity);
            gs.setNonStrokingAlphaConstant(opacity);
            contentStream.setGraphicsStateParameters(gs);
        }
    }
    
    void drawStyle(final String style, final PDAppearanceContentStream cs, final float x, final float y, final float width, final boolean hasStroke, final boolean hasBackground, final boolean ending) throws IOException {
        final int sign = ending ? -1 : 1;
        if ("OpenArrow".equals(style) || "ClosedArrow".equals(style)) {
            this.drawArrow(cs, x + sign * width, y, sign * width * 9.0f);
        }
        else if ("Butt".equals(style)) {
            cs.moveTo(x, y - width * 3.0f);
            cs.lineTo(x, y + width * 3.0f);
        }
        else if ("Diamond".equals(style)) {
            this.drawDiamond(cs, x, y, width * 3.0f);
        }
        else if ("Square".equals(style)) {
            cs.addRect(x - width * 3.0f, y - width * 3.0f, width * 6.0f, width * 6.0f);
        }
        else if ("Circle".equals(style)) {
            this.drawCircle(cs, x, y, width * 3.0f);
        }
        else if ("ROpenArrow".equals(style) || "RClosedArrow".equals(style)) {
            this.drawArrow(cs, x + (0 - sign) * width, y, (0 - sign) * width * 9.0f);
        }
        else if ("Slash".equals(style)) {
            cs.moveTo(x + (float)(Math.cos(Math.toRadians(60.0)) * width * 9.0), y + (float)(Math.sin(Math.toRadians(60.0)) * width * 9.0));
            cs.lineTo(x + (float)(Math.cos(Math.toRadians(240.0)) * width * 9.0), y + (float)(Math.sin(Math.toRadians(240.0)) * width * 9.0));
        }
        if ("RClosedArrow".equals(style) || "ClosedArrow".equals(style)) {
            cs.closePath();
        }
        cs.drawShape(width, hasStroke, PDAbstractAppearanceHandler.INTERIOR_COLOR_STYLES.contains(style) && hasBackground);
    }
    
    void drawArrow(final PDAppearanceContentStream cs, final float x, final float y, final float len) throws IOException {
        cs.moveTo(x + (float)(Math.cos(PDAbstractAppearanceHandler.ARROW_ANGLE) * len), y + (float)(Math.sin(PDAbstractAppearanceHandler.ARROW_ANGLE) * len));
        cs.lineTo(x, y);
        cs.lineTo(x + (float)(Math.cos(PDAbstractAppearanceHandler.ARROW_ANGLE) * len), y - (float)(Math.sin(PDAbstractAppearanceHandler.ARROW_ANGLE) * len));
    }
    
    void drawDiamond(final PDAppearanceContentStream cs, final float x, final float y, final float r) throws IOException {
        cs.moveTo(x - r, y);
        cs.lineTo(x, y + r);
        cs.lineTo(x + r, y);
        cs.lineTo(x, y - r);
        cs.closePath();
    }
    
    void drawCircle(final PDAppearanceContentStream cs, final float x, final float y, final float r) throws IOException {
        final float magic = r * 0.551784f;
        cs.moveTo(x, y + r);
        cs.curveTo(x + magic, y + r, x + r, y + magic, x + r, y);
        cs.curveTo(x + r, y - magic, x + magic, y - r, x, y - r);
        cs.curveTo(x - magic, y - r, x - r, y - magic, x - r, y);
        cs.curveTo(x - r, y + magic, x - magic, y + r, x, y + r);
        cs.closePath();
    }
    
    void drawCircle2(final PDAppearanceContentStream cs, final float x, final float y, final float r) throws IOException {
        final float magic = r * 0.551784f;
        cs.moveTo(x, y + r);
        cs.curveTo(x - magic, y + r, x - r, y + magic, x - r, y);
        cs.curveTo(x - r, y - magic, x - magic, y - r, x, y - r);
        cs.curveTo(x + magic, y - r, x + r, y - magic, x + r, y);
        cs.curveTo(x + r, y + magic, x + magic, y + r, x, y + r);
        cs.closePath();
    }
    
    private static Set<String> createShortStyles() {
        final Set<String> shortStyles = new HashSet<String>();
        shortStyles.add("OpenArrow");
        shortStyles.add("ClosedArrow");
        shortStyles.add("Square");
        shortStyles.add("Circle");
        shortStyles.add("Diamond");
        return Collections.unmodifiableSet((Set<? extends String>)shortStyles);
    }
    
    private static Set<String> createInteriorColorStyles() {
        final Set<String> interiorColorStyles = new HashSet<String>();
        interiorColorStyles.add("ClosedArrow");
        interiorColorStyles.add("Circle");
        interiorColorStyles.add("Diamond");
        interiorColorStyles.add("RClosedArrow");
        interiorColorStyles.add("Square");
        return Collections.unmodifiableSet((Set<? extends String>)interiorColorStyles);
    }
    
    private static Set<String> createAngledStyles() {
        final Set<String> angledStyles = new HashSet<String>();
        angledStyles.add("ClosedArrow");
        angledStyles.add("OpenArrow");
        angledStyles.add("RClosedArrow");
        angledStyles.add("ROpenArrow");
        angledStyles.add("Butt");
        angledStyles.add("Slash");
        return Collections.unmodifiableSet((Set<? extends String>)angledStyles);
    }
    
    private PDAppearanceEntry getNormalAppearance() {
        final PDAppearanceDictionary appearanceDictionary = this.getAppearance();
        PDAppearanceEntry normalAppearanceEntry = appearanceDictionary.getNormalAppearance();
        if (normalAppearanceEntry == null || normalAppearanceEntry.isSubDictionary()) {
            normalAppearanceEntry = new PDAppearanceEntry(this.createCOSStream());
            appearanceDictionary.setNormalAppearance(normalAppearanceEntry);
        }
        return normalAppearanceEntry;
    }
    
    private PDAppearanceContentStream getAppearanceEntryAsContentStream(final PDAppearanceEntry appearanceEntry, final boolean compress) throws IOException {
        final PDAppearanceStream appearanceStream = appearanceEntry.getAppearanceStream();
        this.setTransformationMatrix(appearanceStream);
        PDResources resources = appearanceStream.getResources();
        if (resources == null) {
            resources = new PDResources();
            appearanceStream.setResources(resources);
        }
        return new PDAppearanceContentStream(appearanceStream, compress);
    }
    
    private void setTransformationMatrix(final PDAppearanceStream appearanceStream) {
        final PDRectangle bbox = this.getRectangle();
        appearanceStream.setBBox(bbox);
        final AffineTransform transform = AffineTransform.getTranslateInstance(-bbox.getLowerLeftX(), -bbox.getLowerLeftY());
        appearanceStream.setMatrix(transform);
    }
    
    PDRectangle handleBorderBox(final PDAnnotationSquareCircle annotation, final float lineWidth) {
        final float[] rectDifferences = annotation.getRectDifferences();
        PDRectangle borderBox;
        if (rectDifferences.length == 0) {
            borderBox = this.getPaddedRectangle(this.getRectangle(), lineWidth / 2.0f);
            annotation.setRectDifferences(lineWidth / 2.0f);
            annotation.setRectangle(this.addRectDifferences(this.getRectangle(), annotation.getRectDifferences()));
            annotation.getNormalAppearanceStream().setBBox(this.getRectangle());
            final AffineTransform transform = AffineTransform.getTranslateInstance(-this.getRectangle().getLowerLeftX(), -this.getRectangle().getLowerLeftY());
            annotation.getNormalAppearanceStream().setMatrix(transform);
        }
        else {
            borderBox = this.applyRectDifferences(this.getRectangle(), rectDifferences);
            borderBox = this.getPaddedRectangle(borderBox, lineWidth / 2.0f);
        }
        return borderBox;
    }
    
    static {
        SHORT_STYLES = createShortStyles();
        ARROW_ANGLE = Math.toRadians(30.0);
        INTERIOR_COLOR_STYLES = createInteriorColorStyles();
        ANGLED_STYLES = createAngledStyles();
    }
}
