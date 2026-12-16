// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import org.apache.xmlbeans.SimpleValue;
import java.math.BigInteger;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLvl;
import java.util.List;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTMultiLevelType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLongHexNumber;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAbstractNum;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAbstractNumImpl extends XmlComplexContentImpl implements CTAbstractNum
{
    private static final long serialVersionUID = 1L;
    private static final QName NSID$0;
    private static final QName MULTILEVELTYPE$2;
    private static final QName TMPL$4;
    private static final QName NAME$6;
    private static final QName STYLELINK$8;
    private static final QName NUMSTYLELINK$10;
    private static final QName LVL$12;
    private static final QName ABSTRACTNUMID$14;
    
    public CTAbstractNumImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTLongHexNumber getNsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLongHexNumber target = null;
            target = (CTLongHexNumber)this.get_store().find_element_user(CTAbstractNumImpl.NSID$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbstractNumImpl.NSID$0) != 0;
        }
    }
    
    @Override
    public void setNsid(final CTLongHexNumber nsid) {
        this.generatedSetterHelperImpl((XmlObject)nsid, CTAbstractNumImpl.NSID$0, 0, (short)1);
    }
    
    @Override
    public CTLongHexNumber addNewNsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLongHexNumber target = null;
            target = (CTLongHexNumber)this.get_store().add_element_user(CTAbstractNumImpl.NSID$0);
            return target;
        }
    }
    
    @Override
    public void unsetNsid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbstractNumImpl.NSID$0, 0);
        }
    }
    
    @Override
    public CTMultiLevelType getMultiLevelType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMultiLevelType target = null;
            target = (CTMultiLevelType)this.get_store().find_element_user(CTAbstractNumImpl.MULTILEVELTYPE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMultiLevelType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbstractNumImpl.MULTILEVELTYPE$2) != 0;
        }
    }
    
    @Override
    public void setMultiLevelType(final CTMultiLevelType multiLevelType) {
        this.generatedSetterHelperImpl((XmlObject)multiLevelType, CTAbstractNumImpl.MULTILEVELTYPE$2, 0, (short)1);
    }
    
    @Override
    public CTMultiLevelType addNewMultiLevelType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMultiLevelType target = null;
            target = (CTMultiLevelType)this.get_store().add_element_user(CTAbstractNumImpl.MULTILEVELTYPE$2);
            return target;
        }
    }
    
    @Override
    public void unsetMultiLevelType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbstractNumImpl.MULTILEVELTYPE$2, 0);
        }
    }
    
    @Override
    public CTLongHexNumber getTmpl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLongHexNumber target = null;
            target = (CTLongHexNumber)this.get_store().find_element_user(CTAbstractNumImpl.TMPL$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTmpl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbstractNumImpl.TMPL$4) != 0;
        }
    }
    
    @Override
    public void setTmpl(final CTLongHexNumber tmpl) {
        this.generatedSetterHelperImpl((XmlObject)tmpl, CTAbstractNumImpl.TMPL$4, 0, (short)1);
    }
    
    @Override
    public CTLongHexNumber addNewTmpl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLongHexNumber target = null;
            target = (CTLongHexNumber)this.get_store().add_element_user(CTAbstractNumImpl.TMPL$4);
            return target;
        }
    }
    
    @Override
    public void unsetTmpl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbstractNumImpl.TMPL$4, 0);
        }
    }
    
    @Override
    public CTString getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTAbstractNumImpl.NAME$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbstractNumImpl.NAME$6) != 0;
        }
    }
    
    @Override
    public void setName(final CTString name) {
        this.generatedSetterHelperImpl(name, CTAbstractNumImpl.NAME$6, 0, (short)1);
    }
    
    @Override
    public CTString addNewName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTAbstractNumImpl.NAME$6);
            return target;
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbstractNumImpl.NAME$6, 0);
        }
    }
    
    @Override
    public CTString getStyleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTAbstractNumImpl.STYLELINK$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStyleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbstractNumImpl.STYLELINK$8) != 0;
        }
    }
    
    @Override
    public void setStyleLink(final CTString styleLink) {
        this.generatedSetterHelperImpl(styleLink, CTAbstractNumImpl.STYLELINK$8, 0, (short)1);
    }
    
    @Override
    public CTString addNewStyleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTAbstractNumImpl.STYLELINK$8);
            return target;
        }
    }
    
    @Override
    public void unsetStyleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbstractNumImpl.STYLELINK$8, 0);
        }
    }
    
    @Override
    public CTString getNumStyleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTAbstractNumImpl.NUMSTYLELINK$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumStyleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbstractNumImpl.NUMSTYLELINK$10) != 0;
        }
    }
    
    @Override
    public void setNumStyleLink(final CTString numStyleLink) {
        this.generatedSetterHelperImpl(numStyleLink, CTAbstractNumImpl.NUMSTYLELINK$10, 0, (short)1);
    }
    
    @Override
    public CTString addNewNumStyleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTAbstractNumImpl.NUMSTYLELINK$10);
            return target;
        }
    }
    
    @Override
    public void unsetNumStyleLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbstractNumImpl.NUMSTYLELINK$10, 0);
        }
    }
    
    @Override
    public List<CTLvl> getLvlList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LvlList extends AbstractList<CTLvl>
            {
                @Override
                public CTLvl get(final int i) {
                    return CTAbstractNumImpl.this.getLvlArray(i);
                }
                
                @Override
                public CTLvl set(final int i, final CTLvl o) {
                    final CTLvl old = CTAbstractNumImpl.this.getLvlArray(i);
                    CTAbstractNumImpl.this.setLvlArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLvl o) {
                    CTAbstractNumImpl.this.insertNewLvl(i).set(o);
                }
                
                @Override
                public CTLvl remove(final int i) {
                    final CTLvl old = CTAbstractNumImpl.this.getLvlArray(i);
                    CTAbstractNumImpl.this.removeLvl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTAbstractNumImpl.this.sizeOfLvlArray();
                }
            }
            return new LvlList();
        }
    }
    
    @Override
    public CTLvl[] getLvlArray() {
        return this.getXmlObjectArray(CTAbstractNumImpl.LVL$12, new CTLvl[0]);
    }
    
    @Override
    public CTLvl getLvlArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLvl target = null;
            target = (CTLvl)this.get_store().find_element_user(CTAbstractNumImpl.LVL$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLvlArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbstractNumImpl.LVL$12);
        }
    }
    
    @Override
    public void setLvlArray(final CTLvl[] lvlArray) {
        this.check_orphaned();
        this.arraySetterHelper(lvlArray, CTAbstractNumImpl.LVL$12);
    }
    
    @Override
    public void setLvlArray(final int i, final CTLvl lvl) {
        this.generatedSetterHelperImpl(lvl, CTAbstractNumImpl.LVL$12, i, (short)2);
    }
    
    @Override
    public CTLvl insertNewLvl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLvl target = null;
            target = (CTLvl)this.get_store().insert_element_user(CTAbstractNumImpl.LVL$12, i);
            return target;
        }
    }
    
    @Override
    public CTLvl addNewLvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLvl target = null;
            target = (CTLvl)this.get_store().add_element_user(CTAbstractNumImpl.LVL$12);
            return target;
        }
    }
    
    @Override
    public void removeLvl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbstractNumImpl.LVL$12, i);
        }
    }
    
    @Override
    public BigInteger getAbstractNumId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAbstractNumImpl.ABSTRACTNUMID$14);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetAbstractNumId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTAbstractNumImpl.ABSTRACTNUMID$14);
            return target;
        }
    }
    
    @Override
    public void setAbstractNumId(final BigInteger abstractNumId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAbstractNumImpl.ABSTRACTNUMID$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAbstractNumImpl.ABSTRACTNUMID$14);
            }
            target.setBigIntegerValue(abstractNumId);
        }
    }
    
    @Override
    public void xsetAbstractNumId(final STDecimalNumber abstractNumId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTAbstractNumImpl.ABSTRACTNUMID$14);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTAbstractNumImpl.ABSTRACTNUMID$14);
            }
            target.set(abstractNumId);
        }
    }
    
    static {
        NSID$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "nsid");
        MULTILEVELTYPE$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "multiLevelType");
        TMPL$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tmpl");
        NAME$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "name");
        STYLELINK$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "styleLink");
        NUMSTYLELINK$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numStyleLink");
        LVL$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lvl");
        ABSTRACTNUMID$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "abstractNumId");
    }
}
