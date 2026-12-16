// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Collections;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import java.util.ArrayList;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDNonTerminalField extends PDField
{
    private static final Log LOG;
    
    public PDNonTerminalField(final PDAcroForm acroForm) {
        super(acroForm);
    }
    
    PDNonTerminalField(final PDAcroForm acroForm, final COSDictionary field, final PDNonTerminalField parent) {
        super(acroForm, field, parent);
    }
    
    @Override
    public int getFieldFlags() {
        int retval = 0;
        final COSInteger ff = (COSInteger)this.getCOSObject().getDictionaryObject(COSName.FF);
        if (ff != null) {
            retval = ff.intValue();
        }
        return retval;
    }
    
    @Override
    void importFDF(final FDFField fdfField) throws IOException {
        super.importFDF(fdfField);
        final List<FDFField> fdfKids = fdfField.getKids();
        final List<PDField> children = this.getChildren();
        for (int i = 0; fdfKids != null && i < fdfKids.size(); ++i) {
            for (final PDField pdChild : children) {
                final FDFField fdfChild = fdfKids.get(i);
                final String fdfName = fdfChild.getPartialFieldName();
                if (fdfName != null && fdfName.equals(pdChild.getPartialName())) {
                    pdChild.importFDF(fdfChild);
                }
            }
        }
    }
    
    @Override
    FDFField exportFDF() throws IOException {
        final FDFField fdfField = new FDFField();
        fdfField.setPartialFieldName(this.getPartialName());
        fdfField.setValue(this.getValue());
        final List<PDField> children = this.getChildren();
        final List<FDFField> fdfChildren = new ArrayList<FDFField>();
        for (final PDField child : children) {
            fdfChildren.add(child.exportFDF());
        }
        fdfField.setKids(fdfChildren);
        return fdfField;
    }
    
    public List<PDField> getChildren() {
        final List<PDField> children = new ArrayList<PDField>();
        final COSArray kids = this.getCOSObject().getCOSArray(COSName.KIDS);
        if (kids == null) {
            return children;
        }
        for (int i = 0; i < kids.size(); ++i) {
            final COSBase kid = kids.getObject(i);
            if (kid instanceof COSDictionary) {
                if (kid.getCOSObject() == this.getCOSObject()) {
                    PDNonTerminalField.LOG.warn("Child field is same object as parent");
                }
                else {
                    final PDField field = PDField.fromDictionary(this.getAcroForm(), (COSDictionary)kid, this);
                    if (field != null) {
                        children.add(field);
                    }
                }
            }
        }
        return children;
    }
    
    public void setChildren(final List<PDField> children) {
        final COSArray kidsArray = COSArrayList.converterToCOSArray(children);
        this.getCOSObject().setItem(COSName.KIDS, kidsArray);
    }
    
    @Override
    public String getFieldType() {
        return this.getCOSObject().getNameAsString(COSName.FT);
    }
    
    public COSBase getValue() {
        return this.getCOSObject().getDictionaryObject(COSName.V);
    }
    
    @Override
    public String getValueAsString() {
        final COSBase fieldValue = this.getCOSObject().getDictionaryObject(COSName.V);
        return (fieldValue != null) ? fieldValue.toString() : "";
    }
    
    public void setValue(final COSBase object) throws IOException {
        this.getCOSObject().setItem(COSName.V, object);
    }
    
    @Override
    public void setValue(final String value) throws IOException {
        this.getCOSObject().setString(COSName.V, value);
    }
    
    public COSBase getDefaultValue() {
        return this.getCOSObject().getDictionaryObject(COSName.DV);
    }
    
    public void setDefaultValue(final COSBase value) {
        this.getCOSObject().setItem(COSName.V, value);
    }
    
    @Override
    public List<PDAnnotationWidget> getWidgets() {
        final List<PDAnnotationWidget> emptyList = Collections.emptyList();
        return Collections.unmodifiableList((List<? extends PDAnnotationWidget>)emptyList);
    }
    
    static {
        LOG = LogFactory.getLog(PDNonTerminalField.class);
    }
}
