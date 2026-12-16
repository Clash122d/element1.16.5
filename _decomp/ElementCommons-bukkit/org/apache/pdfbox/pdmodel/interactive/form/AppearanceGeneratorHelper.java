// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.pdmodel.font.PDType3CharProc;
import java.awt.geom.GeneralPath;
import org.apache.pdfbox.pdmodel.font.PDSimpleFont;
import org.apache.pdfbox.pdmodel.font.PDVectorFont;
import org.apache.pdfbox.pdmodel.font.PDType3Font;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdfwriter.ContentStreamWriter;
import org.apache.pdfbox.contentstream.PDContentStream;
import org.apache.pdfbox.pdfparser.PDFStreamParser;
import java.util.List;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDBorderStyleDictionary;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import java.io.OutputStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import java.io.ByteArrayOutputStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceCharacteristicsDictionary;
import org.apache.pdfbox.cos.COSString;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.interactive.action.PDFormFieldAdditionalActions;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionJavaScript;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceEntry;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import java.io.IOException;
import org.apache.pdfbox.contentstream.operator.Operator;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

class AppearanceGeneratorHelper
{
    private static final Log LOG;
    private static final Operator BMC;
    private static final Operator EMC;
    private final PDVariableText field;
    private PDDefaultAppearanceString defaultAppearance;
    private String value;
    private static final float[] HIGHLIGHT_COLOR;
    private static final int FONTSCALE = 1000;
    private static final float DEFAULT_FONT_SIZE = 12.0f;
    private static final float MINIMUM_FONT_SIZE = 4.0f;
    private static final float MAXIMUM_FONT_SIZE = 300.0f;
    private static final float DEFAULT_PADDING = 0.5f;
    
    AppearanceGeneratorHelper(final PDVariableText field) throws IOException {
        this.field = field;
        this.validateAndEnsureAcroFormResources();
        try {
            this.defaultAppearance = field.getDefaultAppearanceString();
        }
        catch (final IOException ex) {
            throw new IOException("Could not process default appearance string '" + field.getDefaultAppearance() + "' for field '" + field.getFullyQualifiedName() + "'", ex);
        }
    }
    
    private void validateAndEnsureAcroFormResources() {
        if (this.field.getAcroForm().getDefaultResources() == null) {
            return;
        }
        final PDResources acroFormResources = this.field.getAcroForm().getDefaultResources();
        for (final PDAnnotationWidget widget : this.field.getWidgets()) {
            if (widget.getNormalAppearanceStream() != null && widget.getNormalAppearanceStream().getResources() != null) {
                final PDResources widgetResources = widget.getNormalAppearanceStream().getResources();
                for (final COSName fontResourceName : widgetResources.getFontNames()) {
                    try {
                        if (acroFormResources.getFont(fontResourceName) != null) {
                            continue;
                        }
                        AppearanceGeneratorHelper.LOG.debug("Adding font resource " + fontResourceName + " from widget to AcroForm");
                        acroFormResources.put(fontResourceName, widgetResources.getFont(fontResourceName));
                    }
                    catch (final IOException e) {
                        AppearanceGeneratorHelper.LOG.warn("Unable to match field level font with AcroForm font");
                    }
                }
            }
        }
    }
    
