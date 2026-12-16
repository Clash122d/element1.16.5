// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumData;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumRef;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumDataSource;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumDataSourceImpl extends XmlComplexContentImpl implements CTNumDataSource
{
    private static final long serialVersionUID = 1L;
    private static final QName NUMREF$0;
    private static final QName NUMLIT$2;
    
    public CTNumDataSourceImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNumRef getNumRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumRef target = null;
            target = (CTNumRef)this.get_store().find_element_user(CTNumDataSourceImpl.NUMREF$0, 0);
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
            return this.get_store().count_elements(CTNumDataSourceImpl.NUMREF$0) != 0;
        }
    }
    
    @Override
    public void setNumRef(final CTNumRef numRef) {
        this.generatedSetterHelperImpl(numRef, CTNumDataSourceImpl.NUMREF$0, 0, (short)1);
    }
    
    @Override
    public CTNumRef addNewNumRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumRef target = null;
            target = (CTNumRef)this.get_store().add_element_user(CTNumDataSourceImpl.NUMREF$0);
            return target;
        }
    }
    
    @Override
    public void unsetNumRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumDataSourceImpl.NUMREF$0, 0);
        }
    }
    
    @Override
    public CTNumData getNumLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumData target = null;
            target = (CTNumData)this.get_store().find_element_user(CTNumDataSourceImpl.NUMLIT$2, 0);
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
            return this.get_store().count_elements(CTNumDataSourceImpl.NUMLIT$2) != 0;
        }
    }
    
    @Override
    public void setNumLit(final CTNumData numLit) {
        this.generatedSetterHelperImpl(numLit, CTNumDataSourceImpl.NUMLIT$2, 0, (short)1);
    }
    
    @Override
    public CTNumData addNewNumLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumData target = null;
            target = (CTNumData)this.get_store().add_element_user(CTNumDataSourceImpl.NUMLIT$2);
            return target;
        }
    }
    
    @Override
    public void unsetNumLit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumDataSourceImpl.NUMLIT$2, 0);
        }
    }
    
    static {
        NUMREF$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "numRef");
        NUMLIT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "numLit");
    }
}
