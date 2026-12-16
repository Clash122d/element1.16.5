// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STAdjAngle;
import org.openxmlformats.schemas.drawingml.x2006.main.STAdjCoordinate;
import org.openxmlformats.schemas.drawingml.x2006.main.STGeomGuideName;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjPoint2D;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPolarAdjustHandle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPolarAdjustHandleImpl extends XmlComplexContentImpl implements CTPolarAdjustHandle
{
    private static final long serialVersionUID = 1L;
    private static final QName POS$0;
    private static final QName GDREFR$2;
    private static final QName MINR$4;
    private static final QName MAXR$6;
    private static final QName GDREFANG$8;
    private static final QName MINANG$10;
    private static final QName MAXANG$12;
    
    public CTPolarAdjustHandleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTAdjPoint2D getPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().find_element_user(CTPolarAdjustHandleImpl.POS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPos(final CTAdjPoint2D pos) {
        this.generatedSetterHelperImpl(pos, CTPolarAdjustHandleImpl.POS$0, 0, (short)1);
    }
    
    @Override
    public CTAdjPoint2D addNewPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().add_element_user(CTPolarAdjustHandleImpl.POS$0);
            return target;
        }
    }
    
    @Override
    public String getGdRefR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.GDREFR$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGeomGuideName xgetGdRefR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideName target = null;
            target = (STGeomGuideName)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.GDREFR$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetGdRefR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.GDREFR$2) != null;
        }
    }
    
    @Override
    public void setGdRefR(final String gdRefR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.GDREFR$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.GDREFR$2);
            }
            target.setStringValue(gdRefR);
        }
    }
    
    @Override
    public void xsetGdRefR(final STGeomGuideName gdRefR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideName target = null;
            target = (STGeomGuideName)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.GDREFR$2);
            if (target == null) {
                target = (STGeomGuideName)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.GDREFR$2);
            }
            target.set(gdRefR);
        }
    }
    
    @Override
    public void unsetGdRefR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPolarAdjustHandleImpl.GDREFR$2);
        }
    }
    
    @Override
    public Object getMinR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MINR$4);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetMinR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MINR$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetMinR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MINR$4) != null;
        }
    }
    
    @Override
    public void setMinR(final Object minR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MINR$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.MINR$4);
            }
            target.setObjectValue(minR);
        }
    }
    
    @Override
    public void xsetMinR(final STAdjCoordinate minR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MINR$4);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.MINR$4);
            }
            target.set(minR);
        }
    }
    
    @Override
    public void unsetMinR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPolarAdjustHandleImpl.MINR$4);
        }
    }
    
    @Override
    public Object getMaxR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MAXR$6);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetMaxR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MAXR$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetMaxR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MAXR$6) != null;
        }
    }
    
    @Override
    public void setMaxR(final Object maxR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MAXR$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.MAXR$6);
            }
            target.setObjectValue(maxR);
        }
    }
    
    @Override
    public void xsetMaxR(final STAdjCoordinate maxR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MAXR$6);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.MAXR$6);
            }
            target.set(maxR);
        }
    }
    
    @Override
    public void unsetMaxR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPolarAdjustHandleImpl.MAXR$6);
        }
    }
    
    @Override
    public String getGdRefAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.GDREFANG$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGeomGuideName xgetGdRefAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideName target = null;
            target = (STGeomGuideName)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.GDREFANG$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetGdRefAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.GDREFANG$8) != null;
        }
    }
    
    @Override
    public void setGdRefAng(final String gdRefAng) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.GDREFANG$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.GDREFANG$8);
            }
            target.setStringValue(gdRefAng);
        }
    }
    
    @Override
    public void xsetGdRefAng(final STGeomGuideName gdRefAng) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideName target = null;
            target = (STGeomGuideName)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.GDREFANG$8);
            if (target == null) {
                target = (STGeomGuideName)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.GDREFANG$8);
            }
            target.set(gdRefAng);
        }
    }
    
    @Override
    public void unsetGdRefAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPolarAdjustHandleImpl.GDREFANG$8);
        }
    }
    
    @Override
    public Object getMinAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MINANG$10);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjAngle xgetMinAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjAngle target = null;
            target = (STAdjAngle)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MINANG$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetMinAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MINANG$10) != null;
        }
    }
    
    @Override
    public void setMinAng(final Object minAng) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MINANG$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.MINANG$10);
            }
            target.setObjectValue(minAng);
        }
    }
    
    @Override
    public void xsetMinAng(final STAdjAngle minAng) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjAngle target = null;
            target = (STAdjAngle)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MINANG$10);
            if (target == null) {
                target = (STAdjAngle)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.MINANG$10);
            }
            target.set((XmlObject)minAng);
        }
    }
    
    @Override
    public void unsetMinAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPolarAdjustHandleImpl.MINANG$10);
        }
    }
    
    @Override
    public Object getMaxAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MAXANG$12);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjAngle xgetMaxAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjAngle target = null;
            target = (STAdjAngle)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MAXANG$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetMaxAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MAXANG$12) != null;
        }
    }
    
    @Override
    public void setMaxAng(final Object maxAng) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MAXANG$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.MAXANG$12);
            }
            target.setObjectValue(maxAng);
        }
    }
    
    @Override
    public void xsetMaxAng(final STAdjAngle maxAng) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjAngle target = null;
            target = (STAdjAngle)this.get_store().find_attribute_user(CTPolarAdjustHandleImpl.MAXANG$12);
            if (target == null) {
                target = (STAdjAngle)this.get_store().add_attribute_user(CTPolarAdjustHandleImpl.MAXANG$12);
            }
            target.set((XmlObject)maxAng);
        }
    }
    
    @Override
    public void unsetMaxAng() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPolarAdjustHandleImpl.MAXANG$12);
        }
    }
    
    static {
        POS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pos");
        GDREFR$2 = new QName("", "gdRefR");
        MINR$4 = new QName("", "minR");
        MAXR$6 = new QName("", "maxR");
        GDREFANG$8 = new QName("", "gdRefAng");
        MINANG$10 = new QName("", "minAng");
        MAXANG$12 = new QName("", "maxAng");
    }
}
