// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STAdjCoordinate;
import org.openxmlformats.schemas.drawingml.x2006.main.STGeomGuideName;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjPoint2D;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTXYAdjustHandle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTXYAdjustHandleImpl extends XmlComplexContentImpl implements CTXYAdjustHandle
{
    private static final long serialVersionUID = 1L;
    private static final QName POS$0;
    private static final QName GDREFX$2;
    private static final QName MINX$4;
    private static final QName MAXX$6;
    private static final QName GDREFY$8;
    private static final QName MINY$10;
    private static final QName MAXY$12;
    
    public CTXYAdjustHandleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTAdjPoint2D getPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().find_element_user(CTXYAdjustHandleImpl.POS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPos(final CTAdjPoint2D pos) {
        this.generatedSetterHelperImpl(pos, CTXYAdjustHandleImpl.POS$0, 0, (short)1);
    }
    
    @Override
    public CTAdjPoint2D addNewPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjPoint2D target = null;
            target = (CTAdjPoint2D)this.get_store().add_element_user(CTXYAdjustHandleImpl.POS$0);
            return target;
        }
    }
    
    @Override
    public String getGdRefX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.GDREFX$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGeomGuideName xgetGdRefX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideName target = null;
            target = (STGeomGuideName)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.GDREFX$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetGdRefX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXYAdjustHandleImpl.GDREFX$2) != null;
        }
    }
    
    @Override
    public void setGdRefX(final String gdRefX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.GDREFX$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.GDREFX$2);
            }
            target.setStringValue(gdRefX);
        }
    }
    
    @Override
    public void xsetGdRefX(final STGeomGuideName gdRefX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideName target = null;
            target = (STGeomGuideName)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.GDREFX$2);
            if (target == null) {
                target = (STGeomGuideName)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.GDREFX$2);
            }
            target.set(gdRefX);
        }
    }
    
    @Override
    public void unsetGdRefX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXYAdjustHandleImpl.GDREFX$2);
        }
    }
    
    @Override
    public Object getMinX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MINX$4);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetMinX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MINX$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetMinX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MINX$4) != null;
        }
    }
    
    @Override
    public void setMinX(final Object minX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MINX$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.MINX$4);
            }
            target.setObjectValue(minX);
        }
    }
    
    @Override
    public void xsetMinX(final STAdjCoordinate minX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MINX$4);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.MINX$4);
            }
            target.set(minX);
        }
    }
    
    @Override
    public void unsetMinX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXYAdjustHandleImpl.MINX$4);
        }
    }
    
    @Override
    public Object getMaxX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MAXX$6);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetMaxX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MAXX$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetMaxX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MAXX$6) != null;
        }
    }
    
    @Override
    public void setMaxX(final Object maxX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MAXX$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.MAXX$6);
            }
            target.setObjectValue(maxX);
        }
    }
    
    @Override
    public void xsetMaxX(final STAdjCoordinate maxX) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MAXX$6);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.MAXX$6);
            }
            target.set(maxX);
        }
    }
    
    @Override
    public void unsetMaxX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXYAdjustHandleImpl.MAXX$6);
        }
    }
    
    @Override
    public String getGdRefY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.GDREFY$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STGeomGuideName xgetGdRefY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideName target = null;
            target = (STGeomGuideName)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.GDREFY$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetGdRefY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXYAdjustHandleImpl.GDREFY$8) != null;
        }
    }
    
    @Override
    public void setGdRefY(final String gdRefY) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.GDREFY$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.GDREFY$8);
            }
            target.setStringValue(gdRefY);
        }
    }
    
    @Override
    public void xsetGdRefY(final STGeomGuideName gdRefY) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STGeomGuideName target = null;
            target = (STGeomGuideName)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.GDREFY$8);
            if (target == null) {
                target = (STGeomGuideName)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.GDREFY$8);
            }
            target.set(gdRefY);
        }
    }
    
    @Override
    public void unsetGdRefY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXYAdjustHandleImpl.GDREFY$8);
        }
    }
    
    @Override
    public Object getMinY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MINY$10);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetMinY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MINY$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetMinY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MINY$10) != null;
        }
    }
    
    @Override
    public void setMinY(final Object minY) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MINY$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.MINY$10);
            }
            target.setObjectValue(minY);
        }
    }
    
    @Override
    public void xsetMinY(final STAdjCoordinate minY) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MINY$10);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.MINY$10);
            }
            target.set(minY);
        }
    }
    
    @Override
    public void unsetMinY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXYAdjustHandleImpl.MINY$10);
        }
    }
    
    @Override
    public Object getMaxY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MAXY$12);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STAdjCoordinate xgetMaxY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MAXY$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetMaxY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MAXY$12) != null;
        }
    }
    
    @Override
    public void setMaxY(final Object maxY) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MAXY$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.MAXY$12);
            }
            target.setObjectValue(maxY);
        }
    }
    
    @Override
    public void xsetMaxY(final STAdjCoordinate maxY) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAdjCoordinate target = null;
            target = (STAdjCoordinate)this.get_store().find_attribute_user(CTXYAdjustHandleImpl.MAXY$12);
            if (target == null) {
                target = (STAdjCoordinate)this.get_store().add_attribute_user(CTXYAdjustHandleImpl.MAXY$12);
            }
            target.set(maxY);
        }
    }
    
    @Override
    public void unsetMaxY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTXYAdjustHandleImpl.MAXY$12);
        }
    }
    
    static {
        POS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pos");
        GDREFX$2 = new QName("", "gdRefX");
        MINX$4 = new QName("", "minX");
        MAXX$6 = new QName("", "maxX");
        GDREFY$8 = new QName("", "gdRefY");
        MINY$10 = new QName("", "minY");
        MAXY$12 = new QName("", "maxY");
    }
}
