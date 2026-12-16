// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedByte;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellSpans;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCell;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRow;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRowImpl extends XmlComplexContentImpl implements CTRow
{
    private static final long serialVersionUID = 1L;
    private static final QName C$0;
    private static final QName EXTLST$2;
    private static final QName R$4;
    private static final QName SPANS$6;
    private static final QName S$8;
    private static final QName CUSTOMFORMAT$10;
    private static final QName HT$12;
    private static final QName HIDDEN$14;
    private static final QName CUSTOMHEIGHT$16;
    private static final QName OUTLINELEVEL$18;
    private static final QName COLLAPSED$20;
    private static final QName THICKTOP$22;
    private static final QName THICKBOT$24;
    private static final QName PH$26;
    
    public CTRowImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCell> getCList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CList extends AbstractList<CTCell>
            {
                @Override
                public CTCell get(final int i) {
                    return CTRowImpl.this.getCArray(i);
                }
                
                @Override
                public CTCell set(final int i, final CTCell o) {
                    final CTCell old = CTRowImpl.this.getCArray(i);
                    CTRowImpl.this.setCArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCell o) {
                    CTRowImpl.this.insertNewC(i).set(o);
                }
                
                @Override
                public CTCell remove(final int i) {
                    final CTCell old = CTRowImpl.this.getCArray(i);
                    CTRowImpl.this.removeC(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRowImpl.this.sizeOfCArray();
                }
            }
            return new CList();
        }
    }
    
    @Override
    public CTCell[] getCArray() {
        return this.getXmlObjectArray(CTRowImpl.C$0, new CTCell[0]);
    }
    
    @Override
    public CTCell getCArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCell target = null;
            target = (CTCell)this.get_store().find_element_user(CTRowImpl.C$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRowImpl.C$0);
        }
    }
    
    @Override
    public void setCArray(final CTCell[] cArray) {
        this.check_orphaned();
        this.arraySetterHelper(cArray, CTRowImpl.C$0);
    }
    
    @Override
    public void setCArray(final int i, final CTCell c) {
        this.generatedSetterHelperImpl(c, CTRowImpl.C$0, i, (short)2);
    }
    
    @Override
    public CTCell insertNewC(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCell target = null;
            target = (CTCell)this.get_store().insert_element_user(CTRowImpl.C$0, i);
            return target;
        }
    }
    
    @Override
    public CTCell addNewC() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCell target = null;
            target = (CTCell)this.get_store().add_element_user(CTRowImpl.C$0);
            return target;
        }
    }
    
    @Override
    public void removeC(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRowImpl.C$0, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTRowImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTRowImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTRowImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTRowImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRowImpl.EXTLST$2, 0);
        }
    }
    
    @Override
    public long getR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.R$4);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTRowImpl.R$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.R$4) != null;
        }
    }
    
    @Override
    public void setR(final long r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.R$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.R$4);
            }
            target.setLongValue(r);
        }
    }
    
    @Override
    public void xsetR(final XmlUnsignedInt r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTRowImpl.R$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTRowImpl.R$4);
            }
            target.set(r);
        }
    }
    
    @Override
    public void unsetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.R$4);
        }
    }
    
    @Override
    public List getSpans() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.SPANS$6);
            if (target == null) {
                return null;
            }
            return target.getListValue();
        }
    }
    
    @Override
    public STCellSpans xgetSpans() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellSpans target = null;
            target = (STCellSpans)this.get_store().find_attribute_user(CTRowImpl.SPANS$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpans() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.SPANS$6) != null;
        }
    }
    
    @Override
    public void setSpans(final List spans) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.SPANS$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.SPANS$6);
            }
            target.setListValue(spans);
        }
    }
    
    @Override
    public void xsetSpans(final STCellSpans spans) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellSpans target = null;
            target = (STCellSpans)this.get_store().find_attribute_user(CTRowImpl.SPANS$6);
            if (target == null) {
                target = (STCellSpans)this.get_store().add_attribute_user(CTRowImpl.SPANS$6);
            }
            target.set((XmlObject)spans);
        }
    }
    
    @Override
    public void unsetSpans() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.SPANS$6);
        }
    }
    
    @Override
    public long getS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.S$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRowImpl.S$8);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTRowImpl.S$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTRowImpl.S$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.S$8) != null;
        }
    }
    
    @Override
    public void setS(final long s) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.S$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.S$8);
            }
            target.setLongValue(s);
        }
    }
    
    @Override
    public void xsetS(final XmlUnsignedInt s) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTRowImpl.S$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTRowImpl.S$8);
            }
            target.set(s);
        }
    }
    
    @Override
    public void unsetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.S$8);
        }
    }
    
    @Override
    public boolean getCustomFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.CUSTOMFORMAT$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRowImpl.CUSTOMFORMAT$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCustomFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.CUSTOMFORMAT$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTRowImpl.CUSTOMFORMAT$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.CUSTOMFORMAT$10) != null;
        }
    }
    
    @Override
    public void setCustomFormat(final boolean customFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.CUSTOMFORMAT$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.CUSTOMFORMAT$10);
            }
            target.setBooleanValue(customFormat);
        }
    }
    
    @Override
    public void xsetCustomFormat(final XmlBoolean customFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.CUSTOMFORMAT$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTRowImpl.CUSTOMFORMAT$10);
            }
            target.set(customFormat);
        }
    }
    
    @Override
    public void unsetCustomFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.CUSTOMFORMAT$10);
        }
    }
    
    @Override
    public double getHt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.HT$12);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetHt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTRowImpl.HT$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetHt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.HT$12) != null;
        }
    }
    
    @Override
    public void setHt(final double ht) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.HT$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.HT$12);
            }
            target.setDoubleValue(ht);
        }
    }
    
    @Override
    public void xsetHt(final XmlDouble ht) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTRowImpl.HT$12);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTRowImpl.HT$12);
            }
            target.set(ht);
        }
    }
    
    @Override
    public void unsetHt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.HT$12);
        }
    }
    
    @Override
    public boolean getHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.HIDDEN$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRowImpl.HIDDEN$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.HIDDEN$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTRowImpl.HIDDEN$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.HIDDEN$14) != null;
        }
    }
    
    @Override
    public void setHidden(final boolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.HIDDEN$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.HIDDEN$14);
            }
            target.setBooleanValue(hidden);
        }
    }
    
    @Override
    public void xsetHidden(final XmlBoolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.HIDDEN$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTRowImpl.HIDDEN$14);
            }
            target.set(hidden);
        }
    }
    
    @Override
    public void unsetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.HIDDEN$14);
        }
    }
    
    @Override
    public boolean getCustomHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.CUSTOMHEIGHT$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRowImpl.CUSTOMHEIGHT$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCustomHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.CUSTOMHEIGHT$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTRowImpl.CUSTOMHEIGHT$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.CUSTOMHEIGHT$16) != null;
        }
    }
    
    @Override
    public void setCustomHeight(final boolean customHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.CUSTOMHEIGHT$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.CUSTOMHEIGHT$16);
            }
            target.setBooleanValue(customHeight);
        }
    }
    
    @Override
    public void xsetCustomHeight(final XmlBoolean customHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.CUSTOMHEIGHT$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTRowImpl.CUSTOMHEIGHT$16);
            }
            target.set(customHeight);
        }
    }
    
    @Override
    public void unsetCustomHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.CUSTOMHEIGHT$16);
        }
    }
    
    @Override
    public short getOutlineLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.OUTLINELEVEL$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRowImpl.OUTLINELEVEL$18);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetOutlineLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTRowImpl.OUTLINELEVEL$18);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_default_attribute_value(CTRowImpl.OUTLINELEVEL$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOutlineLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.OUTLINELEVEL$18) != null;
        }
    }
    
    @Override
    public void setOutlineLevel(final short outlineLevel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.OUTLINELEVEL$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.OUTLINELEVEL$18);
            }
            target.setShortValue(outlineLevel);
        }
    }
    
    @Override
    public void xsetOutlineLevel(final XmlUnsignedByte outlineLevel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTRowImpl.OUTLINELEVEL$18);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_attribute_user(CTRowImpl.OUTLINELEVEL$18);
            }
            target.set(outlineLevel);
        }
    }
    
    @Override
    public void unsetOutlineLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.OUTLINELEVEL$18);
        }
    }
    
    @Override
    public boolean getCollapsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.COLLAPSED$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRowImpl.COLLAPSED$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCollapsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.COLLAPSED$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTRowImpl.COLLAPSED$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCollapsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.COLLAPSED$20) != null;
        }
    }
    
    @Override
    public void setCollapsed(final boolean collapsed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.COLLAPSED$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.COLLAPSED$20);
            }
            target.setBooleanValue(collapsed);
        }
    }
    
    @Override
    public void xsetCollapsed(final XmlBoolean collapsed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.COLLAPSED$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTRowImpl.COLLAPSED$20);
            }
            target.set(collapsed);
        }
    }
    
    @Override
    public void unsetCollapsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.COLLAPSED$20);
        }
    }
    
    @Override
    public boolean getThickTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.THICKTOP$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRowImpl.THICKTOP$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetThickTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.THICKTOP$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTRowImpl.THICKTOP$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetThickTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.THICKTOP$22) != null;
        }
    }
    
    @Override
    public void setThickTop(final boolean thickTop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.THICKTOP$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.THICKTOP$22);
            }
            target.setBooleanValue(thickTop);
        }
    }
    
    @Override
    public void xsetThickTop(final XmlBoolean thickTop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.THICKTOP$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTRowImpl.THICKTOP$22);
            }
            target.set(thickTop);
        }
    }
    
    @Override
    public void unsetThickTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.THICKTOP$22);
        }
    }
    
    @Override
    public boolean getThickBot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.THICKBOT$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRowImpl.THICKBOT$24);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetThickBot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.THICKBOT$24);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTRowImpl.THICKBOT$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetThickBot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.THICKBOT$24) != null;
        }
    }
    
    @Override
    public void setThickBot(final boolean thickBot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.THICKBOT$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.THICKBOT$24);
            }
            target.setBooleanValue(thickBot);
        }
    }
    
    @Override
    public void xsetThickBot(final XmlBoolean thickBot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.THICKBOT$24);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTRowImpl.THICKBOT$24);
            }
            target.set(thickBot);
        }
    }
    
    @Override
    public void unsetThickBot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.THICKBOT$24);
        }
    }
    
    @Override
    public boolean getPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.PH$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRowImpl.PH$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.PH$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTRowImpl.PH$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowImpl.PH$26) != null;
        }
    }
    
    @Override
    public void setPh(final boolean ph) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowImpl.PH$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowImpl.PH$26);
            }
            target.setBooleanValue(ph);
        }
    }
    
    @Override
    public void xsetPh(final XmlBoolean ph) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTRowImpl.PH$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTRowImpl.PH$26);
            }
            target.set(ph);
        }
    }
    
    @Override
    public void unsetPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowImpl.PH$26);
        }
    }
    
    static {
        C$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "c");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        R$4 = new QName("", "r");
        SPANS$6 = new QName("", "spans");
        S$8 = new QName("", "s");
        CUSTOMFORMAT$10 = new QName("", "customFormat");
        HT$12 = new QName("", "ht");
        HIDDEN$14 = new QName("", "hidden");
        CUSTOMHEIGHT$16 = new QName("", "customHeight");
        OUTLINELEVEL$18 = new QName("", "outlineLevel");
        COLLAPSED$20 = new QName("", "collapsed");
        THICKTOP$22 = new QName("", "thickTop");
        THICKBOT$24 = new QName("", "thickBot");
        PH$26 = new QName("", "ph");
    }
}
