// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.STName;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthor;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCommentAuthorImpl extends XmlComplexContentImpl implements CTCommentAuthor
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName ID$2;
    private static final QName NAME$4;
    private static final QName INITIALS$6;
    private static final QName LASTIDX$8;
    private static final QName CLRIDX$10;
    
    public CTCommentAuthorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTCommentAuthorImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTCommentAuthorImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTCommentAuthorImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTCommentAuthorImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommentAuthorImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public long getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentAuthorImpl.ID$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCommentAuthorImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public void setId(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentAuthorImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentAuthorImpl.ID$2);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCommentAuthorImpl.ID$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCommentAuthorImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentAuthorImpl.NAME$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STName xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STName target = null;
            target = (STName)this.get_store().find_attribute_user(CTCommentAuthorImpl.NAME$4);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentAuthorImpl.NAME$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentAuthorImpl.NAME$4);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STName name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STName target = null;
            target = (STName)this.get_store().find_attribute_user(CTCommentAuthorImpl.NAME$4);
            if (target == null) {
                target = (STName)this.get_store().add_attribute_user(CTCommentAuthorImpl.NAME$4);
            }
            target.set(name);
        }
    }
    
    @Override
    public String getInitials() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentAuthorImpl.INITIALS$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STName xgetInitials() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STName target = null;
            target = (STName)this.get_store().find_attribute_user(CTCommentAuthorImpl.INITIALS$6);
            return target;
        }
    }
    
    @Override
    public void setInitials(final String initials) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentAuthorImpl.INITIALS$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentAuthorImpl.INITIALS$6);
            }
            target.setStringValue(initials);
        }
    }
    
    @Override
    public void xsetInitials(final STName initials) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STName target = null;
            target = (STName)this.get_store().find_attribute_user(CTCommentAuthorImpl.INITIALS$6);
            if (target == null) {
                target = (STName)this.get_store().add_attribute_user(CTCommentAuthorImpl.INITIALS$6);
            }
            target.set(initials);
        }
    }
    
    @Override
    public long getLastIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentAuthorImpl.LASTIDX$8);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetLastIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCommentAuthorImpl.LASTIDX$8);
            return target;
        }
    }
    
    @Override
    public void setLastIdx(final long lastIdx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentAuthorImpl.LASTIDX$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentAuthorImpl.LASTIDX$8);
            }
            target.setLongValue(lastIdx);
        }
    }
    
    @Override
    public void xsetLastIdx(final XmlUnsignedInt lastIdx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCommentAuthorImpl.LASTIDX$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCommentAuthorImpl.LASTIDX$8);
            }
            target.set(lastIdx);
        }
    }
    
    @Override
    public long getClrIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentAuthorImpl.CLRIDX$10);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetClrIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCommentAuthorImpl.CLRIDX$10);
            return target;
        }
    }
    
    @Override
    public void setClrIdx(final long clrIdx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCommentAuthorImpl.CLRIDX$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCommentAuthorImpl.CLRIDX$10);
            }
            target.setLongValue(clrIdx);
        }
    }
    
    @Override
    public void xsetClrIdx(final XmlUnsignedInt clrIdx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCommentAuthorImpl.CLRIDX$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCommentAuthorImpl.CLRIDX$10);
            }
            target.set(clrIdx);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        ID$2 = new QName("", "id");
        NAME$4 = new QName("", "name");
        INITIALS$6 = new QName("", "initials");
        LASTIDX$8 = new QName("", "lastIdx");
        CLRIDX$10 = new QName("", "clrIdx");
    }
}
