// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;

public final class PDFieldFactory
{
    private static final String FIELD_TYPE_TEXT = "Tx";
    private static final String FIELD_TYPE_BUTTON = "Btn";
    private static final String FIELD_TYPE_CHOICE = "Ch";
    private static final String FIELD_TYPE_SIGNATURE = "Sig";
    
    private PDFieldFactory() {
    }
    
    public static PDField createField(final PDAcroForm form, final COSDictionary field, final PDNonTerminalField parent) {
        final String fieldType = findFieldType(field);
        if (field.containsKey(COSName.KIDS)) {
            final COSArray kids = (COSArray)field.getDictionaryObject(COSName.KIDS);
            if (kids != null && kids.size() > 0) {
                for (int i = 0; i < kids.size(); ++i) {
                    final COSBase kid = kids.getObject(i);
                    if (kid instanceof COSDictionary && ((COSDictionary)kid).getString(COSName.T) != null) {
                        return new PDNonTerminalField(form, field, parent);
                    }
                }
            }
        }
        if ("Ch".equals(fieldType)) {
            return createChoiceSubType(form, field, parent);
        }
        if ("Tx".equals(fieldType)) {
            return new PDTextField(form, field, parent);
        }
        if ("Sig".equals(fieldType)) {
            return new PDSignatureField(form, field, parent);
        }
        if ("Btn".equals(fieldType)) {
            return createButtonSubType(form, field, parent);
        }
        return null;
    }
    
    private static PDField createChoiceSubType(final PDAcroForm form, final COSDictionary field, final PDNonTerminalField parent) {
        final int flags = field.getInt(COSName.FF, 0);
        if ((flags & 0x20000) != 0x0) {
            return new PDComboBox(form, field, parent);
        }
        return new PDListBox(form, field, parent);
    }
    
    private static PDField createButtonSubType(final PDAcroForm form, final COSDictionary field, final PDNonTerminalField parent) {
        final int flags = field.getInt(COSName.FF, 0);
        if ((flags & 0x8000) != 0x0) {
            return new PDRadioButton(form, field, parent);
        }
        if ((flags & 0x10000) != 0x0) {
            return new PDPushButton(form, field, parent);
        }
        return new PDCheckBox(form, field, parent);
    }
    
    private static String findFieldType(final COSDictionary dic) {
        String retval = dic.getNameAsString(COSName.FT);
        if (retval == null) {
            final COSBase base = dic.getDictionaryObject(COSName.PARENT, COSName.P);
            if (base instanceof COSDictionary) {
                retval = findFieldType((COSDictionary)base);
            }
        }
        return retval;
    }
}
