// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;

public final class PDTextField extends PDVariableText
{
    private static final int FLAG_MULTILINE = 4096;
    private static final int FLAG_PASSWORD = 8192;
    private static final int FLAG_FILE_SELECT = 1048576;
    private static final int FLAG_DO_NOT_SPELL_CHECK = 4194304;
    private static final int FLAG_DO_NOT_SCROLL = 8388608;
    private static final int FLAG_COMB = 16777216;
    private static final int FLAG_RICH_TEXT = 33554432;
    
    public PDTextField(final PDAcroForm acroForm) {
        super(acroForm);
        this.getCOSObject().setItem(COSName.FT, COSName.TX);
    }
    
    PDTextField(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }
    
    public boolean isMultiline() {
        return this.getCOSObject().getFlag(COSName.FF, 4096);
    }
    
    public void setMultiline(final boolean multiline) {
        this.getCOSObject().setFlag(COSName.FF, 4096, multiline);
    }
    
    public boolean isPassword() {
        return this.getCOSObject().getFlag(COSName.FF, 8192);
    }
    
    public void setPassword(final boolean password) {
        this.getCOSObject().setFlag(COSName.FF, 8192, password);
    }
    
    public boolean isFileSelect() {
        return this.getCOSObject().getFlag(COSName.FF, 1048576);
    }
    
    public void setFileSelect(final boolean fileSelect) {
        this.getCOSObject().setFlag(COSName.FF, 1048576, fileSelect);
    }
    
    public boolean doNotSpellCheck() {
        return this.getCOSObject().getFlag(COSName.FF, 4194304);
    }
    
    public void setDoNotSpellCheck(final boolean doNotSpellCheck) {
        this.getCOSObject().setFlag(COSName.FF, 4194304, doNotSpellCheck);
    }
    
    public boolean doNotScroll() {
        return this.getCOSObject().getFlag(COSName.FF, 8388608);
    }
    
    public void setDoNotScroll(final boolean doNotScroll) {
        this.getCOSObject().setFlag(COSName.FF, 8388608, doNotScroll);
    }
    
    public boolean isComb() {
        return this.getCOSObject().getFlag(COSName.FF, 16777216);
    }
    
    public void setComb(final boolean comb) {
        this.getCOSObject().setFlag(COSName.FF, 16777216, comb);
    }
    
    public boolean isRichText() {
        return this.getCOSObject().getFlag(COSName.FF, 33554432);
    }
    
    public void setRichText(final boolean richText) {
        this.getCOSObject().setFlag(COSName.FF, 33554432, richText);
    }
    
    public int getMaxLen() {
        return this.getCOSObject().getInt(COSName.MAX_LEN);
    }
    
    public void setMaxLen(final int maxLen) {
        this.getCOSObject().setInt(COSName.MAX_LEN, maxLen);
    }
    
    @Override
    public void setValue(final String value) throws IOException {
        this.getCOSObject().setString(COSName.V, value);
        this.applyChange();
    }
    
    public void setDefaultValue(final String value) throws IOException {
        this.getCOSObject().setString(COSName.DV, value);
    }
    
    public String getValue() {
        return this.getStringOrStream(this.getInheritableAttribute(COSName.V));
    }
    
    public String getDefaultValue() {
        return this.getStringOrStream(this.getInheritableAttribute(COSName.DV));
    }
    
    @Override
    public String getValueAsString() {
        return this.getValue();
    }
    
    @Override
    void constructAppearances() throws IOException {
        final AppearanceGeneratorHelper apHelper = new AppearanceGeneratorHelper(this);
        apHelper.setAppearanceValue(this.getValue());
    }
}