    public void setAppearanceValue(final String apValue) throws IOException {
        this.value = this.getFormattedValue(apValue);
        if (this.field instanceof PDTextField && !((PDTextField)this.field).isMultiline()) {
            this.value = apValue.replaceAll("\\u000D\\u000A|[\\u000A\\u000B\\u000C\\u000D\\u0085\\u2028\\u2029]", " ");
        }
        for (final PDAnnotationWidget widget : this.field.getWidgets()) {
            if (widget.getCOSObject().containsKey("PMD")) {
                AppearanceGeneratorHelper.LOG.warn("widget of field " + this.field.getFullyQualifiedName() + " is a PaperMetaData widget, no appearance stream created");
            }
            else {
                final PDDefaultAppearanceString acroFormAppearance = this.defaultAppearance;
                if (widget.getCOSObject().getDictionaryObject(COSName.DA) != null) {
                    this.defaultAppearance = this.getWidgetDefaultAppearanceString(widget);
                }
                final PDRectangle rect = widget.getRectangle();
                if (rect == null) {
                    widget.getCOSObject().removeItem(COSName.AP);
                    AppearanceGeneratorHelper.LOG.warn("widget of field " + this.field.getFullyQualifiedName() + " has no rectangle, no appearance stream created");
                }
                else {
                    PDAppearanceDictionary appearanceDict = widget.getAppearance();
                    if (appearanceDict == null) {
                        appearanceDict = new PDAppearanceDictionary();
                        widget.setAppearance(appearanceDict);
                    }
                    final PDAppearanceEntry appearance = appearanceDict.getNormalAppearance();
                    PDAppearanceStream appearanceStream;
                    if (isValidAppearanceStream(appearance)) {
                        appearanceStream = appearance.getAppearanceStream();
                    }
                    else {
                        appearanceStream = this.prepareNormalAppearanceStream(widget);
                        appearanceDict.setNormalAppearance(appearanceStream);
                    }
                    if (widget.getAppearanceCharacteristics() != null || appearanceStream.getContentStream().getLength() == 0) {
                        this.initializeAppearanceContent(widget, appearanceStream);
                    }
                    this.setAppearanceContent(widget, appearanceStream);
                    this.defaultAppearance = acroFormAppearance;
                }
            }
        }
    }
    
    private String getFormattedValue(final String apValue) {
        final PDFormFieldAdditionalActions actions = this.field.getActions();
        if (actions == null || actions.getF() == null) {
            return apValue;
        }
        if (this.field.getAcroForm().getScriptingHandler() != null) {
            final ScriptingHandler scriptingHandler = this.field.getAcroForm().getScriptingHandler();
            return scriptingHandler.format((PDActionJavaScript)this.field.getActions().getF(), apValue);
        }
        AppearanceGeneratorHelper.LOG.info("Field contains a formatting action but no SriptingHandler has been supplied - formatted value might be incorrect");
        return apValue;
    }
    
    private static boolean isValidAppearanceStream(final PDAppearanceEntry appearance) {
        if (appearance == null) {
            return false;
        }
        if (!appearance.isStream()) {
            return false;
        }
        final PDRectangle bbox = appearance.getAppearanceStream().getBBox();
        return bbox != null && Math.abs(bbox.getWidth()) > 0.0f && Math.abs(bbox.getHeight()) > 0.0f;
    }
    
    private PDAppearanceStream prepareNormalAppearanceStream(final PDAnnotationWidget widget) {
        final PDAppearanceStream appearanceStream = new PDAppearanceStream(this.field.getAcroForm().getDocument());
        final int rotation = this.resolveRotation(widget);
        final PDRectangle rect = widget.getRectangle();
        final Matrix matrix = Matrix.getRotateInstance(Math.toRadians(rotation), 0.0f, 0.0f);
        final Point2D.Float point2D = matrix.transformPoint(rect.getWidth(), rect.getHeight());
        final PDRectangle bbox = new PDRectangle(Math.abs((float)point2D.getX()), Math.abs((float)point2D.getY()));
        appearanceStream.setBBox(bbox);
        final AffineTransform at = this.calculateMatrix(bbox, rotation);
        if (!at.isIdentity()) {
            appearanceStream.setMatrix(at);
        }
        appearanceStream.setFormType(1);
        appearanceStream.setResources(new PDResources());
        return appearanceStream;
    }
    
    private PDDefaultAppearanceString getWidgetDefaultAppearanceString(final PDAnnotationWidget widget) throws IOException {
        final COSString da = (COSString)widget.getCOSObject().getDictionaryObject(COSName.DA);
        final PDResources dr = this.field.getAcroForm().getDefaultResources();
        return new PDDefaultAppearanceString(da, dr);
    }
    
