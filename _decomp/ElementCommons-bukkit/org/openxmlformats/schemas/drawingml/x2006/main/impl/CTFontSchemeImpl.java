// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontCollection;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontScheme;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFontSchemeImpl extends XmlComplexContentImpl implements CTFontScheme
{
    private static final long serialVersionUID = 1L;
    private static final QName MAJORFONT$0;
    private static final QName MINORFONT$2;
    private static final QName EXTLST$4;
    private static final QName NAME$6;
    
    public CTFontSchemeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTFontCollection getMajorFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontCollection target = null;
            target = (CTFontCollection)this.get_store().find_element_user(CTFontSchemeImpl.MAJORFONT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setMajorFont(final CTFontCollection majorFont) {
        this.generatedSetterHelperImpl(majorFont, CTFontSchemeImpl.MAJORFONT$0, 0, (short)1);
    }
    
    @Override
    public CTFontCollection addNewMajorFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontCollection target = null;
            target = (CTFontCollection)this.get_store().add_element_user(CTFontSchemeImpl.MAJORFONT$0);
            return target;
        }
    }
    
    @Override
    public CTFontCollection getMinorFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontCollection target = null;
            target = (CTFontCollection)this.get_store().find_element_user(CTFontSchemeImpl.MINORFONT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setMinorFont(final CTFontCollection minorFont) {
        this.generatedSetterHelperImpl(minorFont, CTFontSchemeImpl.MINORFONT$2, 0, (short)1);
    }
    
    @Override
    public CTFontCollection addNewMinorFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontCollection target = null;
            target = (CTFontCollection)this.get_store().add_element_user(CTFontSchemeImpl.MINORFONT$2);
            return target;
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTFontSchemeImpl.EXTLST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFontSchemeImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTFontSchemeImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTFontSchemeImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontSchemeImpl.EXTLST$4, 0);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontSchemeImpl.NAME$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFontSchemeImpl.NAME$6);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFontSchemeImpl.NAME$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFontSchemeImpl.NAME$6);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTFontSchemeImpl.NAME$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTFontSchemeImpl.NAME$6);
            }
            target.set(name);
        }
    }
    
    static {
        MAJORFONT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "majorFont");
        MINORFONT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "minorFont");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        NAME$6 = new QName("", "name");
    }
}
