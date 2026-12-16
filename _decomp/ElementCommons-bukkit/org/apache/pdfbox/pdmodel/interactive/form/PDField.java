// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.pdmodel.interactive.action.PDFormFieldAdditionalActions;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import java.util.List;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class PDField implements COSObjectable
{
    private static final int FLAG_READ_ONLY = 1;
    private static final int FLAG_REQUIRED = 2;
    private static final int FLAG_NO_EXPORT = 4;
    private final PDAcroForm acroForm;
    private final PDNonTerminalField parent;
    private final COSDictionary dictionary;
    
    PDField(final PDAcroForm acroForm) {
        this(acroForm, new COSDictionary(), null);
    }
    
    PDField(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        this.acroForm = acroForm;
        this.dictionary = field;
        this.parent = parent;
    }
    
    static PDField fromDictionary(final PDAcroForm form, final COSDictionary field, final PDNonTerminalField parent) {
        return PDFieldFactory.createField(form, field, parent);
    }
    
    protected COSBase getInheritableAttribute(final COSName key) {
        if (this.dictionary.containsKey(key)) {
            return this.dictionary.getDictionaryObject(key);
        }
        if (this.parent != null) {
            return this.parent.getInheritableAttribute(key);
        }
        return this.acroForm.getCOSObject().getDictionaryObject(key);
    }
    
    public abstract String getFieldType();
    
    public abstract String getValueAsString();
    
    public abstract void setValue(final String p0) throws IOException;
    
    public abstract List<PDAnnotationWidget> getWidgets();
    
    public void setReadOnly(final boolean readonly) {
        this.dictionary.setFlag(COSName.FF, 1, readonly);
    }
    
    public boolean isReadOnly() {
        return this.dictionary.getFlag(COSName.FF, 1);
    }
    
    public void setRequired(final boolean required) {
        this.dictionary.setFlag(COSName.FF, 2, required);
    }
    
    public boolean isRequired() {
        return this.dictionary.getFlag(COSName.FF, 2);
    }
    
    public void setNoExport(final boolean noExport) {
        this.dictionary.setFlag(COSName.FF, 4, noExport);
    }
    
    public boolean isNoExport() {
        return this.dictionary.getFlag(COSName.FF, 4);
    }
    
    public abstract int getFieldFlags();
    
    public void setFieldFlags(final int flags) {
        this.dictionary.setInt(COSName.FF, flags);
    }
    
    public PDFormFieldAdditionalActions getActions() {
        final COSDictionary aa = (COSDictionary)this.dictionary.getDictionaryObject(COSName.AA);
        if (aa != null) {
            return new PDFormFieldAdditionalActions(aa);
        }
        return null;
    }
    
    void importFDF(final FDFField fdfField) throws IOException {
        final COSBase fieldValue = fdfField.getCOSValue();
        if (fieldValue != null && this instanceof PDTerminalField) {
            final PDTerminalField currentField = (PDTerminalField)this;
            if (fieldValue instanceof COSName) {
                currentField.setValue(((COSName)fieldValue).getName());
            }
            else if (fieldValue instanceof COSString) {
                currentField.setValue(((COSString)fieldValue).getString());
            }
            else if (fieldValue instanceof COSStream) {
                currentField.setValue(((COSStream)fieldValue).toTextString());
            }
            else {
                if (!(fieldValue instanceof COSArray) || !(this instanceof PDChoice)) {
                    throw new IOException("Error:Unknown type for field import" + fieldValue);
                }
                ((PDChoice)this).setValue(COSArrayList.convertCOSStringCOSArrayToList((COSArray)fieldValue));
            }
        }
        else if (fieldValue != null) {
            this.dictionary.setItem(COSName.V, fieldValue);
        }
        final Integer ff = fdfField.getFieldFlags();
        if (ff != null) {
            this.setFieldFlags(ff);
        }
        else {
            final Integer setFf = fdfField.getSetFieldFlags();
            int fieldFlags = this.getFieldFlags();
            if (setFf != null) {
                final int setFfInt = setFf;
                fieldFlags |= setFfInt;
                this.setFieldFlags(fieldFlags);
            }
            final Integer clrFf = fdfField.getClearFieldFlags();
            if (clrFf != null) {
                int clrFfValue = clrFf;
                clrFfValue ^= -1;
                fieldFlags &= clrFfValue;
                this.setFieldFlags(fieldFlags);
            }
        }
    }
    
    abstract FDFField exportFDF() throws IOException;
    
    public PDNonTerminalField getParent() {
        return this.parent;
    }
    
    PDField findKid(final String[] name, final int nameIndex) {
        PDField retval = null;
        final COSArray kids = (COSArray)this.dictionary.getDictionaryObject(COSName.KIDS);
        if (kids != null) {
            for (int i = 0; retval == null && i < kids.size(); ++i) {
                final COSDictionary kidDictionary = (COSDictionary)kids.getObject(i);
                if (name[nameIndex].equals(kidDictionary.getString(COSName.T))) {
                    retval = fromDictionary(this.acroForm, kidDictionary, (PDNonTerminalField)this);
                    if (retval != null && name.length > nameIndex + 1) {
                        retval = retval.findKid(name, nameIndex + 1);
                    }
                }
            }
        }
        return retval;
    }
    
    public PDAcroForm getAcroForm() {
        return this.acroForm;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public String getPartialName() {
        return this.dictionary.getString(COSName.T);
    }
    
    public void setPartialName(final String name) {
        if (name.contains(".")) {
            throw new IllegalArgumentException("A field partial name shall not contain a period character: " + name);
        }
        this.dictionary.setString(COSName.T, name);
    }
    
    public String getFullyQualifiedName() {
        String finalName = this.getPartialName();
        final String parentName = (this.parent != null) ? this.parent.getFullyQualifiedName() : null;
        if (parentName != null) {
            if (finalName != null) {
                finalName = parentName + "." + finalName;
            }
            else {
                finalName = parentName;
            }
        }
        return finalName;
    }
    
    public String getAlternateFieldName() {
        return this.dictionary.getString(COSName.TU);
    }
    
    public void setAlternateFieldName(final String alternateFieldName) {
        this.dictionary.setString(COSName.TU, alternateFieldName);
    }
    
    public String getMappingName() {
        return this.dictionary.getString(COSName.TM);
    }
    
    public void setMappingName(final String mappingName) {
        this.dictionary.setString(COSName.TM, mappingName);
    }
    
    @Override
    public String toString() {
        return this.getFullyQualifiedName() + "{type: " + this.getClass().getSimpleName() + " value: " + this.getInheritableAttribute(COSName.V) + "}";
    }
}
