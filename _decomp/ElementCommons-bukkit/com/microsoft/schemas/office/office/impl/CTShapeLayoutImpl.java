// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.office.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.vml.STExt;
import com.microsoft.schemas.office.office.CTRules;
import com.microsoft.schemas.office.office.CTRegroupTable;
import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.office.CTIdMap;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.office.CTShapeLayout;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTShapeLayoutImpl extends XmlComplexContentImpl implements CTShapeLayout
{
    private static final long serialVersionUID = 1L;
    private static final QName IDMAP$0;
    private static final QName REGROUPTABLE$2;
    private static final QName RULES$4;
    private static final QName EXT$6;
    
    public CTShapeLayoutImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTIdMap getIdmap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIdMap target = null;
            target = (CTIdMap)this.get_store().find_element_user(CTShapeLayoutImpl.IDMAP$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIdmap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapeLayoutImpl.IDMAP$0) != 0;
        }
    }
    
    @Override
    public void setIdmap(final CTIdMap idmap) {
        this.generatedSetterHelperImpl(idmap, CTShapeLayoutImpl.IDMAP$0, 0, (short)1);
    }
    
    @Override
    public CTIdMap addNewIdmap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIdMap target = null;
            target = (CTIdMap)this.get_store().add_element_user(CTShapeLayoutImpl.IDMAP$0);
            return target;
        }
    }
    
    @Override
    public void unsetIdmap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeLayoutImpl.IDMAP$0, 0);
        }
    }
    
    @Override
    public CTRegroupTable getRegrouptable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRegroupTable target = null;
            target = (CTRegroupTable)this.get_store().find_element_user(CTShapeLayoutImpl.REGROUPTABLE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRegrouptable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapeLayoutImpl.REGROUPTABLE$2) != 0;
        }
    }
    
    @Override
    public void setRegrouptable(final CTRegroupTable regrouptable) {
        this.generatedSetterHelperImpl((XmlObject)regrouptable, CTShapeLayoutImpl.REGROUPTABLE$2, 0, (short)1);
    }
    
    @Override
    public CTRegroupTable addNewRegrouptable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRegroupTable target = null;
            target = (CTRegroupTable)this.get_store().add_element_user(CTShapeLayoutImpl.REGROUPTABLE$2);
            return target;
        }
    }
    
    @Override
    public void unsetRegrouptable() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeLayoutImpl.REGROUPTABLE$2, 0);
        }
    }
    
    @Override
    public CTRules getRules() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRules target = null;
            target = (CTRules)this.get_store().find_element_user(CTShapeLayoutImpl.RULES$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRules() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapeLayoutImpl.RULES$4) != 0;
        }
    }
    
    @Override
    public void setRules(final CTRules rules) {
        this.generatedSetterHelperImpl((XmlObject)rules, CTShapeLayoutImpl.RULES$4, 0, (short)1);
    }
    
    @Override
    public CTRules addNewRules() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRules target = null;
            target = (CTRules)this.get_store().add_element_user(CTShapeLayoutImpl.RULES$4);
            return target;
        }
    }
    
    @Override
    public void unsetRules() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeLayoutImpl.RULES$4, 0);
        }
    }
    
    @Override
    public STExt.Enum getExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeLayoutImpl.EXT$6);
            if (target == null) {
                return null;
            }
            return (STExt.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STExt xgetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STExt target = null;
            target = (STExt)this.get_store().find_attribute_user(CTShapeLayoutImpl.EXT$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeLayoutImpl.EXT$6) != null;
        }
    }
    
    @Override
    public void setExt(final STExt.Enum ext) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeLayoutImpl.EXT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeLayoutImpl.EXT$6);
            }
            target.setEnumValue(ext);
        }
    }
    
    @Override
    public void xsetExt(final STExt ext) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STExt target = null;
            target = (STExt)this.get_store().find_attribute_user(CTShapeLayoutImpl.EXT$6);
            if (target == null) {
                target = (STExt)this.get_store().add_attribute_user(CTShapeLayoutImpl.EXT$6);
            }
            target.set(ext);
        }
    }
    
    @Override
    public void unsetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeLayoutImpl.EXT$6);
        }
    }
    
    static {
        IDMAP$0 = new QName("urn:schemas-microsoft-com:office:office", "idmap");
        REGROUPTABLE$2 = new QName("urn:schemas-microsoft-com:office:office", "regrouptable");
        RULES$4 = new QName("urn:schemas-microsoft-com:office:office", "rules");
        EXT$6 = new QName("urn:schemas-microsoft-com:vml", "ext");
    }
}
