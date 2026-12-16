// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextListStyle;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideMasterTextStyles;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSlideMasterTextStylesImpl extends XmlComplexContentImpl implements CTSlideMasterTextStyles
{
    private static final long serialVersionUID = 1L;
    private static final QName TITLESTYLE$0;
    private static final QName BODYSTYLE$2;
    private static final QName OTHERSTYLE$4;
    private static final QName EXTLST$6;
    
    public CTSlideMasterTextStylesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextListStyle getTitleStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().find_element_user(CTSlideMasterTextStylesImpl.TITLESTYLE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTitleStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideMasterTextStylesImpl.TITLESTYLE$0) != 0;
        }
    }
    
    @Override
    public void setTitleStyle(final CTTextListStyle titleStyle) {
        this.generatedSetterHelperImpl(titleStyle, CTSlideMasterTextStylesImpl.TITLESTYLE$0, 0, (short)1);
    }
    
    @Override
    public CTTextListStyle addNewTitleStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().add_element_user(CTSlideMasterTextStylesImpl.TITLESTYLE$0);
            return target;
        }
    }
    
    @Override
    public void unsetTitleStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterTextStylesImpl.TITLESTYLE$0, 0);
        }
    }
    
    @Override
    public CTTextListStyle getBodyStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().find_element_user(CTSlideMasterTextStylesImpl.BODYSTYLE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBodyStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideMasterTextStylesImpl.BODYSTYLE$2) != 0;
        }
    }
    
    @Override
    public void setBodyStyle(final CTTextListStyle bodyStyle) {
        this.generatedSetterHelperImpl(bodyStyle, CTSlideMasterTextStylesImpl.BODYSTYLE$2, 0, (short)1);
    }
    
    @Override
    public CTTextListStyle addNewBodyStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().add_element_user(CTSlideMasterTextStylesImpl.BODYSTYLE$2);
            return target;
        }
    }
    
    @Override
    public void unsetBodyStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterTextStylesImpl.BODYSTYLE$2, 0);
        }
    }
    
    @Override
    public CTTextListStyle getOtherStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().find_element_user(CTSlideMasterTextStylesImpl.OTHERSTYLE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOtherStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideMasterTextStylesImpl.OTHERSTYLE$4) != 0;
        }
    }
    
    @Override
    public void setOtherStyle(final CTTextListStyle otherStyle) {
        this.generatedSetterHelperImpl(otherStyle, CTSlideMasterTextStylesImpl.OTHERSTYLE$4, 0, (short)1);
    }
    
    @Override
    public CTTextListStyle addNewOtherStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextListStyle target = null;
            target = (CTTextListStyle)this.get_store().add_element_user(CTSlideMasterTextStylesImpl.OTHERSTYLE$4);
            return target;
        }
    }
    
    @Override
    public void unsetOtherStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterTextStylesImpl.OTHERSTYLE$4, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTSlideMasterTextStylesImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTSlideMasterTextStylesImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTSlideMasterTextStylesImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTSlideMasterTextStylesImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterTextStylesImpl.EXTLST$6, 0);
        }
    }
    
    static {
        TITLESTYLE$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "titleStyle");
        BODYSTYLE$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "bodyStyle");
        OTHERSTYLE$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "otherStyle");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
    }
}
