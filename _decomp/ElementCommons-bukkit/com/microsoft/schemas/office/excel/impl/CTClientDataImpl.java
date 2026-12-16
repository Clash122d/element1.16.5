// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.excel.impl;

import com.microsoft.schemas.office.excel.STObjectType;
import org.apache.xmlbeans.XmlNonNegativeInteger;
import com.microsoft.schemas.office.excel.STCF;
import org.apache.xmlbeans.XmlInteger;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.SimpleValue;
import java.util.AbstractList;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalseBlank;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.excel.CTClientData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTClientDataImpl extends XmlComplexContentImpl implements CTClientData
{
    private static final long serialVersionUID = 1L;
    private static final QName MOVEWITHCELLS$0;
    private static final QName SIZEWITHCELLS$2;
    private static final QName ANCHOR$4;
    private static final QName LOCKED$6;
    private static final QName DEFAULTSIZE$8;
    private static final QName PRINTOBJECT$10;
    private static final QName DISABLED$12;
    private static final QName AUTOFILL$14;
    private static final QName AUTOLINE$16;
    private static final QName AUTOPICT$18;
    private static final QName FMLAMACRO$20;
    private static final QName TEXTHALIGN$22;
    private static final QName TEXTVALIGN$24;
    private static final QName LOCKTEXT$26;
    private static final QName JUSTLASTX$28;
    private static final QName SECRETEDIT$30;
    private static final QName DEFAULT$32;
    private static final QName HELP$34;
    private static final QName CANCEL$36;
    private static final QName DISMISS$38;
    private static final QName ACCEL$40;
    private static final QName ACCEL2$42;
    private static final QName ROW$44;
    private static final QName COLUMN$46;
    private static final QName VISIBLE$48;
    private static final QName ROWHIDDEN$50;
    private static final QName COLHIDDEN$52;
    private static final QName VTEDIT$54;
    private static final QName MULTILINE$56;
    private static final QName VSCROLL$58;
    private static final QName VALIDIDS$60;
    private static final QName FMLARANGE$62;
    private static final QName WIDTHMIN$64;
    private static final QName SEL$66;
    private static final QName NOTHREED2$68;
    private static final QName SELTYPE$70;
    private static final QName MULTISEL$72;
    private static final QName LCT$74;
    private static final QName LISTITEM$76;
    private static final QName DROPSTYLE$78;
    private static final QName COLORED$80;
    private static final QName DROPLINES$82;
    private static final QName CHECKED$84;
    private static final QName FMLALINK$86;
    private static final QName FMLAPICT$88;
    private static final QName NOTHREED$90;
    private static final QName FIRSTBUTTON$92;
    private static final QName FMLAGROUP$94;
    private static final QName VAL$96;
    private static final QName MIN$98;
    private static final QName MAX$100;
    private static final QName INC$102;
    private static final QName PAGE$104;
    private static final QName HORIZ$106;
    private static final QName DX$108;
    private static final QName MAPOCX$110;
    private static final QName CF$112;
    private static final QName CAMERA$114;
    private static final QName RECALCALWAYS$116;
    private static final QName AUTOSCALE$118;
    private static final QName DDE$120;
    private static final QName UIOBJ$122;
    private static final QName SCRIPTTEXT$124;
    private static final QName SCRIPTEXTENDED$126;
    private static final QName SCRIPTLANGUAGE$128;
    private static final QName SCRIPTLOCATION$130;
    private static final QName FMLATXBX$132;
    private static final QName OBJECTTYPE$134;
    
    public CTClientDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getMoveWithCellsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MoveWithCellsList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getMoveWithCellsArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getMoveWithCellsArray(i);
                    CTClientDataImpl.this.setMoveWithCellsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertMoveWithCells(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getMoveWithCellsArray(i);
                    CTClientDataImpl.this.removeMoveWithCells(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMoveWithCellsArray();
                }
            }
            return new MoveWithCellsList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getMoveWithCellsArray() {
        return this.getEnumArray(CTClientDataImpl.MOVEWITHCELLS$0, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getMoveWithCellsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MOVEWITHCELLS$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetMoveWithCellsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MoveWithCellsList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetMoveWithCellsArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetMoveWithCellsArray(i);
                    CTClientDataImpl.this.xsetMoveWithCellsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewMoveWithCells(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetMoveWithCellsArray(i);
                    CTClientDataImpl.this.removeMoveWithCells(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMoveWithCellsArray();
                }
            }
            return new MoveWithCellsList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetMoveWithCellsArray() {
        return this.xgetArray(CTClientDataImpl.MOVEWITHCELLS$0, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetMoveWithCellsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.MOVEWITHCELLS$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMoveWithCellsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.MOVEWITHCELLS$0);
        }
    }
    
    @Override
    public void setMoveWithCellsArray(final STTrueFalseBlank.Enum[] moveWithCellsArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(moveWithCellsArray, CTClientDataImpl.MOVEWITHCELLS$0);
        }
    }
    
    @Override
    public void setMoveWithCellsArray(final int i, final STTrueFalseBlank.Enum moveWithCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MOVEWITHCELLS$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(moveWithCells);
        }
    }
    
    @Override
    public void xsetMoveWithCellsArray(final STTrueFalseBlank[] moveWithCellsArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(moveWithCellsArray, CTClientDataImpl.MOVEWITHCELLS$0);
        }
    }
    
    @Override
    public void xsetMoveWithCellsArray(final int i, final STTrueFalseBlank moveWithCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.MOVEWITHCELLS$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(moveWithCells);
        }
    }
    
    @Override
    public void insertMoveWithCells(final int i, final STTrueFalseBlank.Enum moveWithCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.MOVEWITHCELLS$0, i);
            target.setEnumValue(moveWithCells);
        }
    }
    
    @Override
    public void addMoveWithCells(final STTrueFalseBlank.Enum moveWithCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.MOVEWITHCELLS$0);
            target.setEnumValue(moveWithCells);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewMoveWithCells(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.MOVEWITHCELLS$0, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewMoveWithCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.MOVEWITHCELLS$0);
            return target;
        }
    }
    
    @Override
    public void removeMoveWithCells(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.MOVEWITHCELLS$0, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getSizeWithCellsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SizeWithCellsList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getSizeWithCellsArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getSizeWithCellsArray(i);
                    CTClientDataImpl.this.setSizeWithCellsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertSizeWithCells(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getSizeWithCellsArray(i);
                    CTClientDataImpl.this.removeSizeWithCells(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfSizeWithCellsArray();
                }
            }
            return new SizeWithCellsList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getSizeWithCellsArray() {
        return this.getEnumArray(CTClientDataImpl.SIZEWITHCELLS$2, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getSizeWithCellsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SIZEWITHCELLS$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetSizeWithCellsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SizeWithCellsList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetSizeWithCellsArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetSizeWithCellsArray(i);
                    CTClientDataImpl.this.xsetSizeWithCellsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewSizeWithCells(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetSizeWithCellsArray(i);
                    CTClientDataImpl.this.removeSizeWithCells(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfSizeWithCellsArray();
                }
            }
            return new SizeWithCellsList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetSizeWithCellsArray() {
        return this.xgetArray(CTClientDataImpl.SIZEWITHCELLS$2, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetSizeWithCellsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.SIZEWITHCELLS$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSizeWithCellsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.SIZEWITHCELLS$2);
        }
    }
    
    @Override
    public void setSizeWithCellsArray(final STTrueFalseBlank.Enum[] sizeWithCellsArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(sizeWithCellsArray, CTClientDataImpl.SIZEWITHCELLS$2);
        }
    }
    
    @Override
    public void setSizeWithCellsArray(final int i, final STTrueFalseBlank.Enum sizeWithCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SIZEWITHCELLS$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(sizeWithCells);
        }
    }
    
    @Override
    public void xsetSizeWithCellsArray(final STTrueFalseBlank[] sizeWithCellsArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(sizeWithCellsArray, CTClientDataImpl.SIZEWITHCELLS$2);
        }
    }
    
    @Override
    public void xsetSizeWithCellsArray(final int i, final STTrueFalseBlank sizeWithCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.SIZEWITHCELLS$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(sizeWithCells);
        }
    }
    
    @Override
    public void insertSizeWithCells(final int i, final STTrueFalseBlank.Enum sizeWithCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.SIZEWITHCELLS$2, i);
            target.setEnumValue(sizeWithCells);
        }
    }
    
    @Override
    public void addSizeWithCells(final STTrueFalseBlank.Enum sizeWithCells) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.SIZEWITHCELLS$2);
            target.setEnumValue(sizeWithCells);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewSizeWithCells(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.SIZEWITHCELLS$2, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewSizeWithCells() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.SIZEWITHCELLS$2);
            return target;
        }
    }
    
    @Override
    public void removeSizeWithCells(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.SIZEWITHCELLS$2, i);
        }
    }
    
    @Override
    public List<String> getAnchorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnchorList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getAnchorArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getAnchorArray(i);
                    CTClientDataImpl.this.setAnchorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertAnchor(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getAnchorArray(i);
                    CTClientDataImpl.this.removeAnchor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAnchorArray();
                }
            }
            return new AnchorList();
        }
    }
    
    @Override
    public String[] getAnchorArray() {
        return this.getObjectArray(CTClientDataImpl.ANCHOR$4, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getAnchorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.ANCHOR$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetAnchorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnchorList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetAnchorArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetAnchorArray(i);
                    CTClientDataImpl.this.xsetAnchorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewAnchor(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetAnchorArray(i);
                    CTClientDataImpl.this.removeAnchor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAnchorArray();
                }
            }
            return new AnchorList();
        }
    }
    
    @Override
    public XmlString[] xgetAnchorArray() {
        return this.xgetArray(CTClientDataImpl.ANCHOR$4, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetAnchorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.ANCHOR$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAnchorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.ANCHOR$4);
        }
    }
    
    @Override
    public void setAnchorArray(final String[] anchorArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(anchorArray, CTClientDataImpl.ANCHOR$4);
        }
    }
    
    @Override
    public void setAnchorArray(final int i, final String anchor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.ANCHOR$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(anchor);
        }
    }
    
    @Override
    public void xsetAnchorArray(final XmlString[] anchorArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(anchorArray, CTClientDataImpl.ANCHOR$4);
        }
    }
    
    @Override
    public void xsetAnchorArray(final int i, final XmlString anchor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.ANCHOR$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(anchor);
        }
    }
    
    @Override
    public void insertAnchor(final int i, final String anchor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.ANCHOR$4, i);
            target.setStringValue(anchor);
        }
    }
    
    @Override
    public void addAnchor(final String anchor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.ANCHOR$4);
            target.setStringValue(anchor);
        }
    }
    
    @Override
    public XmlString insertNewAnchor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.ANCHOR$4, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.ANCHOR$4);
            return target;
        }
    }
    
    @Override
    public void removeAnchor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.ANCHOR$4, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getLockedList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LockedList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getLockedArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getLockedArray(i);
                    CTClientDataImpl.this.setLockedArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertLocked(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getLockedArray(i);
                    CTClientDataImpl.this.removeLocked(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfLockedArray();
                }
            }
            return new LockedList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getLockedArray() {
        return this.getEnumArray(CTClientDataImpl.LOCKED$6, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getLockedArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.LOCKED$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetLockedList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LockedList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetLockedArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetLockedArray(i);
                    CTClientDataImpl.this.xsetLockedArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewLocked(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetLockedArray(i);
                    CTClientDataImpl.this.removeLocked(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfLockedArray();
                }
            }
            return new LockedList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetLockedArray() {
        return this.xgetArray(CTClientDataImpl.LOCKED$6, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetLockedArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.LOCKED$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLockedArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.LOCKED$6);
        }
    }
    
    @Override
    public void setLockedArray(final STTrueFalseBlank.Enum[] lockedArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(lockedArray, CTClientDataImpl.LOCKED$6);
        }
    }
    
    @Override
    public void setLockedArray(final int i, final STTrueFalseBlank.Enum locked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.LOCKED$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(locked);
        }
    }
    
    @Override
    public void xsetLockedArray(final STTrueFalseBlank[] lockedArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(lockedArray, CTClientDataImpl.LOCKED$6);
        }
    }
    
    @Override
    public void xsetLockedArray(final int i, final STTrueFalseBlank locked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.LOCKED$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(locked);
        }
    }
    
    @Override
    public void insertLocked(final int i, final STTrueFalseBlank.Enum locked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.LOCKED$6, i);
            target.setEnumValue(locked);
        }
    }
    
    @Override
    public void addLocked(final STTrueFalseBlank.Enum locked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.LOCKED$6);
            target.setEnumValue(locked);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewLocked(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.LOCKED$6, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.LOCKED$6);
            return target;
        }
    }
    
    @Override
    public void removeLocked(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.LOCKED$6, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getDefaultSizeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DefaultSizeList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getDefaultSizeArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getDefaultSizeArray(i);
                    CTClientDataImpl.this.setDefaultSizeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertDefaultSize(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getDefaultSizeArray(i);
                    CTClientDataImpl.this.removeDefaultSize(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDefaultSizeArray();
                }
            }
            return new DefaultSizeList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getDefaultSizeArray() {
        return this.getEnumArray(CTClientDataImpl.DEFAULTSIZE$8, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getDefaultSizeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DEFAULTSIZE$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetDefaultSizeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DefaultSizeList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetDefaultSizeArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetDefaultSizeArray(i);
                    CTClientDataImpl.this.xsetDefaultSizeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewDefaultSize(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetDefaultSizeArray(i);
                    CTClientDataImpl.this.removeDefaultSize(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDefaultSizeArray();
                }
            }
            return new DefaultSizeList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetDefaultSizeArray() {
        return this.xgetArray(CTClientDataImpl.DEFAULTSIZE$8, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetDefaultSizeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.DEFAULTSIZE$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDefaultSizeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.DEFAULTSIZE$8);
        }
    }
    
    @Override
    public void setDefaultSizeArray(final STTrueFalseBlank.Enum[] defaultSizeArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(defaultSizeArray, CTClientDataImpl.DEFAULTSIZE$8);
        }
    }
    
    @Override
    public void setDefaultSizeArray(final int i, final STTrueFalseBlank.Enum defaultSize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DEFAULTSIZE$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(defaultSize);
        }
    }
    
    @Override
    public void xsetDefaultSizeArray(final STTrueFalseBlank[] defaultSizeArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(defaultSizeArray, CTClientDataImpl.DEFAULTSIZE$8);
        }
    }
    
    @Override
    public void xsetDefaultSizeArray(final int i, final STTrueFalseBlank defaultSize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.DEFAULTSIZE$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(defaultSize);
        }
    }
    
    @Override
    public void insertDefaultSize(final int i, final STTrueFalseBlank.Enum defaultSize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.DEFAULTSIZE$8, i);
            target.setEnumValue(defaultSize);
        }
    }
    
    @Override
    public void addDefaultSize(final STTrueFalseBlank.Enum defaultSize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.DEFAULTSIZE$8);
            target.setEnumValue(defaultSize);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewDefaultSize(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.DEFAULTSIZE$8, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewDefaultSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.DEFAULTSIZE$8);
            return target;
        }
    }
    
    @Override
    public void removeDefaultSize(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.DEFAULTSIZE$8, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getPrintObjectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PrintObjectList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getPrintObjectArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getPrintObjectArray(i);
                    CTClientDataImpl.this.setPrintObjectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertPrintObject(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getPrintObjectArray(i);
                    CTClientDataImpl.this.removePrintObject(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfPrintObjectArray();
                }
            }
            return new PrintObjectList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getPrintObjectArray() {
        return this.getEnumArray(CTClientDataImpl.PRINTOBJECT$10, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getPrintObjectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.PRINTOBJECT$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetPrintObjectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PrintObjectList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetPrintObjectArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetPrintObjectArray(i);
                    CTClientDataImpl.this.xsetPrintObjectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewPrintObject(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetPrintObjectArray(i);
                    CTClientDataImpl.this.removePrintObject(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfPrintObjectArray();
                }
            }
            return new PrintObjectList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetPrintObjectArray() {
        return this.xgetArray(CTClientDataImpl.PRINTOBJECT$10, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetPrintObjectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.PRINTOBJECT$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPrintObjectArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.PRINTOBJECT$10);
        }
    }
    
    @Override
    public void setPrintObjectArray(final STTrueFalseBlank.Enum[] printObjectArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(printObjectArray, CTClientDataImpl.PRINTOBJECT$10);
        }
    }
    
    @Override
    public void setPrintObjectArray(final int i, final STTrueFalseBlank.Enum printObject) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.PRINTOBJECT$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(printObject);
        }
    }
    
    @Override
    public void xsetPrintObjectArray(final STTrueFalseBlank[] printObjectArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(printObjectArray, CTClientDataImpl.PRINTOBJECT$10);
        }
    }
    
    @Override
    public void xsetPrintObjectArray(final int i, final STTrueFalseBlank printObject) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.PRINTOBJECT$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(printObject);
        }
    }
    
    @Override
    public void insertPrintObject(final int i, final STTrueFalseBlank.Enum printObject) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.PRINTOBJECT$10, i);
            target.setEnumValue(printObject);
        }
    }
    
    @Override
    public void addPrintObject(final STTrueFalseBlank.Enum printObject) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.PRINTOBJECT$10);
            target.setEnumValue(printObject);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewPrintObject(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.PRINTOBJECT$10, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewPrintObject() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.PRINTOBJECT$10);
            return target;
        }
    }
    
    @Override
    public void removePrintObject(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.PRINTOBJECT$10, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getDisabledList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DisabledList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getDisabledArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getDisabledArray(i);
                    CTClientDataImpl.this.setDisabledArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertDisabled(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getDisabledArray(i);
                    CTClientDataImpl.this.removeDisabled(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDisabledArray();
                }
            }
            return new DisabledList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getDisabledArray() {
        return this.getEnumArray(CTClientDataImpl.DISABLED$12, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getDisabledArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DISABLED$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetDisabledList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DisabledList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetDisabledArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetDisabledArray(i);
                    CTClientDataImpl.this.xsetDisabledArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewDisabled(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetDisabledArray(i);
                    CTClientDataImpl.this.removeDisabled(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDisabledArray();
                }
            }
            return new DisabledList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetDisabledArray() {
        return this.xgetArray(CTClientDataImpl.DISABLED$12, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetDisabledArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.DISABLED$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDisabledArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.DISABLED$12);
        }
    }
    
    @Override
    public void setDisabledArray(final STTrueFalseBlank.Enum[] disabledArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(disabledArray, CTClientDataImpl.DISABLED$12);
        }
    }
    
    @Override
    public void setDisabledArray(final int i, final STTrueFalseBlank.Enum disabled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DISABLED$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(disabled);
        }
    }
    
    @Override
    public void xsetDisabledArray(final STTrueFalseBlank[] disabledArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(disabledArray, CTClientDataImpl.DISABLED$12);
        }
    }
    
    @Override
    public void xsetDisabledArray(final int i, final STTrueFalseBlank disabled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.DISABLED$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(disabled);
        }
    }
    
    @Override
    public void insertDisabled(final int i, final STTrueFalseBlank.Enum disabled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.DISABLED$12, i);
            target.setEnumValue(disabled);
        }
    }
    
    @Override
    public void addDisabled(final STTrueFalseBlank.Enum disabled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.DISABLED$12);
            target.setEnumValue(disabled);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewDisabled(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.DISABLED$12, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewDisabled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.DISABLED$12);
            return target;
        }
    }
    
    @Override
    public void removeDisabled(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.DISABLED$12, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getAutoFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AutoFillList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getAutoFillArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getAutoFillArray(i);
                    CTClientDataImpl.this.setAutoFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertAutoFill(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getAutoFillArray(i);
                    CTClientDataImpl.this.removeAutoFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAutoFillArray();
                }
            }
            return new AutoFillList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getAutoFillArray() {
        return this.getEnumArray(CTClientDataImpl.AUTOFILL$14, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getAutoFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.AUTOFILL$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetAutoFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AutoFillList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetAutoFillArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetAutoFillArray(i);
                    CTClientDataImpl.this.xsetAutoFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewAutoFill(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetAutoFillArray(i);
                    CTClientDataImpl.this.removeAutoFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAutoFillArray();
                }
            }
            return new AutoFillList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetAutoFillArray() {
        return this.xgetArray(CTClientDataImpl.AUTOFILL$14, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetAutoFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.AUTOFILL$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAutoFillArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.AUTOFILL$14);
        }
    }
    
    @Override
    public void setAutoFillArray(final STTrueFalseBlank.Enum[] autoFillArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(autoFillArray, CTClientDataImpl.AUTOFILL$14);
        }
    }
    
    @Override
    public void setAutoFillArray(final int i, final STTrueFalseBlank.Enum autoFill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.AUTOFILL$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(autoFill);
        }
    }
    
    @Override
    public void xsetAutoFillArray(final STTrueFalseBlank[] autoFillArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(autoFillArray, CTClientDataImpl.AUTOFILL$14);
        }
    }
    
    @Override
    public void xsetAutoFillArray(final int i, final STTrueFalseBlank autoFill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.AUTOFILL$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(autoFill);
        }
    }
    
    @Override
    public void insertAutoFill(final int i, final STTrueFalseBlank.Enum autoFill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.AUTOFILL$14, i);
            target.setEnumValue(autoFill);
        }
    }
    
    @Override
    public void addAutoFill(final STTrueFalseBlank.Enum autoFill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.AUTOFILL$14);
            target.setEnumValue(autoFill);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewAutoFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.AUTOFILL$14, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewAutoFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.AUTOFILL$14);
            return target;
        }
    }
    
    @Override
    public void removeAutoFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.AUTOFILL$14, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getAutoLineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AutoLineList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getAutoLineArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getAutoLineArray(i);
                    CTClientDataImpl.this.setAutoLineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertAutoLine(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getAutoLineArray(i);
                    CTClientDataImpl.this.removeAutoLine(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAutoLineArray();
                }
            }
            return new AutoLineList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getAutoLineArray() {
        return this.getEnumArray(CTClientDataImpl.AUTOLINE$16, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getAutoLineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.AUTOLINE$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetAutoLineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AutoLineList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetAutoLineArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetAutoLineArray(i);
                    CTClientDataImpl.this.xsetAutoLineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewAutoLine(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetAutoLineArray(i);
                    CTClientDataImpl.this.removeAutoLine(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAutoLineArray();
                }
            }
            return new AutoLineList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetAutoLineArray() {
        return this.xgetArray(CTClientDataImpl.AUTOLINE$16, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetAutoLineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.AUTOLINE$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAutoLineArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.AUTOLINE$16);
        }
    }
    
    @Override
    public void setAutoLineArray(final STTrueFalseBlank.Enum[] autoLineArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(autoLineArray, CTClientDataImpl.AUTOLINE$16);
        }
    }
    
    @Override
    public void setAutoLineArray(final int i, final STTrueFalseBlank.Enum autoLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.AUTOLINE$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(autoLine);
        }
    }
    
    @Override
    public void xsetAutoLineArray(final STTrueFalseBlank[] autoLineArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(autoLineArray, CTClientDataImpl.AUTOLINE$16);
        }
    }
    
    @Override
    public void xsetAutoLineArray(final int i, final STTrueFalseBlank autoLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.AUTOLINE$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(autoLine);
        }
    }
    
    @Override
    public void insertAutoLine(final int i, final STTrueFalseBlank.Enum autoLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.AUTOLINE$16, i);
            target.setEnumValue(autoLine);
        }
    }
    
    @Override
    public void addAutoLine(final STTrueFalseBlank.Enum autoLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.AUTOLINE$16);
            target.setEnumValue(autoLine);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewAutoLine(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.AUTOLINE$16, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewAutoLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.AUTOLINE$16);
            return target;
        }
    }
    
    @Override
    public void removeAutoLine(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.AUTOLINE$16, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getAutoPictList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AutoPictList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getAutoPictArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getAutoPictArray(i);
                    CTClientDataImpl.this.setAutoPictArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertAutoPict(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getAutoPictArray(i);
                    CTClientDataImpl.this.removeAutoPict(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAutoPictArray();
                }
            }
            return new AutoPictList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getAutoPictArray() {
        return this.getEnumArray(CTClientDataImpl.AUTOPICT$18, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getAutoPictArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.AUTOPICT$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetAutoPictList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AutoPictList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetAutoPictArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetAutoPictArray(i);
                    CTClientDataImpl.this.xsetAutoPictArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewAutoPict(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetAutoPictArray(i);
                    CTClientDataImpl.this.removeAutoPict(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAutoPictArray();
                }
            }
            return new AutoPictList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetAutoPictArray() {
        return this.xgetArray(CTClientDataImpl.AUTOPICT$18, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetAutoPictArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.AUTOPICT$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAutoPictArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.AUTOPICT$18);
        }
    }
    
    @Override
    public void setAutoPictArray(final STTrueFalseBlank.Enum[] autoPictArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(autoPictArray, CTClientDataImpl.AUTOPICT$18);
        }
    }
    
    @Override
    public void setAutoPictArray(final int i, final STTrueFalseBlank.Enum autoPict) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.AUTOPICT$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(autoPict);
        }
    }
    
    @Override
    public void xsetAutoPictArray(final STTrueFalseBlank[] autoPictArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(autoPictArray, CTClientDataImpl.AUTOPICT$18);
        }
    }
    
    @Override
    public void xsetAutoPictArray(final int i, final STTrueFalseBlank autoPict) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.AUTOPICT$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(autoPict);
        }
    }
    
    @Override
    public void insertAutoPict(final int i, final STTrueFalseBlank.Enum autoPict) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.AUTOPICT$18, i);
            target.setEnumValue(autoPict);
        }
    }
    
    @Override
    public void addAutoPict(final STTrueFalseBlank.Enum autoPict) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.AUTOPICT$18);
            target.setEnumValue(autoPict);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewAutoPict(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.AUTOPICT$18, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewAutoPict() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.AUTOPICT$18);
            return target;
        }
    }
    
    @Override
    public void removeAutoPict(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.AUTOPICT$18, i);
        }
    }
    
    @Override
    public List<String> getFmlaMacroList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaMacroList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getFmlaMacroArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getFmlaMacroArray(i);
                    CTClientDataImpl.this.setFmlaMacroArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertFmlaMacro(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getFmlaMacroArray(i);
                    CTClientDataImpl.this.removeFmlaMacro(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaMacroArray();
                }
            }
            return new FmlaMacroList();
        }
    }
    
    @Override
    public String[] getFmlaMacroArray() {
        return this.getObjectArray(CTClientDataImpl.FMLAMACRO$20, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getFmlaMacroArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLAMACRO$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetFmlaMacroList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaMacroList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetFmlaMacroArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaMacroArray(i);
                    CTClientDataImpl.this.xsetFmlaMacroArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewFmlaMacro(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaMacroArray(i);
                    CTClientDataImpl.this.removeFmlaMacro(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaMacroArray();
                }
            }
            return new FmlaMacroList();
        }
    }
    
    @Override
    public XmlString[] xgetFmlaMacroArray() {
        return this.xgetArray(CTClientDataImpl.FMLAMACRO$20, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetFmlaMacroArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLAMACRO$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFmlaMacroArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.FMLAMACRO$20);
        }
    }
    
    @Override
    public void setFmlaMacroArray(final String[] fmlaMacroArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaMacroArray, CTClientDataImpl.FMLAMACRO$20);
        }
    }
    
    @Override
    public void setFmlaMacroArray(final int i, final String fmlaMacro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLAMACRO$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fmlaMacro);
        }
    }
    
    @Override
    public void xsetFmlaMacroArray(final XmlString[] fmlaMacroArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaMacroArray, CTClientDataImpl.FMLAMACRO$20);
        }
    }
    
    @Override
    public void xsetFmlaMacroArray(final int i, final XmlString fmlaMacro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLAMACRO$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(fmlaMacro);
        }
    }
    
    @Override
    public void insertFmlaMacro(final int i, final String fmlaMacro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.FMLAMACRO$20, i);
            target.setStringValue(fmlaMacro);
        }
    }
    
    @Override
    public void addFmlaMacro(final String fmlaMacro) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.FMLAMACRO$20);
            target.setStringValue(fmlaMacro);
        }
    }
    
    @Override
    public XmlString insertNewFmlaMacro(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.FMLAMACRO$20, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewFmlaMacro() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.FMLAMACRO$20);
            return target;
        }
    }
    
    @Override
    public void removeFmlaMacro(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.FMLAMACRO$20, i);
        }
    }
    
    @Override
    public List<String> getTextHAlignList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TextHAlignList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getTextHAlignArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getTextHAlignArray(i);
                    CTClientDataImpl.this.setTextHAlignArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertTextHAlign(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getTextHAlignArray(i);
                    CTClientDataImpl.this.removeTextHAlign(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfTextHAlignArray();
                }
            }
            return new TextHAlignList();
        }
    }
    
    @Override
    public String[] getTextHAlignArray() {
        return this.getObjectArray(CTClientDataImpl.TEXTHALIGN$22, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getTextHAlignArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.TEXTHALIGN$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetTextHAlignList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TextHAlignList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetTextHAlignArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetTextHAlignArray(i);
                    CTClientDataImpl.this.xsetTextHAlignArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewTextHAlign(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetTextHAlignArray(i);
                    CTClientDataImpl.this.removeTextHAlign(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfTextHAlignArray();
                }
            }
            return new TextHAlignList();
        }
    }
    
    @Override
    public XmlString[] xgetTextHAlignArray() {
        return this.xgetArray(CTClientDataImpl.TEXTHALIGN$22, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetTextHAlignArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.TEXTHALIGN$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTextHAlignArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.TEXTHALIGN$22);
        }
    }
    
    @Override
    public void setTextHAlignArray(final String[] textHAlignArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(textHAlignArray, CTClientDataImpl.TEXTHALIGN$22);
        }
    }
    
    @Override
    public void setTextHAlignArray(final int i, final String textHAlign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.TEXTHALIGN$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(textHAlign);
        }
    }
    
    @Override
    public void xsetTextHAlignArray(final XmlString[] textHAlignArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(textHAlignArray, CTClientDataImpl.TEXTHALIGN$22);
        }
    }
    
    @Override
    public void xsetTextHAlignArray(final int i, final XmlString textHAlign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.TEXTHALIGN$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(textHAlign);
        }
    }
    
    @Override
    public void insertTextHAlign(final int i, final String textHAlign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.TEXTHALIGN$22, i);
            target.setStringValue(textHAlign);
        }
    }
    
    @Override
    public void addTextHAlign(final String textHAlign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.TEXTHALIGN$22);
            target.setStringValue(textHAlign);
        }
    }
    
    @Override
    public XmlString insertNewTextHAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.TEXTHALIGN$22, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewTextHAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.TEXTHALIGN$22);
            return target;
        }
    }
    
    @Override
    public void removeTextHAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.TEXTHALIGN$22, i);
        }
    }
    
    @Override
    public List<String> getTextVAlignList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TextVAlignList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getTextVAlignArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getTextVAlignArray(i);
                    CTClientDataImpl.this.setTextVAlignArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertTextVAlign(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getTextVAlignArray(i);
                    CTClientDataImpl.this.removeTextVAlign(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfTextVAlignArray();
                }
            }
            return new TextVAlignList();
        }
    }
    
    @Override
    public String[] getTextVAlignArray() {
        return this.getObjectArray(CTClientDataImpl.TEXTVALIGN$24, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getTextVAlignArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.TEXTVALIGN$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetTextVAlignList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TextVAlignList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetTextVAlignArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetTextVAlignArray(i);
                    CTClientDataImpl.this.xsetTextVAlignArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewTextVAlign(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetTextVAlignArray(i);
                    CTClientDataImpl.this.removeTextVAlign(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfTextVAlignArray();
                }
            }
            return new TextVAlignList();
        }
    }
    
    @Override
    public XmlString[] xgetTextVAlignArray() {
        return this.xgetArray(CTClientDataImpl.TEXTVALIGN$24, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetTextVAlignArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.TEXTVALIGN$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTextVAlignArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.TEXTVALIGN$24);
        }
    }
    
    @Override
    public void setTextVAlignArray(final String[] textVAlignArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(textVAlignArray, CTClientDataImpl.TEXTVALIGN$24);
        }
    }
    
    @Override
    public void setTextVAlignArray(final int i, final String textVAlign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.TEXTVALIGN$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(textVAlign);
        }
    }
    
    @Override
    public void xsetTextVAlignArray(final XmlString[] textVAlignArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(textVAlignArray, CTClientDataImpl.TEXTVALIGN$24);
        }
    }
    
    @Override
    public void xsetTextVAlignArray(final int i, final XmlString textVAlign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.TEXTVALIGN$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(textVAlign);
        }
    }
    
    @Override
    public void insertTextVAlign(final int i, final String textVAlign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.TEXTVALIGN$24, i);
            target.setStringValue(textVAlign);
        }
    }
    
    @Override
    public void addTextVAlign(final String textVAlign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.TEXTVALIGN$24);
            target.setStringValue(textVAlign);
        }
    }
    
    @Override
    public XmlString insertNewTextVAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.TEXTVALIGN$24, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewTextVAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.TEXTVALIGN$24);
            return target;
        }
    }
    
    @Override
    public void removeTextVAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.TEXTVALIGN$24, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getLockTextList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LockTextList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getLockTextArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getLockTextArray(i);
                    CTClientDataImpl.this.setLockTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertLockText(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getLockTextArray(i);
                    CTClientDataImpl.this.removeLockText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfLockTextArray();
                }
            }
            return new LockTextList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getLockTextArray() {
        return this.getEnumArray(CTClientDataImpl.LOCKTEXT$26, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getLockTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.LOCKTEXT$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetLockTextList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LockTextList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetLockTextArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetLockTextArray(i);
                    CTClientDataImpl.this.xsetLockTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewLockText(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetLockTextArray(i);
                    CTClientDataImpl.this.removeLockText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfLockTextArray();
                }
            }
            return new LockTextList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetLockTextArray() {
        return this.xgetArray(CTClientDataImpl.LOCKTEXT$26, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetLockTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.LOCKTEXT$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLockTextArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.LOCKTEXT$26);
        }
    }
    
    @Override
    public void setLockTextArray(final STTrueFalseBlank.Enum[] lockTextArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(lockTextArray, CTClientDataImpl.LOCKTEXT$26);
        }
    }
    
    @Override
    public void setLockTextArray(final int i, final STTrueFalseBlank.Enum lockText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.LOCKTEXT$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(lockText);
        }
    }
    
    @Override
    public void xsetLockTextArray(final STTrueFalseBlank[] lockTextArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(lockTextArray, CTClientDataImpl.LOCKTEXT$26);
        }
    }
    
    @Override
    public void xsetLockTextArray(final int i, final STTrueFalseBlank lockText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.LOCKTEXT$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(lockText);
        }
    }
    
    @Override
    public void insertLockText(final int i, final STTrueFalseBlank.Enum lockText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.LOCKTEXT$26, i);
            target.setEnumValue(lockText);
        }
    }
    
    @Override
    public void addLockText(final STTrueFalseBlank.Enum lockText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.LOCKTEXT$26);
            target.setEnumValue(lockText);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewLockText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.LOCKTEXT$26, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewLockText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.LOCKTEXT$26);
            return target;
        }
    }
    
    @Override
    public void removeLockText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.LOCKTEXT$26, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getJustLastXList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class JustLastXList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getJustLastXArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getJustLastXArray(i);
                    CTClientDataImpl.this.setJustLastXArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertJustLastX(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getJustLastXArray(i);
                    CTClientDataImpl.this.removeJustLastX(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfJustLastXArray();
                }
            }
            return new JustLastXList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getJustLastXArray() {
        return this.getEnumArray(CTClientDataImpl.JUSTLASTX$28, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getJustLastXArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.JUSTLASTX$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetJustLastXList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class JustLastXList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetJustLastXArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetJustLastXArray(i);
                    CTClientDataImpl.this.xsetJustLastXArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewJustLastX(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetJustLastXArray(i);
                    CTClientDataImpl.this.removeJustLastX(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfJustLastXArray();
                }
            }
            return new JustLastXList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetJustLastXArray() {
        return this.xgetArray(CTClientDataImpl.JUSTLASTX$28, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetJustLastXArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.JUSTLASTX$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfJustLastXArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.JUSTLASTX$28);
        }
    }
    
    @Override
    public void setJustLastXArray(final STTrueFalseBlank.Enum[] justLastXArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(justLastXArray, CTClientDataImpl.JUSTLASTX$28);
        }
    }
    
    @Override
    public void setJustLastXArray(final int i, final STTrueFalseBlank.Enum justLastX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.JUSTLASTX$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(justLastX);
        }
    }
    
    @Override
    public void xsetJustLastXArray(final STTrueFalseBlank[] justLastXArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(justLastXArray, CTClientDataImpl.JUSTLASTX$28);
        }
    }
    
    @Override
    public void xsetJustLastXArray(final int i, final STTrueFalseBlank justLastX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.JUSTLASTX$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(justLastX);
        }
    }
    
    @Override
    public void insertJustLastX(final int i, final STTrueFalseBlank.Enum justLastX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.JUSTLASTX$28, i);
            target.setEnumValue(justLastX);
        }
    }
    
    @Override
    public void addJustLastX(final STTrueFalseBlank.Enum justLastX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.JUSTLASTX$28);
            target.setEnumValue(justLastX);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewJustLastX(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.JUSTLASTX$28, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewJustLastX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.JUSTLASTX$28);
            return target;
        }
    }
    
    @Override
    public void removeJustLastX(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.JUSTLASTX$28, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getSecretEditList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SecretEditList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getSecretEditArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getSecretEditArray(i);
                    CTClientDataImpl.this.setSecretEditArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertSecretEdit(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getSecretEditArray(i);
                    CTClientDataImpl.this.removeSecretEdit(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfSecretEditArray();
                }
            }
            return new SecretEditList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getSecretEditArray() {
        return this.getEnumArray(CTClientDataImpl.SECRETEDIT$30, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getSecretEditArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SECRETEDIT$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetSecretEditList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SecretEditList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetSecretEditArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetSecretEditArray(i);
                    CTClientDataImpl.this.xsetSecretEditArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewSecretEdit(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetSecretEditArray(i);
                    CTClientDataImpl.this.removeSecretEdit(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfSecretEditArray();
                }
            }
            return new SecretEditList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetSecretEditArray() {
        return this.xgetArray(CTClientDataImpl.SECRETEDIT$30, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetSecretEditArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.SECRETEDIT$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSecretEditArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.SECRETEDIT$30);
        }
    }
    
    @Override
    public void setSecretEditArray(final STTrueFalseBlank.Enum[] secretEditArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(secretEditArray, CTClientDataImpl.SECRETEDIT$30);
        }
    }
    
    @Override
    public void setSecretEditArray(final int i, final STTrueFalseBlank.Enum secretEdit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SECRETEDIT$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(secretEdit);
        }
    }
    
    @Override
    public void xsetSecretEditArray(final STTrueFalseBlank[] secretEditArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(secretEditArray, CTClientDataImpl.SECRETEDIT$30);
        }
    }
    
    @Override
    public void xsetSecretEditArray(final int i, final STTrueFalseBlank secretEdit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.SECRETEDIT$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(secretEdit);
        }
    }
    
    @Override
    public void insertSecretEdit(final int i, final STTrueFalseBlank.Enum secretEdit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.SECRETEDIT$30, i);
            target.setEnumValue(secretEdit);
        }
    }
    
    @Override
    public void addSecretEdit(final STTrueFalseBlank.Enum secretEdit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.SECRETEDIT$30);
            target.setEnumValue(secretEdit);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewSecretEdit(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.SECRETEDIT$30, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewSecretEdit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.SECRETEDIT$30);
            return target;
        }
    }
    
    @Override
    public void removeSecretEdit(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.SECRETEDIT$30, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getDefaultList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DefaultList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getDefaultArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getDefaultArray(i);
                    CTClientDataImpl.this.setDefaultArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertDefault(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getDefaultArray(i);
                    CTClientDataImpl.this.removeDefault(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDefaultArray();
                }
            }
            return new DefaultList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getDefaultArray() {
        return this.getEnumArray(CTClientDataImpl.DEFAULT$32, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getDefaultArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DEFAULT$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetDefaultList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DefaultList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetDefaultArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetDefaultArray(i);
                    CTClientDataImpl.this.xsetDefaultArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewDefault(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetDefaultArray(i);
                    CTClientDataImpl.this.removeDefault(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDefaultArray();
                }
            }
            return new DefaultList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetDefaultArray() {
        return this.xgetArray(CTClientDataImpl.DEFAULT$32, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetDefaultArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.DEFAULT$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDefaultArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.DEFAULT$32);
        }
    }
    
    @Override
    public void setDefaultArray(final STTrueFalseBlank.Enum[] xdefaultArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(xdefaultArray, CTClientDataImpl.DEFAULT$32);
        }
    }
    
    @Override
    public void setDefaultArray(final int i, final STTrueFalseBlank.Enum xdefault) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DEFAULT$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(xdefault);
        }
    }
    
    @Override
    public void xsetDefaultArray(final STTrueFalseBlank[] xdefaultArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(xdefaultArray, CTClientDataImpl.DEFAULT$32);
        }
    }
    
    @Override
    public void xsetDefaultArray(final int i, final STTrueFalseBlank xdefault) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.DEFAULT$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(xdefault);
        }
    }
    
    @Override
    public void insertDefault(final int i, final STTrueFalseBlank.Enum xdefault) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.DEFAULT$32, i);
            target.setEnumValue(xdefault);
        }
    }
    
    @Override
    public void addDefault(final STTrueFalseBlank.Enum xdefault) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.DEFAULT$32);
            target.setEnumValue(xdefault);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewDefault(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.DEFAULT$32, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.DEFAULT$32);
            return target;
        }
    }
    
    @Override
    public void removeDefault(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.DEFAULT$32, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getHelpList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HelpList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getHelpArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getHelpArray(i);
                    CTClientDataImpl.this.setHelpArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertHelp(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getHelpArray(i);
                    CTClientDataImpl.this.removeHelp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfHelpArray();
                }
            }
            return new HelpList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getHelpArray() {
        return this.getEnumArray(CTClientDataImpl.HELP$34, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getHelpArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.HELP$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetHelpList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HelpList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetHelpArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetHelpArray(i);
                    CTClientDataImpl.this.xsetHelpArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewHelp(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetHelpArray(i);
                    CTClientDataImpl.this.removeHelp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfHelpArray();
                }
            }
            return new HelpList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetHelpArray() {
        return this.xgetArray(CTClientDataImpl.HELP$34, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetHelpArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.HELP$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHelpArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.HELP$34);
        }
    }
    
    @Override
    public void setHelpArray(final STTrueFalseBlank.Enum[] helpArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(helpArray, CTClientDataImpl.HELP$34);
        }
    }
    
    @Override
    public void setHelpArray(final int i, final STTrueFalseBlank.Enum help) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.HELP$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(help);
        }
    }
    
    @Override
    public void xsetHelpArray(final STTrueFalseBlank[] helpArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(helpArray, CTClientDataImpl.HELP$34);
        }
    }
    
    @Override
    public void xsetHelpArray(final int i, final STTrueFalseBlank help) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.HELP$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(help);
        }
    }
    
    @Override
    public void insertHelp(final int i, final STTrueFalseBlank.Enum help) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.HELP$34, i);
            target.setEnumValue(help);
        }
    }
    
    @Override
    public void addHelp(final STTrueFalseBlank.Enum help) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.HELP$34);
            target.setEnumValue(help);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewHelp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.HELP$34, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewHelp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.HELP$34);
            return target;
        }
    }
    
    @Override
    public void removeHelp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.HELP$34, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getCancelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CancelList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getCancelArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getCancelArray(i);
                    CTClientDataImpl.this.setCancelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertCancel(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getCancelArray(i);
                    CTClientDataImpl.this.removeCancel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfCancelArray();
                }
            }
            return new CancelList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getCancelArray() {
        return this.getEnumArray(CTClientDataImpl.CANCEL$36, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getCancelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.CANCEL$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetCancelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CancelList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetCancelArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetCancelArray(i);
                    CTClientDataImpl.this.xsetCancelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewCancel(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetCancelArray(i);
                    CTClientDataImpl.this.removeCancel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfCancelArray();
                }
            }
            return new CancelList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetCancelArray() {
        return this.xgetArray(CTClientDataImpl.CANCEL$36, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetCancelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.CANCEL$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCancelArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.CANCEL$36);
        }
    }
    
    @Override
    public void setCancelArray(final STTrueFalseBlank.Enum[] cancelArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(cancelArray, CTClientDataImpl.CANCEL$36);
        }
    }
    
    @Override
    public void setCancelArray(final int i, final STTrueFalseBlank.Enum cancel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.CANCEL$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(cancel);
        }
    }
    
    @Override
    public void xsetCancelArray(final STTrueFalseBlank[] cancelArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(cancelArray, CTClientDataImpl.CANCEL$36);
        }
    }
    
    @Override
    public void xsetCancelArray(final int i, final STTrueFalseBlank cancel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.CANCEL$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(cancel);
        }
    }
    
    @Override
    public void insertCancel(final int i, final STTrueFalseBlank.Enum cancel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.CANCEL$36, i);
            target.setEnumValue(cancel);
        }
    }
    
    @Override
    public void addCancel(final STTrueFalseBlank.Enum cancel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.CANCEL$36);
            target.setEnumValue(cancel);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewCancel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.CANCEL$36, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewCancel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.CANCEL$36);
            return target;
        }
    }
    
    @Override
    public void removeCancel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.CANCEL$36, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getDismissList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DismissList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getDismissArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getDismissArray(i);
                    CTClientDataImpl.this.setDismissArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertDismiss(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getDismissArray(i);
                    CTClientDataImpl.this.removeDismiss(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDismissArray();
                }
            }
            return new DismissList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getDismissArray() {
        return this.getEnumArray(CTClientDataImpl.DISMISS$38, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getDismissArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DISMISS$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetDismissList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DismissList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetDismissArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetDismissArray(i);
                    CTClientDataImpl.this.xsetDismissArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewDismiss(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetDismissArray(i);
                    CTClientDataImpl.this.removeDismiss(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDismissArray();
                }
            }
            return new DismissList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetDismissArray() {
        return this.xgetArray(CTClientDataImpl.DISMISS$38, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetDismissArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.DISMISS$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDismissArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.DISMISS$38);
        }
    }
    
    @Override
    public void setDismissArray(final STTrueFalseBlank.Enum[] dismissArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(dismissArray, CTClientDataImpl.DISMISS$38);
        }
    }
    
    @Override
    public void setDismissArray(final int i, final STTrueFalseBlank.Enum dismiss) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DISMISS$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(dismiss);
        }
    }
    
    @Override
    public void xsetDismissArray(final STTrueFalseBlank[] dismissArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(dismissArray, CTClientDataImpl.DISMISS$38);
        }
    }
    
    @Override
    public void xsetDismissArray(final int i, final STTrueFalseBlank dismiss) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.DISMISS$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(dismiss);
        }
    }
    
    @Override
    public void insertDismiss(final int i, final STTrueFalseBlank.Enum dismiss) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.DISMISS$38, i);
            target.setEnumValue(dismiss);
        }
    }
    
    @Override
    public void addDismiss(final STTrueFalseBlank.Enum dismiss) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.DISMISS$38);
            target.setEnumValue(dismiss);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewDismiss(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.DISMISS$38, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewDismiss() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.DISMISS$38);
            return target;
        }
    }
    
    @Override
    public void removeDismiss(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.DISMISS$38, i);
        }
    }
    
    @Override
    public List<BigInteger> getAccelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AccelList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getAccelArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getAccelArray(i);
                    CTClientDataImpl.this.setAccelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertAccel(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getAccelArray(i);
                    CTClientDataImpl.this.removeAccel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAccelArray();
                }
            }
            return new AccelList();
        }
    }
    
    @Override
    public BigInteger[] getAccelArray() {
        return this.getObjectArray(CTClientDataImpl.ACCEL$40, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getAccelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.ACCEL$40, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetAccelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AccelList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetAccelArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetAccelArray(i);
                    CTClientDataImpl.this.xsetAccelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewAccel(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetAccelArray(i);
                    CTClientDataImpl.this.removeAccel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAccelArray();
                }
            }
            return new AccelList();
        }
    }
    
    @Override
    public XmlInteger[] xgetAccelArray() {
        return this.xgetArray(CTClientDataImpl.ACCEL$40, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetAccelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.ACCEL$40, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAccelArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.ACCEL$40);
        }
    }
    
    @Override
    public void setAccelArray(final BigInteger[] accelArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(accelArray, CTClientDataImpl.ACCEL$40);
        }
    }
    
    @Override
    public void setAccelArray(final int i, final BigInteger accel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.ACCEL$40, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(accel);
        }
    }
    
    @Override
    public void xsetAccelArray(final XmlInteger[] accelArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(accelArray, CTClientDataImpl.ACCEL$40);
        }
    }
    
    @Override
    public void xsetAccelArray(final int i, final XmlInteger accel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.ACCEL$40, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(accel);
        }
    }
    
    @Override
    public void insertAccel(final int i, final BigInteger accel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.ACCEL$40, i);
            target.setBigIntegerValue(accel);
        }
    }
    
    @Override
    public void addAccel(final BigInteger accel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.ACCEL$40);
            target.setBigIntegerValue(accel);
        }
    }
    
    @Override
    public XmlInteger insertNewAccel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.ACCEL$40, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewAccel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.ACCEL$40);
            return target;
        }
    }
    
    @Override
    public void removeAccel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.ACCEL$40, i);
        }
    }
    
    @Override
    public List<BigInteger> getAccel2List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Accel2List extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getAccel2Array(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getAccel2Array(i);
                    CTClientDataImpl.this.setAccel2Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertAccel2(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getAccel2Array(i);
                    CTClientDataImpl.this.removeAccel2(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAccel2Array();
                }
            }
            return new Accel2List();
        }
    }
    
    @Override
    public BigInteger[] getAccel2Array() {
        return this.getObjectArray(CTClientDataImpl.ACCEL2$42, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getAccel2Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.ACCEL2$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetAccel2List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class Accel2List extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetAccel2Array(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetAccel2Array(i);
                    CTClientDataImpl.this.xsetAccel2Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewAccel2(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetAccel2Array(i);
                    CTClientDataImpl.this.removeAccel2(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAccel2Array();
                }
            }
            return new Accel2List();
        }
    }
    
    @Override
    public XmlInteger[] xgetAccel2Array() {
        return this.xgetArray(CTClientDataImpl.ACCEL2$42, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetAccel2Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.ACCEL2$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAccel2Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.ACCEL2$42);
        }
    }
    
    @Override
    public void setAccel2Array(final BigInteger[] accel2Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(accel2Array, CTClientDataImpl.ACCEL2$42);
        }
    }
    
    @Override
    public void setAccel2Array(final int i, final BigInteger accel2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.ACCEL2$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(accel2);
        }
    }
    
    @Override
    public void xsetAccel2Array(final XmlInteger[] accel2Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(accel2Array, CTClientDataImpl.ACCEL2$42);
        }
    }
    
    @Override
    public void xsetAccel2Array(final int i, final XmlInteger accel2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.ACCEL2$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(accel2);
        }
    }
    
    @Override
    public void insertAccel2(final int i, final BigInteger accel2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.ACCEL2$42, i);
            target.setBigIntegerValue(accel2);
        }
    }
    
    @Override
    public void addAccel2(final BigInteger accel2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.ACCEL2$42);
            target.setBigIntegerValue(accel2);
        }
    }
    
    @Override
    public XmlInteger insertNewAccel2(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.ACCEL2$42, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewAccel2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.ACCEL2$42);
            return target;
        }
    }
    
    @Override
    public void removeAccel2(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.ACCEL2$42, i);
        }
    }
    
    @Override
    public List<BigInteger> getRowList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RowList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getRowArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getRowArray(i);
                    CTClientDataImpl.this.setRowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertRow(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getRowArray(i);
                    CTClientDataImpl.this.removeRow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfRowArray();
                }
            }
            return new RowList();
        }
    }
    
    @Override
    public BigInteger[] getRowArray() {
        return this.getObjectArray(CTClientDataImpl.ROW$44, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getRowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.ROW$44, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetRowList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RowList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetRowArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetRowArray(i);
                    CTClientDataImpl.this.xsetRowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewRow(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetRowArray(i);
                    CTClientDataImpl.this.removeRow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfRowArray();
                }
            }
            return new RowList();
        }
    }
    
    @Override
    public XmlInteger[] xgetRowArray() {
        return this.xgetArray(CTClientDataImpl.ROW$44, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetRowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.ROW$44, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRowArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.ROW$44);
        }
    }
    
    @Override
    public void setRowArray(final BigInteger[] rowArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(rowArray, CTClientDataImpl.ROW$44);
        }
    }
    
    @Override
    public void setRowArray(final int i, final BigInteger row) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.ROW$44, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(row);
        }
    }
    
    @Override
    public void xsetRowArray(final XmlInteger[] rowArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(rowArray, CTClientDataImpl.ROW$44);
        }
    }
    
    @Override
    public void xsetRowArray(final int i, final XmlInteger row) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.ROW$44, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(row);
        }
    }
    
    @Override
    public void insertRow(final int i, final BigInteger row) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.ROW$44, i);
            target.setBigIntegerValue(row);
        }
    }
    
    @Override
    public void addRow(final BigInteger row) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.ROW$44);
            target.setBigIntegerValue(row);
        }
    }
    
    @Override
    public XmlInteger insertNewRow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.ROW$44, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.ROW$44);
            return target;
        }
    }
    
    @Override
    public void removeRow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.ROW$44, i);
        }
    }
    
    @Override
    public List<BigInteger> getColumnList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ColumnList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getColumnArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getColumnArray(i);
                    CTClientDataImpl.this.setColumnArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertColumn(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getColumnArray(i);
                    CTClientDataImpl.this.removeColumn(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfColumnArray();
                }
            }
            return new ColumnList();
        }
    }
    
    @Override
    public BigInteger[] getColumnArray() {
        return this.getObjectArray(CTClientDataImpl.COLUMN$46, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getColumnArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.COLUMN$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetColumnList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ColumnList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetColumnArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetColumnArray(i);
                    CTClientDataImpl.this.xsetColumnArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewColumn(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetColumnArray(i);
                    CTClientDataImpl.this.removeColumn(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfColumnArray();
                }
            }
            return new ColumnList();
        }
    }
    
    @Override
    public XmlInteger[] xgetColumnArray() {
        return this.xgetArray(CTClientDataImpl.COLUMN$46, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetColumnArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.COLUMN$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfColumnArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.COLUMN$46);
        }
    }
    
    @Override
    public void setColumnArray(final BigInteger[] columnArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(columnArray, CTClientDataImpl.COLUMN$46);
        }
    }
    
    @Override
    public void setColumnArray(final int i, final BigInteger column) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.COLUMN$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(column);
        }
    }
    
    @Override
    public void xsetColumnArray(final XmlInteger[] columnArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(columnArray, CTClientDataImpl.COLUMN$46);
        }
    }
    
    @Override
    public void xsetColumnArray(final int i, final XmlInteger column) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.COLUMN$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(column);
        }
    }
    
    @Override
    public void insertColumn(final int i, final BigInteger column) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.COLUMN$46, i);
            target.setBigIntegerValue(column);
        }
    }
    
    @Override
    public void addColumn(final BigInteger column) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.COLUMN$46);
            target.setBigIntegerValue(column);
        }
    }
    
    @Override
    public XmlInteger insertNewColumn(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.COLUMN$46, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.COLUMN$46);
            return target;
        }
    }
    
    @Override
    public void removeColumn(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.COLUMN$46, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getVisibleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VisibleList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getVisibleArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getVisibleArray(i);
                    CTClientDataImpl.this.setVisibleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertVisible(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getVisibleArray(i);
                    CTClientDataImpl.this.removeVisible(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfVisibleArray();
                }
            }
            return new VisibleList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getVisibleArray() {
        return this.getEnumArray(CTClientDataImpl.VISIBLE$48, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getVisibleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.VISIBLE$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetVisibleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VisibleList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetVisibleArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetVisibleArray(i);
                    CTClientDataImpl.this.xsetVisibleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewVisible(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetVisibleArray(i);
                    CTClientDataImpl.this.removeVisible(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfVisibleArray();
                }
            }
            return new VisibleList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetVisibleArray() {
        return this.xgetArray(CTClientDataImpl.VISIBLE$48, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetVisibleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.VISIBLE$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfVisibleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.VISIBLE$48);
        }
    }
    
    @Override
    public void setVisibleArray(final STTrueFalseBlank.Enum[] visibleArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(visibleArray, CTClientDataImpl.VISIBLE$48);
        }
    }
    
    @Override
    public void setVisibleArray(final int i, final STTrueFalseBlank.Enum visible) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.VISIBLE$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(visible);
        }
    }
    
    @Override
    public void xsetVisibleArray(final STTrueFalseBlank[] visibleArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(visibleArray, CTClientDataImpl.VISIBLE$48);
        }
    }
    
    @Override
    public void xsetVisibleArray(final int i, final STTrueFalseBlank visible) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.VISIBLE$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(visible);
        }
    }
    
    @Override
    public void insertVisible(final int i, final STTrueFalseBlank.Enum visible) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.VISIBLE$48, i);
            target.setEnumValue(visible);
        }
    }
    
    @Override
    public void addVisible(final STTrueFalseBlank.Enum visible) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.VISIBLE$48);
            target.setEnumValue(visible);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewVisible(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.VISIBLE$48, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewVisible() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.VISIBLE$48);
            return target;
        }
    }
    
    @Override
    public void removeVisible(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.VISIBLE$48, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getRowHiddenList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RowHiddenList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getRowHiddenArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getRowHiddenArray(i);
                    CTClientDataImpl.this.setRowHiddenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertRowHidden(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getRowHiddenArray(i);
                    CTClientDataImpl.this.removeRowHidden(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfRowHiddenArray();
                }
            }
            return new RowHiddenList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getRowHiddenArray() {
        return this.getEnumArray(CTClientDataImpl.ROWHIDDEN$50, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getRowHiddenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.ROWHIDDEN$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetRowHiddenList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RowHiddenList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetRowHiddenArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetRowHiddenArray(i);
                    CTClientDataImpl.this.xsetRowHiddenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewRowHidden(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetRowHiddenArray(i);
                    CTClientDataImpl.this.removeRowHidden(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfRowHiddenArray();
                }
            }
            return new RowHiddenList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetRowHiddenArray() {
        return this.xgetArray(CTClientDataImpl.ROWHIDDEN$50, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetRowHiddenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.ROWHIDDEN$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRowHiddenArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.ROWHIDDEN$50);
        }
    }
    
    @Override
    public void setRowHiddenArray(final STTrueFalseBlank.Enum[] rowHiddenArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(rowHiddenArray, CTClientDataImpl.ROWHIDDEN$50);
        }
    }
    
    @Override
    public void setRowHiddenArray(final int i, final STTrueFalseBlank.Enum rowHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.ROWHIDDEN$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(rowHidden);
        }
    }
    
    @Override
    public void xsetRowHiddenArray(final STTrueFalseBlank[] rowHiddenArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(rowHiddenArray, CTClientDataImpl.ROWHIDDEN$50);
        }
    }
    
    @Override
    public void xsetRowHiddenArray(final int i, final STTrueFalseBlank rowHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.ROWHIDDEN$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(rowHidden);
        }
    }
    
    @Override
    public void insertRowHidden(final int i, final STTrueFalseBlank.Enum rowHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.ROWHIDDEN$50, i);
            target.setEnumValue(rowHidden);
        }
    }
    
    @Override
    public void addRowHidden(final STTrueFalseBlank.Enum rowHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.ROWHIDDEN$50);
            target.setEnumValue(rowHidden);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewRowHidden(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.ROWHIDDEN$50, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewRowHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.ROWHIDDEN$50);
            return target;
        }
    }
    
    @Override
    public void removeRowHidden(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.ROWHIDDEN$50, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getColHiddenList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ColHiddenList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getColHiddenArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getColHiddenArray(i);
                    CTClientDataImpl.this.setColHiddenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertColHidden(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getColHiddenArray(i);
                    CTClientDataImpl.this.removeColHidden(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfColHiddenArray();
                }
            }
            return new ColHiddenList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getColHiddenArray() {
        return this.getEnumArray(CTClientDataImpl.COLHIDDEN$52, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getColHiddenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.COLHIDDEN$52, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetColHiddenList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ColHiddenList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetColHiddenArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetColHiddenArray(i);
                    CTClientDataImpl.this.xsetColHiddenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewColHidden(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetColHiddenArray(i);
                    CTClientDataImpl.this.removeColHidden(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfColHiddenArray();
                }
            }
            return new ColHiddenList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetColHiddenArray() {
        return this.xgetArray(CTClientDataImpl.COLHIDDEN$52, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetColHiddenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.COLHIDDEN$52, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfColHiddenArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.COLHIDDEN$52);
        }
    }
    
    @Override
    public void setColHiddenArray(final STTrueFalseBlank.Enum[] colHiddenArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(colHiddenArray, CTClientDataImpl.COLHIDDEN$52);
        }
    }
    
    @Override
    public void setColHiddenArray(final int i, final STTrueFalseBlank.Enum colHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.COLHIDDEN$52, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(colHidden);
        }
    }
    
    @Override
    public void xsetColHiddenArray(final STTrueFalseBlank[] colHiddenArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(colHiddenArray, CTClientDataImpl.COLHIDDEN$52);
        }
    }
    
    @Override
    public void xsetColHiddenArray(final int i, final STTrueFalseBlank colHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.COLHIDDEN$52, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(colHidden);
        }
    }
    
    @Override
    public void insertColHidden(final int i, final STTrueFalseBlank.Enum colHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.COLHIDDEN$52, i);
            target.setEnumValue(colHidden);
        }
    }
    
    @Override
    public void addColHidden(final STTrueFalseBlank.Enum colHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.COLHIDDEN$52);
            target.setEnumValue(colHidden);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewColHidden(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.COLHIDDEN$52, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewColHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.COLHIDDEN$52);
            return target;
        }
    }
    
    @Override
    public void removeColHidden(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.COLHIDDEN$52, i);
        }
    }
    
    @Override
    public List<BigInteger> getVTEditList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VTEditList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getVTEditArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getVTEditArray(i);
                    CTClientDataImpl.this.setVTEditArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertVTEdit(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getVTEditArray(i);
                    CTClientDataImpl.this.removeVTEdit(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfVTEditArray();
                }
            }
            return new VTEditList();
        }
    }
    
    @Override
    public BigInteger[] getVTEditArray() {
        return this.getObjectArray(CTClientDataImpl.VTEDIT$54, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getVTEditArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.VTEDIT$54, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetVTEditList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VTEditList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetVTEditArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetVTEditArray(i);
                    CTClientDataImpl.this.xsetVTEditArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewVTEdit(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetVTEditArray(i);
                    CTClientDataImpl.this.removeVTEdit(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfVTEditArray();
                }
            }
            return new VTEditList();
        }
    }
    
    @Override
    public XmlInteger[] xgetVTEditArray() {
        return this.xgetArray(CTClientDataImpl.VTEDIT$54, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetVTEditArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.VTEDIT$54, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfVTEditArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.VTEDIT$54);
        }
    }
    
    @Override
    public void setVTEditArray(final BigInteger[] vtEditArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(vtEditArray, CTClientDataImpl.VTEDIT$54);
        }
    }
    
    @Override
    public void setVTEditArray(final int i, final BigInteger vtEdit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.VTEDIT$54, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(vtEdit);
        }
    }
    
    @Override
    public void xsetVTEditArray(final XmlInteger[] vtEditArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(vtEditArray, CTClientDataImpl.VTEDIT$54);
        }
    }
    
    @Override
    public void xsetVTEditArray(final int i, final XmlInteger vtEdit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.VTEDIT$54, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(vtEdit);
        }
    }
    
    @Override
    public void insertVTEdit(final int i, final BigInteger vtEdit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.VTEDIT$54, i);
            target.setBigIntegerValue(vtEdit);
        }
    }
    
    @Override
    public void addVTEdit(final BigInteger vtEdit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.VTEDIT$54);
            target.setBigIntegerValue(vtEdit);
        }
    }
    
    @Override
    public XmlInteger insertNewVTEdit(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.VTEDIT$54, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewVTEdit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.VTEDIT$54);
            return target;
        }
    }
    
    @Override
    public void removeVTEdit(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.VTEDIT$54, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getMultiLineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MultiLineList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getMultiLineArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getMultiLineArray(i);
                    CTClientDataImpl.this.setMultiLineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertMultiLine(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getMultiLineArray(i);
                    CTClientDataImpl.this.removeMultiLine(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMultiLineArray();
                }
            }
            return new MultiLineList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getMultiLineArray() {
        return this.getEnumArray(CTClientDataImpl.MULTILINE$56, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getMultiLineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MULTILINE$56, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetMultiLineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MultiLineList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetMultiLineArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetMultiLineArray(i);
                    CTClientDataImpl.this.xsetMultiLineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewMultiLine(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetMultiLineArray(i);
                    CTClientDataImpl.this.removeMultiLine(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMultiLineArray();
                }
            }
            return new MultiLineList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetMultiLineArray() {
        return this.xgetArray(CTClientDataImpl.MULTILINE$56, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetMultiLineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.MULTILINE$56, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMultiLineArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.MULTILINE$56);
        }
    }
    
    @Override
    public void setMultiLineArray(final STTrueFalseBlank.Enum[] multiLineArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(multiLineArray, CTClientDataImpl.MULTILINE$56);
        }
    }
    
    @Override
    public void setMultiLineArray(final int i, final STTrueFalseBlank.Enum multiLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MULTILINE$56, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(multiLine);
        }
    }
    
    @Override
    public void xsetMultiLineArray(final STTrueFalseBlank[] multiLineArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(multiLineArray, CTClientDataImpl.MULTILINE$56);
        }
    }
    
    @Override
    public void xsetMultiLineArray(final int i, final STTrueFalseBlank multiLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.MULTILINE$56, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(multiLine);
        }
    }
    
    @Override
    public void insertMultiLine(final int i, final STTrueFalseBlank.Enum multiLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.MULTILINE$56, i);
            target.setEnumValue(multiLine);
        }
    }
    
    @Override
    public void addMultiLine(final STTrueFalseBlank.Enum multiLine) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.MULTILINE$56);
            target.setEnumValue(multiLine);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewMultiLine(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.MULTILINE$56, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewMultiLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.MULTILINE$56);
            return target;
        }
    }
    
    @Override
    public void removeMultiLine(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.MULTILINE$56, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getVScrollList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VScrollList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getVScrollArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getVScrollArray(i);
                    CTClientDataImpl.this.setVScrollArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertVScroll(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getVScrollArray(i);
                    CTClientDataImpl.this.removeVScroll(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfVScrollArray();
                }
            }
            return new VScrollList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getVScrollArray() {
        return this.getEnumArray(CTClientDataImpl.VSCROLL$58, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getVScrollArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.VSCROLL$58, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetVScrollList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VScrollList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetVScrollArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetVScrollArray(i);
                    CTClientDataImpl.this.xsetVScrollArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewVScroll(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetVScrollArray(i);
                    CTClientDataImpl.this.removeVScroll(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfVScrollArray();
                }
            }
            return new VScrollList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetVScrollArray() {
        return this.xgetArray(CTClientDataImpl.VSCROLL$58, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetVScrollArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.VSCROLL$58, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfVScrollArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.VSCROLL$58);
        }
    }
    
    @Override
    public void setVScrollArray(final STTrueFalseBlank.Enum[] vScrollArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(vScrollArray, CTClientDataImpl.VSCROLL$58);
        }
    }
    
    @Override
    public void setVScrollArray(final int i, final STTrueFalseBlank.Enum vScroll) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.VSCROLL$58, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(vScroll);
        }
    }
    
    @Override
    public void xsetVScrollArray(final STTrueFalseBlank[] vScrollArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(vScrollArray, CTClientDataImpl.VSCROLL$58);
        }
    }
    
    @Override
    public void xsetVScrollArray(final int i, final STTrueFalseBlank vScroll) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.VSCROLL$58, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(vScroll);
        }
    }
    
    @Override
    public void insertVScroll(final int i, final STTrueFalseBlank.Enum vScroll) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.VSCROLL$58, i);
            target.setEnumValue(vScroll);
        }
    }
    
    @Override
    public void addVScroll(final STTrueFalseBlank.Enum vScroll) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.VSCROLL$58);
            target.setEnumValue(vScroll);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewVScroll(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.VSCROLL$58, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewVScroll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.VSCROLL$58);
            return target;
        }
    }
    
    @Override
    public void removeVScroll(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.VSCROLL$58, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getValidIdsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ValidIdsList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getValidIdsArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getValidIdsArray(i);
                    CTClientDataImpl.this.setValidIdsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertValidIds(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getValidIdsArray(i);
                    CTClientDataImpl.this.removeValidIds(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfValidIdsArray();
                }
            }
            return new ValidIdsList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getValidIdsArray() {
        return this.getEnumArray(CTClientDataImpl.VALIDIDS$60, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getValidIdsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.VALIDIDS$60, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetValidIdsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ValidIdsList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetValidIdsArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetValidIdsArray(i);
                    CTClientDataImpl.this.xsetValidIdsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewValidIds(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetValidIdsArray(i);
                    CTClientDataImpl.this.removeValidIds(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfValidIdsArray();
                }
            }
            return new ValidIdsList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetValidIdsArray() {
        return this.xgetArray(CTClientDataImpl.VALIDIDS$60, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetValidIdsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.VALIDIDS$60, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfValidIdsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.VALIDIDS$60);
        }
    }
    
    @Override
    public void setValidIdsArray(final STTrueFalseBlank.Enum[] validIdsArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(validIdsArray, CTClientDataImpl.VALIDIDS$60);
        }
    }
    
    @Override
    public void setValidIdsArray(final int i, final STTrueFalseBlank.Enum validIds) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.VALIDIDS$60, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(validIds);
        }
    }
    
    @Override
    public void xsetValidIdsArray(final STTrueFalseBlank[] validIdsArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(validIdsArray, CTClientDataImpl.VALIDIDS$60);
        }
    }
    
    @Override
    public void xsetValidIdsArray(final int i, final STTrueFalseBlank validIds) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.VALIDIDS$60, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(validIds);
        }
    }
    
    @Override
    public void insertValidIds(final int i, final STTrueFalseBlank.Enum validIds) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.VALIDIDS$60, i);
            target.setEnumValue(validIds);
        }
    }
    
    @Override
    public void addValidIds(final STTrueFalseBlank.Enum validIds) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.VALIDIDS$60);
            target.setEnumValue(validIds);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewValidIds(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.VALIDIDS$60, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewValidIds() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.VALIDIDS$60);
            return target;
        }
    }
    
    @Override
    public void removeValidIds(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.VALIDIDS$60, i);
        }
    }
    
    @Override
    public List<String> getFmlaRangeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaRangeList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getFmlaRangeArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getFmlaRangeArray(i);
                    CTClientDataImpl.this.setFmlaRangeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertFmlaRange(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getFmlaRangeArray(i);
                    CTClientDataImpl.this.removeFmlaRange(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaRangeArray();
                }
            }
            return new FmlaRangeList();
        }
    }
    
    @Override
    public String[] getFmlaRangeArray() {
        return this.getObjectArray(CTClientDataImpl.FMLARANGE$62, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getFmlaRangeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLARANGE$62, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetFmlaRangeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaRangeList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetFmlaRangeArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaRangeArray(i);
                    CTClientDataImpl.this.xsetFmlaRangeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewFmlaRange(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaRangeArray(i);
                    CTClientDataImpl.this.removeFmlaRange(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaRangeArray();
                }
            }
            return new FmlaRangeList();
        }
    }
    
    @Override
    public XmlString[] xgetFmlaRangeArray() {
        return this.xgetArray(CTClientDataImpl.FMLARANGE$62, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetFmlaRangeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLARANGE$62, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFmlaRangeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.FMLARANGE$62);
        }
    }
    
    @Override
    public void setFmlaRangeArray(final String[] fmlaRangeArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaRangeArray, CTClientDataImpl.FMLARANGE$62);
        }
    }
    
    @Override
    public void setFmlaRangeArray(final int i, final String fmlaRange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLARANGE$62, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fmlaRange);
        }
    }
    
    @Override
    public void xsetFmlaRangeArray(final XmlString[] fmlaRangeArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaRangeArray, CTClientDataImpl.FMLARANGE$62);
        }
    }
    
    @Override
    public void xsetFmlaRangeArray(final int i, final XmlString fmlaRange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLARANGE$62, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(fmlaRange);
        }
    }
    
    @Override
    public void insertFmlaRange(final int i, final String fmlaRange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.FMLARANGE$62, i);
            target.setStringValue(fmlaRange);
        }
    }
    
    @Override
    public void addFmlaRange(final String fmlaRange) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.FMLARANGE$62);
            target.setStringValue(fmlaRange);
        }
    }
    
    @Override
    public XmlString insertNewFmlaRange(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.FMLARANGE$62, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewFmlaRange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.FMLARANGE$62);
            return target;
        }
    }
    
    @Override
    public void removeFmlaRange(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.FMLARANGE$62, i);
        }
    }
    
    @Override
    public List<BigInteger> getWidthMinList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class WidthMinList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getWidthMinArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getWidthMinArray(i);
                    CTClientDataImpl.this.setWidthMinArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertWidthMin(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getWidthMinArray(i);
                    CTClientDataImpl.this.removeWidthMin(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfWidthMinArray();
                }
            }
            return new WidthMinList();
        }
    }
    
    @Override
    public BigInteger[] getWidthMinArray() {
        return this.getObjectArray(CTClientDataImpl.WIDTHMIN$64, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getWidthMinArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.WIDTHMIN$64, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetWidthMinList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class WidthMinList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetWidthMinArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetWidthMinArray(i);
                    CTClientDataImpl.this.xsetWidthMinArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewWidthMin(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetWidthMinArray(i);
                    CTClientDataImpl.this.removeWidthMin(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfWidthMinArray();
                }
            }
            return new WidthMinList();
        }
    }
    
    @Override
    public XmlInteger[] xgetWidthMinArray() {
        return this.xgetArray(CTClientDataImpl.WIDTHMIN$64, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetWidthMinArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.WIDTHMIN$64, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfWidthMinArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.WIDTHMIN$64);
        }
    }
    
    @Override
    public void setWidthMinArray(final BigInteger[] widthMinArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(widthMinArray, CTClientDataImpl.WIDTHMIN$64);
        }
    }
    
    @Override
    public void setWidthMinArray(final int i, final BigInteger widthMin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.WIDTHMIN$64, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(widthMin);
        }
    }
    
    @Override
    public void xsetWidthMinArray(final XmlInteger[] widthMinArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(widthMinArray, CTClientDataImpl.WIDTHMIN$64);
        }
    }
    
    @Override
    public void xsetWidthMinArray(final int i, final XmlInteger widthMin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.WIDTHMIN$64, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(widthMin);
        }
    }
    
    @Override
    public void insertWidthMin(final int i, final BigInteger widthMin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.WIDTHMIN$64, i);
            target.setBigIntegerValue(widthMin);
        }
    }
    
    @Override
    public void addWidthMin(final BigInteger widthMin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.WIDTHMIN$64);
            target.setBigIntegerValue(widthMin);
        }
    }
    
    @Override
    public XmlInteger insertNewWidthMin(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.WIDTHMIN$64, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewWidthMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.WIDTHMIN$64);
            return target;
        }
    }
    
    @Override
    public void removeWidthMin(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.WIDTHMIN$64, i);
        }
    }
    
    @Override
    public List<BigInteger> getSelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SelList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getSelArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getSelArray(i);
                    CTClientDataImpl.this.setSelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertSel(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getSelArray(i);
                    CTClientDataImpl.this.removeSel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfSelArray();
                }
            }
            return new SelList();
        }
    }
    
    @Override
    public BigInteger[] getSelArray() {
        return this.getObjectArray(CTClientDataImpl.SEL$66, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getSelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SEL$66, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetSelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SelList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetSelArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetSelArray(i);
                    CTClientDataImpl.this.xsetSelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewSel(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetSelArray(i);
                    CTClientDataImpl.this.removeSel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfSelArray();
                }
            }
            return new SelList();
        }
    }
    
    @Override
    public XmlInteger[] xgetSelArray() {
        return this.xgetArray(CTClientDataImpl.SEL$66, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetSelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.SEL$66, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSelArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.SEL$66);
        }
    }
    
    @Override
    public void setSelArray(final BigInteger[] selArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(selArray, CTClientDataImpl.SEL$66);
        }
    }
    
    @Override
    public void setSelArray(final int i, final BigInteger sel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SEL$66, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(sel);
        }
    }
    
    @Override
    public void xsetSelArray(final XmlInteger[] selArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(selArray, CTClientDataImpl.SEL$66);
        }
    }
    
    @Override
    public void xsetSelArray(final int i, final XmlInteger sel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.SEL$66, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(sel);
        }
    }
    
    @Override
    public void insertSel(final int i, final BigInteger sel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.SEL$66, i);
            target.setBigIntegerValue(sel);
        }
    }
    
    @Override
    public void addSel(final BigInteger sel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.SEL$66);
            target.setBigIntegerValue(sel);
        }
    }
    
    @Override
    public XmlInteger insertNewSel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.SEL$66, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewSel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.SEL$66);
            return target;
        }
    }
    
    @Override
    public void removeSel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.SEL$66, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getNoThreeD2List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NoThreeD2List extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getNoThreeD2Array(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getNoThreeD2Array(i);
                    CTClientDataImpl.this.setNoThreeD2Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertNoThreeD2(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getNoThreeD2Array(i);
                    CTClientDataImpl.this.removeNoThreeD2(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfNoThreeD2Array();
                }
            }
            return new NoThreeD2List();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getNoThreeD2Array() {
        return this.getEnumArray(CTClientDataImpl.NOTHREED2$68, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getNoThreeD2Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.NOTHREED2$68, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetNoThreeD2List() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NoThreeD2List extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetNoThreeD2Array(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetNoThreeD2Array(i);
                    CTClientDataImpl.this.xsetNoThreeD2Array(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewNoThreeD2(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetNoThreeD2Array(i);
                    CTClientDataImpl.this.removeNoThreeD2(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfNoThreeD2Array();
                }
            }
            return new NoThreeD2List();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetNoThreeD2Array() {
        return this.xgetArray(CTClientDataImpl.NOTHREED2$68, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetNoThreeD2Array(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.NOTHREED2$68, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNoThreeD2Array() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.NOTHREED2$68);
        }
    }
    
    @Override
    public void setNoThreeD2Array(final STTrueFalseBlank.Enum[] noThreeD2Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(noThreeD2Array, CTClientDataImpl.NOTHREED2$68);
        }
    }
    
    @Override
    public void setNoThreeD2Array(final int i, final STTrueFalseBlank.Enum noThreeD2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.NOTHREED2$68, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(noThreeD2);
        }
    }
    
    @Override
    public void xsetNoThreeD2Array(final STTrueFalseBlank[] noThreeD2Array) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(noThreeD2Array, CTClientDataImpl.NOTHREED2$68);
        }
    }
    
    @Override
    public void xsetNoThreeD2Array(final int i, final STTrueFalseBlank noThreeD2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.NOTHREED2$68, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(noThreeD2);
        }
    }
    
    @Override
    public void insertNoThreeD2(final int i, final STTrueFalseBlank.Enum noThreeD2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.NOTHREED2$68, i);
            target.setEnumValue(noThreeD2);
        }
    }
    
    @Override
    public void addNoThreeD2(final STTrueFalseBlank.Enum noThreeD2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.NOTHREED2$68);
            target.setEnumValue(noThreeD2);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewNoThreeD2(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.NOTHREED2$68, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewNoThreeD2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.NOTHREED2$68);
            return target;
        }
    }
    
    @Override
    public void removeNoThreeD2(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.NOTHREED2$68, i);
        }
    }
    
    @Override
    public List<String> getSelTypeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SelTypeList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getSelTypeArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getSelTypeArray(i);
                    CTClientDataImpl.this.setSelTypeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertSelType(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getSelTypeArray(i);
                    CTClientDataImpl.this.removeSelType(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfSelTypeArray();
                }
            }
            return new SelTypeList();
        }
    }
    
    @Override
    public String[] getSelTypeArray() {
        return this.getObjectArray(CTClientDataImpl.SELTYPE$70, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getSelTypeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SELTYPE$70, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetSelTypeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SelTypeList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetSelTypeArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetSelTypeArray(i);
                    CTClientDataImpl.this.xsetSelTypeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewSelType(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetSelTypeArray(i);
                    CTClientDataImpl.this.removeSelType(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfSelTypeArray();
                }
            }
            return new SelTypeList();
        }
    }
    
    @Override
    public XmlString[] xgetSelTypeArray() {
        return this.xgetArray(CTClientDataImpl.SELTYPE$70, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetSelTypeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.SELTYPE$70, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSelTypeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.SELTYPE$70);
        }
    }
    
    @Override
    public void setSelTypeArray(final String[] selTypeArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(selTypeArray, CTClientDataImpl.SELTYPE$70);
        }
    }
    
    @Override
    public void setSelTypeArray(final int i, final String selType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SELTYPE$70, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(selType);
        }
    }
    
    @Override
    public void xsetSelTypeArray(final XmlString[] selTypeArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(selTypeArray, CTClientDataImpl.SELTYPE$70);
        }
    }
    
    @Override
    public void xsetSelTypeArray(final int i, final XmlString selType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.SELTYPE$70, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(selType);
        }
    }
    
    @Override
    public void insertSelType(final int i, final String selType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.SELTYPE$70, i);
            target.setStringValue(selType);
        }
    }
    
    @Override
    public void addSelType(final String selType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.SELTYPE$70);
            target.setStringValue(selType);
        }
    }
    
    @Override
    public XmlString insertNewSelType(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.SELTYPE$70, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewSelType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.SELTYPE$70);
            return target;
        }
    }
    
    @Override
    public void removeSelType(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.SELTYPE$70, i);
        }
    }
    
    @Override
    public List<String> getMultiSelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MultiSelList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getMultiSelArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getMultiSelArray(i);
                    CTClientDataImpl.this.setMultiSelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertMultiSel(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getMultiSelArray(i);
                    CTClientDataImpl.this.removeMultiSel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMultiSelArray();
                }
            }
            return new MultiSelList();
        }
    }
    
    @Override
    public String[] getMultiSelArray() {
        return this.getObjectArray(CTClientDataImpl.MULTISEL$72, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getMultiSelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MULTISEL$72, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetMultiSelList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MultiSelList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetMultiSelArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetMultiSelArray(i);
                    CTClientDataImpl.this.xsetMultiSelArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewMultiSel(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetMultiSelArray(i);
                    CTClientDataImpl.this.removeMultiSel(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMultiSelArray();
                }
            }
            return new MultiSelList();
        }
    }
    
    @Override
    public XmlString[] xgetMultiSelArray() {
        return this.xgetArray(CTClientDataImpl.MULTISEL$72, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetMultiSelArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.MULTISEL$72, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMultiSelArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.MULTISEL$72);
        }
    }
    
    @Override
    public void setMultiSelArray(final String[] multiSelArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(multiSelArray, CTClientDataImpl.MULTISEL$72);
        }
    }
    
    @Override
    public void setMultiSelArray(final int i, final String multiSel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MULTISEL$72, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(multiSel);
        }
    }
    
    @Override
    public void xsetMultiSelArray(final XmlString[] multiSelArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(multiSelArray, CTClientDataImpl.MULTISEL$72);
        }
    }
    
    @Override
    public void xsetMultiSelArray(final int i, final XmlString multiSel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.MULTISEL$72, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(multiSel);
        }
    }
    
    @Override
    public void insertMultiSel(final int i, final String multiSel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.MULTISEL$72, i);
            target.setStringValue(multiSel);
        }
    }
    
    @Override
    public void addMultiSel(final String multiSel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.MULTISEL$72);
            target.setStringValue(multiSel);
        }
    }
    
    @Override
    public XmlString insertNewMultiSel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.MULTISEL$72, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewMultiSel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.MULTISEL$72);
            return target;
        }
    }
    
    @Override
    public void removeMultiSel(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.MULTISEL$72, i);
        }
    }
    
    @Override
    public List<String> getLCTList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LCTList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getLCTArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getLCTArray(i);
                    CTClientDataImpl.this.setLCTArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertLCT(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getLCTArray(i);
                    CTClientDataImpl.this.removeLCT(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfLCTArray();
                }
            }
            return new LCTList();
        }
    }
    
    @Override
    public String[] getLCTArray() {
        return this.getObjectArray(CTClientDataImpl.LCT$74, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getLCTArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.LCT$74, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetLCTList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LCTList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetLCTArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetLCTArray(i);
                    CTClientDataImpl.this.xsetLCTArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewLCT(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetLCTArray(i);
                    CTClientDataImpl.this.removeLCT(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfLCTArray();
                }
            }
            return new LCTList();
        }
    }
    
    @Override
    public XmlString[] xgetLCTArray() {
        return this.xgetArray(CTClientDataImpl.LCT$74, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetLCTArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.LCT$74, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLCTArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.LCT$74);
        }
    }
    
    @Override
    public void setLCTArray(final String[] lctArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(lctArray, CTClientDataImpl.LCT$74);
        }
    }
    
    @Override
    public void setLCTArray(final int i, final String lct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.LCT$74, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(lct);
        }
    }
    
    @Override
    public void xsetLCTArray(final XmlString[] lctArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(lctArray, CTClientDataImpl.LCT$74);
        }
    }
    
    @Override
    public void xsetLCTArray(final int i, final XmlString lct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.LCT$74, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(lct);
        }
    }
    
    @Override
    public void insertLCT(final int i, final String lct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.LCT$74, i);
            target.setStringValue(lct);
        }
    }
    
    @Override
    public void addLCT(final String lct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.LCT$74);
            target.setStringValue(lct);
        }
    }
    
    @Override
    public XmlString insertNewLCT(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.LCT$74, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewLCT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.LCT$74);
            return target;
        }
    }
    
    @Override
    public void removeLCT(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.LCT$74, i);
        }
    }
    
    @Override
    public List<String> getListItemList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ListItemList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getListItemArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getListItemArray(i);
                    CTClientDataImpl.this.setListItemArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertListItem(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getListItemArray(i);
                    CTClientDataImpl.this.removeListItem(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfListItemArray();
                }
            }
            return new ListItemList();
        }
    }
    
    @Override
    public String[] getListItemArray() {
        return this.getObjectArray(CTClientDataImpl.LISTITEM$76, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getListItemArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.LISTITEM$76, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetListItemList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ListItemList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetListItemArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetListItemArray(i);
                    CTClientDataImpl.this.xsetListItemArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewListItem(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetListItemArray(i);
                    CTClientDataImpl.this.removeListItem(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfListItemArray();
                }
            }
            return new ListItemList();
        }
    }
    
    @Override
    public XmlString[] xgetListItemArray() {
        return this.xgetArray(CTClientDataImpl.LISTITEM$76, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetListItemArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.LISTITEM$76, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfListItemArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.LISTITEM$76);
        }
    }
    
    @Override
    public void setListItemArray(final String[] listItemArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(listItemArray, CTClientDataImpl.LISTITEM$76);
        }
    }
    
    @Override
    public void setListItemArray(final int i, final String listItem) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.LISTITEM$76, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(listItem);
        }
    }
    
    @Override
    public void xsetListItemArray(final XmlString[] listItemArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(listItemArray, CTClientDataImpl.LISTITEM$76);
        }
    }
    
    @Override
    public void xsetListItemArray(final int i, final XmlString listItem) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.LISTITEM$76, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(listItem);
        }
    }
    
    @Override
    public void insertListItem(final int i, final String listItem) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.LISTITEM$76, i);
            target.setStringValue(listItem);
        }
    }
    
    @Override
    public void addListItem(final String listItem) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.LISTITEM$76);
            target.setStringValue(listItem);
        }
    }
    
    @Override
    public XmlString insertNewListItem(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.LISTITEM$76, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewListItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.LISTITEM$76);
            return target;
        }
    }
    
    @Override
    public void removeListItem(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.LISTITEM$76, i);
        }
    }
    
    @Override
    public List<String> getDropStyleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DropStyleList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getDropStyleArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getDropStyleArray(i);
                    CTClientDataImpl.this.setDropStyleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertDropStyle(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getDropStyleArray(i);
                    CTClientDataImpl.this.removeDropStyle(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDropStyleArray();
                }
            }
            return new DropStyleList();
        }
    }
    
    @Override
    public String[] getDropStyleArray() {
        return this.getObjectArray(CTClientDataImpl.DROPSTYLE$78, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getDropStyleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DROPSTYLE$78, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetDropStyleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DropStyleList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetDropStyleArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetDropStyleArray(i);
                    CTClientDataImpl.this.xsetDropStyleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewDropStyle(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetDropStyleArray(i);
                    CTClientDataImpl.this.removeDropStyle(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDropStyleArray();
                }
            }
            return new DropStyleList();
        }
    }
    
    @Override
    public XmlString[] xgetDropStyleArray() {
        return this.xgetArray(CTClientDataImpl.DROPSTYLE$78, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetDropStyleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.DROPSTYLE$78, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDropStyleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.DROPSTYLE$78);
        }
    }
    
    @Override
    public void setDropStyleArray(final String[] dropStyleArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(dropStyleArray, CTClientDataImpl.DROPSTYLE$78);
        }
    }
    
    @Override
    public void setDropStyleArray(final int i, final String dropStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DROPSTYLE$78, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(dropStyle);
        }
    }
    
    @Override
    public void xsetDropStyleArray(final XmlString[] dropStyleArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(dropStyleArray, CTClientDataImpl.DROPSTYLE$78);
        }
    }
    
    @Override
    public void xsetDropStyleArray(final int i, final XmlString dropStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.DROPSTYLE$78, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(dropStyle);
        }
    }
    
    @Override
    public void insertDropStyle(final int i, final String dropStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.DROPSTYLE$78, i);
            target.setStringValue(dropStyle);
        }
    }
    
    @Override
    public void addDropStyle(final String dropStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.DROPSTYLE$78);
            target.setStringValue(dropStyle);
        }
    }
    
    @Override
    public XmlString insertNewDropStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.DROPSTYLE$78, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewDropStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.DROPSTYLE$78);
            return target;
        }
    }
    
    @Override
    public void removeDropStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.DROPSTYLE$78, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getColoredList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ColoredList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getColoredArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getColoredArray(i);
                    CTClientDataImpl.this.setColoredArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertColored(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getColoredArray(i);
                    CTClientDataImpl.this.removeColored(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfColoredArray();
                }
            }
            return new ColoredList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getColoredArray() {
        return this.getEnumArray(CTClientDataImpl.COLORED$80, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getColoredArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.COLORED$80, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetColoredList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ColoredList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetColoredArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetColoredArray(i);
                    CTClientDataImpl.this.xsetColoredArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewColored(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetColoredArray(i);
                    CTClientDataImpl.this.removeColored(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfColoredArray();
                }
            }
            return new ColoredList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetColoredArray() {
        return this.xgetArray(CTClientDataImpl.COLORED$80, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetColoredArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.COLORED$80, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfColoredArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.COLORED$80);
        }
    }
    
    @Override
    public void setColoredArray(final STTrueFalseBlank.Enum[] coloredArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(coloredArray, CTClientDataImpl.COLORED$80);
        }
    }
    
    @Override
    public void setColoredArray(final int i, final STTrueFalseBlank.Enum colored) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.COLORED$80, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(colored);
        }
    }
    
    @Override
    public void xsetColoredArray(final STTrueFalseBlank[] coloredArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(coloredArray, CTClientDataImpl.COLORED$80);
        }
    }
    
    @Override
    public void xsetColoredArray(final int i, final STTrueFalseBlank colored) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.COLORED$80, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(colored);
        }
    }
    
    @Override
    public void insertColored(final int i, final STTrueFalseBlank.Enum colored) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.COLORED$80, i);
            target.setEnumValue(colored);
        }
    }
    
    @Override
    public void addColored(final STTrueFalseBlank.Enum colored) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.COLORED$80);
            target.setEnumValue(colored);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewColored(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.COLORED$80, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewColored() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.COLORED$80);
            return target;
        }
    }
    
    @Override
    public void removeColored(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.COLORED$80, i);
        }
    }
    
    @Override
    public List<BigInteger> getDropLinesList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DropLinesList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getDropLinesArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getDropLinesArray(i);
                    CTClientDataImpl.this.setDropLinesArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertDropLines(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getDropLinesArray(i);
                    CTClientDataImpl.this.removeDropLines(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDropLinesArray();
                }
            }
            return new DropLinesList();
        }
    }
    
    @Override
    public BigInteger[] getDropLinesArray() {
        return this.getObjectArray(CTClientDataImpl.DROPLINES$82, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getDropLinesArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DROPLINES$82, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetDropLinesList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DropLinesList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetDropLinesArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetDropLinesArray(i);
                    CTClientDataImpl.this.xsetDropLinesArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewDropLines(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetDropLinesArray(i);
                    CTClientDataImpl.this.removeDropLines(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDropLinesArray();
                }
            }
            return new DropLinesList();
        }
    }
    
    @Override
    public XmlInteger[] xgetDropLinesArray() {
        return this.xgetArray(CTClientDataImpl.DROPLINES$82, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetDropLinesArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.DROPLINES$82, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDropLinesArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.DROPLINES$82);
        }
    }
    
    @Override
    public void setDropLinesArray(final BigInteger[] dropLinesArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(dropLinesArray, CTClientDataImpl.DROPLINES$82);
        }
    }
    
    @Override
    public void setDropLinesArray(final int i, final BigInteger dropLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DROPLINES$82, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(dropLines);
        }
    }
    
    @Override
    public void xsetDropLinesArray(final XmlInteger[] dropLinesArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(dropLinesArray, CTClientDataImpl.DROPLINES$82);
        }
    }
    
    @Override
    public void xsetDropLinesArray(final int i, final XmlInteger dropLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.DROPLINES$82, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(dropLines);
        }
    }
    
    @Override
    public void insertDropLines(final int i, final BigInteger dropLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.DROPLINES$82, i);
            target.setBigIntegerValue(dropLines);
        }
    }
    
    @Override
    public void addDropLines(final BigInteger dropLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.DROPLINES$82);
            target.setBigIntegerValue(dropLines);
        }
    }
    
    @Override
    public XmlInteger insertNewDropLines(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.DROPLINES$82, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewDropLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.DROPLINES$82);
            return target;
        }
    }
    
    @Override
    public void removeDropLines(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.DROPLINES$82, i);
        }
    }
    
    @Override
    public List<BigInteger> getCheckedList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CheckedList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getCheckedArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getCheckedArray(i);
                    CTClientDataImpl.this.setCheckedArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertChecked(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getCheckedArray(i);
                    CTClientDataImpl.this.removeChecked(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfCheckedArray();
                }
            }
            return new CheckedList();
        }
    }
    
    @Override
    public BigInteger[] getCheckedArray() {
        return this.getObjectArray(CTClientDataImpl.CHECKED$84, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getCheckedArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.CHECKED$84, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetCheckedList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CheckedList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetCheckedArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetCheckedArray(i);
                    CTClientDataImpl.this.xsetCheckedArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewChecked(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetCheckedArray(i);
                    CTClientDataImpl.this.removeChecked(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfCheckedArray();
                }
            }
            return new CheckedList();
        }
    }
    
    @Override
    public XmlInteger[] xgetCheckedArray() {
        return this.xgetArray(CTClientDataImpl.CHECKED$84, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetCheckedArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.CHECKED$84, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCheckedArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.CHECKED$84);
        }
    }
    
    @Override
    public void setCheckedArray(final BigInteger[] checkedArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(checkedArray, CTClientDataImpl.CHECKED$84);
        }
    }
    
    @Override
    public void setCheckedArray(final int i, final BigInteger checked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.CHECKED$84, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(checked);
        }
    }
    
    @Override
    public void xsetCheckedArray(final XmlInteger[] checkedArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(checkedArray, CTClientDataImpl.CHECKED$84);
        }
    }
    
    @Override
    public void xsetCheckedArray(final int i, final XmlInteger checked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.CHECKED$84, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(checked);
        }
    }
    
    @Override
    public void insertChecked(final int i, final BigInteger checked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.CHECKED$84, i);
            target.setBigIntegerValue(checked);
        }
    }
    
    @Override
    public void addChecked(final BigInteger checked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.CHECKED$84);
            target.setBigIntegerValue(checked);
        }
    }
    
    @Override
    public XmlInteger insertNewChecked(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.CHECKED$84, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewChecked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.CHECKED$84);
            return target;
        }
    }
    
    @Override
    public void removeChecked(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.CHECKED$84, i);
        }
    }
    
    @Override
    public List<String> getFmlaLinkList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaLinkList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getFmlaLinkArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getFmlaLinkArray(i);
                    CTClientDataImpl.this.setFmlaLinkArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertFmlaLink(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getFmlaLinkArray(i);
                    CTClientDataImpl.this.removeFmlaLink(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaLinkArray();
                }
            }
            return new FmlaLinkList();
        }
    }
    
    @Override
    public String[] getFmlaLinkArray() {
        return this.getObjectArray(CTClientDataImpl.FMLALINK$86, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getFmlaLinkArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLALINK$86, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetFmlaLinkList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaLinkList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetFmlaLinkArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaLinkArray(i);
                    CTClientDataImpl.this.xsetFmlaLinkArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewFmlaLink(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaLinkArray(i);
                    CTClientDataImpl.this.removeFmlaLink(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaLinkArray();
                }
            }
            return new FmlaLinkList();
        }
    }
    
    @Override
    public XmlString[] xgetFmlaLinkArray() {
        return this.xgetArray(CTClientDataImpl.FMLALINK$86, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetFmlaLinkArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLALINK$86, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFmlaLinkArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.FMLALINK$86);
        }
    }
    
    @Override
    public void setFmlaLinkArray(final String[] fmlaLinkArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaLinkArray, CTClientDataImpl.FMLALINK$86);
        }
    }
    
    @Override
    public void setFmlaLinkArray(final int i, final String fmlaLink) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLALINK$86, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fmlaLink);
        }
    }
    
    @Override
    public void xsetFmlaLinkArray(final XmlString[] fmlaLinkArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaLinkArray, CTClientDataImpl.FMLALINK$86);
        }
    }
    
    @Override
    public void xsetFmlaLinkArray(final int i, final XmlString fmlaLink) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLALINK$86, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(fmlaLink);
        }
    }
    
    @Override
    public void insertFmlaLink(final int i, final String fmlaLink) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.FMLALINK$86, i);
            target.setStringValue(fmlaLink);
        }
    }
    
    @Override
    public void addFmlaLink(final String fmlaLink) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.FMLALINK$86);
            target.setStringValue(fmlaLink);
        }
    }
    
    @Override
    public XmlString insertNewFmlaLink(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.FMLALINK$86, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewFmlaLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.FMLALINK$86);
            return target;
        }
    }
    
    @Override
    public void removeFmlaLink(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.FMLALINK$86, i);
        }
    }
    
    @Override
    public List<String> getFmlaPictList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaPictList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getFmlaPictArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getFmlaPictArray(i);
                    CTClientDataImpl.this.setFmlaPictArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertFmlaPict(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getFmlaPictArray(i);
                    CTClientDataImpl.this.removeFmlaPict(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaPictArray();
                }
            }
            return new FmlaPictList();
        }
    }
    
    @Override
    public String[] getFmlaPictArray() {
        return this.getObjectArray(CTClientDataImpl.FMLAPICT$88, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getFmlaPictArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLAPICT$88, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetFmlaPictList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaPictList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetFmlaPictArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaPictArray(i);
                    CTClientDataImpl.this.xsetFmlaPictArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewFmlaPict(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaPictArray(i);
                    CTClientDataImpl.this.removeFmlaPict(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaPictArray();
                }
            }
            return new FmlaPictList();
        }
    }
    
    @Override
    public XmlString[] xgetFmlaPictArray() {
        return this.xgetArray(CTClientDataImpl.FMLAPICT$88, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetFmlaPictArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLAPICT$88, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFmlaPictArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.FMLAPICT$88);
        }
    }
    
    @Override
    public void setFmlaPictArray(final String[] fmlaPictArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaPictArray, CTClientDataImpl.FMLAPICT$88);
        }
    }
    
    @Override
    public void setFmlaPictArray(final int i, final String fmlaPict) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLAPICT$88, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fmlaPict);
        }
    }
    
    @Override
    public void xsetFmlaPictArray(final XmlString[] fmlaPictArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaPictArray, CTClientDataImpl.FMLAPICT$88);
        }
    }
    
    @Override
    public void xsetFmlaPictArray(final int i, final XmlString fmlaPict) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLAPICT$88, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(fmlaPict);
        }
    }
    
    @Override
    public void insertFmlaPict(final int i, final String fmlaPict) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.FMLAPICT$88, i);
            target.setStringValue(fmlaPict);
        }
    }
    
    @Override
    public void addFmlaPict(final String fmlaPict) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.FMLAPICT$88);
            target.setStringValue(fmlaPict);
        }
    }
    
    @Override
    public XmlString insertNewFmlaPict(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.FMLAPICT$88, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewFmlaPict() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.FMLAPICT$88);
            return target;
        }
    }
    
    @Override
    public void removeFmlaPict(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.FMLAPICT$88, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getNoThreeDList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NoThreeDList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getNoThreeDArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getNoThreeDArray(i);
                    CTClientDataImpl.this.setNoThreeDArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertNoThreeD(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getNoThreeDArray(i);
                    CTClientDataImpl.this.removeNoThreeD(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfNoThreeDArray();
                }
            }
            return new NoThreeDList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getNoThreeDArray() {
        return this.getEnumArray(CTClientDataImpl.NOTHREED$90, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getNoThreeDArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.NOTHREED$90, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetNoThreeDList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NoThreeDList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetNoThreeDArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetNoThreeDArray(i);
                    CTClientDataImpl.this.xsetNoThreeDArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewNoThreeD(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetNoThreeDArray(i);
                    CTClientDataImpl.this.removeNoThreeD(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfNoThreeDArray();
                }
            }
            return new NoThreeDList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetNoThreeDArray() {
        return this.xgetArray(CTClientDataImpl.NOTHREED$90, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetNoThreeDArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.NOTHREED$90, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNoThreeDArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.NOTHREED$90);
        }
    }
    
    @Override
    public void setNoThreeDArray(final STTrueFalseBlank.Enum[] noThreeDArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(noThreeDArray, CTClientDataImpl.NOTHREED$90);
        }
    }
    
    @Override
    public void setNoThreeDArray(final int i, final STTrueFalseBlank.Enum noThreeD) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.NOTHREED$90, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(noThreeD);
        }
    }
    
    @Override
    public void xsetNoThreeDArray(final STTrueFalseBlank[] noThreeDArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(noThreeDArray, CTClientDataImpl.NOTHREED$90);
        }
    }
    
    @Override
    public void xsetNoThreeDArray(final int i, final STTrueFalseBlank noThreeD) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.NOTHREED$90, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(noThreeD);
        }
    }
    
    @Override
    public void insertNoThreeD(final int i, final STTrueFalseBlank.Enum noThreeD) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.NOTHREED$90, i);
            target.setEnumValue(noThreeD);
        }
    }
    
    @Override
    public void addNoThreeD(final STTrueFalseBlank.Enum noThreeD) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.NOTHREED$90);
            target.setEnumValue(noThreeD);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewNoThreeD(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.NOTHREED$90, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewNoThreeD() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.NOTHREED$90);
            return target;
        }
    }
    
    @Override
    public void removeNoThreeD(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.NOTHREED$90, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getFirstButtonList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FirstButtonList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getFirstButtonArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getFirstButtonArray(i);
                    CTClientDataImpl.this.setFirstButtonArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertFirstButton(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getFirstButtonArray(i);
                    CTClientDataImpl.this.removeFirstButton(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFirstButtonArray();
                }
            }
            return new FirstButtonList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getFirstButtonArray() {
        return this.getEnumArray(CTClientDataImpl.FIRSTBUTTON$92, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getFirstButtonArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FIRSTBUTTON$92, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetFirstButtonList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FirstButtonList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetFirstButtonArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetFirstButtonArray(i);
                    CTClientDataImpl.this.xsetFirstButtonArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewFirstButton(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetFirstButtonArray(i);
                    CTClientDataImpl.this.removeFirstButton(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFirstButtonArray();
                }
            }
            return new FirstButtonList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetFirstButtonArray() {
        return this.xgetArray(CTClientDataImpl.FIRSTBUTTON$92, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetFirstButtonArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.FIRSTBUTTON$92, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFirstButtonArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.FIRSTBUTTON$92);
        }
    }
    
    @Override
    public void setFirstButtonArray(final STTrueFalseBlank.Enum[] firstButtonArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(firstButtonArray, CTClientDataImpl.FIRSTBUTTON$92);
        }
    }
    
    @Override
    public void setFirstButtonArray(final int i, final STTrueFalseBlank.Enum firstButton) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FIRSTBUTTON$92, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(firstButton);
        }
    }
    
    @Override
    public void xsetFirstButtonArray(final STTrueFalseBlank[] firstButtonArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(firstButtonArray, CTClientDataImpl.FIRSTBUTTON$92);
        }
    }
    
    @Override
    public void xsetFirstButtonArray(final int i, final STTrueFalseBlank firstButton) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.FIRSTBUTTON$92, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(firstButton);
        }
    }
    
    @Override
    public void insertFirstButton(final int i, final STTrueFalseBlank.Enum firstButton) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.FIRSTBUTTON$92, i);
            target.setEnumValue(firstButton);
        }
    }
    
    @Override
    public void addFirstButton(final STTrueFalseBlank.Enum firstButton) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.FIRSTBUTTON$92);
            target.setEnumValue(firstButton);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewFirstButton(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.FIRSTBUTTON$92, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewFirstButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.FIRSTBUTTON$92);
            return target;
        }
    }
    
    @Override
    public void removeFirstButton(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.FIRSTBUTTON$92, i);
        }
    }
    
    @Override
    public List<String> getFmlaGroupList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaGroupList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getFmlaGroupArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getFmlaGroupArray(i);
                    CTClientDataImpl.this.setFmlaGroupArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertFmlaGroup(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getFmlaGroupArray(i);
                    CTClientDataImpl.this.removeFmlaGroup(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaGroupArray();
                }
            }
            return new FmlaGroupList();
        }
    }
    
    @Override
    public String[] getFmlaGroupArray() {
        return this.getObjectArray(CTClientDataImpl.FMLAGROUP$94, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getFmlaGroupArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLAGROUP$94, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetFmlaGroupList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaGroupList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetFmlaGroupArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaGroupArray(i);
                    CTClientDataImpl.this.xsetFmlaGroupArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewFmlaGroup(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaGroupArray(i);
                    CTClientDataImpl.this.removeFmlaGroup(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaGroupArray();
                }
            }
            return new FmlaGroupList();
        }
    }
    
    @Override
    public XmlString[] xgetFmlaGroupArray() {
        return this.xgetArray(CTClientDataImpl.FMLAGROUP$94, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetFmlaGroupArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLAGROUP$94, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFmlaGroupArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.FMLAGROUP$94);
        }
    }
    
    @Override
    public void setFmlaGroupArray(final String[] fmlaGroupArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaGroupArray, CTClientDataImpl.FMLAGROUP$94);
        }
    }
    
    @Override
    public void setFmlaGroupArray(final int i, final String fmlaGroup) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLAGROUP$94, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fmlaGroup);
        }
    }
    
    @Override
    public void xsetFmlaGroupArray(final XmlString[] fmlaGroupArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaGroupArray, CTClientDataImpl.FMLAGROUP$94);
        }
    }
    
    @Override
    public void xsetFmlaGroupArray(final int i, final XmlString fmlaGroup) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLAGROUP$94, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(fmlaGroup);
        }
    }
    
    @Override
    public void insertFmlaGroup(final int i, final String fmlaGroup) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.FMLAGROUP$94, i);
            target.setStringValue(fmlaGroup);
        }
    }
    
    @Override
    public void addFmlaGroup(final String fmlaGroup) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.FMLAGROUP$94);
            target.setStringValue(fmlaGroup);
        }
    }
    
    @Override
    public XmlString insertNewFmlaGroup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.FMLAGROUP$94, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewFmlaGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.FMLAGROUP$94);
            return target;
        }
    }
    
    @Override
    public void removeFmlaGroup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.FMLAGROUP$94, i);
        }
    }
    
    @Override
    public List<BigInteger> getValList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ValList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getValArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getValArray(i);
                    CTClientDataImpl.this.setValArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertVal(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getValArray(i);
                    CTClientDataImpl.this.removeVal(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfValArray();
                }
            }
            return new ValList();
        }
    }
    
    @Override
    public BigInteger[] getValArray() {
        return this.getObjectArray(CTClientDataImpl.VAL$96, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getValArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.VAL$96, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetValList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ValList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetValArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetValArray(i);
                    CTClientDataImpl.this.xsetValArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewVal(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetValArray(i);
                    CTClientDataImpl.this.removeVal(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfValArray();
                }
            }
            return new ValList();
        }
    }
    
    @Override
    public XmlInteger[] xgetValArray() {
        return this.xgetArray(CTClientDataImpl.VAL$96, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetValArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.VAL$96, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfValArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.VAL$96);
        }
    }
    
    @Override
    public void setValArray(final BigInteger[] valArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(valArray, CTClientDataImpl.VAL$96);
        }
    }
    
    @Override
    public void setValArray(final int i, final BigInteger val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.VAL$96, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(val);
        }
    }
    
    @Override
    public void xsetValArray(final XmlInteger[] valArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(valArray, CTClientDataImpl.VAL$96);
        }
    }
    
    @Override
    public void xsetValArray(final int i, final XmlInteger val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.VAL$96, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(val);
        }
    }
    
    @Override
    public void insertVal(final int i, final BigInteger val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.VAL$96, i);
            target.setBigIntegerValue(val);
        }
    }
    
    @Override
    public void addVal(final BigInteger val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.VAL$96);
            target.setBigIntegerValue(val);
        }
    }
    
    @Override
    public XmlInteger insertNewVal(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.VAL$96, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.VAL$96);
            return target;
        }
    }
    
    @Override
    public void removeVal(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.VAL$96, i);
        }
    }
    
    @Override
    public List<BigInteger> getMinList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MinList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getMinArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getMinArray(i);
                    CTClientDataImpl.this.setMinArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertMin(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getMinArray(i);
                    CTClientDataImpl.this.removeMin(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMinArray();
                }
            }
            return new MinList();
        }
    }
    
    @Override
    public BigInteger[] getMinArray() {
        return this.getObjectArray(CTClientDataImpl.MIN$98, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getMinArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MIN$98, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetMinList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MinList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetMinArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetMinArray(i);
                    CTClientDataImpl.this.xsetMinArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewMin(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetMinArray(i);
                    CTClientDataImpl.this.removeMin(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMinArray();
                }
            }
            return new MinList();
        }
    }
    
    @Override
    public XmlInteger[] xgetMinArray() {
        return this.xgetArray(CTClientDataImpl.MIN$98, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetMinArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.MIN$98, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMinArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.MIN$98);
        }
    }
    
    @Override
    public void setMinArray(final BigInteger[] minArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(minArray, CTClientDataImpl.MIN$98);
        }
    }
    
    @Override
    public void setMinArray(final int i, final BigInteger min) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MIN$98, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(min);
        }
    }
    
    @Override
    public void xsetMinArray(final XmlInteger[] minArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(minArray, CTClientDataImpl.MIN$98);
        }
    }
    
    @Override
    public void xsetMinArray(final int i, final XmlInteger min) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.MIN$98, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(min);
        }
    }
    
    @Override
    public void insertMin(final int i, final BigInteger min) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.MIN$98, i);
            target.setBigIntegerValue(min);
        }
    }
    
    @Override
    public void addMin(final BigInteger min) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.MIN$98);
            target.setBigIntegerValue(min);
        }
    }
    
    @Override
    public XmlInteger insertNewMin(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.MIN$98, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.MIN$98);
            return target;
        }
    }
    
    @Override
    public void removeMin(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.MIN$98, i);
        }
    }
    
    @Override
    public List<BigInteger> getMaxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MaxList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getMaxArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getMaxArray(i);
                    CTClientDataImpl.this.setMaxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertMax(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getMaxArray(i);
                    CTClientDataImpl.this.removeMax(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMaxArray();
                }
            }
            return new MaxList();
        }
    }
    
    @Override
    public BigInteger[] getMaxArray() {
        return this.getObjectArray(CTClientDataImpl.MAX$100, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getMaxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MAX$100, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetMaxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MaxList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetMaxArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetMaxArray(i);
                    CTClientDataImpl.this.xsetMaxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewMax(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetMaxArray(i);
                    CTClientDataImpl.this.removeMax(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMaxArray();
                }
            }
            return new MaxList();
        }
    }
    
    @Override
    public XmlInteger[] xgetMaxArray() {
        return this.xgetArray(CTClientDataImpl.MAX$100, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetMaxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.MAX$100, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMaxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.MAX$100);
        }
    }
    
    @Override
    public void setMaxArray(final BigInteger[] maxArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(maxArray, CTClientDataImpl.MAX$100);
        }
    }
    
    @Override
    public void setMaxArray(final int i, final BigInteger max) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MAX$100, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(max);
        }
    }
    
    @Override
    public void xsetMaxArray(final XmlInteger[] maxArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(maxArray, CTClientDataImpl.MAX$100);
        }
    }
    
    @Override
    public void xsetMaxArray(final int i, final XmlInteger max) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.MAX$100, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(max);
        }
    }
    
    @Override
    public void insertMax(final int i, final BigInteger max) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.MAX$100, i);
            target.setBigIntegerValue(max);
        }
    }
    
    @Override
    public void addMax(final BigInteger max) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.MAX$100);
            target.setBigIntegerValue(max);
        }
    }
    
    @Override
    public XmlInteger insertNewMax(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.MAX$100, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.MAX$100);
            return target;
        }
    }
    
    @Override
    public void removeMax(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.MAX$100, i);
        }
    }
    
    @Override
    public List<BigInteger> getIncList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class IncList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getIncArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getIncArray(i);
                    CTClientDataImpl.this.setIncArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertInc(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getIncArray(i);
                    CTClientDataImpl.this.removeInc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfIncArray();
                }
            }
            return new IncList();
        }
    }
    
    @Override
    public BigInteger[] getIncArray() {
        return this.getObjectArray(CTClientDataImpl.INC$102, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getIncArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.INC$102, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetIncList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class IncList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetIncArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetIncArray(i);
                    CTClientDataImpl.this.xsetIncArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewInc(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetIncArray(i);
                    CTClientDataImpl.this.removeInc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfIncArray();
                }
            }
            return new IncList();
        }
    }
    
    @Override
    public XmlInteger[] xgetIncArray() {
        return this.xgetArray(CTClientDataImpl.INC$102, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetIncArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.INC$102, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfIncArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.INC$102);
        }
    }
    
    @Override
    public void setIncArray(final BigInteger[] incArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(incArray, CTClientDataImpl.INC$102);
        }
    }
    
    @Override
    public void setIncArray(final int i, final BigInteger inc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.INC$102, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(inc);
        }
    }
    
    @Override
    public void xsetIncArray(final XmlInteger[] incArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(incArray, CTClientDataImpl.INC$102);
        }
    }
    
    @Override
    public void xsetIncArray(final int i, final XmlInteger inc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.INC$102, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(inc);
        }
    }
    
    @Override
    public void insertInc(final int i, final BigInteger inc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.INC$102, i);
            target.setBigIntegerValue(inc);
        }
    }
    
    @Override
    public void addInc(final BigInteger inc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.INC$102);
            target.setBigIntegerValue(inc);
        }
    }
    
    @Override
    public XmlInteger insertNewInc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.INC$102, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewInc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.INC$102);
            return target;
        }
    }
    
    @Override
    public void removeInc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.INC$102, i);
        }
    }
    
    @Override
    public List<BigInteger> getPageList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PageList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getPageArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getPageArray(i);
                    CTClientDataImpl.this.setPageArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertPage(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getPageArray(i);
                    CTClientDataImpl.this.removePage(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfPageArray();
                }
            }
            return new PageList();
        }
    }
    
    @Override
    public BigInteger[] getPageArray() {
        return this.getObjectArray(CTClientDataImpl.PAGE$104, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getPageArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.PAGE$104, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetPageList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PageList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetPageArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetPageArray(i);
                    CTClientDataImpl.this.xsetPageArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewPage(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetPageArray(i);
                    CTClientDataImpl.this.removePage(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfPageArray();
                }
            }
            return new PageList();
        }
    }
    
    @Override
    public XmlInteger[] xgetPageArray() {
        return this.xgetArray(CTClientDataImpl.PAGE$104, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetPageArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.PAGE$104, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPageArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.PAGE$104);
        }
    }
    
    @Override
    public void setPageArray(final BigInteger[] pageArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(pageArray, CTClientDataImpl.PAGE$104);
        }
    }
    
    @Override
    public void setPageArray(final int i, final BigInteger page) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.PAGE$104, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(page);
        }
    }
    
    @Override
    public void xsetPageArray(final XmlInteger[] pageArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(pageArray, CTClientDataImpl.PAGE$104);
        }
    }
    
    @Override
    public void xsetPageArray(final int i, final XmlInteger page) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.PAGE$104, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(page);
        }
    }
    
    @Override
    public void insertPage(final int i, final BigInteger page) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.PAGE$104, i);
            target.setBigIntegerValue(page);
        }
    }
    
    @Override
    public void addPage(final BigInteger page) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.PAGE$104);
            target.setBigIntegerValue(page);
        }
    }
    
    @Override
    public XmlInteger insertNewPage(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.PAGE$104, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.PAGE$104);
            return target;
        }
    }
    
    @Override
    public void removePage(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.PAGE$104, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getHorizList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HorizList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getHorizArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getHorizArray(i);
                    CTClientDataImpl.this.setHorizArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertHoriz(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getHorizArray(i);
                    CTClientDataImpl.this.removeHoriz(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfHorizArray();
                }
            }
            return new HorizList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getHorizArray() {
        return this.getEnumArray(CTClientDataImpl.HORIZ$106, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getHorizArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.HORIZ$106, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetHorizList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HorizList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetHorizArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetHorizArray(i);
                    CTClientDataImpl.this.xsetHorizArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewHoriz(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetHorizArray(i);
                    CTClientDataImpl.this.removeHoriz(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfHorizArray();
                }
            }
            return new HorizList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetHorizArray() {
        return this.xgetArray(CTClientDataImpl.HORIZ$106, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetHorizArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.HORIZ$106, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHorizArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.HORIZ$106);
        }
    }
    
    @Override
    public void setHorizArray(final STTrueFalseBlank.Enum[] horizArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(horizArray, CTClientDataImpl.HORIZ$106);
        }
    }
    
    @Override
    public void setHorizArray(final int i, final STTrueFalseBlank.Enum horiz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.HORIZ$106, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(horiz);
        }
    }
    
    @Override
    public void xsetHorizArray(final STTrueFalseBlank[] horizArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(horizArray, CTClientDataImpl.HORIZ$106);
        }
    }
    
    @Override
    public void xsetHorizArray(final int i, final STTrueFalseBlank horiz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.HORIZ$106, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(horiz);
        }
    }
    
    @Override
    public void insertHoriz(final int i, final STTrueFalseBlank.Enum horiz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.HORIZ$106, i);
            target.setEnumValue(horiz);
        }
    }
    
    @Override
    public void addHoriz(final STTrueFalseBlank.Enum horiz) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.HORIZ$106);
            target.setEnumValue(horiz);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewHoriz(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.HORIZ$106, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewHoriz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.HORIZ$106);
            return target;
        }
    }
    
    @Override
    public void removeHoriz(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.HORIZ$106, i);
        }
    }
    
    @Override
    public List<BigInteger> getDxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DxList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getDxArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getDxArray(i);
                    CTClientDataImpl.this.setDxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertDx(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getDxArray(i);
                    CTClientDataImpl.this.removeDx(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDxArray();
                }
            }
            return new DxList();
        }
    }
    
    @Override
    public BigInteger[] getDxArray() {
        return this.getObjectArray(CTClientDataImpl.DX$108, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getDxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DX$108, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlInteger> xgetDxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DxList extends AbstractList<XmlInteger>
            {
                @Override
                public XmlInteger get(final int i) {
                    return CTClientDataImpl.this.xgetDxArray(i);
                }
                
                @Override
                public XmlInteger set(final int i, final XmlInteger o) {
                    final XmlInteger old = CTClientDataImpl.this.xgetDxArray(i);
                    CTClientDataImpl.this.xsetDxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlInteger o) {
                    CTClientDataImpl.this.insertNewDx(i).set(o);
                }
                
                @Override
                public XmlInteger remove(final int i) {
                    final XmlInteger old = CTClientDataImpl.this.xgetDxArray(i);
                    CTClientDataImpl.this.removeDx(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDxArray();
                }
            }
            return new DxList();
        }
    }
    
    @Override
    public XmlInteger[] xgetDxArray() {
        return this.xgetArray(CTClientDataImpl.DX$108, XmlInteger[]::new);
    }
    
    @Override
    public XmlInteger xgetDxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.DX$108, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.DX$108);
        }
    }
    
    @Override
    public void setDxArray(final BigInteger[] dxArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(dxArray, CTClientDataImpl.DX$108);
        }
    }
    
    @Override
    public void setDxArray(final int i, final BigInteger dx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DX$108, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(dx);
        }
    }
    
    @Override
    public void xsetDxArray(final XmlInteger[] dxArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(dxArray, CTClientDataImpl.DX$108);
        }
    }
    
    @Override
    public void xsetDxArray(final int i, final XmlInteger dx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_element_user(CTClientDataImpl.DX$108, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(dx);
        }
    }
    
    @Override
    public void insertDx(final int i, final BigInteger dx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.DX$108, i);
            target.setBigIntegerValue(dx);
        }
    }
    
    @Override
    public void addDx(final BigInteger dx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.DX$108);
            target.setBigIntegerValue(dx);
        }
    }
    
    @Override
    public XmlInteger insertNewDx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().insert_element_user(CTClientDataImpl.DX$108, i);
            return target;
        }
    }
    
    @Override
    public XmlInteger addNewDx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().add_element_user(CTClientDataImpl.DX$108);
            return target;
        }
    }
    
    @Override
    public void removeDx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.DX$108, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getMapOCXList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MapOCXList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getMapOCXArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getMapOCXArray(i);
                    CTClientDataImpl.this.setMapOCXArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertMapOCX(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getMapOCXArray(i);
                    CTClientDataImpl.this.removeMapOCX(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMapOCXArray();
                }
            }
            return new MapOCXList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getMapOCXArray() {
        return this.getEnumArray(CTClientDataImpl.MAPOCX$110, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getMapOCXArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MAPOCX$110, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetMapOCXList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MapOCXList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetMapOCXArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetMapOCXArray(i);
                    CTClientDataImpl.this.xsetMapOCXArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewMapOCX(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetMapOCXArray(i);
                    CTClientDataImpl.this.removeMapOCX(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfMapOCXArray();
                }
            }
            return new MapOCXList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetMapOCXArray() {
        return this.xgetArray(CTClientDataImpl.MAPOCX$110, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetMapOCXArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.MAPOCX$110, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMapOCXArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.MAPOCX$110);
        }
    }
    
    @Override
    public void setMapOCXArray(final STTrueFalseBlank.Enum[] mapOCXArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(mapOCXArray, CTClientDataImpl.MAPOCX$110);
        }
    }
    
    @Override
    public void setMapOCXArray(final int i, final STTrueFalseBlank.Enum mapOCX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.MAPOCX$110, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(mapOCX);
        }
    }
    
    @Override
    public void xsetMapOCXArray(final STTrueFalseBlank[] mapOCXArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(mapOCXArray, CTClientDataImpl.MAPOCX$110);
        }
    }
    
    @Override
    public void xsetMapOCXArray(final int i, final STTrueFalseBlank mapOCX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.MAPOCX$110, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(mapOCX);
        }
    }
    
    @Override
    public void insertMapOCX(final int i, final STTrueFalseBlank.Enum mapOCX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.MAPOCX$110, i);
            target.setEnumValue(mapOCX);
        }
    }
    
    @Override
    public void addMapOCX(final STTrueFalseBlank.Enum mapOCX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.MAPOCX$110);
            target.setEnumValue(mapOCX);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewMapOCX(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.MAPOCX$110, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewMapOCX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.MAPOCX$110);
            return target;
        }
    }
    
    @Override
    public void removeMapOCX(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.MAPOCX$110, i);
        }
    }
    
    @Override
    public List<String> getCFList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CFList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getCFArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getCFArray(i);
                    CTClientDataImpl.this.setCFArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertCF(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getCFArray(i);
                    CTClientDataImpl.this.removeCF(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfCFArray();
                }
            }
            return new CFList();
        }
    }
    
    @Override
    public String[] getCFArray() {
        return this.getObjectArray(CTClientDataImpl.CF$112, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getCFArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.CF$112, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<STCF> xgetCFList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CFList extends AbstractList<STCF>
            {
                @Override
                public STCF get(final int i) {
                    return CTClientDataImpl.this.xgetCFArray(i);
                }
                
                @Override
                public STCF set(final int i, final STCF o) {
                    final STCF old = CTClientDataImpl.this.xgetCFArray(i);
                    CTClientDataImpl.this.xsetCFArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STCF o) {
                    CTClientDataImpl.this.insertNewCF(i).set(o);
                }
                
                @Override
                public STCF remove(final int i) {
                    final STCF old = CTClientDataImpl.this.xgetCFArray(i);
                    CTClientDataImpl.this.removeCF(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfCFArray();
                }
            }
            return new CFList();
        }
    }
    
    @Override
    public STCF[] xgetCFArray() {
        return this.xgetArray(CTClientDataImpl.CF$112, STCF[]::new);
    }
    
    @Override
    public STCF xgetCFArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCF target = null;
            target = (STCF)this.get_store().find_element_user(CTClientDataImpl.CF$112, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCFArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.CF$112);
        }
    }
    
    @Override
    public void setCFArray(final String[] cfArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(cfArray, CTClientDataImpl.CF$112);
        }
    }
    
    @Override
    public void setCFArray(final int i, final String cf) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.CF$112, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(cf);
        }
    }
    
    @Override
    public void xsetCFArray(final STCF[] cfArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(cfArray, CTClientDataImpl.CF$112);
        }
    }
    
    @Override
    public void xsetCFArray(final int i, final STCF cf) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCF target = null;
            target = (STCF)this.get_store().find_element_user(CTClientDataImpl.CF$112, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(cf);
        }
    }
    
    @Override
    public void insertCF(final int i, final String cf) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.CF$112, i);
            target.setStringValue(cf);
        }
    }
    
    @Override
    public void addCF(final String cf) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.CF$112);
            target.setStringValue(cf);
        }
    }
    
    @Override
    public STCF insertNewCF(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCF target = null;
            target = (STCF)this.get_store().insert_element_user(CTClientDataImpl.CF$112, i);
            return target;
        }
    }
    
    @Override
    public STCF addNewCF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCF target = null;
            target = (STCF)this.get_store().add_element_user(CTClientDataImpl.CF$112);
            return target;
        }
    }
    
    @Override
    public void removeCF(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.CF$112, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getCameraList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CameraList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getCameraArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getCameraArray(i);
                    CTClientDataImpl.this.setCameraArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertCamera(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getCameraArray(i);
                    CTClientDataImpl.this.removeCamera(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfCameraArray();
                }
            }
            return new CameraList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getCameraArray() {
        return this.getEnumArray(CTClientDataImpl.CAMERA$114, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getCameraArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.CAMERA$114, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetCameraList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CameraList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetCameraArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetCameraArray(i);
                    CTClientDataImpl.this.xsetCameraArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewCamera(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetCameraArray(i);
                    CTClientDataImpl.this.removeCamera(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfCameraArray();
                }
            }
            return new CameraList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetCameraArray() {
        return this.xgetArray(CTClientDataImpl.CAMERA$114, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetCameraArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.CAMERA$114, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCameraArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.CAMERA$114);
        }
    }
    
    @Override
    public void setCameraArray(final STTrueFalseBlank.Enum[] cameraArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(cameraArray, CTClientDataImpl.CAMERA$114);
        }
    }
    
    @Override
    public void setCameraArray(final int i, final STTrueFalseBlank.Enum camera) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.CAMERA$114, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(camera);
        }
    }
    
    @Override
    public void xsetCameraArray(final STTrueFalseBlank[] cameraArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(cameraArray, CTClientDataImpl.CAMERA$114);
        }
    }
    
    @Override
    public void xsetCameraArray(final int i, final STTrueFalseBlank camera) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.CAMERA$114, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(camera);
        }
    }
    
    @Override
    public void insertCamera(final int i, final STTrueFalseBlank.Enum camera) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.CAMERA$114, i);
            target.setEnumValue(camera);
        }
    }
    
    @Override
    public void addCamera(final STTrueFalseBlank.Enum camera) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.CAMERA$114);
            target.setEnumValue(camera);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewCamera(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.CAMERA$114, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewCamera() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.CAMERA$114);
            return target;
        }
    }
    
    @Override
    public void removeCamera(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.CAMERA$114, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getRecalcAlwaysList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RecalcAlwaysList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getRecalcAlwaysArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getRecalcAlwaysArray(i);
                    CTClientDataImpl.this.setRecalcAlwaysArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertRecalcAlways(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getRecalcAlwaysArray(i);
                    CTClientDataImpl.this.removeRecalcAlways(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfRecalcAlwaysArray();
                }
            }
            return new RecalcAlwaysList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getRecalcAlwaysArray() {
        return this.getEnumArray(CTClientDataImpl.RECALCALWAYS$116, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getRecalcAlwaysArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.RECALCALWAYS$116, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetRecalcAlwaysList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RecalcAlwaysList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetRecalcAlwaysArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetRecalcAlwaysArray(i);
                    CTClientDataImpl.this.xsetRecalcAlwaysArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewRecalcAlways(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetRecalcAlwaysArray(i);
                    CTClientDataImpl.this.removeRecalcAlways(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfRecalcAlwaysArray();
                }
            }
            return new RecalcAlwaysList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetRecalcAlwaysArray() {
        return this.xgetArray(CTClientDataImpl.RECALCALWAYS$116, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetRecalcAlwaysArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.RECALCALWAYS$116, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRecalcAlwaysArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.RECALCALWAYS$116);
        }
    }
    
    @Override
    public void setRecalcAlwaysArray(final STTrueFalseBlank.Enum[] recalcAlwaysArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(recalcAlwaysArray, CTClientDataImpl.RECALCALWAYS$116);
        }
    }
    
    @Override
    public void setRecalcAlwaysArray(final int i, final STTrueFalseBlank.Enum recalcAlways) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.RECALCALWAYS$116, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(recalcAlways);
        }
    }
    
    @Override
    public void xsetRecalcAlwaysArray(final STTrueFalseBlank[] recalcAlwaysArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(recalcAlwaysArray, CTClientDataImpl.RECALCALWAYS$116);
        }
    }
    
    @Override
    public void xsetRecalcAlwaysArray(final int i, final STTrueFalseBlank recalcAlways) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.RECALCALWAYS$116, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(recalcAlways);
        }
    }
    
    @Override
    public void insertRecalcAlways(final int i, final STTrueFalseBlank.Enum recalcAlways) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.RECALCALWAYS$116, i);
            target.setEnumValue(recalcAlways);
        }
    }
    
    @Override
    public void addRecalcAlways(final STTrueFalseBlank.Enum recalcAlways) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.RECALCALWAYS$116);
            target.setEnumValue(recalcAlways);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewRecalcAlways(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.RECALCALWAYS$116, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewRecalcAlways() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.RECALCALWAYS$116);
            return target;
        }
    }
    
    @Override
    public void removeRecalcAlways(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.RECALCALWAYS$116, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getAutoScaleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AutoScaleList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getAutoScaleArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getAutoScaleArray(i);
                    CTClientDataImpl.this.setAutoScaleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertAutoScale(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getAutoScaleArray(i);
                    CTClientDataImpl.this.removeAutoScale(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAutoScaleArray();
                }
            }
            return new AutoScaleList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getAutoScaleArray() {
        return this.getEnumArray(CTClientDataImpl.AUTOSCALE$118, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getAutoScaleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.AUTOSCALE$118, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetAutoScaleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AutoScaleList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetAutoScaleArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetAutoScaleArray(i);
                    CTClientDataImpl.this.xsetAutoScaleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewAutoScale(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetAutoScaleArray(i);
                    CTClientDataImpl.this.removeAutoScale(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfAutoScaleArray();
                }
            }
            return new AutoScaleList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetAutoScaleArray() {
        return this.xgetArray(CTClientDataImpl.AUTOSCALE$118, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetAutoScaleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.AUTOSCALE$118, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAutoScaleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.AUTOSCALE$118);
        }
    }
    
    @Override
    public void setAutoScaleArray(final STTrueFalseBlank.Enum[] autoScaleArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(autoScaleArray, CTClientDataImpl.AUTOSCALE$118);
        }
    }
    
    @Override
    public void setAutoScaleArray(final int i, final STTrueFalseBlank.Enum autoScale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.AUTOSCALE$118, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(autoScale);
        }
    }
    
    @Override
    public void xsetAutoScaleArray(final STTrueFalseBlank[] autoScaleArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(autoScaleArray, CTClientDataImpl.AUTOSCALE$118);
        }
    }
    
    @Override
    public void xsetAutoScaleArray(final int i, final STTrueFalseBlank autoScale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.AUTOSCALE$118, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(autoScale);
        }
    }
    
    @Override
    public void insertAutoScale(final int i, final STTrueFalseBlank.Enum autoScale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.AUTOSCALE$118, i);
            target.setEnumValue(autoScale);
        }
    }
    
    @Override
    public void addAutoScale(final STTrueFalseBlank.Enum autoScale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.AUTOSCALE$118);
            target.setEnumValue(autoScale);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewAutoScale(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.AUTOSCALE$118, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewAutoScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.AUTOSCALE$118);
            return target;
        }
    }
    
    @Override
    public void removeAutoScale(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.AUTOSCALE$118, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getDDEList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DDEList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getDDEArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getDDEArray(i);
                    CTClientDataImpl.this.setDDEArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertDDE(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getDDEArray(i);
                    CTClientDataImpl.this.removeDDE(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDDEArray();
                }
            }
            return new DDEList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getDDEArray() {
        return this.getEnumArray(CTClientDataImpl.DDE$120, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getDDEArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DDE$120, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetDDEList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DDEList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetDDEArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetDDEArray(i);
                    CTClientDataImpl.this.xsetDDEArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewDDE(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetDDEArray(i);
                    CTClientDataImpl.this.removeDDE(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfDDEArray();
                }
            }
            return new DDEList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetDDEArray() {
        return this.xgetArray(CTClientDataImpl.DDE$120, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetDDEArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.DDE$120, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDDEArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.DDE$120);
        }
    }
    
    @Override
    public void setDDEArray(final STTrueFalseBlank.Enum[] ddeArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(ddeArray, CTClientDataImpl.DDE$120);
        }
    }
    
    @Override
    public void setDDEArray(final int i, final STTrueFalseBlank.Enum dde) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.DDE$120, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(dde);
        }
    }
    
    @Override
    public void xsetDDEArray(final STTrueFalseBlank[] ddeArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(ddeArray, CTClientDataImpl.DDE$120);
        }
    }
    
    @Override
    public void xsetDDEArray(final int i, final STTrueFalseBlank dde) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.DDE$120, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(dde);
        }
    }
    
    @Override
    public void insertDDE(final int i, final STTrueFalseBlank.Enum dde) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.DDE$120, i);
            target.setEnumValue(dde);
        }
    }
    
    @Override
    public void addDDE(final STTrueFalseBlank.Enum dde) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.DDE$120);
            target.setEnumValue(dde);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewDDE(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.DDE$120, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewDDE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.DDE$120);
            return target;
        }
    }
    
    @Override
    public void removeDDE(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.DDE$120, i);
        }
    }
    
    @Override
    public List<STTrueFalseBlank.Enum> getUIObjList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class UIObjList extends AbstractList<STTrueFalseBlank.Enum>
            {
                @Override
                public STTrueFalseBlank.Enum get(final int i) {
                    return CTClientDataImpl.this.getUIObjArray(i);
                }
                
                @Override
                public STTrueFalseBlank.Enum set(final int i, final STTrueFalseBlank.Enum o) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getUIObjArray(i);
                    CTClientDataImpl.this.setUIObjArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank.Enum o) {
                    CTClientDataImpl.this.insertUIObj(i, o);
                }
                
                @Override
                public STTrueFalseBlank.Enum remove(final int i) {
                    final STTrueFalseBlank.Enum old = CTClientDataImpl.this.getUIObjArray(i);
                    CTClientDataImpl.this.removeUIObj(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfUIObjArray();
                }
            }
            return new UIObjList();
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum[] getUIObjArray() {
        return this.getEnumArray(CTClientDataImpl.UIOBJ$122, STTrueFalseBlank.Enum[]::new);
    }
    
    @Override
    public STTrueFalseBlank.Enum getUIObjArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.UIOBJ$122, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public List<STTrueFalseBlank> xgetUIObjList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class UIObjList extends AbstractList<STTrueFalseBlank>
            {
                @Override
                public STTrueFalseBlank get(final int i) {
                    return CTClientDataImpl.this.xgetUIObjArray(i);
                }
                
                @Override
                public STTrueFalseBlank set(final int i, final STTrueFalseBlank o) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetUIObjArray(i);
                    CTClientDataImpl.this.xsetUIObjArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final STTrueFalseBlank o) {
                    CTClientDataImpl.this.insertNewUIObj(i).set(o);
                }
                
                @Override
                public STTrueFalseBlank remove(final int i) {
                    final STTrueFalseBlank old = CTClientDataImpl.this.xgetUIObjArray(i);
                    CTClientDataImpl.this.removeUIObj(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfUIObjArray();
                }
            }
            return new UIObjList();
        }
    }
    
    @Override
    public STTrueFalseBlank[] xgetUIObjArray() {
        return this.xgetArray(CTClientDataImpl.UIOBJ$122, STTrueFalseBlank[]::new);
    }
    
    @Override
    public STTrueFalseBlank xgetUIObjArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.UIOBJ$122, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfUIObjArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.UIOBJ$122);
        }
    }
    
    @Override
    public void setUIObjArray(final STTrueFalseBlank.Enum[] uiObjArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(uiObjArray, CTClientDataImpl.UIOBJ$122);
        }
    }
    
    @Override
    public void setUIObjArray(final int i, final STTrueFalseBlank.Enum uiObj) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.UIOBJ$122, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setEnumValue(uiObj);
        }
    }
    
    @Override
    public void xsetUIObjArray(final STTrueFalseBlank[] uiObjArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(uiObjArray, CTClientDataImpl.UIOBJ$122);
        }
    }
    
    @Override
    public void xsetUIObjArray(final int i, final STTrueFalseBlank uiObj) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_element_user(CTClientDataImpl.UIOBJ$122, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(uiObj);
        }
    }
    
    @Override
    public void insertUIObj(final int i, final STTrueFalseBlank.Enum uiObj) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.UIOBJ$122, i);
            target.setEnumValue(uiObj);
        }
    }
    
    @Override
    public void addUIObj(final STTrueFalseBlank.Enum uiObj) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.UIOBJ$122);
            target.setEnumValue(uiObj);
        }
    }
    
    @Override
    public STTrueFalseBlank insertNewUIObj(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().insert_element_user(CTClientDataImpl.UIOBJ$122, i);
            return target;
        }
    }
    
    @Override
    public STTrueFalseBlank addNewUIObj() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().add_element_user(CTClientDataImpl.UIOBJ$122);
            return target;
        }
    }
    
    @Override
    public void removeUIObj(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.UIOBJ$122, i);
        }
    }
    
    @Override
    public List<String> getScriptTextList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ScriptTextList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getScriptTextArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getScriptTextArray(i);
                    CTClientDataImpl.this.setScriptTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertScriptText(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getScriptTextArray(i);
                    CTClientDataImpl.this.removeScriptText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfScriptTextArray();
                }
            }
            return new ScriptTextList();
        }
    }
    
    @Override
    public String[] getScriptTextArray() {
        return this.getObjectArray(CTClientDataImpl.SCRIPTTEXT$124, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getScriptTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SCRIPTTEXT$124, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetScriptTextList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ScriptTextList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetScriptTextArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetScriptTextArray(i);
                    CTClientDataImpl.this.xsetScriptTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewScriptText(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetScriptTextArray(i);
                    CTClientDataImpl.this.removeScriptText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfScriptTextArray();
                }
            }
            return new ScriptTextList();
        }
    }
    
    @Override
    public XmlString[] xgetScriptTextArray() {
        return this.xgetArray(CTClientDataImpl.SCRIPTTEXT$124, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetScriptTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.SCRIPTTEXT$124, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfScriptTextArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.SCRIPTTEXT$124);
        }
    }
    
    @Override
    public void setScriptTextArray(final String[] scriptTextArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(scriptTextArray, CTClientDataImpl.SCRIPTTEXT$124);
        }
    }
    
    @Override
    public void setScriptTextArray(final int i, final String scriptText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SCRIPTTEXT$124, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(scriptText);
        }
    }
    
    @Override
    public void xsetScriptTextArray(final XmlString[] scriptTextArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(scriptTextArray, CTClientDataImpl.SCRIPTTEXT$124);
        }
    }
    
    @Override
    public void xsetScriptTextArray(final int i, final XmlString scriptText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.SCRIPTTEXT$124, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(scriptText);
        }
    }
    
    @Override
    public void insertScriptText(final int i, final String scriptText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.SCRIPTTEXT$124, i);
            target.setStringValue(scriptText);
        }
    }
    
    @Override
    public void addScriptText(final String scriptText) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.SCRIPTTEXT$124);
            target.setStringValue(scriptText);
        }
    }
    
    @Override
    public XmlString insertNewScriptText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.SCRIPTTEXT$124, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewScriptText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.SCRIPTTEXT$124);
            return target;
        }
    }
    
    @Override
    public void removeScriptText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.SCRIPTTEXT$124, i);
        }
    }
    
    @Override
    public List<String> getScriptExtendedList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ScriptExtendedList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getScriptExtendedArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getScriptExtendedArray(i);
                    CTClientDataImpl.this.setScriptExtendedArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertScriptExtended(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getScriptExtendedArray(i);
                    CTClientDataImpl.this.removeScriptExtended(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfScriptExtendedArray();
                }
            }
            return new ScriptExtendedList();
        }
    }
    
    @Override
    public String[] getScriptExtendedArray() {
        return this.getObjectArray(CTClientDataImpl.SCRIPTEXTENDED$126, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getScriptExtendedArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SCRIPTEXTENDED$126, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetScriptExtendedList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ScriptExtendedList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetScriptExtendedArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetScriptExtendedArray(i);
                    CTClientDataImpl.this.xsetScriptExtendedArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewScriptExtended(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetScriptExtendedArray(i);
                    CTClientDataImpl.this.removeScriptExtended(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfScriptExtendedArray();
                }
            }
            return new ScriptExtendedList();
        }
    }
    
    @Override
    public XmlString[] xgetScriptExtendedArray() {
        return this.xgetArray(CTClientDataImpl.SCRIPTEXTENDED$126, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetScriptExtendedArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.SCRIPTEXTENDED$126, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfScriptExtendedArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.SCRIPTEXTENDED$126);
        }
    }
    
    @Override
    public void setScriptExtendedArray(final String[] scriptExtendedArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(scriptExtendedArray, CTClientDataImpl.SCRIPTEXTENDED$126);
        }
    }
    
    @Override
    public void setScriptExtendedArray(final int i, final String scriptExtended) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SCRIPTEXTENDED$126, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(scriptExtended);
        }
    }
    
    @Override
    public void xsetScriptExtendedArray(final XmlString[] scriptExtendedArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(scriptExtendedArray, CTClientDataImpl.SCRIPTEXTENDED$126);
        }
    }
    
    @Override
    public void xsetScriptExtendedArray(final int i, final XmlString scriptExtended) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.SCRIPTEXTENDED$126, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(scriptExtended);
        }
    }
    
    @Override
    public void insertScriptExtended(final int i, final String scriptExtended) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.SCRIPTEXTENDED$126, i);
            target.setStringValue(scriptExtended);
        }
    }
    
    @Override
    public void addScriptExtended(final String scriptExtended) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.SCRIPTEXTENDED$126);
            target.setStringValue(scriptExtended);
        }
    }
    
    @Override
    public XmlString insertNewScriptExtended(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.SCRIPTEXTENDED$126, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewScriptExtended() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.SCRIPTEXTENDED$126);
            return target;
        }
    }
    
    @Override
    public void removeScriptExtended(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.SCRIPTEXTENDED$126, i);
        }
    }
    
    @Override
    public List<BigInteger> getScriptLanguageList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ScriptLanguageList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getScriptLanguageArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getScriptLanguageArray(i);
                    CTClientDataImpl.this.setScriptLanguageArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertScriptLanguage(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getScriptLanguageArray(i);
                    CTClientDataImpl.this.removeScriptLanguage(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfScriptLanguageArray();
                }
            }
            return new ScriptLanguageList();
        }
    }
    
    @Override
    public BigInteger[] getScriptLanguageArray() {
        return this.getObjectArray(CTClientDataImpl.SCRIPTLANGUAGE$128, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getScriptLanguageArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SCRIPTLANGUAGE$128, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlNonNegativeInteger> xgetScriptLanguageList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ScriptLanguageList extends AbstractList<XmlNonNegativeInteger>
            {
                @Override
                public XmlNonNegativeInteger get(final int i) {
                    return CTClientDataImpl.this.xgetScriptLanguageArray(i);
                }
                
                @Override
                public XmlNonNegativeInteger set(final int i, final XmlNonNegativeInteger o) {
                    final XmlNonNegativeInteger old = CTClientDataImpl.this.xgetScriptLanguageArray(i);
                    CTClientDataImpl.this.xsetScriptLanguageArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlNonNegativeInteger o) {
                    CTClientDataImpl.this.insertNewScriptLanguage(i).set(o);
                }
                
                @Override
                public XmlNonNegativeInteger remove(final int i) {
                    final XmlNonNegativeInteger old = CTClientDataImpl.this.xgetScriptLanguageArray(i);
                    CTClientDataImpl.this.removeScriptLanguage(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfScriptLanguageArray();
                }
            }
            return new ScriptLanguageList();
        }
    }
    
    @Override
    public XmlNonNegativeInteger[] xgetScriptLanguageArray() {
        return this.xgetArray(CTClientDataImpl.SCRIPTLANGUAGE$128, XmlNonNegativeInteger[]::new);
    }
    
    @Override
    public XmlNonNegativeInteger xgetScriptLanguageArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlNonNegativeInteger target = null;
            target = (XmlNonNegativeInteger)this.get_store().find_element_user(CTClientDataImpl.SCRIPTLANGUAGE$128, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfScriptLanguageArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.SCRIPTLANGUAGE$128);
        }
    }
    
    @Override
    public void setScriptLanguageArray(final BigInteger[] scriptLanguageArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(scriptLanguageArray, CTClientDataImpl.SCRIPTLANGUAGE$128);
        }
    }
    
    @Override
    public void setScriptLanguageArray(final int i, final BigInteger scriptLanguage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SCRIPTLANGUAGE$128, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(scriptLanguage);
        }
    }
    
    @Override
    public void xsetScriptLanguageArray(final XmlNonNegativeInteger[] scriptLanguageArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(scriptLanguageArray, CTClientDataImpl.SCRIPTLANGUAGE$128);
        }
    }
    
    @Override
    public void xsetScriptLanguageArray(final int i, final XmlNonNegativeInteger scriptLanguage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlNonNegativeInteger target = null;
            target = (XmlNonNegativeInteger)this.get_store().find_element_user(CTClientDataImpl.SCRIPTLANGUAGE$128, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(scriptLanguage);
        }
    }
    
    @Override
    public void insertScriptLanguage(final int i, final BigInteger scriptLanguage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.SCRIPTLANGUAGE$128, i);
            target.setBigIntegerValue(scriptLanguage);
        }
    }
    
    @Override
    public void addScriptLanguage(final BigInteger scriptLanguage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.SCRIPTLANGUAGE$128);
            target.setBigIntegerValue(scriptLanguage);
        }
    }
    
    @Override
    public XmlNonNegativeInteger insertNewScriptLanguage(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlNonNegativeInteger target = null;
            target = (XmlNonNegativeInteger)this.get_store().insert_element_user(CTClientDataImpl.SCRIPTLANGUAGE$128, i);
            return target;
        }
    }
    
    @Override
    public XmlNonNegativeInteger addNewScriptLanguage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlNonNegativeInteger target = null;
            target = (XmlNonNegativeInteger)this.get_store().add_element_user(CTClientDataImpl.SCRIPTLANGUAGE$128);
            return target;
        }
    }
    
    @Override
    public void removeScriptLanguage(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.SCRIPTLANGUAGE$128, i);
        }
    }
    
    @Override
    public List<BigInteger> getScriptLocationList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ScriptLocationList extends AbstractList<BigInteger>
            {
                @Override
                public BigInteger get(final int i) {
                    return CTClientDataImpl.this.getScriptLocationArray(i);
                }
                
                @Override
                public BigInteger set(final int i, final BigInteger o) {
                    final BigInteger old = CTClientDataImpl.this.getScriptLocationArray(i);
                    CTClientDataImpl.this.setScriptLocationArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final BigInteger o) {
                    CTClientDataImpl.this.insertScriptLocation(i, o);
                }
                
                @Override
                public BigInteger remove(final int i) {
                    final BigInteger old = CTClientDataImpl.this.getScriptLocationArray(i);
                    CTClientDataImpl.this.removeScriptLocation(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfScriptLocationArray();
                }
            }
            return new ScriptLocationList();
        }
    }
    
    @Override
    public BigInteger[] getScriptLocationArray() {
        return this.getObjectArray(CTClientDataImpl.SCRIPTLOCATION$130, SimpleValue::getBigIntegerValue, BigInteger[]::new);
    }
    
    @Override
    public BigInteger getScriptLocationArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SCRIPTLOCATION$130, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public List<XmlNonNegativeInteger> xgetScriptLocationList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ScriptLocationList extends AbstractList<XmlNonNegativeInteger>
            {
                @Override
                public XmlNonNegativeInteger get(final int i) {
                    return CTClientDataImpl.this.xgetScriptLocationArray(i);
                }
                
                @Override
                public XmlNonNegativeInteger set(final int i, final XmlNonNegativeInteger o) {
                    final XmlNonNegativeInteger old = CTClientDataImpl.this.xgetScriptLocationArray(i);
                    CTClientDataImpl.this.xsetScriptLocationArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlNonNegativeInteger o) {
                    CTClientDataImpl.this.insertNewScriptLocation(i).set(o);
                }
                
                @Override
                public XmlNonNegativeInteger remove(final int i) {
                    final XmlNonNegativeInteger old = CTClientDataImpl.this.xgetScriptLocationArray(i);
                    CTClientDataImpl.this.removeScriptLocation(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfScriptLocationArray();
                }
            }
            return new ScriptLocationList();
        }
    }
    
    @Override
    public XmlNonNegativeInteger[] xgetScriptLocationArray() {
        return this.xgetArray(CTClientDataImpl.SCRIPTLOCATION$130, XmlNonNegativeInteger[]::new);
    }
    
    @Override
    public XmlNonNegativeInteger xgetScriptLocationArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlNonNegativeInteger target = null;
            target = (XmlNonNegativeInteger)this.get_store().find_element_user(CTClientDataImpl.SCRIPTLOCATION$130, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfScriptLocationArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.SCRIPTLOCATION$130);
        }
    }
    
    @Override
    public void setScriptLocationArray(final BigInteger[] scriptLocationArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(scriptLocationArray, CTClientDataImpl.SCRIPTLOCATION$130);
        }
    }
    
    @Override
    public void setScriptLocationArray(final int i, final BigInteger scriptLocation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.SCRIPTLOCATION$130, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setBigIntegerValue(scriptLocation);
        }
    }
    
    @Override
    public void xsetScriptLocationArray(final XmlNonNegativeInteger[] scriptLocationArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(scriptLocationArray, CTClientDataImpl.SCRIPTLOCATION$130);
        }
    }
    
    @Override
    public void xsetScriptLocationArray(final int i, final XmlNonNegativeInteger scriptLocation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlNonNegativeInteger target = null;
            target = (XmlNonNegativeInteger)this.get_store().find_element_user(CTClientDataImpl.SCRIPTLOCATION$130, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(scriptLocation);
        }
    }
    
    @Override
    public void insertScriptLocation(final int i, final BigInteger scriptLocation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.SCRIPTLOCATION$130, i);
            target.setBigIntegerValue(scriptLocation);
        }
    }
    
    @Override
    public void addScriptLocation(final BigInteger scriptLocation) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.SCRIPTLOCATION$130);
            target.setBigIntegerValue(scriptLocation);
        }
    }
    
    @Override
    public XmlNonNegativeInteger insertNewScriptLocation(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlNonNegativeInteger target = null;
            target = (XmlNonNegativeInteger)this.get_store().insert_element_user(CTClientDataImpl.SCRIPTLOCATION$130, i);
            return target;
        }
    }
    
    @Override
    public XmlNonNegativeInteger addNewScriptLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlNonNegativeInteger target = null;
            target = (XmlNonNegativeInteger)this.get_store().add_element_user(CTClientDataImpl.SCRIPTLOCATION$130);
            return target;
        }
    }
    
    @Override
    public void removeScriptLocation(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.SCRIPTLOCATION$130, i);
        }
    }
    
    @Override
    public List<String> getFmlaTxbxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaTxbxList extends AbstractList<String>
            {
                @Override
                public String get(final int i) {
                    return CTClientDataImpl.this.getFmlaTxbxArray(i);
                }
                
                @Override
                public String set(final int i, final String o) {
                    final String old = CTClientDataImpl.this.getFmlaTxbxArray(i);
                    CTClientDataImpl.this.setFmlaTxbxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final String o) {
                    CTClientDataImpl.this.insertFmlaTxbx(i, o);
                }
                
                @Override
                public String remove(final int i) {
                    final String old = CTClientDataImpl.this.getFmlaTxbxArray(i);
                    CTClientDataImpl.this.removeFmlaTxbx(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaTxbxArray();
                }
            }
            return new FmlaTxbxList();
        }
    }
    
    @Override
    public String[] getFmlaTxbxArray() {
        return this.getObjectArray(CTClientDataImpl.FMLATXBX$132, SimpleValue::getStringValue, String[]::new);
    }
    
    @Override
    public String getFmlaTxbxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLATXBX$132, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public List<XmlString> xgetFmlaTxbxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FmlaTxbxList extends AbstractList<XmlString>
            {
                @Override
                public XmlString get(final int i) {
                    return CTClientDataImpl.this.xgetFmlaTxbxArray(i);
                }
                
                @Override
                public XmlString set(final int i, final XmlString o) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaTxbxArray(i);
                    CTClientDataImpl.this.xsetFmlaTxbxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final XmlString o) {
                    CTClientDataImpl.this.insertNewFmlaTxbx(i).set(o);
                }
                
                @Override
                public XmlString remove(final int i) {
                    final XmlString old = CTClientDataImpl.this.xgetFmlaTxbxArray(i);
                    CTClientDataImpl.this.removeFmlaTxbx(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTClientDataImpl.this.sizeOfFmlaTxbxArray();
                }
            }
            return new FmlaTxbxList();
        }
    }
    
    @Override
    public XmlString[] xgetFmlaTxbxArray() {
        return this.xgetArray(CTClientDataImpl.FMLATXBX$132, XmlString[]::new);
    }
    
    @Override
    public XmlString xgetFmlaTxbxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLATXBX$132, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFmlaTxbxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTClientDataImpl.FMLATXBX$132);
        }
    }
    
    @Override
    public void setFmlaTxbxArray(final String[] fmlaTxbxArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaTxbxArray, CTClientDataImpl.FMLATXBX$132);
        }
    }
    
    @Override
    public void setFmlaTxbxArray(final int i, final String fmlaTxbx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTClientDataImpl.FMLATXBX$132, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.setStringValue(fmlaTxbx);
        }
    }
    
    @Override
    public void xsetFmlaTxbxArray(final XmlString[] fmlaTxbxArray) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.arraySetterHelper(fmlaTxbxArray, CTClientDataImpl.FMLATXBX$132);
        }
    }
    
    @Override
    public void xsetFmlaTxbxArray(final int i, final XmlString fmlaTxbx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTClientDataImpl.FMLATXBX$132, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            target.set(fmlaTxbx);
        }
    }
    
    @Override
    public void insertFmlaTxbx(final int i, final String fmlaTxbx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final SimpleValue target = (SimpleValue)this.get_store().insert_element_user(CTClientDataImpl.FMLATXBX$132, i);
            target.setStringValue(fmlaTxbx);
        }
    }
    
    @Override
    public void addFmlaTxbx(final String fmlaTxbx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().add_element_user(CTClientDataImpl.FMLATXBX$132);
            target.setStringValue(fmlaTxbx);
        }
    }
    
    @Override
    public XmlString insertNewFmlaTxbx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().insert_element_user(CTClientDataImpl.FMLATXBX$132, i);
            return target;
        }
    }
    
    @Override
    public XmlString addNewFmlaTxbx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().add_element_user(CTClientDataImpl.FMLATXBX$132);
            return target;
        }
    }
    
    @Override
    public void removeFmlaTxbx(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTClientDataImpl.FMLATXBX$132, i);
        }
    }
    
    @Override
    public STObjectType.Enum getObjectType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTClientDataImpl.OBJECTTYPE$134);
            if (target == null) {
                return null;
            }
            return (STObjectType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STObjectType xgetObjectType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STObjectType target = null;
            target = (STObjectType)this.get_store().find_attribute_user(CTClientDataImpl.OBJECTTYPE$134);
            return target;
        }
    }
    
    @Override
    public void setObjectType(final STObjectType.Enum objectType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTClientDataImpl.OBJECTTYPE$134);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTClientDataImpl.OBJECTTYPE$134);
            }
            target.setEnumValue(objectType);
        }
    }
    
    @Override
    public void xsetObjectType(final STObjectType objectType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STObjectType target = null;
            target = (STObjectType)this.get_store().find_attribute_user(CTClientDataImpl.OBJECTTYPE$134);
            if (target == null) {
                target = (STObjectType)this.get_store().add_attribute_user(CTClientDataImpl.OBJECTTYPE$134);
            }
            target.set(objectType);
        }
    }
    
    static {
        MOVEWITHCELLS$0 = new QName("urn:schemas-microsoft-com:office:excel", "MoveWithCells");
        SIZEWITHCELLS$2 = new QName("urn:schemas-microsoft-com:office:excel", "SizeWithCells");
        ANCHOR$4 = new QName("urn:schemas-microsoft-com:office:excel", "Anchor");
        LOCKED$6 = new QName("urn:schemas-microsoft-com:office:excel", "Locked");
        DEFAULTSIZE$8 = new QName("urn:schemas-microsoft-com:office:excel", "DefaultSize");
        PRINTOBJECT$10 = new QName("urn:schemas-microsoft-com:office:excel", "PrintObject");
        DISABLED$12 = new QName("urn:schemas-microsoft-com:office:excel", "Disabled");
        AUTOFILL$14 = new QName("urn:schemas-microsoft-com:office:excel", "AutoFill");
        AUTOLINE$16 = new QName("urn:schemas-microsoft-com:office:excel", "AutoLine");
        AUTOPICT$18 = new QName("urn:schemas-microsoft-com:office:excel", "AutoPict");
        FMLAMACRO$20 = new QName("urn:schemas-microsoft-com:office:excel", "FmlaMacro");
        TEXTHALIGN$22 = new QName("urn:schemas-microsoft-com:office:excel", "TextHAlign");
        TEXTVALIGN$24 = new QName("urn:schemas-microsoft-com:office:excel", "TextVAlign");
        LOCKTEXT$26 = new QName("urn:schemas-microsoft-com:office:excel", "LockText");
        JUSTLASTX$28 = new QName("urn:schemas-microsoft-com:office:excel", "JustLastX");
        SECRETEDIT$30 = new QName("urn:schemas-microsoft-com:office:excel", "SecretEdit");
        DEFAULT$32 = new QName("urn:schemas-microsoft-com:office:excel", "Default");
        HELP$34 = new QName("urn:schemas-microsoft-com:office:excel", "Help");
        CANCEL$36 = new QName("urn:schemas-microsoft-com:office:excel", "Cancel");
        DISMISS$38 = new QName("urn:schemas-microsoft-com:office:excel", "Dismiss");
        ACCEL$40 = new QName("urn:schemas-microsoft-com:office:excel", "Accel");
        ACCEL2$42 = new QName("urn:schemas-microsoft-com:office:excel", "Accel2");
        ROW$44 = new QName("urn:schemas-microsoft-com:office:excel", "Row");
        COLUMN$46 = new QName("urn:schemas-microsoft-com:office:excel", "Column");
        VISIBLE$48 = new QName("urn:schemas-microsoft-com:office:excel", "Visible");
        ROWHIDDEN$50 = new QName("urn:schemas-microsoft-com:office:excel", "RowHidden");
        COLHIDDEN$52 = new QName("urn:schemas-microsoft-com:office:excel", "ColHidden");
        VTEDIT$54 = new QName("urn:schemas-microsoft-com:office:excel", "VTEdit");
        MULTILINE$56 = new QName("urn:schemas-microsoft-com:office:excel", "MultiLine");
        VSCROLL$58 = new QName("urn:schemas-microsoft-com:office:excel", "VScroll");
        VALIDIDS$60 = new QName("urn:schemas-microsoft-com:office:excel", "ValidIds");
        FMLARANGE$62 = new QName("urn:schemas-microsoft-com:office:excel", "FmlaRange");
        WIDTHMIN$64 = new QName("urn:schemas-microsoft-com:office:excel", "WidthMin");
        SEL$66 = new QName("urn:schemas-microsoft-com:office:excel", "Sel");
        NOTHREED2$68 = new QName("urn:schemas-microsoft-com:office:excel", "NoThreeD2");
        SELTYPE$70 = new QName("urn:schemas-microsoft-com:office:excel", "SelType");
        MULTISEL$72 = new QName("urn:schemas-microsoft-com:office:excel", "MultiSel");
        LCT$74 = new QName("urn:schemas-microsoft-com:office:excel", "LCT");
        LISTITEM$76 = new QName("urn:schemas-microsoft-com:office:excel", "ListItem");
        DROPSTYLE$78 = new QName("urn:schemas-microsoft-com:office:excel", "DropStyle");
        COLORED$80 = new QName("urn:schemas-microsoft-com:office:excel", "Colored");
        DROPLINES$82 = new QName("urn:schemas-microsoft-com:office:excel", "DropLines");
        CHECKED$84 = new QName("urn:schemas-microsoft-com:office:excel", "Checked");
        FMLALINK$86 = new QName("urn:schemas-microsoft-com:office:excel", "FmlaLink");
        FMLAPICT$88 = new QName("urn:schemas-microsoft-com:office:excel", "FmlaPict");
        NOTHREED$90 = new QName("urn:schemas-microsoft-com:office:excel", "NoThreeD");
        FIRSTBUTTON$92 = new QName("urn:schemas-microsoft-com:office:excel", "FirstButton");
        FMLAGROUP$94 = new QName("urn:schemas-microsoft-com:office:excel", "FmlaGroup");
        VAL$96 = new QName("urn:schemas-microsoft-com:office:excel", "Val");
        MIN$98 = new QName("urn:schemas-microsoft-com:office:excel", "Min");
        MAX$100 = new QName("urn:schemas-microsoft-com:office:excel", "Max");
        INC$102 = new QName("urn:schemas-microsoft-com:office:excel", "Inc");
        PAGE$104 = new QName("urn:schemas-microsoft-com:office:excel", "Page");
        HORIZ$106 = new QName("urn:schemas-microsoft-com:office:excel", "Horiz");
        DX$108 = new QName("urn:schemas-microsoft-com:office:excel", "Dx");
        MAPOCX$110 = new QName("urn:schemas-microsoft-com:office:excel", "MapOCX");
        CF$112 = new QName("urn:schemas-microsoft-com:office:excel", "CF");
        CAMERA$114 = new QName("urn:schemas-microsoft-com:office:excel", "Camera");
        RECALCALWAYS$116 = new QName("urn:schemas-microsoft-com:office:excel", "RecalcAlways");
        AUTOSCALE$118 = new QName("urn:schemas-microsoft-com:office:excel", "AutoScale");
        DDE$120 = new QName("urn:schemas-microsoft-com:office:excel", "DDE");
        UIOBJ$122 = new QName("urn:schemas-microsoft-com:office:excel", "UIObj");
        SCRIPTTEXT$124 = new QName("urn:schemas-microsoft-com:office:excel", "ScriptText");
        SCRIPTEXTENDED$126 = new QName("urn:schemas-microsoft-com:office:excel", "ScriptExtended");
        SCRIPTLANGUAGE$128 = new QName("urn:schemas-microsoft-com:office:excel", "ScriptLanguage");
        SCRIPTLOCATION$130 = new QName("urn:schemas-microsoft-com:office:excel", "ScriptLocation");
        FMLATXBX$132 = new QName("urn:schemas-microsoft-com:office:excel", "FmlaTxbx");
        OBJECTTYPE$134 = new QName("", "ObjectType");
    }
}
