// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import java.util.Collection;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceCMYK;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceGray;
import org.apache.pdfbox.cos.COSNumber;
import java.util.Arrays;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdfparser.PDFStreamParser;
import org.apache.pdfbox.cos.COSBase;
import java.util.ArrayList;
import java.io.IOException;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.graphics.color.PDColor;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources;

class PDDefaultAppearanceString
{
    private static final float DEFAULT_FONT_SIZE = 12.0f;
    private final PDResources defaultResources;
    private COSName fontName;
    private PDFont font;
    private float fontSize;
    private PDColor fontColor;
    
    PDDefaultAppearanceString(final COSString defaultAppearance, final PDResources defaultResources) throws IOException {
        this.fontSize = 12.0f;
        if (defaultAppearance == null) {
            throw new IllegalArgumentException("/DA is a required entry");
        }
        if (defaultResources == null) {
            throw new IllegalArgumentException("/DR is a required entry");
        }
        this.defaultResources = defaultResources;
        this.processAppearanceStringOperators(defaultAppearance.getBytes());
    }
    
    private void processAppearanceStringOperators(final byte[] content) throws IOException {
        List<COSBase> arguments = new ArrayList<COSBase>();
        final PDFStreamParser parser = new PDFStreamParser(content);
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
    
    private void processOperator(final Operator operator, final List<COSBase> operands) throws IOException {
        final String name = operator.getName();
        if ("Tf".equals(name)) {
            this.processSetFont(operands);
        }
        else if ("g".equals(name)) {
            this.processSetFontColor(operands);
        }
        else if ("rg".equals(name)) {
            this.processSetFontColor(operands);
        }
        else if ("k".equals(name)) {
            this.processSetFontColor(operands);
        }
    }
    
    private void processSetFont(final List<COSBase> operands) throws IOException {
        if (operands.size() < 2) {
            throw new IOException("Missing operands for set font operator " + Arrays.toString(operands.toArray()));
        }
        final COSBase base0 = operands.get(0);
        final COSBase base2 = operands.get(1);
        if (!(base0 instanceof COSName)) {
            return;
        }
        if (!(base2 instanceof COSNumber)) {
            return;
        }
        final COSName fontName = (COSName)base0;
        final PDFont font = this.defaultResources.getFont(fontName);
        final float fontSize = ((COSNumber)base2).floatValue();
        if (font == null) {
            throw new IOException("Could not find font: /" + fontName.getName());
        }
        this.setFontName(fontName);
        this.setFont(font);
        this.setFontSize(fontSize);
    }
    
    private void processSetFontColor(final List<COSBase> operands) throws IOException {
        PDColorSpace colorSpace = null;
        switch (operands.size()) {
            case 1: {
                colorSpace = PDDeviceGray.INSTANCE;
                break;
            }
            case 3: {
                colorSpace = PDDeviceRGB.INSTANCE;
                break;
            }
            case 4: {
                colorSpace = PDDeviceCMYK.INSTANCE;
                break;
            }
            default: {
                throw new IOException("Missing operands for set non stroking color operator " + Arrays.toString(operands.toArray()));
            }
        }
        final COSArray array = new COSArray();
        array.addAll(operands);
        this.setFontColor(new PDColor(array, colorSpace));
    }
    
    COSName getFontName() {
        return this.fontName;
    }
    
    void setFontName(final COSName fontName) {
        this.fontName = fontName;
    }
    
    PDFont getFont() {
        return this.font;
    }
    
    void setFont(final PDFont font) {
        this.font = font;
    }
    
    public float getFontSize() {
        return this.fontSize;
    }
    
    void setFontSize(final float fontSize) {
        this.fontSize = fontSize;
    }
    
    PDColor getFontColor() {
        return this.fontColor;
    }
    
    void setFontColor(final PDColor fontColor) {
        this.fontColor = fontColor;
    }
    
    void writeTo(final PDPageContentStream contents, final float zeroFontSize) throws IOException {
        float fontSize = this.getFontSize();
        if (fontSize == 0.0f) {
            fontSize = zeroFontSize;
        }
        contents.setFont(this.getFont(), fontSize);
        if (this.getFontColor() != null) {
            contents.setNonStrokingColor(this.getFontColor());
        }
    }
    
    void copyNeededResourcesTo(final PDAppearanceStream appearanceStream) throws IOException {
        PDResources streamResources = appearanceStream.getResources();
        if (streamResources == null) {
            streamResources = new PDResources();
            appearanceStream.setResources(streamResources);
        }
        if (streamResources.getFont(this.fontName) == null) {
            streamResources.put(this.fontName, this.getFont());
        }
    }
}
