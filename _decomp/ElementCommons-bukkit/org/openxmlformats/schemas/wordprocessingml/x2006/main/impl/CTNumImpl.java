// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import org.apache.xmlbeans.SimpleValue;
import java.math.BigInteger;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNumLvl;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNum;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumImpl extends XmlComplexContentImpl implements CTNum
{
    private static final long serialVersionUID = 1L;
    private static final QName ABSTRACTNUMID$0;
    private static final QName LVLOVERRIDE$2;
    private static final QName NUMID$4;
    
    public CTNumImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTDecimalNumber getAbstractNumId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTNumImpl.ABSTRACTNUMID$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAbstractNumId(final CTDecimalNumber abstractNumId) {
        this.generatedSetterHelperImpl(abstractNumId, CTNumImpl.ABSTRACTNUMID$0, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewAbstractNumId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTNumImpl.ABSTRACTNUMID$0);
            return target;
        }
    }
    
    @Override
    public List<CTNumLvl> getLvlOverrideList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LvlOverrideList extends AbstractList<CTNumLvl>
            {
                @Override
                public CTNumLvl get(final int i) {
                    return CTNumImpl.this.getLvlOverrideArray(i);
                }
                
                @Override
                public CTNumLvl set(final int i, final CTNumLvl o) {
                    final CTNumLvl old = CTNumImpl.this.getLvlOverrideArray(i);
                    CTNumImpl.this.setLvlOverrideArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTNumLvl o) {
                    CTNumImpl.this.insertNewLvlOverride(i).set(o);
                }
                
                @Override
                public CTNumLvl remove(final int i) {
                    final CTNumLvl old = CTNumImpl.this.getLvlOverrideArray(i);
                    CTNumImpl.this.removeLvlOverride(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTNumImpl.this.sizeOfLvlOverrideArray();
                }
            }
            return new LvlOverrideList();
        }
    }
    
    @Override
    public CTNumLvl[] getLvlOverrideArray() {
        return this.getXmlObjectArray(CTNumImpl.LVLOVERRIDE$2, new CTNumLvl[0]);
    }
    
    @Override
    public CTNumLvl getLvlOverrideArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumLvl target = null;
            target = (CTNumLvl)this.get_store().find_element_user(CTNumImpl.LVLOVERRIDE$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLvlOverrideArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumImpl.LVLOVERRIDE$2);
        }
    }
    
    @Override
    public void setLvlOverrideArray(final CTNumLvl[] lvlOverrideArray) {
        this.check_orphaned();
        this.arraySetterHelper(lvlOverrideArray, CTNumImpl.LVLOVERRIDE$2);
    }
    
    @Override
    public void setLvlOverrideArray(final int i, final CTNumLvl lvlOverride) {
        this.generatedSetterHelperImpl(lvlOverride, CTNumImpl.LVLOVERRIDE$2, i, (short)2);
    }
    
    @Override
    public CTNumLvl insertNewLvlOverride(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumLvl target = null;
            target = (CTNumLvl)this.get_store().insert_element_user(CTNumImpl.LVLOVERRIDE$2, i);
            return target;
        }
    }
    
    @Override
    public CTNumLvl addNewLvlOverride() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumLvl target = null;
            target = (CTNumLvl)this.get_store().add_element_user(CTNumImpl.LVLOVERRIDE$2);
            return target;
        }
    }
    
    @Override
    public void removeLvlOverride(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumImpl.LVLOVERRIDE$2, i);
        }
    }
    
    @Override
    public BigInteger getNumId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumImpl.NUMID$4);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetNumId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTNumImpl.NUMID$4);
            return target;
        }
    }
    
    @Override
    public void setNumId(final BigInteger numId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumImpl.NUMID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumImpl.NUMID$4);
            }
            target.setBigIntegerValue(numId);
        }
    }
    
    @Override
    public void xsetNumId(final STDecimalNumber numId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTNumImpl.NUMID$4);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTNumImpl.NUMID$4);
            }
            target.set(numId);
        }
    }
    
    static {
        ABSTRACTNUMID$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "abstractNumId");
        LVLOVERRIDE$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lvlOverride");
        NUMID$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numId");
    }
}
