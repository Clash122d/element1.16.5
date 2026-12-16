// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDouble;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTOrientation;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLogBase;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTScaling;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTScalingImpl extends XmlComplexContentImpl implements CTScaling
{
    private static final long serialVersionUID = 1L;
    private static final QName LOGBASE$0;
    private static final QName ORIENTATION$2;
    private static final QName MAX$4;
    private static final QName MIN$6;
    private static final QName EXTLST$8;
    
    public CTScalingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTLogBase getLogBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLogBase target = null;
            target = (CTLogBase)this.get_store().find_element_user(CTScalingImpl.LOGBASE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLogBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScalingImpl.LOGBASE$0) != 0;
        }
    }
    
    @Override
    public void setLogBase(final CTLogBase logBase) {
        this.generatedSetterHelperImpl(logBase, CTScalingImpl.LOGBASE$0, 0, (short)1);
    }
    
    @Override
    public CTLogBase addNewLogBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLogBase target = null;
            target = (CTLogBase)this.get_store().add_element_user(CTScalingImpl.LOGBASE$0);
            return target;
        }
    }
    
    @Override
    public void unsetLogBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScalingImpl.LOGBASE$0, 0);
        }
    }
    
    @Override
    public CTOrientation getOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOrientation target = null;
            target = (CTOrientation)this.get_store().find_element_user(CTScalingImpl.ORIENTATION$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScalingImpl.ORIENTATION$2) != 0;
        }
    }
    
    @Override
    public void setOrientation(final CTOrientation orientation) {
        this.generatedSetterHelperImpl(orientation, CTScalingImpl.ORIENTATION$2, 0, (short)1);
    }
    
    @Override
    public CTOrientation addNewOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOrientation target = null;
            target = (CTOrientation)this.get_store().add_element_user(CTScalingImpl.ORIENTATION$2);
            return target;
        }
    }
    
    @Override
    public void unsetOrientation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScalingImpl.ORIENTATION$2, 0);
        }
    }
    
    @Override
    public CTDouble getMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().find_element_user(CTScalingImpl.MAX$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScalingImpl.MAX$4) != 0;
        }
    }
    
    @Override
    public void setMax(final CTDouble max) {
        this.generatedSetterHelperImpl(max, CTScalingImpl.MAX$4, 0, (short)1);
    }
    
    @Override
    public CTDouble addNewMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().add_element_user(CTScalingImpl.MAX$4);
            return target;
        }
    }
    
    @Override
    public void unsetMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScalingImpl.MAX$4, 0);
        }
    }
    
    @Override
    public CTDouble getMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().find_element_user(CTScalingImpl.MIN$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTScalingImpl.MIN$6) != 0;
        }
    }
    
    @Override
    public void setMin(final CTDouble min) {
        this.generatedSetterHelperImpl(min, CTScalingImpl.MIN$6, 0, (short)1);
    }
    
    @Override
    public CTDouble addNewMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().add_element_user(CTScalingImpl.MIN$6);
            return target;
        }
    }
    
    @Override
    public void unsetMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScalingImpl.MIN$6, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTScalingImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTScalingImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTScalingImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTScalingImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTScalingImpl.EXTLST$8, 0);
        }
    }
    
    static {
        LOGBASE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "logBase");
        ORIENTATION$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "orientation");
        MAX$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "max");
        MIN$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "min");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