    private int resolveRotation(final PDAnnotationWidget widget) {
        final PDAppearanceCharacteristicsDictionary characteristicsDictionary = widget.getAppearanceCharacteristics();
        if (characteristicsDictionary != null) {
            return characteristicsDictionary.getRotation();
        }
        return 0;
    }
    
    private void initializeAppearanceContent(final PDAnnotationWidget widget, final PDAppearanceStream appearanceStream) throws IOException {
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        final PDPageContentStream contents = new PDPageContentStream(this.field.getAcroForm().getDocument(), appearanceStream, output);
        final PDAppearanceCharacteristicsDictionary appearanceCharacteristics = widget.getAppearanceCharacteristics();
        if (appearanceCharacteristics != null) {
            final PDColor backgroundColour = appearanceCharacteristics.getBackground();
            if (backgroundColour != null) {
                contents.setNonStrokingColor(backgroundColour);
                final PDRectangle bbox = this.resolveBoundingBox(widget, appearanceStream);
                contents.addRect(bbox.getLowerLeftX(), bbox.getLowerLeftY(), bbox.getWidth(), bbox.getHeight());
                contents.fill();
            }
            float lineWidth = 0.0f;
            final PDColor borderColour = appearanceCharacteristics.getBorderColour();
            if (borderColour != null) {
                contents.setStrokingColor(borderColour);
                lineWidth = 1.0f;
            }
            final PDBorderStyleDictionary borderStyle = widget.getBorderStyle();
            if (borderStyle != null && borderStyle.getWidth() > 0.0f) {
                lineWidth = borderStyle.getWidth();
            }
            if (lineWidth > 0.0f && borderColour != null) {
                if (lineWidth != 1.0f) {
                    contents.setLineWidth(lineWidth);
                }
                final PDRectangle bbox2 = this.resolveBoundingBox(widget, appearanceStream);
                final PDRectangle clipRect = this.applyPadding(bbox2, Math.max(0.5f, lineWidth / 2.0f));
                contents.addRect(clipRect.getLowerLeftX(), clipRect.getLowerLeftY(), clipRect.getWidth(), clipRect.getHeight());
                contents.closeAndStroke();
            }
        }
        contents.close();
        output.close();
        this.writeToStream(output.toByteArray(), appearanceStream);
    }
    
    private List<Object> tokenize(final PDAppearanceStream appearanceStream) throws IOException {
        final PDFStreamParser parser = new PDFStreamParser(appearanceStream);
        parser.parse();
        return parser.getTokens();
    }
    
    private void setAppearanceContent(final PDAnnotationWidget widget, final PDAppearanceStream appearanceStream) throws IOException {
        this.defaultAppearance.copyNeededResourcesTo(appearanceStream);
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        final ContentStreamWriter writer = new ContentStreamWriter(output);
        final List<Object> tokens = this.tokenize(appearanceStream);
        final int bmcIndex = tokens.indexOf(AppearanceGeneratorHelper.BMC);
        if (bmcIndex == -1) {
            writer.writeTokens(tokens);
            writer.writeTokens(COSName.TX, AppearanceGeneratorHelper.BMC);
        }
        else {
            writer.writeTokens(tokens.subList(0, bmcIndex + 1));
        }
        this.insertGeneratedAppearance(widget, appearanceStream, output);
        final int emcIndex = tokens.indexOf(AppearanceGeneratorHelper.EMC);
        if (emcIndex == -1) {
            writer.writeTokens(AppearanceGeneratorHelper.EMC);
        }
        else {
            writer.writeTokens(tokens.subList(emcIndex, tokens.size()));
        }
        output.close();
        this.writeToStream(output.toByteArray(), appearanceStream);
    }
    
