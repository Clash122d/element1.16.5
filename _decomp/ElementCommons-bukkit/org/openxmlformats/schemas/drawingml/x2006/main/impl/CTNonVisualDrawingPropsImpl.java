// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.drawingml.x2006.main.STDrawingElementId;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHyperlink;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNonVisualDrawingPropsImpl extends XmlComplexContentImpl implements CTNonVisualDrawingProps
{
    private static final long serialVersionUID = 1L;
    private static final QName HLINKCLICK$0;
    private static final QName HLINKHOVER$2;
    private static final QName EXTLST$4;
    private static final QName ID$6;
    private static final QName NAME$8;
    private static final QName DESCR$10;
    private static final QName HIDDEN$12;
    private static final QName TITLE$14;
    
    public CTNonVisualDrawingPropsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTHyperlink getHlinkClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().find_element_user(CTNonVisualDrawingPropsImpl.HLINKCLICK$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHlinkClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNonVisualDrawingPropsImpl.HLINKCLICK$0) != 0;
        }
    }
    
    @Override
    public void setHlinkClick(final CTHyperlink hlinkClick) {
        this.generatedSetterHelperImpl(hlinkClick, CTNonVisualDrawingPropsImpl.HLINKCLICK$0, 0, (short)1);
    }
    
    @Override
    public CTHyperlink addNewHlinkClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().add_element_user(CTNonVisualDrawingPropsImpl.HLINKCLICK$0);
            return target;
        }
    }
    
    @Override
    public void unsetHlinkClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualDrawingPropsImpl.HLINKCLICK$0, 0);
        }
    }
    
    @Override
    public CTHyperlink getHlinkHover() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().find_element_user(CTNonVisualDrawingPropsImpl.HLINKHOVER$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHlinkHover() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNonVisualDrawingPropsImpl.HLINKHOVER$2) != 0;
        }
    }
    
    @Override
    public void setHlinkHover(final CTHyperlink hlinkHover) {
        this.generatedSetterHelperImpl(hlinkHover, CTNonVisualDrawingPropsImpl.HLINKHOVER$2, 0, (short)1);
    }
    
    @Override
    public CTHyperlink addNewHlinkHover() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHyperlink target = null;
            target = (CTHyperlink)this.get_store().add_element_user(CTNonVisualDrawingPropsImpl.HLINKHOVER$2);
            return target;
        }
    }
    
    @Override
    public void unsetHlinkHover() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualDrawingPropsImpl.HLINKHOVER$2, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTNonVisualDrawingPropsImpl.EXTLST$4, 0);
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
            return this.get_store().count_elements(CTNonVisualDrawingPropsImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTNonVisualDrawingPropsImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTNonVisualDrawingPropsImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualDrawingPropsImpl.EXTLST$4, 0);
        }
    }
    
    @Override
    public long getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.ID$6);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDrawingElementId xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDrawingElementId target = null;
            target = (STDrawingElementId)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public void setId(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNonVisualDrawingPropsImpl.ID$6);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetId(final STDrawingElementId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDrawingElementId target = null;
            target = (STDrawingElementId)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.ID$6);
            if (target == null) {
                target = (STDrawingElementId)this.get_store().add_attribute_user(CTNonVisualDrawingPropsImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.NAME$8);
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
            target = (XmlString)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.NAME$8);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.NAME$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNonVisualDrawingPropsImpl.NAME$8);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.NAME$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTNonVisualDrawingPropsImpl.NAME$8);
            }
            target.set(name);
        }
    }
    
    @Override
    public String getDescr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.DESCR$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTNonVisualDrawingPropsImpl.DESCR$10);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetDescr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.DESCR$10);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTNonVisualDrawingPropsImpl.DESCR$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDescr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.DESCR$10) != null;
        }
    }
    
    @Override
    public void setDescr(final String descr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.DESCR$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNonVisualDrawingPropsImpl.DESCR$10);
            }
            target.setStringValue(descr);
        }
    }
    
    @Override
    public void xsetDescr(final XmlString descr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.DESCR$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTNonVisualDrawingPropsImpl.DESCR$10);
            }
            target.set(descr);
        }
    }
    
    @Override
    public void unsetDescr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNonVisualDrawingPropsImpl.DESCR$10);
        }
    }
    
    @Override
    public boolean getHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.HIDDEN$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTNonVisualDrawingPropsImpl.HIDDEN$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.HIDDEN$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTNonVisualDrawingPropsImpl.HIDDEN$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.HIDDEN$12) != null;
        }
    }
    
    @Override
    public void setHidden(final boolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.HIDDEN$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNonVisualDrawingPropsImpl.HIDDEN$12);
            }
            target.setBooleanValue(hidden);
        }
    }
    
    @Override
    public void xsetHidden(final XmlBoolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.HIDDEN$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTNonVisualDrawingPropsImpl.HIDDEN$12);
            }
            target.set(hidden);
        }
    }
    
    @Override
    public void unsetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNonVisualDrawingPropsImpl.HIDDEN$12);
        }
    }
    
    @Override
    public String getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.TITLE$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTNonVisualDrawingPropsImpl.TITLE$14);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.TITLE$14);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTNonVisualDrawingPropsImpl.TITLE$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.TITLE$14) != null;
        }
    }
    
    @Override
    public void setTitle(final String title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.TITLE$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNonVisualDrawingPropsImpl.TITLE$14);
            }
            target.setStringValue(title);
        }
    }
    
    @Override
    public void xsetTitle(final XmlString title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTNonVisualDrawingPropsImpl.TITLE$14);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTNonVisualDrawingPropsImpl.TITLE$14);
            }
            target.set(title);
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNonVisualDrawingPropsImpl.TITLE$14);
        }
    }
    
    static {
        HLINKCLICK$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hlinkClick");
        HLINKHOVER$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "hlinkHover");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        ID$6 = new QName("", "id");
        NAME$8 = new QName("", "name");
        DESCR$10 = new QName("", "descr");
        HIDDEN$12 = new QName("", "hidden");
        TITLE$14 = new QName("", "title");
    }
}
