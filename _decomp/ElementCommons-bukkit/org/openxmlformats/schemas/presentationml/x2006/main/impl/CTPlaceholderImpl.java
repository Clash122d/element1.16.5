// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.presentationml.x2006.main.STPlaceholderSize;
import org.openxmlformats.schemas.presentationml.x2006.main.STDirection;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.STPlaceholderType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPlaceholder;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPlaceholderImpl extends XmlComplexContentImpl implements CTPlaceholder
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName TYPE$2;
    private static final QName ORIENT$4;
    private static final QName SZ$6;
    private static final QName IDX$8;
    private static final QName HASCUSTOMPROMPT$10;
    
    public CTPlaceholderImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTPlaceholderImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTPlaceholderImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTPlaceholderImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTPlaceholderImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPlaceholderImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public STPlaceholderType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPlaceholderImpl.TYPE$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPlaceholderImpl.TYPE$2);
            }
            if (target == null) {
                return null;
            }
            return (STPlaceholderType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPlaceholderType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPlaceholderType target = null;
            target = (STPlaceholderType)this.get_store().find_attribute_user(CTPlaceholderImpl.TYPE$2);
            if (target == null) {
                target = (STPlaceholderType)this.get_default_attribute_value(CTPlaceholderImpl.TYPE$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPlaceholderImpl.TYPE$2) != null;
        }
    }
    
    @Override
    public void setType(final STPlaceholderType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPlaceholderImpl.TYPE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPlaceholderImpl.TYPE$2);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STPlaceholderType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPlaceholderType target = null;
            target = (STPlaceholderType)this.get_store().find_attribute_user(CTPlaceholderImpl.TYPE$2);
            if (target == null) {
                target = (STPlaceholderType)this.get_store().add_attribute_user(CTPlaceholderImpl.TYPE$2);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPlaceholderImpl.TYPE$2);
        }
    }
    
    @Override
    public STDirection.Enum getOrient() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPlaceholderImpl.ORIENT$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPlaceholderImpl.ORIENT$4);
            }
            if (target == null) {
                return null;
            }
            return (STDirection.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STDirection xgetOrient() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDirection target = null;
            target = (STDirection)this.get_store().find_attribute_user(CTPlaceholderImpl.ORIENT$4);
            if (target == null) {
                target = (STDirection)this.get_default_attribute_value(CTPlaceholderImpl.ORIENT$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOrient() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPlaceholderImpl.ORIENT$4) != null;
        }
    }
    
    @Override
    public void setOrient(final STDirection.Enum orient) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPlaceholderImpl.ORIENT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPlaceholderImpl.ORIENT$4);
            }
            target.setEnumValue((StringEnumAbstractBase)orient);
        }
    }
    
    @Override
    public void xsetOrient(final STDirection orient) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDirection target = null;
            target = (STDirection)this.get_store().find_attribute_user(CTPlaceholderImpl.ORIENT$4);
            if (target == null) {
                target = (STDirection)this.get_store().add_attribute_user(CTPlaceholderImpl.ORIENT$4);
            }
            target.set((XmlObject)orient);
        }
    }
    
    @Override
    public void unsetOrient() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPlaceholderImpl.ORIENT$4);
        }
    }
    
    @Override
    public STPlaceholderSize.Enum getSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPlaceholderImpl.SZ$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPlaceholderImpl.SZ$6);
            }
            if (target == null) {
                return null;
            }
            return (STPlaceholderSize.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPlaceholderSize xgetSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPlaceholderSize target = null;
            target = (STPlaceholderSize)this.get_store().find_attribute_user(CTPlaceholderImpl.SZ$6);
            if (target == null) {
                target = (STPlaceholderSize)this.get_default_attribute_value(CTPlaceholderImpl.SZ$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPlaceholderImpl.SZ$6) != null;
        }
    }
    
    @Override
    public void setSz(final STPlaceholderSize.Enum sz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPlaceholderImpl.SZ$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPlaceholderImpl.SZ$6);
            }
            target.setEnumValue(sz);
        }
    }
    
    @Override
    public void xsetSz(final STPlaceholderSize sz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPlaceholderSize target = null;
            target = (STPlaceholderSize)this.get_store().find_attribute_user(CTPlaceholderImpl.SZ$6);
            if (target == null) {
                target = (STPlaceholderSize)this.get_store().add_attribute_user(CTPlaceholderImpl.SZ$6);
            }
            target.set(sz);
        }
    }
    
    @Override
    public void unsetSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPlaceholderImpl.SZ$6);
        }
    }
    
    @Override
    public long getIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPlaceholderImpl.IDX$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPlaceholderImpl.IDX$8);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPlaceholderImpl.IDX$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTPlaceholderImpl.IDX$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPlaceholderImpl.IDX$8) != null;
        }
    }
    
    @Override
    public void setIdx(final long idx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPlaceholderImpl.IDX$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPlaceholderImpl.IDX$8);
            }
            target.setLongValue(idx);
        }
    }
    
    @Override
    public void xsetIdx(final XmlUnsignedInt idx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPlaceholderImpl.IDX$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPlaceholderImpl.IDX$8);
            }
            target.set(idx);
        }
    }
    
    @Override
    public void unsetIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPlaceholderImpl.IDX$8);
        }
    }
    
    @Override
    public boolean getHasCustomPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPlaceholderImpl.HASCUSTOMPROMPT$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPlaceholderImpl.HASCUSTOMPROMPT$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHasCustomPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPlaceholderImpl.HASCUSTOMPROMPT$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPlaceholderImpl.HASCUSTOMPROMPT$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHasCustomPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPlaceholderImpl.HASCUSTOMPROMPT$10) != null;
        }
    }
    
    @Override
    public void setHasCustomPrompt(final boolean hasCustomPrompt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPlaceholderImpl.HASCUSTOMPROMPT$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPlaceholderImpl.HASCUSTOMPROMPT$10);
            }
            target.setBooleanValue(hasCustomPrompt);
        }
    }
    
    @Override
    public void xsetHasCustomPrompt(final XmlBoolean hasCustomPrompt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPlaceholderImpl.HASCUSTOMPROMPT$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPlaceholderImpl.HASCUSTOMPROMPT$10);
            }
            target.set(hasCustomPrompt);
        }
    }
    
    @Override
    public void unsetHasCustomPrompt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPlaceholderImpl.HASCUSTOMPROMPT$10);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        TYPE$2 = new QName("", "type");
        ORIENT$4 = new QName("", "orient");
        SZ$6 = new QName("", "sz");
        IDX$8 = new QName("", "idx");
        HASCUSTOMPROMPT$10 = new QName("", "hasCustomPrompt");
    }
}
