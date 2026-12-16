// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTMarkerSize;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTMarkerStyle;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTMarker;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTMarkerImpl extends XmlComplexContentImpl implements CTMarker
{
    private static final long serialVersionUID = 1L;
    private static final QName SYMBOL$0;
    private static final QName SIZE$2;
    private static final QName SPPR$4;
    private static final QName EXTLST$6;
    
    public CTMarkerImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTMarkerStyle getSymbol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkerStyle target = null;
            target = (CTMarkerStyle)this.get_store().find_element_user(CTMarkerImpl.SYMBOL$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSymbol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTMarkerImpl.SYMBOL$0) != 0;
        }
    }
    
    @Override
    public void setSymbol(final CTMarkerStyle symbol) {
        this.generatedSetterHelperImpl(symbol, CTMarkerImpl.SYMBOL$0, 0, (short)1);
    }
    
    @Override
    public CTMarkerStyle addNewSymbol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkerStyle target = null;
            target = (CTMarkerStyle)this.get_store().add_element_user(CTMarkerImpl.SYMBOL$0);
            return target;
        }
    }
    
    @Override
    public void unsetSymbol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTMarkerImpl.SYMBOL$0, 0);
        }
    }
    
    @Override
    public CTMarkerSize getSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkerSize target = null;
            target = (CTMarkerSize)this.get_store().find_element_user(CTMarkerImpl.SIZE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTMarkerImpl.SIZE$2) != 0;
        }
    }
    
    @Override
    public void setSize(final CTMarkerSize size) {
        this.generatedSetterHelperImpl(size, CTMarkerImpl.SIZE$2, 0, (short)1);
    }
    
    @Override
    public CTMarkerSize addNewSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkerSize target = null;
            target = (CTMarkerSize)this.get_store().add_element_user(CTMarkerImpl.SIZE$2);
            return target;
        }
    }
    
    @Override
    public void unsetSize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTMarkerImpl.SIZE$2, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTMarkerImpl.SPPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTMarkerImpl.SPPR$4) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTMarkerImpl.SPPR$4, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTMarkerImpl.SPPR$4);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTMarkerImpl.SPPR$4, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTMarkerImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTMarkerImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTMarkerImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTMarkerImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTMarkerImpl.EXTLST$6, 0);
        }
    }
    
    static {
        SYMBOL$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "symbol");
        SIZE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "size");
        SPPR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
