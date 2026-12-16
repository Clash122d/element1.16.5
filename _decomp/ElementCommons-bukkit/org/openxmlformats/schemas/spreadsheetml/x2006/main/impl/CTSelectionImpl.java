// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSqref;
import java.util.List;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellRef;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPane;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSelection;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSelectionImpl extends XmlComplexContentImpl implements CTSelection
{
    private static final long serialVersionUID = 1L;
    private static final QName PANE$0;
    private static final QName ACTIVECELL$2;
    private static final QName ACTIVECELLID$4;
    private static final QName SQREF$6;
    
    public CTSelectionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STPane.Enum getPane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSelectionImpl.PANE$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSelectionImpl.PANE$0);
            }
            if (target == null) {
                return null;
            }
            return (STPane.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPane xgetPane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPane target = null;
            target = (STPane)this.get_store().find_attribute_user(CTSelectionImpl.PANE$0);
            if (target == null) {
                target = (STPane)this.get_default_attribute_value(CTSelectionImpl.PANE$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSelectionImpl.PANE$0) != null;
        }
    }
    
    @Override
    public void setPane(final STPane.Enum pane) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSelectionImpl.PANE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSelectionImpl.PANE$0);
            }
            target.setEnumValue(pane);
        }
    }
    
    @Override
    public void xsetPane(final STPane pane) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPane target = null;
            target = (STPane)this.get_store().find_attribute_user(CTSelectionImpl.PANE$0);
            if (target == null) {
                target = (STPane)this.get_store().add_attribute_user(CTSelectionImpl.PANE$0);
            }
            target.set(pane);
        }
    }
    
    @Override
    public void unsetPane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSelectionImpl.PANE$0);
        }
    }
    
    @Override
    public String getActiveCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSelectionImpl.ACTIVECELL$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STCellRef xgetActiveCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTSelectionImpl.ACTIVECELL$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetActiveCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSelectionImpl.ACTIVECELL$2) != null;
        }
    }
    
    @Override
    public void setActiveCell(final String activeCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSelectionImpl.ACTIVECELL$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSelectionImpl.ACTIVECELL$2);
            }
            target.setStringValue(activeCell);
        }
    }
    
    @Override
    public void xsetActiveCell(final STCellRef activeCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTSelectionImpl.ACTIVECELL$2);
            if (target == null) {
                target = (STCellRef)this.get_store().add_attribute_user(CTSelectionImpl.ACTIVECELL$2);
            }
            target.set(activeCell);
        }
    }
    
    @Override
    public void unsetActiveCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSelectionImpl.ACTIVECELL$2);
        }
    }
    
    @Override
    public long getActiveCellId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSelectionImpl.ACTIVECELLID$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSelectionImpl.ACTIVECELLID$4);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetActiveCellId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSelectionImpl.ACTIVECELLID$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTSelectionImpl.ACTIVECELLID$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetActiveCellId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSelectionImpl.ACTIVECELLID$4) != null;
        }
    }
    
    @Override
    public void setActiveCellId(final long activeCellId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSelectionImpl.ACTIVECELLID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSelectionImpl.ACTIVECELLID$4);
            }
            target.setLongValue(activeCellId);
        }
    }
    
    @Override
    public void xsetActiveCellId(final XmlUnsignedInt activeCellId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSelectionImpl.ACTIVECELLID$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSelectionImpl.ACTIVECELLID$4);
            }
            target.set(activeCellId);
        }
    }
    
    @Override
    public void unsetActiveCellId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSelectionImpl.ACTIVECELLID$4);
        }
    }
    
    @Override
    public List getSqref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSelectionImpl.SQREF$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSelectionImpl.SQREF$6);
            }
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
            target = (STSqref)this.get_store().find_attribute_user(CTSelectionImpl.SQREF$6);
            if (target == null) {
                target = (STSqref)this.get_default_attribute_value(CTSelectionImpl.SQREF$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSqref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSelectionImpl.SQREF$6) != null;
        }
    }
    
    @Override
    public void setSqref(final List sqref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSelectionImpl.SQREF$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSelectionImpl.SQREF$6);
            }
            target.setListValue(sqref);
        }
    }
    
    @Override
    public void xsetSqref(final STSqref sqref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSqref target = null;
            target = (STSqref)this.get_store().find_attribute_user(CTSelectionImpl.SQREF$6);
            if (target == null) {
                target = (STSqref)this.get_store().add_attribute_user(CTSelectionImpl.SQREF$6);
            }
            target.set(sqref);
        }
    }
    
    @Override
    public void unsetSqref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSelectionImpl.SQREF$6);
        }
    }
    
    static {
        PANE$0 = new QName("", "pane");
        ACTIVECELL$2 = new QName("", "activeCell");
        ACTIVECELLID$4 = new QName("", "activeCellId");
        SQREF$6 = new QName("", "sqref");
    }
}
