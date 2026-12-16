// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGraphicalObjectFrameLocking;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualGraphicFrameProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNonVisualGraphicFramePropertiesImpl extends XmlComplexContentImpl implements CTNonVisualGraphicFrameProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName GRAPHICFRAMELOCKS$0;
    private static final QName EXTLST$2;
    
    public CTNonVisualGraphicFramePropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTGraphicalObjectFrameLocking getGraphicFrameLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrameLocking target = null;
            target = (CTGraphicalObjectFrameLocking)this.get_store().find_element_user(CTNonVisualGraphicFramePropertiesImpl.GRAPHICFRAMELOCKS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGraphicFrameLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNonVisualGraphicFramePropertiesImpl.GRAPHICFRAMELOCKS$0) != 0;
        }
    }
    
    @Override
    public void setGraphicFrameLocks(final CTGraphicalObjectFrameLocking graphicFrameLocks) {
        this.generatedSetterHelperImpl(graphicFrameLocks, CTNonVisualGraphicFramePropertiesImpl.GRAPHICFRAMELOCKS$0, 0, (short)1);
    }
    
    @Override
    public CTGraphicalObjectFrameLocking addNewGraphicFrameLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrameLocking target = null;
            target = (CTGraphicalObjectFrameLocking)this.get_store().add_element_user(CTNonVisualGraphicFramePropertiesImpl.GRAPHICFRAMELOCKS$0);
            return target;
        }
    }
    
    @Override
    public void unsetGraphicFrameLocks() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualGraphicFramePropertiesImpl.GRAPHICFRAMELOCKS$0, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTNonVisualGraphicFramePropertiesImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTNonVisualGraphicFramePropertiesImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTNonVisualGraphicFramePropertiesImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTNonVisualGraphicFramePropertiesImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNonVisualGraphicFramePropertiesImpl.EXTLST$2, 0);
        }
    }
    
    static {
        GRAPHICFRAMELOCKS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "graphicFrameLocks");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
    }
}