    private void insertGeneratedAppearance(final PDAnnotationWidget widget, final PDAppearanceStream appearanceStream, final OutputStream output) throws IOException {
        final PDPageContentStream contents = new PDPageContentStream(this.field.getAcroForm().getDocument(), appearanceStream, output);
        final PDRectangle bbox = this.resolveBoundingBox(widget, appearanceStream);
        float borderWidth = 0.0f;
        if (widget.getBorderStyle() != null) {
            borderWidth = widget.getBorderStyle().getWidth();
        }
        final PDRectangle clipRect = this.applyPadding(bbox, Math.max(1.0f, borderWidth));
        final PDRectangle contentRect = this.applyPadding(clipRect, Math.max(1.0f, borderWidth));
        contents.saveGraphicsState();
        contents.addRect(clipRect.getLowerLeftX(), clipRect.getLowerLeftY(), clipRect.getWidth(), clipRect.getHeight());
        contents.clip();
        final PDFont font = this.defaultAppearance.getFont();
        if (font == null) {
            throw new IllegalArgumentException("font is null, check whether /DA entry is incomplete or incorrect");
        }
        if (font.getName().contains("+")) {
            AppearanceGeneratorHelper.LOG.warn("Font '" + this.defaultAppearance.getFontName().getName() + "' of field '" + this.field.getFullyQualifiedName() + "' contains subsetted font '" + font.getName() + "'");
            AppearanceGeneratorHelper.LOG.warn("This may bring trouble with PDField.setValue(), PDAcroForm.flatten() or PDAcroForm.refreshAppearances()");
            AppearanceGeneratorHelper.LOG.warn("You should replace this font with a non-subsetted font:");
            AppearanceGeneratorHelper.LOG.warn("PDFont font = PDType0Font.load(doc, new FileInputStream(fontfile), false);");
            AppearanceGeneratorHelper.LOG.warn("acroForm.getDefaultResources().put(COSName.getPDFName(\"" + this.defaultAppearance.getFontName().getName() + "\", font);");
        }
        float fontSize = this.defaultAppearance.getFontSize();
        if (fontSize == 0.0f) {
            fontSize = this.calculateFontSize(font, contentRect);
        }
        if (this.field instanceof PDListBox) {
            this.insertGeneratedListboxSelectionHighlight(contents, appearanceStream, font, fontSize);
        }
        contents.beginText();
        this.defaultAppearance.writeTo(contents, fontSize);
        final float fontScaleY = fontSize / 1000.0f;
        final float fontBoundingBoxAtSize = font.getBoundingBox().getHeight() * fontScaleY;
        float fontCapAtSize = 0.0f;
        float fontDescentAtSize = 0.0f;
        if (font.getFontDescriptor() != null) {
            fontCapAtSize = font.getFontDescriptor().getCapHeight() * fontScaleY;
            fontDescentAtSize = font.getFontDescriptor().getDescent() * fontScaleY;
        }
        else {
            final float fontCapHeight = this.resolveCapHeight(font);
            final float fontDescent = this.resolveDescent(font);
            AppearanceGeneratorHelper.LOG.debug("missing font descriptor - resolved Cap/Descent to " + fontCapHeight + "/" + fontDescent);
            fontCapAtSize = fontCapHeight * fontScaleY;
            fontDescentAtSize = fontDescent * fontScaleY;
        }
        float y;
        if (this.field instanceof PDTextField && ((PDTextField)this.field).isMultiline()) {
            y = contentRect.getUpperRightY() - fontBoundingBoxAtSize;
        }
        else if (fontCapAtSize > clipRect.getHeight()) {
            y = clipRect.getLowerLeftY() + -fontDescentAtSize;
        }
        else {
            y = clipRect.getLowerLeftY() + (clipRect.getHeight() - fontCapAtSize) / 2.0f;
            if (y - clipRect.getLowerLeftY() < -fontDescentAtSize) {
                final float fontDescentBased = -fontDescentAtSize + contentRect.getLowerLeftY();
                final float fontCapBased = contentRect.getHeight() - contentRect.getLowerLeftY() - fontCapAtSize;
                y = Math.min(fontDescentBased, Math.max(y, fontCapBased));
            }
        }
        final float x = contentRect.getLowerLeftX();
        if (this.shallComb()) {
            this.insertGeneratedCombAppearance(contents, appearanceStream, font, fontSize);
        }
        else if (this.field instanceof PDListBox) {
            this.insertGeneratedListboxAppearance(contents, appearanceStream, contentRect, font, fontSize);
        }
        else {
            final PlainText textContent = new PlainText(this.value);
            final AppearanceStyle appearanceStyle = new AppearanceStyle();
            appearanceStyle.setFont(font);
            appearanceStyle.setFontSize(fontSize);
            appearanceStyle.setLeading(font.getBoundingBox().getHeight() * fontScaleY);
            final PlainTextFormatter formatter = new PlainTextFormatter.Builder(contents).style(appearanceStyle).text(textContent).width(contentRect.getWidth()).wrapLines(this.isMultiLine()).initialOffset(x, y).textAlign(this.getTextAlign(widget)).build();
            formatter.format();
        }
        contents.endText();
        contents.restoreGraphicsState();
        contents.close();
    }
    
