// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STOleUpdate;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDvAspect;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTObjectPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTOleObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTOleObjectImpl extends XmlComplexContentImpl implements CTOleObject
{
    private static final long serialVersionUID = 1L;
    private static final QName OBJECTPR$0;
    private static final QName PROGID$2;
    private static final QName DVASPECT$4;
    private static final QName LINK$6;
    private static final QName OLEUPDATE$8;
    private static final QName AUTOLOAD$10;
    private static final QName SHAPEID$12;
    private static final QName ID$14;
    
    public CTOleObjectImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTObjectPr getObjectPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObjectPr target = null;
            target = (CTObjectPr)this.get_store().find_element_user(CTOleObjectImpl.OBJECTPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetObjectPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTOleObjectImpl.OBJECTPR$0) != 0;
        }
    }
    
    @Override
    public void setObjectPr(final CTObjectPr objectPr) {
        this.generatedSetterHelperImpl((XmlObject)objectPr, CTOleObjectImpl.OBJECTPR$0, 0, (short)1);
    }
    
    @Override
    public CTObjectPr addNewObjectPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObjectPr target = null;
            target = (CTObjectPr)this.get_store().add_element_user(CTOleObjectImpl.OBJECTPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetObjectPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOleObjectImpl.OBJECTPR$0, 0);
        }
    }
    
    @Override
    public String getProgId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.PROGID$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetProgId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTOleObjectImpl.PROGID$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetProgId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.PROGID$2) != null;
        }
    }
    
    @Override
    public void setProgId(final String progId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.PROGID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.PROGID$2);
            }
            target.setStringValue(progId);
        }
    }
    
    @Override
    public void xsetProgId(final XmlString progId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTOleObjectImpl.PROGID$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTOleObjectImpl.PROGID$2);
            }
            target.set(progId);
        }
    }
    
    @Override
    public void unsetProgId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.PROGID$2);
        }
    }
    
    @Override
    public STDvAspect.Enum getDvAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.DVASPECT$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOleObjectImpl.DVASPECT$4);
            }
            if (target == null) {
                return null;
            }
            return (STDvAspect.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STDvAspect xgetDvAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDvAspect target = null;
            target = (STDvAspect)this.get_store().find_attribute_user(CTOleObjectImpl.DVASPECT$4);
            if (target == null) {
                target = (STDvAspect)this.get_default_attribute_value(CTOleObjectImpl.DVASPECT$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDvAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.DVASPECT$4) != null;
        }
    }
    
    @Override
    public void setDvAspect(final STDvAspect.Enum dvAspect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.DVASPECT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.DVASPECT$4);
            }
            target.setEnumValue((StringEnumAbstractBase)dvAspect);
        }
    }
    
    @Override
    public void xsetDvAspect(final STDvAspect dvAspect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDvAspect target = null;
            target = (STDvAspect)this.get_store().find_attribute_user(CTOleObjectImpl.DVASPECT$4);
            if (target == null) {
                target = (STDvAspect)this.get_store().add_attribute_user(CTOleObjectImpl.DVASPECT$4);
            }
            target.set((XmlObject)dvAspect);
        }
    }
    
    @Override
    public void unsetDvAspect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.DVASPECT$4);
        }
    }
    
    @Override
    public String getLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.LINK$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTOleObjectImpl.LINK$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.LINK$6) != null;
        }
    }
    
    @Override
    public void setLink(final String link) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.LINK$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.LINK$6);
            }
            target.setStringValue(link);
        }
    }
    
    @Override
    public void xsetLink(final STXstring link) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTOleObjectImpl.LINK$6);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTOleObjectImpl.LINK$6);
            }
            target.set(link);
        }
    }
    
    @Override
    public void unsetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.LINK$6);
        }
    }
    
    @Override
    public STOleUpdate.Enum getOleUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.OLEUPDATE$8);
            if (target == null) {
                return null;
            }
            return (STOleUpdate.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STOleUpdate xgetOleUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOleUpdate target = null;
            target = (STOleUpdate)this.get_store().find_attribute_user(CTOleObjectImpl.OLEUPDATE$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetOleUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.OLEUPDATE$8) != null;
        }
    }
    
    @Override
    public void setOleUpdate(final STOleUpdate.Enum oleUpdate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.OLEUPDATE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.OLEUPDATE$8);
            }
            target.setEnumValue((StringEnumAbstractBase)oleUpdate);
        }
    }
    
    @Override
    public void xsetOleUpdate(final STOleUpdate oleUpdate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOleUpdate target = null;
            target = (STOleUpdate)this.get_store().find_attribute_user(CTOleObjectImpl.OLEUPDATE$8);
            if (target == null) {
                target = (STOleUpdate)this.get_store().add_attribute_user(CTOleObjectImpl.OLEUPDATE$8);
            }
            target.set((XmlObject)oleUpdate);
        }
    }
    
    @Override
    public void unsetOleUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.OLEUPDATE$8);
        }
    }
    
    @Override
    public boolean getAutoLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.AUTOLOAD$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOleObjectImpl.AUTOLOAD$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAutoLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOleObjectImpl.AUTOLOAD$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTOleObjectImpl.AUTOLOAD$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.AUTOLOAD$10) != null;
        }
    }
    
    @Override
    public void setAutoLoad(final boolean autoLoad) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.AUTOLOAD$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.AUTOLOAD$10);
            }
            target.setBooleanValue(autoLoad);
        }
    }
    
    @Override
    public void xsetAutoLoad(final XmlBoolean autoLoad) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOleObjectImpl.AUTOLOAD$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTOleObjectImpl.AUTOLOAD$10);
            }
            target.set(autoLoad);
        }
    }
    
    @Override
    public void unsetAutoLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.AUTOLOAD$10);
        }
    }
    
    @Override
    public long getShapeId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.SHAPEID$12);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetShapeId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTOleObjectImpl.SHAPEID$12);
            return target;
        }
    }
    
    @Override
    public void setShapeId(final long shapeId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.SHAPEID$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.SHAPEID$12);
            }
            target.setLongValue(shapeId);
        }
    }
    
    @Override
    public void xsetShapeId(final XmlUnsignedInt shapeId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTOleObjectImpl.SHAPEID$12);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTOleObjectImpl.SHAPEID$12);
            }
            target.set(shapeId);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.ID$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTOleObjectImpl.ID$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOleObjectImpl.ID$14) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOleObjectImpl.ID$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOleObjectImpl.ID$14);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTOleObjectImpl.ID$14);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTOleObjectImpl.ID$14);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOleObjectImpl.ID$14);
        }
    }
    
    static {
        OBJECTPR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "objectPr");
        PROGID$2 = new QName("", "progId");
        DVASPECT$4 = new QName("", "dvAspect");
        LINK$6 = new QName("", "link");
        OLEUPDATE$8 = new QName("", "oleUpdate");
        AUTOLOAD$10 = new QName("", "autoLoad");
        SHAPEID$12 = new QName("", "shapeId");
        ID$14 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
