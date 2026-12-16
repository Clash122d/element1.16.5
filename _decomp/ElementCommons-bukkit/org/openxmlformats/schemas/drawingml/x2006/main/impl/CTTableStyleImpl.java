// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STGuid;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTablePartStyle;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableBackgroundStyle;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableStyleImpl extends XmlComplexContentImpl implements CTTableStyle
{
    private static final long serialVersionUID = 1L;
    private static final QName TBLBG$0;
    private static final QName WHOLETBL$2;
    private static final QName BAND1H$4;
    private static final QName BAND2H$6;
    private static final QName BAND1V$8;
    private static final QName BAND2V$10;
    private static final QName LASTCOL$12;
    private static final QName FIRSTCOL$14;
    private static final QName LASTROW$16;
    private static final QName SECELL$18;
    private static final QName SWCELL$20;
    private static final QName FIRSTROW$22;
    private static final QName NECELL$24;
    private static final QName NWCELL$26;
    private static final QName EXTLST$28;
    private static final QName STYLEID$30;
    private static final QName STYLENAME$32;
    
    public CTTableStyleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTableBackgroundStyle getTblBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableBackgroundStyle target = null;
            target = (CTTableBackgroundStyle)this.get_store().find_element_user(CTTableStyleImpl.TBLBG$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.TBLBG$0) != 0;
        }
    }
    
    @Override
    public void setTblBg(final CTTableBackgroundStyle tblBg) {
        this.generatedSetterHelperImpl((XmlObject)tblBg, CTTableStyleImpl.TBLBG$0, 0, (short)1);
    }
    
    @Override
    public CTTableBackgroundStyle addNewTblBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableBackgroundStyle target = null;
            target = (CTTableBackgroundStyle)this.get_store().add_element_user(CTTableStyleImpl.TBLBG$0);
            return target;
        }
    }
    
    @Override
    public void unsetTblBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.TBLBG$0, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getWholeTbl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.WHOLETBL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWholeTbl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.WHOLETBL$2) != 0;
        }
    }
    
    @Override
    public void setWholeTbl(final CTTablePartStyle wholeTbl) {
        this.generatedSetterHelperImpl(wholeTbl, CTTableStyleImpl.WHOLETBL$2, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewWholeTbl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.WHOLETBL$2);
            return target;
        }
    }
    
    @Override
    public void unsetWholeTbl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.WHOLETBL$2, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getBand1H() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.BAND1H$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBand1H() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.BAND1H$4) != 0;
        }
    }
    
    @Override
    public void setBand1H(final CTTablePartStyle band1H) {
        this.generatedSetterHelperImpl(band1H, CTTableStyleImpl.BAND1H$4, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewBand1H() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.BAND1H$4);
            return target;
        }
    }
    
    @Override
    public void unsetBand1H() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.BAND1H$4, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getBand2H() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.BAND2H$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBand2H() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.BAND2H$6) != 0;
        }
    }
    
    @Override
    public void setBand2H(final CTTablePartStyle band2H) {
        this.generatedSetterHelperImpl(band2H, CTTableStyleImpl.BAND2H$6, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewBand2H() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.BAND2H$6);
            return target;
        }
    }
    
    @Override
    public void unsetBand2H() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.BAND2H$6, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getBand1V() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.BAND1V$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBand1V() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.BAND1V$8) != 0;
        }
    }
    
    @Override
    public void setBand1V(final CTTablePartStyle band1V) {
        this.generatedSetterHelperImpl(band1V, CTTableStyleImpl.BAND1V$8, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewBand1V() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.BAND1V$8);
            return target;
        }
    }
    
    @Override
    public void unsetBand1V() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.BAND1V$8, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getBand2V() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.BAND2V$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBand2V() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.BAND2V$10) != 0;
        }
    }
    
    @Override
    public void setBand2V(final CTTablePartStyle band2V) {
        this.generatedSetterHelperImpl(band2V, CTTableStyleImpl.BAND2V$10, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewBand2V() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.BAND2V$10);
            return target;
        }
    }
    
    @Override
    public void unsetBand2V() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.BAND2V$10, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getLastCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.LASTCOL$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLastCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.LASTCOL$12) != 0;
        }
    }
    
    @Override
    public void setLastCol(final CTTablePartStyle lastCol) {
        this.generatedSetterHelperImpl(lastCol, CTTableStyleImpl.LASTCOL$12, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewLastCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.LASTCOL$12);
            return target;
        }
    }
    
    @Override
    public void unsetLastCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.LASTCOL$12, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getFirstCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.FIRSTCOL$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.FIRSTCOL$14) != 0;
        }
    }
    
    @Override
    public void setFirstCol(final CTTablePartStyle firstCol) {
        this.generatedSetterHelperImpl(firstCol, CTTableStyleImpl.FIRSTCOL$14, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewFirstCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.FIRSTCOL$14);
            return target;
        }
    }
    
    @Override
    public void unsetFirstCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.FIRSTCOL$14, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getLastRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.LASTROW$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLastRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.LASTROW$16) != 0;
        }
    }
    
    @Override
    public void setLastRow(final CTTablePartStyle lastRow) {
        this.generatedSetterHelperImpl(lastRow, CTTableStyleImpl.LASTROW$16, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewLastRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.LASTROW$16);
            return target;
        }
    }
    
    @Override
    public void unsetLastRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.LASTROW$16, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getSeCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.SECELL$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSeCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.SECELL$18) != 0;
        }
    }
    
    @Override
    public void setSeCell(final CTTablePartStyle seCell) {
        this.generatedSetterHelperImpl(seCell, CTTableStyleImpl.SECELL$18, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewSeCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.SECELL$18);
            return target;
        }
    }
    
    @Override
    public void unsetSeCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.SECELL$18, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getSwCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.SWCELL$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSwCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.SWCELL$20) != 0;
        }
    }
    
    @Override
    public void setSwCell(final CTTablePartStyle swCell) {
        this.generatedSetterHelperImpl(swCell, CTTableStyleImpl.SWCELL$20, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewSwCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.SWCELL$20);
            return target;
        }
    }
    
    @Override
    public void unsetSwCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.SWCELL$20, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getFirstRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.FIRSTROW$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.FIRSTROW$22) != 0;
        }
    }
    
    @Override
    public void setFirstRow(final CTTablePartStyle firstRow) {
        this.generatedSetterHelperImpl(firstRow, CTTableStyleImpl.FIRSTROW$22, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewFirstRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.FIRSTROW$22);
            return target;
        }
    }
    
    @Override
    public void unsetFirstRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.FIRSTROW$22, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getNeCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.NECELL$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNeCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.NECELL$24) != 0;
        }
    }
    
    @Override
    public void setNeCell(final CTTablePartStyle neCell) {
        this.generatedSetterHelperImpl(neCell, CTTableStyleImpl.NECELL$24, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewNeCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.NECELL$24);
            return target;
        }
    }
    
    @Override
    public void unsetNeCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.NECELL$24, 0);
        }
    }
    
    @Override
    public CTTablePartStyle getNwCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().find_element_user(CTTableStyleImpl.NWCELL$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNwCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableStyleImpl.NWCELL$26) != 0;
        }
    }
    
    @Override
    public void setNwCell(final CTTablePartStyle nwCell) {
        this.generatedSetterHelperImpl(nwCell, CTTableStyleImpl.NWCELL$26, 0, (short)1);
    }
    
    @Override
    public CTTablePartStyle addNewNwCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePartStyle target = null;
            target = (CTTablePartStyle)this.get_store().add_element_user(CTTableStyleImpl.NWCELL$26);
            return target;
        }
    }
    
    @Override
    public void unsetNwCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.NWCELL$26, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTableStyleImpl.EXTLST$28, 0);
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
            return this.get_store().count_elements(CTTableStyleImpl.EXTLST$28) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTableStyleImpl.EXTLST$28, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTableStyleImpl.EXTLST$28);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableStyleImpl.EXTLST$28, 0);
        }
    }
    
    @Override
    public String getStyleId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.STYLEID$30);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGuid xgetStyleId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTTableStyleImpl.STYLEID$30);
            return target;
        }
    }
    
    @Override
    public void setStyleId(final String styleId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.STYLEID$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleImpl.STYLEID$30);
            }
            target.setStringValue(styleId);
        }
    }
    
    @Override
    public void xsetStyleId(final STGuid styleId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGuid target = null;
            target = (STGuid)this.get_store().find_attribute_user(CTTableStyleImpl.STYLEID$30);
            if (target == null) {
                target = (STGuid)this.get_store().add_attribute_user(CTTableStyleImpl.STYLEID$30);
            }
            target.set(styleId);
        }
    }
    
    @Override
    public String getStyleName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.STYLENAME$32);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetStyleName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTableStyleImpl.STYLENAME$32);
            return target;
        }
    }
    
    @Override
    public void setStyleName(final String styleName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableStyleImpl.STYLENAME$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableStyleImpl.STYLENAME$32);
            }
            target.setStringValue(styleName);
        }
    }
    
    @Override
    public void xsetStyleName(final XmlString styleName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTTableStyleImpl.STYLENAME$32);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTTableStyleImpl.STYLENAME$32);
            }
            target.set(styleName);
        }
    }
    
    static {
        TBLBG$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tblBg");
        WHOLETBL$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "wholeTbl");
        BAND1H$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "band1H");
        BAND2H$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "band2H");
        BAND1V$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "band1V");
        BAND2V$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "band2V");
        LASTCOL$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lastCol");
        FIRSTCOL$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "firstCol");
        LASTROW$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lastRow");
        SECELL$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "seCell");
        SWCELL$20 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "swCell");
        FIRSTROW$22 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "firstRow");
        NECELL$24 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "neCell");
        NWCELL$26 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "nwCell");
        EXTLST$28 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        STYLEID$30 = new QName("", "styleId");
        STYLENAME$32 = new QName("", "styleName");
    }
}