    private int getTextAlign(final PDAnnotationWidget widget) {
        return widget.getCOSObject().getInt(COSName.Q, this.field.getQ());
    }
    
    private AffineTransform calculateMatrix(final PDRectangle bbox, final int rotation) {
        if (rotation == 0) {
            return new AffineTransform();
        }
        float tx = 0.0f;
        float ty = 0.0f;
        switch (rotation) {
            case 90: {
                tx = bbox.getUpperRightY();
                break;
            }
            case 180: {
                tx = bbox.getUpperRightY();
                ty = bbox.getUpperRightX();
                break;
            }
            case 270: {
                ty = bbox.getUpperRightX();
                break;
            }
        }
        final Matrix matrix = Matrix.getRotateInstance(Math.toRadians(rotation), tx, ty);
        return matrix.createAffineTransform();
    }
    
    private boolean isMultiLine() {
        return this.field instanceof PDTextField && ((PDTextField)this.field).isMultiline();
    }
    
    private boolean shallComb() {
        return this.field instanceof PDTextField && ((PDTextField)this.field).isComb() && !((PDTextField)this.field).isMultiline() && !((PDTextField)this.field).isPassword() && !((PDTextField)this.field).isFileSelect();
    }
    
    private void insertGeneratedCombAppearance(final PDPageContentStream contents, final PDAppearanceStream appearanceStream, final PDFont font, final float fontSize) throws IOException {
        final int maxLen = ((PDTextField)this.field).getMaxLen();
        final int numChars = Math.min(this.value.length(), maxLen);
        final PDRectangle paddingEdge = this.applyPadding(appearanceStream.getBBox(), 1.0f);
        final float combWidth = appearanceStream.getBBox().getWidth() / maxLen;
        final float ascentAtFontSize = font.getFontDescriptor().getAscent() / 1000.0f * fontSize;
        float baselineOffset = paddingEdge.getLowerLeftY() + (appearanceStream.getBBox().getHeight() - ascentAtFontSize) / 2.0f;
        float prevCharWidth = 0.0f;
        float xOffset = combWidth / 2.0f;
        for (int i = 0; i < numChars; ++i) {
            final String combString = this.value.substring(i, i + 1);
            final float currCharWidth = font.getStringWidth(combString) / 1000.0f * fontSize / 2.0f;
            xOffset = xOffset + prevCharWidth / 2.0f - currCharWidth / 2.0f;
            contents.newLineAtOffset(xOffset, baselineOffset);
            contents.showText(combString);
            baselineOffset = 0.0f;
            prevCharWidth = currCharWidth;
            xOffset = combWidth;
        }
    }
    
