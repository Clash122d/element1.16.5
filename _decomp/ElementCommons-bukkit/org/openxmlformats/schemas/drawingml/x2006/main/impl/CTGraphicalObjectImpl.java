// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObjectData;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGraphicalObjectImpl extends XmlComplexContentImpl implements CTGraphicalObject
{
    private static final long serialVersionUID = 1L;
    private static final QName GRAPHICDATA$0;
    
    public CTGraphicalObjectImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTGraphicalObjectData getGraphicData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectData target = null;
            target = (CTGraphicalObjectData)this.get_store().find_element_user(CTGraphicalObjectImpl.GRAPHICDATA$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setGraphicData(final CTGraphicalObjectData graphicData) {
        this.generatedSetterHelperImpl(graphicData, CTGraphicalObjectImpl.GRAPHICDATA$0, 0, (short)1);
    }
    
    @Override
    public CTGraphicalObjectData addNewGraphicData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectData target = null;
            target = (CTGraphicalObjectData)this.get_store().add_element_user(CTGraphicalObjectImpl.GRAPHICDATA$0);
            return target;
        }
    }
    
    static {
        GRAPHICDATA$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "graphicData");
    }
}
