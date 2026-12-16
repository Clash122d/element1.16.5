// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSqref;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCfRule;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTConditionalFormatting;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTConditionalFormattingImpl extends XmlComplexContentImpl implements CTConditionalFormatting
{
    private static final long serialVersionUID = 1L;
    private static final QName CFRULE$0;
    private static final QName EXTLST$2;
    private static final QName PIVOT$4;
    private static final QName SQREF$6;
    
    public CTConditionalFormattingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCfRule> getCfRuleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CfRuleList extends AbstractList<CTCfRule>
            {
                @Override
                public CTCfRule get(final int i) {
                    return CTConditionalFormattingImpl.this.getCfRuleArray(i);
                }
                
                @Override
                public CTCfRule set(final int i, final CTCfRule o) {
                    final CTCfRule old = CTConditionalFormattingImpl.this.getCfRuleArray(i);
                    CTConditionalFormattingImpl.this.setCfRuleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCfRule o) {
                    CTConditionalFormattingImpl.this.insertNewCfRule(i).set(o);
                }
                
                @Override
                public CTCfRule remove(final int i) {
                    final CTCfRule old = CTConditionalFormattingImpl.this.getCfRuleArray(i);
                    CTConditionalFormattingImpl.this.removeCfRule(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTConditionalFormattingImpl.this.sizeOfCfRuleArray();
                }
            }
            return new CfRuleList();
        }
    }
    
    @Override
    public CTCfRule[] getCfRuleArray() {
        return this.getXmlObjectArray(CTConditionalFormattingImpl.CFRULE$0, new CTCfRule[0]);
    }
    
    @Override
    public CTCfRule getCfRuleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfRule target = null;
            target = (CTCfRule)this.get_store().find_element_user(CTConditionalFormattingImpl.CFRULE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCfRuleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTConditionalFormattingImpl.CFRULE$0);
        }
    }
    
    @Override
    public void setCfRuleArray(final CTCfRule[] cfRuleArray) {
        this.check_orphaned();
        this.arraySetterHelper(cfRuleArray, CTConditionalFormattingImpl.CFRULE$0);
    }
    
    @Override
    public void setCfRuleArray(final int i, final CTCfRule cfRule) {
        this.generatedSetterHelperImpl(cfRule, CTConditionalFormattingImpl.CFRULE$0, i, (short)2);
    }
    
    @Override
    public CTCfRule insertNewCfRule(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfRule target = null;
            target = (CTCfRule)this.get_store().insert_element_user(CTConditionalFormattingImpl.CFRULE$0, i);
            return target;
        }
    }
    
    @Override
    public CTCfRule addNewCfRule() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCfRule target = null;
            target = (CTCfRule)this.get_store().add_element_user(CTConditionalFormattingImpl.CFRULE$0);
            return target;
        }
    }
    
    @Override
    public void removeCfRule(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTConditionalFormattingImpl.CFRULE$0, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTConditionalFormattingImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTConditionalFormattingImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTConditionalFormattingImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTConditionalFormattingImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTConditionalFormattingImpl.EXTLST$2, 0);
        }
    }
    
    @Override
    public boolean getPivot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConditionalFormattingImpl.PIVOT$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTConditionalFormattingImpl.PIVOT$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPivot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTConditionalFormattingImpl.PIVOT$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTConditionalFormattingImpl.PIVOT$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPivot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTConditionalFormattingImpl.PIVOT$4) != null;
        }
    }
    
    @Override
    public void setPivot(final boolean pivot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConditionalFormattingImpl.PIVOT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTConditionalFormattingImpl.PIVOT$4);
            }
            target.setBooleanValue(pivot);
        }
    }
    
    @Override
    public void xsetPivot(final XmlBoolean pivot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTConditionalFormattingImpl.PIVOT$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTConditionalFormattingImpl.PIVOT$4);
            }
            target.set(pivot);
        }
    }
    
    @Override
    public void unsetPivot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTConditionalFormattingImpl.PIVOT$4);
        }
    }
    
    @Override
    public List getSqref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConditionalFormattingImpl.SQREF$6);
            if (target == null) {
                return null;
            }
            return target.getListValue();
        }
    }
    
    @Override
    public STSqref xgetSqref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSqref target = null;
            target = (STSqref)this.get_store().find_attribute_user(CTConditionalFormattingImpl.SQREF$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetSqref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTConditionalFormattingImpl.SQREF$6) != null;
        }
    }
    
    @Override
    public void setSqref(final List sqref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTConditionalFormattingImpl.SQREF$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTConditionalFormattingImpl.SQREF$6);
            }
            target.setListValue(sqref);
        }
    }
    
    @Override
    public void xsetSqref(final STSqref sqref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSqref target = null;
            target = (STSqref)this.get_store().find_attribute_user(CTConditionalFormattingImpl.SQREF$6);
            if (target == null) {
                target = (STSqref)this.get_store().add_attribute_user(CTConditionalFormattingImpl.SQREF$6);
            }
            target.set(sqref);
        }
    }
    
    @Override
    public void unsetSqref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTConditionalFormattingImpl.SQREF$6);
        }
    }
    
    static {
        CFRULE$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cfRule");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        PIVOT$4 = new QName("", "pivot");
        SQREF$6 = new QName("", "sqref");
    }
}