    private void insertGeneratedListboxSelectionHighlight(final PDPageContentStream contents, final PDAppearanceStream appearanceStream, final PDFont font, final float fontSize) throws IOException {
        List<Integer> indexEntries = ((PDListBox)this.field).getSelectedOptionsIndex();
        final List<String> values = ((PDListBox)this.field).getValue();
        final List<String> options = ((PDListBox)this.field).getOptionsExportValues();
        if (!values.isEmpty() && !options.isEmpty() && indexEntries.isEmpty()) {
            indexEntries = new ArrayList<Integer>();
            for (final String v : values) {
                indexEntries.add(options.indexOf(v));
            }
        }
        final int topIndex = ((PDListBox)this.field).getTopIndex();
        final float highlightBoxHeight = font.getBoundingBox().getHeight() * fontSize / 1000.0f;
        final PDRectangle paddingEdge = this.applyPadding(appearanceStream.getBBox(), 1.0f);
        for (final int selectedIndex : indexEntries) {
            contents.setNonStrokingColor(AppearanceGeneratorHelper.HIGHLIGHT_COLOR[0], AppearanceGeneratorHelper.HIGHLIGHT_COLOR[1], AppearanceGeneratorHelper.HIGHLIGHT_COLOR[2]);
            contents.addRect(paddingEdge.getLowerLeftX(), paddingEdge.getUpperRightY() - highlightBoxHeight * (selectedIndex - topIndex + 1) + 2.0f, paddingEdge.getWidth(), highlightBoxHeight);
            contents.fill();
        }
        contents.setNonStrokingColor(0.0f);
    }
    
    private void insertGeneratedListboxAppearance(final PDPageContentStream contents, final PDAppearanceStream appearanceStream, final PDRectangle contentRect, final PDFont font, final float fontSize) throws IOException {
        contents.setNonStrokingColor(0.0f);
        final int q = this.field.getQ();
        if (q == 1 || q == 2) {
            final float fieldWidth = appearanceStream.getBBox().getWidth();
            final float stringWidth = font.getStringWidth(this.value) / 1000.0f * fontSize;
            float adjustAmount = fieldWidth - stringWidth - 4.0f;
            if (q == 1) {
                adjustAmount /= 2.0f;
            }
            contents.newLineAtOffset(adjustAmount, 0.0f);
        }
        else if (q != 0) {
            throw new IOException("Error: Unknown justification value:" + q);
        }
        final List<String> options = ((PDListBox)this.field).getOptionsDisplayValues();
        final int numOptions = options.size();
        float yTextPos = contentRect.getUpperRightY();
        int i;
        for (int topIndex = i = ((PDListBox)this.field).getTopIndex(); i < numOptions; ++i) {
            if (i == topIndex) {
                yTextPos -= font.getFontDescriptor().getAscent() / 1000.0f * fontSize;
            }
            else {
                yTextPos -= font.getBoundingBox().getHeight() / 1000.0f * fontSize;
                contents.beginText();
            }
            contents.newLineAtOffset(contentRect.getLowerLeftX(), yTextPos);
            contents.showText(options.get(i));
            if (i != numOptions - 1) {
                contents.endText();
            }
        }
    }
    
    private void writeToStream(final byte[] data, final PDAppearanceStream appearanceStream) throws IOException {
        final OutputStream out = appearanceStream.getCOSObject().createOutputStream();
        out.write(data);
        out.close();
    }
    
    private float calculateFontSize(final PDFont font, final PDRectangle contentRect) throws IOException {
        final float fontSize = this.defaultAppearance.getFontSize();
        if (fontSize != 0.0f) {
            return fontSize;
        }
        if (!this.isMultiLine()) {
            final float yScalingFactor = 1000.0f * font.getFontMatrix().getScaleY();
            final float xScalingFactor = 1000.0f * font.getFontMatrix().getScaleX();
            final float width = font.getStringWidth(this.value) * font.getFontMatrix().getScaleX();
            final float widthBasedFontSize = contentRect.getWidth() / width * xScalingFactor;
            float height = (font.getFontDescriptor().getCapHeight() + -font.getFontDescriptor().getDescent()) * font.getFontMatrix().getScaleY();
            if (height <= 0.0f) {
                height = font.getBoundingBox().getHeight() * font.getFontMatrix().getScaleY();
            }
            final float heightBasedFontSize = contentRect.getHeight() / height * yScalingFactor;
            return Math.min(heightBasedFontSize, widthBasedFontSize);
        }
        final PlainText textContent = new PlainText(this.value);
        if (textContent.getParagraphs() != null) {
            final float width2 = contentRect.getWidth() - contentRect.getLowerLeftX();
            float fs;
            for (fs = 4.0f; fs <= 12.0f; ++fs) {
                int numLines = 0;
                for (final PlainText.Paragraph paragraph : textContent.getParagraphs()) {
                    numLines += paragraph.getLines(font, fs, width2).size();
                }
                final float fontScaleY = fs / 1000.0f;
                final float leading = font.getBoundingBox().getHeight() * fontScaleY;
                final float height2 = leading * numLines;
                if (height2 > contentRect.getHeight()) {
                    return Math.max(fs - 1.0f, 4.0f);
                }
            }
            return Math.min(fs, 12.0f);
        }
        return 12.0f;
    }
    
