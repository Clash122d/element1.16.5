// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTRelId;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPageSetup;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPageMargins;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTHeaderFooter;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPrintSettings;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPrintSettingsImpl extends XmlComplexContentImpl implements CTPrintSettings
{
    private static final long serialVersionUID = 1L;
    private static final QName HEADERFOOTER$0;
    private static final QName PAGEMARGINS$2;
    private static final QName PAGESETUP$4;
    private static final QName LEGACYDRAWINGHF$6;
    
    public CTPrintSettingsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTHeaderFooter getHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().find_element_user(CTPrintSettingsImpl.HEADERFOOTER$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPrintSettingsImpl.HEADERFOOTER$0) != 0;
        }
    }
    
    @Override
    public void setHeaderFooter(final CTHeaderFooter headerFooter) {
        this.generatedSetterHelperImpl(headerFooter, CTPrintSettingsImpl.HEADERFOOTER$0, 0, (short)1);
    }
    
    @Override
    public CTHeaderFooter addNewHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHeaderFooter target = null;
            target = (CTHeaderFooter)this.get_store().add_element_user(CTPrintSettingsImpl.HEADERFOOTER$0);
            return target;
        }
    }
    
    @Override
    public void unsetHeaderFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPrintSettingsImpl.HEADERFOOTER$0, 0);
        }
    }
    
    @Override
    public CTPageMargins getPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageMargins target = null;
            target = (CTPageMargins)this.get_store().find_element_user(CTPrintSettingsImpl.PAGEMARGINS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPrintSettingsImpl.PAGEMARGINS$2) != 0;
        }
    }
    
    @Override
    public void setPageMargins(final CTPageMargins pageMargins) {
        this.generatedSetterHelperImpl(pageMargins, CTPrintSettingsImpl.PAGEMARGINS$2, 0, (short)1);
    }
    
    @Override
    public CTPageMargins addNewPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageMargins target = null;
            target = (CTPageMargins)this.get_store().add_element_user(CTPrintSettingsImpl.PAGEMARGINS$2);
            return target;
        }
    }
    
    @Override
    public void unsetPageMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPrintSettingsImpl.PAGEMARGINS$2, 0);
        }
    }
    
    @Override
    public CTPageSetup getPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageSetup target = null;
            target = (CTPageSetup)this.get_store().find_element_user(CTPrintSettingsImpl.PAGESETUP$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPrintSettingsImpl.PAGESETUP$4) != 0;
        }
    }
    
    @Override
    public void setPageSetup(final CTPageSetup pageSetup) {
        this.generatedSetterHelperImpl(pageSetup, CTPrintSettingsImpl.PAGESETUP$4, 0, (short)1);
    }
    
    @Override
    public CTPageSetup addNewPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageSetup target = null;
            target = (CTPageSetup)this.get_store().add_element_user(CTPrintSettingsImpl.PAGESETUP$4);
            return target;
        }
    }
    
    @Override
    public void unsetPageSetup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPrintSettingsImpl.PAGESETUP$4, 0);
        }
    }
    
    @Override
    public CTRelId getLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelId target = null;
            target = (CTRelId)this.get_store().find_element_user(CTPrintSettingsImpl.LEGACYDRAWINGHF$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPrintSettingsImpl.LEGACYDRAWINGHF$6) != 0;
        }
    }
    
    @Override
    public void setLegacyDrawingHF(final CTRelId legacyDrawingHF) {
        this.generatedSetterHelperImpl(legacyDrawingHF, CTPrintSettingsImpl.LEGACYDRAWINGHF$6, 0, (short)1);
    }
    
    @Override
    public CTRelId addNewLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelId target = null;
            target = (CTRelId)this.get_store().add_element_user(CTPrintSettingsImpl.LEGACYDRAWINGHF$6);
            return target;
        }
    }
    
    @Override
    public void unsetLegacyDrawingHF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPrintSettingsImpl.LEGACYDRAWINGHF$6, 0);
        }
    }
    
    static {
        HEADERFOOTER$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "headerFooter");
        PAGEMARGINS$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pageMargins");
        PAGESETUP$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pageSetup");
        LEGACYDRAWINGHF$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "legacyDrawingHF");
    }
}
