// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrData;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrRef;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumData;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumRef;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTMultiLvlStrRef;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxDataSource;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAxDataSourceImpl extends XmlComplexContentImpl implements CTAxDataSource
{
    private static final long serialVersionUID = 1L;
    private static final QName MULTILVLSTRREF$0;
    private static final QName NUMREF$2;
    private static final QName NUMLIT$4;
    private static final QName STRREF$6;
    private static final QName STRLIT$8;
    
    public CTAxDataSourceImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTMultiLvlStrRef getMultiLvlStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMultiLvlStrRef target = null;
            target = (CTMultiLvlStrRef)this.get_store().find_element_user(CTAxDataSourceImpl.MULTILVLSTRREF$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMultiLvlStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAxDataSourceImpl.MULTILVLSTRREF$0) != 0;
        }
    }
    
    @Override
    public void setMultiLvlStrRef(final CTMultiLvlStrRef multiLvlStrRef) {
        this.generatedSetterHelperImpl((XmlObject)multiLvlStrRef, CTAxDataSourceImpl.MULTILVLSTRREF$0, 0, (short)1);
    }
    
    @Override
    public CTMultiLvlStrRef addNewMultiLvlStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMultiLvlStrRef target = null;
            target = (CTMultiLvlStrRef)this.get_store().add_element_user(CTAxDataSourceImpl.MULTILVLSTRREF$0);
            return target;
        }
    }
    
    @Override
    public void unsetMultiLvlStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAxDataSourceImpl.MULTILVLSTRREF$0, 0);
        }
    }
    
    @Override
    public CTNumRef getNumRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumRef target = null;
            target = (CTNumRef)this.get_store().find_element_user(CTAxDataSourceImpl.NUMREF$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAxDataSourceImpl.NUMREF$2) != 0;
        }
    }
    
    @Override
    public void setNumRef(final CTNumRef numRef) {
        this.generatedSetterHelperImpl(numRef, CTAxDataSourceImpl.NUMREF$2, 0, (short)1);
    }
    
    @Override
    public CTNumRef addNewNumRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumRef target = null;
            target = (CTNumRef)this.get_store().add_element_user(CTAxDataSourceImpl.NUMREF$2);
            return target;
        }
    }
    
    @Override
    public void unsetNumRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAxDataSourceImpl.NUMREF$2, 0);
        }
    }
    
    @Override
    public CTNumData getNumLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumData target = null;
            target = (CTNumData)this.get_store().find_element_user(CTAxDataSourceImpl.NUMLIT$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAxDataSourceImpl.NUMLIT$4) != 0;
        }
    }
    
    @Override
    public void setNumLit(final CTNumData numLit) {
        this.generatedSetterHelperImpl(numLit, CTAxDataSourceImpl.NUMLIT$4, 0, (short)1);
    }
    
    @Override
    public CTNumData addNewNumLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumData target = null;
            target = (CTNumData)this.get_store().add_element_user(CTAxDataSourceImpl.NUMLIT$4);
            return target;
        }
    }
    
    @Override
    public void unsetNumLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAxDataSourceImpl.NUMLIT$4, 0);
        }
    }
    
    @Override
    public CTStrRef getStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrRef target = null;
            target = (CTStrRef)this.get_store().find_element_user(CTAxDataSourceImpl.STRREF$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAxDataSourceImpl.STRREF$6) != 0;
        }
    }
    
    @Override
    public void setStrRef(final CTStrRef strRef) {
        this.generatedSetterHelperImpl(strRef, CTAxDataSourceImpl.STRREF$6, 0, (short)1);
    }
    
    @Override
    public CTStrRef addNewStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrRef target = null;
            target = (CTStrRef)this.get_store().add_element_user(CTAxDataSourceImpl.STRREF$6);
            return target;
        }
    }
    
    @Override
    public void unsetStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAxDataSourceImpl.STRREF$6, 0);
        }
    }
    
    @Override
    public CTStrData getStrLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrData target = null;
            target = (CTStrData)this.get_store().find_element_user(CTAxDataSourceImpl.STRLIT$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStrLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAxDataSourceImpl.STRLIT$8) != 0;
        }
    }
    
    @Override
    public void setStrLit(final CTStrData strLit) {
        this.generatedSetterHelperImpl(strLit, CTAxDataSourceImpl.STRLIT$8, 0, (short)1);
    }
    
    @Override
    public CTStrData addNewStrLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrData target = null;
            target = (CTStrData)this.get_store().add_element_user(CTAxDataSourceImpl.STRLIT$8);
            return target;
        }
    }
    
    @Override
    public void unsetStrLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAxDataSourceImpl.STRLIT$8, 0);
        }
    }
    
    static {
        MULTILVLSTRREF$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "multiLvlStrRef");
        NUMREF$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "numRef");
        NUMLIT$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "numLit");
        STRREF$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "strRef");
        STRLIT$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "strLit");
    }
}