    private float resolveCapHeight(final PDFont font) throws IOException {
        return this.resolveGlyphHeight(font, "H".codePointAt(0));
    }
    
    private float resolveDescent(final PDFont font) throws IOException {
        return this.resolveGlyphHeight(font, "y".codePointAt(0)) - this.resolveGlyphHeight(font, "a".codePointAt(0));
    }
    
    private float resolveGlyphHeight(final PDFont font, final int code) throws IOException {
        GeneralPath path = null;
        if (font instanceof PDType3Font) {
            final PDType3Font t3Font = (PDType3Font)font;
            final PDType3CharProc charProc = t3Font.getCharProc(code);
            if (charProc != null) {
                final BoundingBox fontBBox = t3Font.getBoundingBox();
                final PDRectangle glyphBBox = charProc.getGlyphBBox();
                if (glyphBBox != null) {
                    glyphBBox.setLowerLeftX(Math.max(fontBBox.getLowerLeftX(), glyphBBox.getLowerLeftX()));
                    glyphBBox.setLowerLeftY(Math.max(fontBBox.getLowerLeftY(), glyphBBox.getLowerLeftY()));
                    glyphBBox.setUpperRightX(Math.min(fontBBox.getUpperRightX(), glyphBBox.getUpperRightX()));
                    glyphBBox.setUpperRightY(Math.min(fontBBox.getUpperRightY(), glyphBBox.getUpperRightY()));
                    path = glyphBBox.toGeneralPath();
                }
            }
        }
        else if (font instanceof PDVectorFont) {
            final PDVectorFont vectorFont = (PDVectorFont)font;
            path = vectorFont.getPath(code);
        }
        else if (font instanceof PDSimpleFont) {
            final PDSimpleFont simpleFont = (PDSimpleFont)font;
            final String name = simpleFont.getEncoding().getName(code);
            path = simpleFont.getPath(name);
        }
        else {
            AppearanceGeneratorHelper.LOG.warn("Unknown font class: " + font.getClass());
        }
        if (path == null) {
            return -1.0f;
        }
        return (float)path.getBounds2D().getHeight();
    }
    
    private PDRectangle resolveBoundingBox(final PDAnnotationWidget fieldWidget, final PDAppearanceStream appearanceStream) {
        PDRectangle boundingBox = appearanceStream.getBBox();
        if (boundingBox == null) {
            boundingBox = fieldWidget.getRectangle().createRetranslatedRectangle();
        }
        return boundingBox;
    }
    
    private PDRectangle applyPadding(final PDRectangle box, final float padding) {
        return new PDRectangle(box.getLowerLeftX() + padding, box.getLowerLeftY() + padding, box.getWidth() - 2.0f * padding, box.getHeight() - 2.0f * padding);
    }
    
    static {
        LOG = LogFactory.getLog(AppearanceGeneratorHelper.class);
        BMC = Operator.getOperator("BMC");
        EMC = Operator.getOperator("EMC");
        HIGHLIGHT_COLOR = new float[] { 0.6f, 0.75686276f, 0.84313726f };
    }
}
