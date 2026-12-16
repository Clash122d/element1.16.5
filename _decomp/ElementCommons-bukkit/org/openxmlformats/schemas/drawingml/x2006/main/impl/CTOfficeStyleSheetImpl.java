// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTCustomColorList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorSchemeList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTObjectStyleDefaults;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBaseStyles;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeStyleSheet;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTOfficeStyleSheetImpl extends XmlComplexContentImpl implements CTOfficeStyleSheet
{
    private static final long serialVersionUID = 1L;
    private static final QName THEMEELEMENTS$0;
    private static final QName OBJECTDEFAULTS$2;
    private static final QName EXTRACLRSCHEMELST$4;
    private static final QName CUSTCLRLST$6;
    private static final QName EXTLST$8;
    private static final QName NAME$10;
    
    public CTOfficeStyleSheetImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBaseStyles getThemeElements() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBaseStyles target = null;
            target = (CTBaseStyles)this.get_store().find_element_user(CTOfficeStyleSheetImpl.THEMEELEMENTS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setThemeElements(final CTBaseStyles themeElements) {
        this.generatedSetterHelperImpl(themeElements, CTOfficeStyleSheetImpl.THEMEELEMENTS$0, 0, (short)1);
    }
    
    @Override
    public CTBaseStyles addNewThemeElements() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBaseStyles target = null;
            target = (CTBaseStyles)this.get_store().add_element_user(CTOfficeStyleSheetImpl.THEMEELEMENTS$0);
            return target;
        }
    }
    
    @Override
    public CTObjectStyleDefaults getObjectDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObjectStyleDefaults target = null;
            target = (CTObjectStyleDefaults)this.get_store().find_element_user(CTOfficeStyleSheetImpl.OBJECTDEFAULTS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetObjectDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTOfficeStyleSheetImpl.OBJECTDEFAULTS$2) != 0;
        }
    }
    
    @Override
    public void setObjectDefaults(final CTObjectStyleDefaults objectDefaults) {
        this.generatedSetterHelperImpl((XmlObject)objectDefaults, CTOfficeStyleSheetImpl.OBJECTDEFAULTS$2, 0, (short)1);
    }
    
    @Override
    public CTObjectStyleDefaults addNewObjectDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObjectStyleDefaults target = null;
            target = (CTObjectStyleDefaults)this.get_store().add_element_user(CTOfficeStyleSheetImpl.OBJECTDEFAULTS$2);
            return target;
        }
    }
    
    @Override
    public void unsetObjectDefaults() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOfficeStyleSheetImpl.OBJECTDEFAULTS$2, 0);
        }
    }
    
    @Override
    public CTColorSchemeList getExtraClrSchemeLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorSchemeList target = null;
            target = (CTColorSchemeList)this.get_store().find_element_user(CTOfficeStyleSheetImpl.EXTRACLRSCHEMELST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtraClrSchemeLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTOfficeStyleSheetImpl.EXTRACLRSCHEMELST$4) != 0;
        }
    }
    
    @Override
    public void setExtraClrSchemeLst(final CTColorSchemeList extraClrSchemeLst) {
        this.generatedSetterHelperImpl((XmlObject)extraClrSchemeLst, CTOfficeStyleSheetImpl.EXTRACLRSCHEMELST$4, 0, (short)1);
    }
    
    @Override
    public CTColorSchemeList addNewExtraClrSchemeLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorSchemeList target = null;
            target = (CTColorSchemeList)this.get_store().add_element_user(CTOfficeStyleSheetImpl.EXTRACLRSCHEMELST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtraClrSchemeLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOfficeStyleSheetImpl.EXTRACLRSCHEMELST$4, 0);
        }
    }
    
    @Override
    public CTCustomColorList getCustClrLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomColorList target = null;
            target = (CTCustomColorList)this.get_store().find_element_user(CTOfficeStyleSheetImpl.CUSTCLRLST$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustClrLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTOfficeStyleSheetImpl.CUSTCLRLST$6) != 0;
        }
    }
    
    @Override
    public void setCustClrLst(final CTCustomColorList custClrLst) {
        this.generatedSetterHelperImpl((XmlObject)custClrLst, CTOfficeStyleSheetImpl.CUSTCLRLST$6, 0, (short)1);
    }
    
    @Override
    public CTCustomColorList addNewCustClrLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomColorList target = null;
            target = (CTCustomColorList)this.get_store().add_element_user(CTOfficeStyleSheetImpl.CUSTCLRLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetCustClrLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOfficeStyleSheetImpl.CUSTCLRLST$6, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTOfficeStyleSheetImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTOfficeStyleSheetImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTOfficeStyleSheetImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTOfficeStyleSheetImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOfficeStyleSheetImpl.EXTLST$8, 0);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOfficeStyleSheetImpl.NAME$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOfficeStyleSheetImpl.NAME$10);
            }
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
            target = (XmlString)this.get_store().find_attribute_user(CTOfficeStyleSheetImpl.NAME$10);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTOfficeStyleSheetImpl.NAME$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOfficeStyleSheetImpl.NAME$10) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOfficeStyleSheetImpl.NAME$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOfficeStyleSheetImpl.NAME$10);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTOfficeStyleSheetImpl.NAME$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTOfficeStyleSheetImpl.NAME$10);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOfficeStyleSheetImpl.NAME$10);
        }
    }
    
    static {
        THEMEELEMENTS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "themeElements");
        OBJECTDEFAULTS$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "objectDefaults");
        EXTRACLRSCHEMELST$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extraClrSchemeLst");
        CUSTCLRLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "custClrLst");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        NAME$10 = new QName("", "name");
    }
}
