// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellRef;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSheetViewType;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotSelection;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSelection;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPane;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetView;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSheetViewImpl extends XmlComplexContentImpl implements CTSheetView
{
    private static final long serialVersionUID = 1L;
    private static final QName PANE$0;
    private static final QName SELECTION$2;
    private static final QName PIVOTSELECTION$4;
    private static final QName EXTLST$6;
    private static final QName WINDOWPROTECTION$8;
    private static final QName SHOWFORMULAS$10;
    private static final QName SHOWGRIDLINES$12;
    private static final QName SHOWROWCOLHEADERS$14;
    private static final QName SHOWZEROS$16;
    private static final QName RIGHTTOLEFT$18;
    private static final QName TABSELECTED$20;
    private static final QName SHOWRULER$22;
    private static final QName SHOWOUTLINESYMBOLS$24;
    private static final QName DEFAULTGRIDCOLOR$26;
    private static final QName SHOWWHITESPACE$28;
    private static final QName VIEW$30;
    private static final QName TOPLEFTCELL$32;
    private static final QName COLORID$34;
    private static final QName ZOOMSCALE$36;
    private static final QName ZOOMSCALENORMAL$38;
    private static final QName ZOOMSCALESHEETLAYOUTVIEW$40;
    private static final QName ZOOMSCALEPAGELAYOUTVIEW$42;
    private static final QName WORKBOOKVIEWID$44;
    
    public CTSheetViewImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPane getPane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPane target = null;
            target = (CTPane)this.get_store().find_element_user(CTSheetViewImpl.PANE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSheetViewImpl.PANE$0) != 0;
        }
    }
    
    @Override
    public void setPane(final CTPane pane) {
        this.generatedSetterHelperImpl(pane, CTSheetViewImpl.PANE$0, 0, (short)1);
    }
    
    @Override
    public CTPane addNewPane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPane target = null;
            target = (CTPane)this.get_store().add_element_user(CTSheetViewImpl.PANE$0);
            return target;
        }
    }
    
    @Override
    public void unsetPane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetViewImpl.PANE$0, 0);
        }
    }
    
    @Override
    public List<CTSelection> getSelectionList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SelectionList extends AbstractList<CTSelection>
            {
                @Override
                public CTSelection get(final int i) {
                    return CTSheetViewImpl.this.getSelectionArray(i);
                }
                
                @Override
                public CTSelection set(final int i, final CTSelection o) {
                    final CTSelection old = CTSheetViewImpl.this.getSelectionArray(i);
                    CTSheetViewImpl.this.setSelectionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSelection o) {
                    CTSheetViewImpl.this.insertNewSelection(i).set(o);
                }
                
                @Override
                public CTSelection remove(final int i) {
                    final CTSelection old = CTSheetViewImpl.this.getSelectionArray(i);
                    CTSheetViewImpl.this.removeSelection(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSheetViewImpl.this.sizeOfSelectionArray();
                }
            }
            return new SelectionList();
        }
    }
    
    @Override
    public CTSelection[] getSelectionArray() {
        return this.getXmlObjectArray(CTSheetViewImpl.SELECTION$2, new CTSelection[0]);
    }
    
    @Override
    public CTSelection getSelectionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSelection target = null;
            target = (CTSelection)this.get_store().find_element_user(CTSheetViewImpl.SELECTION$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSelectionArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSheetViewImpl.SELECTION$2);
        }
    }
    
    @Override
    public void setSelectionArray(final CTSelection[] selectionArray) {
        this.check_orphaned();
        this.arraySetterHelper(selectionArray, CTSheetViewImpl.SELECTION$2);
    }
    
    @Override
    public void setSelectionArray(final int i, final CTSelection selection) {
        this.generatedSetterHelperImpl(selection, CTSheetViewImpl.SELECTION$2, i, (short)2);
    }
    
    @Override
    public CTSelection insertNewSelection(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSelection target = null;
            target = (CTSelection)this.get_store().insert_element_user(CTSheetViewImpl.SELECTION$2, i);
            return target;
        }
    }
    
    @Override
    public CTSelection addNewSelection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSelection target = null;
            target = (CTSelection)this.get_store().add_element_user(CTSheetViewImpl.SELECTION$2);
            return target;
        }
    }
    
    @Override
    public void removeSelection(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetViewImpl.SELECTION$2, i);
        }
    }
    
    @Override
    public List<CTPivotSelection> getPivotSelectionList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PivotSelectionList extends AbstractList<CTPivotSelection>
            {
                @Override
                public CTPivotSelection get(final int i) {
                    return CTSheetViewImpl.this.getPivotSelectionArray(i);
                }
                
                @Override
                public CTPivotSelection set(final int i, final CTPivotSelection o) {
                    final CTPivotSelection old = CTSheetViewImpl.this.getPivotSelectionArray(i);
                    CTSheetViewImpl.this.setPivotSelectionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPivotSelection o) {
                    CTSheetViewImpl.this.insertNewPivotSelection(i).set((XmlObject)o);
                }
                
                @Override
                public CTPivotSelection remove(final int i) {
                    final CTPivotSelection old = CTSheetViewImpl.this.getPivotSelectionArray(i);
                    CTSheetViewImpl.this.removePivotSelection(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSheetViewImpl.this.sizeOfPivotSelectionArray();
                }
            }
            return new PivotSelectionList();
        }
    }
    
    @Override
    public CTPivotSelection[] getPivotSelectionArray() {
        return this.getXmlObjectArray(CTSheetViewImpl.PIVOTSELECTION$4, new CTPivotSelection[0]);
    }
    
    @Override
    public CTPivotSelection getPivotSelectionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotSelection target = null;
            target = (CTPivotSelection)this.get_store().find_element_user(CTSheetViewImpl.PIVOTSELECTION$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPivotSelectionArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSheetViewImpl.PIVOTSELECTION$4);
        }
    }
    
    @Override
    public void setPivotSelectionArray(final CTPivotSelection[] pivotSelectionArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])pivotSelectionArray, CTSheetViewImpl.PIVOTSELECTION$4);
    }
    
    @Override
    public void setPivotSelectionArray(final int i, final CTPivotSelection pivotSelection) {
        this.generatedSetterHelperImpl((XmlObject)pivotSelection, CTSheetViewImpl.PIVOTSELECTION$4, i, (short)2);
    }
    
    @Override
    public CTPivotSelection insertNewPivotSelection(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotSelection target = null;
            target = (CTPivotSelection)this.get_store().insert_element_user(CTSheetViewImpl.PIVOTSELECTION$4, i);
            return target;
        }
    }
    
    @Override
    public CTPivotSelection addNewPivotSelection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotSelection target = null;
            target = (CTPivotSelection)this.get_store().add_element_user(CTSheetViewImpl.PIVOTSELECTION$4);
            return target;
        }
    }
    
    @Override
    public void removePivotSelection(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetViewImpl.PIVOTSELECTION$4, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTSheetViewImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTSheetViewImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTSheetViewImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTSheetViewImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetViewImpl.EXTLST$6, 0);
        }
    }
    
    @Override
    public boolean getWindowProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.WINDOWPROTECTION$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.WINDOWPROTECTION$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetWindowProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.WINDOWPROTECTION$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.WINDOWPROTECTION$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWindowProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.WINDOWPROTECTION$8) != null;
        }
    }
    
    @Override
    public void setWindowProtection(final boolean windowProtection) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.WINDOWPROTECTION$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.WINDOWPROTECTION$8);
            }
            target.setBooleanValue(windowProtection);
        }
    }
    
    @Override
    public void xsetWindowProtection(final XmlBoolean windowProtection) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.WINDOWPROTECTION$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.WINDOWPROTECTION$8);
            }
            target.set(windowProtection);
        }
    }
    
    @Override
    public void unsetWindowProtection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.WINDOWPROTECTION$8);
        }
    }
    
    @Override
    public boolean getShowFormulas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWFORMULAS$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.SHOWFORMULAS$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowFormulas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWFORMULAS$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.SHOWFORMULAS$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowFormulas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.SHOWFORMULAS$10) != null;
        }
    }
    
    @Override
    public void setShowFormulas(final boolean showFormulas) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWFORMULAS$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWFORMULAS$10);
            }
            target.setBooleanValue(showFormulas);
        }
    }
    
    @Override
    public void xsetShowFormulas(final XmlBoolean showFormulas) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWFORMULAS$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWFORMULAS$10);
            }
            target.set(showFormulas);
        }
    }
    
    @Override
    public void unsetShowFormulas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.SHOWFORMULAS$10);
        }
    }
    
    @Override
    public boolean getShowGridLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWGRIDLINES$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.SHOWGRIDLINES$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowGridLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWGRIDLINES$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.SHOWGRIDLINES$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowGridLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.SHOWGRIDLINES$12) != null;
        }
    }
    
    @Override
    public void setShowGridLines(final boolean showGridLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWGRIDLINES$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWGRIDLINES$12);
            }
            target.setBooleanValue(showGridLines);
        }
    }
    
    @Override
    public void xsetShowGridLines(final XmlBoolean showGridLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWGRIDLINES$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWGRIDLINES$12);
            }
            target.set(showGridLines);
        }
    }
    
    @Override
    public void unsetShowGridLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.SHOWGRIDLINES$12);
        }
    }
    
    @Override
    public boolean getShowRowColHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWROWCOLHEADERS$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.SHOWROWCOLHEADERS$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowRowColHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWROWCOLHEADERS$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.SHOWROWCOLHEADERS$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowRowColHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.SHOWROWCOLHEADERS$14) != null;
        }
    }
    
    @Override
    public void setShowRowColHeaders(final boolean showRowColHeaders) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWROWCOLHEADERS$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWROWCOLHEADERS$14);
            }
            target.setBooleanValue(showRowColHeaders);
        }
    }
    
    @Override
    public void xsetShowRowColHeaders(final XmlBoolean showRowColHeaders) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWROWCOLHEADERS$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWROWCOLHEADERS$14);
            }
            target.set(showRowColHeaders);
        }
    }
    
    @Override
    public void unsetShowRowColHeaders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.SHOWROWCOLHEADERS$14);
        }
    }
    
    @Override
    public boolean getShowZeros() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWZEROS$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.SHOWZEROS$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowZeros() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWZEROS$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.SHOWZEROS$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowZeros() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.SHOWZEROS$16) != null;
        }
    }
    
    @Override
    public void setShowZeros(final boolean showZeros) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWZEROS$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWZEROS$16);
            }
            target.setBooleanValue(showZeros);
        }
    }
    
    @Override
    public void xsetShowZeros(final XmlBoolean showZeros) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWZEROS$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWZEROS$16);
            }
            target.set(showZeros);
        }
    }
    
    @Override
    public void unsetShowZeros() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.SHOWZEROS$16);
        }
    }
    
    @Override
    public boolean getRightToLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.RIGHTTOLEFT$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.RIGHTTOLEFT$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRightToLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.RIGHTTOLEFT$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.RIGHTTOLEFT$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRightToLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.RIGHTTOLEFT$18) != null;
        }
    }
    
    @Override
    public void setRightToLeft(final boolean rightToLeft) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.RIGHTTOLEFT$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.RIGHTTOLEFT$18);
            }
            target.setBooleanValue(rightToLeft);
        }
    }
    
    @Override
    public void xsetRightToLeft(final XmlBoolean rightToLeft) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.RIGHTTOLEFT$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.RIGHTTOLEFT$18);
            }
            target.set(rightToLeft);
        }
    }
    
    @Override
    public void unsetRightToLeft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.RIGHTTOLEFT$18);
        }
    }
    
    @Override
    public boolean getTabSelected() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.TABSELECTED$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.TABSELECTED$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetTabSelected() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.TABSELECTED$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.TABSELECTED$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTabSelected() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.TABSELECTED$20) != null;
        }
    }
    
    @Override
    public void setTabSelected(final boolean tabSelected) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.TABSELECTED$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.TABSELECTED$20);
            }
            target.setBooleanValue(tabSelected);
        }
    }
    
    @Override
    public void xsetTabSelected(final XmlBoolean tabSelected) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.TABSELECTED$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.TABSELECTED$20);
            }
            target.set(tabSelected);
        }
    }
    
    @Override
    public void unsetTabSelected() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.TABSELECTED$20);
        }
    }
    
    @Override
    public boolean getShowRuler() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWRULER$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.SHOWRULER$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowRuler() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWRULER$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.SHOWRULER$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowRuler() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.SHOWRULER$22) != null;
        }
    }
    
    @Override
    public void setShowRuler(final boolean showRuler) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWRULER$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWRULER$22);
            }
            target.setBooleanValue(showRuler);
        }
    }
    
    @Override
    public void xsetShowRuler(final XmlBoolean showRuler) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWRULER$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWRULER$22);
            }
            target.set(showRuler);
        }
    }
    
    @Override
    public void unsetShowRuler() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.SHOWRULER$22);
        }
    }
    
    @Override
    public boolean getShowOutlineSymbols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWOUTLINESYMBOLS$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.SHOWOUTLINESYMBOLS$24);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowOutlineSymbols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWOUTLINESYMBOLS$24);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.SHOWOUTLINESYMBOLS$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowOutlineSymbols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.SHOWOUTLINESYMBOLS$24) != null;
        }
    }
    
    @Override
    public void setShowOutlineSymbols(final boolean showOutlineSymbols) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWOUTLINESYMBOLS$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWOUTLINESYMBOLS$24);
            }
            target.setBooleanValue(showOutlineSymbols);
        }
    }
    
    @Override
    public void xsetShowOutlineSymbols(final XmlBoolean showOutlineSymbols) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWOUTLINESYMBOLS$24);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWOUTLINESYMBOLS$24);
            }
            target.set(showOutlineSymbols);
        }
    }
    
    @Override
    public void unsetShowOutlineSymbols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.SHOWOUTLINESYMBOLS$24);
        }
    }
    
    @Override
    public boolean getDefaultGridColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.DEFAULTGRIDCOLOR$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.DEFAULTGRIDCOLOR$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDefaultGridColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.DEFAULTGRIDCOLOR$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.DEFAULTGRIDCOLOR$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultGridColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.DEFAULTGRIDCOLOR$26) != null;
        }
    }
    
    @Override
    public void setDefaultGridColor(final boolean defaultGridColor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.DEFAULTGRIDCOLOR$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.DEFAULTGRIDCOLOR$26);
            }
            target.setBooleanValue(defaultGridColor);
        }
    }
    
    @Override
    public void xsetDefaultGridColor(final XmlBoolean defaultGridColor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.DEFAULTGRIDCOLOR$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.DEFAULTGRIDCOLOR$26);
            }
            target.set(defaultGridColor);
        }
    }
    
    @Override
    public void unsetDefaultGridColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.DEFAULTGRIDCOLOR$26);
        }
    }
    
    @Override
    public boolean getShowWhiteSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWWHITESPACE$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.SHOWWHITESPACE$28);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowWhiteSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWWHITESPACE$28);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetViewImpl.SHOWWHITESPACE$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowWhiteSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.SHOWWHITESPACE$28) != null;
        }
    }
    
    @Override
    public void setShowWhiteSpace(final boolean showWhiteSpace) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWWHITESPACE$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWWHITESPACE$28);
            }
            target.setBooleanValue(showWhiteSpace);
        }
    }
    
    @Override
    public void xsetShowWhiteSpace(final XmlBoolean showWhiteSpace) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetViewImpl.SHOWWHITESPACE$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetViewImpl.SHOWWHITESPACE$28);
            }
            target.set(showWhiteSpace);
        }
    }
    
    @Override
    public void unsetShowWhiteSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.SHOWWHITESPACE$28);
        }
    }
    
    @Override
    public STSheetViewType.Enum getView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.VIEW$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.VIEW$30);
            }
            if (target == null) {
                return null;
            }
            return (STSheetViewType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STSheetViewType xgetView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSheetViewType target = null;
            target = (STSheetViewType)this.get_store().find_attribute_user(CTSheetViewImpl.VIEW$30);
            if (target == null) {
                target = (STSheetViewType)this.get_default_attribute_value(CTSheetViewImpl.VIEW$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.VIEW$30) != null;
        }
    }
    
    @Override
    public void setView(final STSheetViewType.Enum view) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.VIEW$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.VIEW$30);
            }
            target.setEnumValue((StringEnumAbstractBase)view);
        }
    }
    
    @Override
    public void xsetView(final STSheetViewType view) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSheetViewType target = null;
            target = (STSheetViewType)this.get_store().find_attribute_user(CTSheetViewImpl.VIEW$30);
            if (target == null) {
                target = (STSheetViewType)this.get_store().add_attribute_user(CTSheetViewImpl.VIEW$30);
            }
            target.set((XmlObject)view);
        }
    }
    
    @Override
    public void unsetView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.VIEW$30);
        }
    }
    
    @Override
    public String getTopLeftCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.TOPLEFTCELL$32);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STCellRef xgetTopLeftCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTSheetViewImpl.TOPLEFTCELL$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetTopLeftCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.TOPLEFTCELL$32) != null;
        }
    }
    
    @Override
    public void setTopLeftCell(final String topLeftCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.TOPLEFTCELL$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.TOPLEFTCELL$32);
            }
            target.setStringValue(topLeftCell);
        }
    }
    
    @Override
    public void xsetTopLeftCell(final STCellRef topLeftCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTSheetViewImpl.TOPLEFTCELL$32);
            if (target == null) {
                target = (STCellRef)this.get_store().add_attribute_user(CTSheetViewImpl.TOPLEFTCELL$32);
            }
            target.set(topLeftCell);
        }
    }
    
    @Override
    public void unsetTopLeftCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.TOPLEFTCELL$32);
        }
    }
    
    @Override
    public long getColorId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.COLORID$34);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.COLORID$34);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetColorId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.COLORID$34);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTSheetViewImpl.COLORID$34);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColorId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.COLORID$34) != null;
        }
    }
    
    @Override
    public void setColorId(final long colorId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.COLORID$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.COLORID$34);
            }
            target.setLongValue(colorId);
        }
    }
    
    @Override
    public void xsetColorId(final XmlUnsignedInt colorId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.COLORID$34);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSheetViewImpl.COLORID$34);
            }
            target.set(colorId);
        }
    }
    
    @Override
    public void unsetColorId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.COLORID$34);
        }
    }
    
    @Override
    public long getZoomScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALE$36);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.ZOOMSCALE$36);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetZoomScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALE$36);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTSheetViewImpl.ZOOMSCALE$36);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetZoomScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALE$36) != null;
        }
    }
    
    @Override
    public void setZoomScale(final long zoomScale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALE$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.ZOOMSCALE$36);
            }
            target.setLongValue(zoomScale);
        }
    }
    
    @Override
    public void xsetZoomScale(final XmlUnsignedInt zoomScale) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALE$36);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSheetViewImpl.ZOOMSCALE$36);
            }
            target.set(zoomScale);
        }
    }
    
    @Override
    public void unsetZoomScale() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.ZOOMSCALE$36);
        }
    }
    
    @Override
    public long getZoomScaleNormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALENORMAL$38);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.ZOOMSCALENORMAL$38);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetZoomScaleNormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALENORMAL$38);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTSheetViewImpl.ZOOMSCALENORMAL$38);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetZoomScaleNormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALENORMAL$38) != null;
        }
    }
    
    @Override
    public void setZoomScaleNormal(final long zoomScaleNormal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALENORMAL$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.ZOOMSCALENORMAL$38);
            }
            target.setLongValue(zoomScaleNormal);
        }
    }
    
    @Override
    public void xsetZoomScaleNormal(final XmlUnsignedInt zoomScaleNormal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALENORMAL$38);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSheetViewImpl.ZOOMSCALENORMAL$38);
            }
            target.set(zoomScaleNormal);
        }
    }
    
    @Override
    public void unsetZoomScaleNormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.ZOOMSCALENORMAL$38);
        }
    }
    
    @Override
    public long getZoomScaleSheetLayoutView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALESHEETLAYOUTVIEW$40);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.ZOOMSCALESHEETLAYOUTVIEW$40);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetZoomScaleSheetLayoutView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALESHEETLAYOUTVIEW$40);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTSheetViewImpl.ZOOMSCALESHEETLAYOUTVIEW$40);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetZoomScaleSheetLayoutView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALESHEETLAYOUTVIEW$40) != null;
        }
    }
    
    @Override
    public void setZoomScaleSheetLayoutView(final long zoomScaleSheetLayoutView) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALESHEETLAYOUTVIEW$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.ZOOMSCALESHEETLAYOUTVIEW$40);
            }
            target.setLongValue(zoomScaleSheetLayoutView);
        }
    }
    
    @Override
    public void xsetZoomScaleSheetLayoutView(final XmlUnsignedInt zoomScaleSheetLayoutView) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALESHEETLAYOUTVIEW$40);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSheetViewImpl.ZOOMSCALESHEETLAYOUTVIEW$40);
            }
            target.set(zoomScaleSheetLayoutView);
        }
    }
    
    @Override
    public void unsetZoomScaleSheetLayoutView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.ZOOMSCALESHEETLAYOUTVIEW$40);
        }
    }
    
    @Override
    public long getZoomScalePageLayoutView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALEPAGELAYOUTVIEW$42);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetViewImpl.ZOOMSCALEPAGELAYOUTVIEW$42);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetZoomScalePageLayoutView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALEPAGELAYOUTVIEW$42);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTSheetViewImpl.ZOOMSCALEPAGELAYOUTVIEW$42);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetZoomScalePageLayoutView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALEPAGELAYOUTVIEW$42) != null;
        }
    }
    
    @Override
    public void setZoomScalePageLayoutView(final long zoomScalePageLayoutView) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALEPAGELAYOUTVIEW$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.ZOOMSCALEPAGELAYOUTVIEW$42);
            }
            target.setLongValue(zoomScalePageLayoutView);
        }
    }
    
    @Override
    public void xsetZoomScalePageLayoutView(final XmlUnsignedInt zoomScalePageLayoutView) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.ZOOMSCALEPAGELAYOUTVIEW$42);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSheetViewImpl.ZOOMSCALEPAGELAYOUTVIEW$42);
            }
            target.set(zoomScalePageLayoutView);
        }
    }
    
    @Override
    public void unsetZoomScalePageLayoutView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetViewImpl.ZOOMSCALEPAGELAYOUTVIEW$42);
        }
    }
    
    @Override
    public long getWorkbookViewId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.WORKBOOKVIEWID$44);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetWorkbookViewId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.WORKBOOKVIEWID$44);
            return target;
        }
    }
    
    @Override
    public void setWorkbookViewId(final long workbookViewId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetViewImpl.WORKBOOKVIEWID$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetViewImpl.WORKBOOKVIEWID$44);
            }
            target.setLongValue(workbookViewId);
        }
    }
    
    @Override
    public void xsetWorkbookViewId(final XmlUnsignedInt workbookViewId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetViewImpl.WORKBOOKVIEWID$44);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSheetViewImpl.WORKBOOKVIEWID$44);
            }
            target.set(workbookViewId);
        }
    }
    
    static {
        PANE$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pane");
        SELECTION$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "selection");
        PIVOTSELECTION$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pivotSelection");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        WINDOWPROTECTION$8 = new QName("", "windowProtection");
        SHOWFORMULAS$10 = new QName("", "showFormulas");
        SHOWGRIDLINES$12 = new QName("", "showGridLines");
        SHOWROWCOLHEADERS$14 = new QName("", "showRowColHeaders");
        SHOWZEROS$16 = new QName("", "showZeros");
        RIGHTTOLEFT$18 = new QName("", "rightToLeft");
        TABSELECTED$20 = new QName("", "tabSelected");
        SHOWRULER$22 = new QName("", "showRuler");
        SHOWOUTLINESYMBOLS$24 = new QName("", "showOutlineSymbols");
        DEFAULTGRIDCOLOR$26 = new QName("", "defaultGridColor");
        SHOWWHITESPACE$28 = new QName("", "showWhiteSpace");
        VIEW$30 = new QName("", "view");
        TOPLEFTCELL$32 = new QName("", "topLeftCell");
        COLORID$34 = new QName("", "colorId");
        ZOOMSCALE$36 = new QName("", "zoomScale");
        ZOOMSCALENORMAL$38 = new QName("", "zoomScaleNormal");
        ZOOMSCALESHEETLAYOUTVIEW$40 = new QName("", "zoomScaleSheetLayoutView");
        ZOOMSCALEPAGELAYOUTVIEW$42 = new QName("", "zoomScalePageLayoutView");
        WORKBOOKVIEWID$44 = new QName("", "workbookViewId");
    }
}
