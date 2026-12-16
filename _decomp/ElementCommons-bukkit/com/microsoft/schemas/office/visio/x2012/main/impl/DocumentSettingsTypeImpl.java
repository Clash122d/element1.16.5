// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.office.visio.x2012.main.AttachedToolbarsType;
import com.microsoft.schemas.office.visio.x2012.main.CustomToolbarsFileType;
import com.microsoft.schemas.office.visio.x2012.main.CustomMenusFileType;
import com.microsoft.schemas.office.visio.x2012.main.ProtectBkgndsType;
import com.microsoft.schemas.office.visio.x2012.main.ProtectMastersType;
import com.microsoft.schemas.office.visio.x2012.main.ProtectShapesType;
import com.microsoft.schemas.office.visio.x2012.main.ProtectStylesType;
import com.microsoft.schemas.office.visio.x2012.main.DynamicGridEnabledType;
import com.microsoft.schemas.office.visio.x2012.main.SnapAnglesType;
import com.microsoft.schemas.office.visio.x2012.main.SnapExtensionsType;
import com.microsoft.schemas.office.visio.x2012.main.SnapSettingsType;
import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.visio.x2012.main.GlueSettingsType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.DocumentSettingsType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class DocumentSettingsTypeImpl extends XmlComplexContentImpl implements DocumentSettingsType
{
    private static final long serialVersionUID = 1L;
    private static final QName GLUESETTINGS$0;
    private static final QName SNAPSETTINGS$2;
    private static final QName SNAPEXTENSIONS$4;
    private static final QName SNAPANGLES$6;
    private static final QName DYNAMICGRIDENABLED$8;
    private static final QName PROTECTSTYLES$10;
    private static final QName PROTECTSHAPES$12;
    private static final QName PROTECTMASTERS$14;
    private static final QName PROTECTBKGNDS$16;
    private static final QName CUSTOMMENUSFILE$18;
    private static final QName CUSTOMTOOLBARSFILE$20;
    private static final QName ATTACHEDTOOLBARS$22;
    private static final QName TOPPAGE$24;
    private static final QName DEFAULTTEXTSTYLE$26;
    private static final QName DEFAULTLINESTYLE$28;
    private static final QName DEFAULTFILLSTYLE$30;
    private static final QName DEFAULTGUIDESTYLE$32;
    
    public DocumentSettingsTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public GlueSettingsType getGlueSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            GlueSettingsType target = null;
            target = (GlueSettingsType)this.get_store().find_element_user(DocumentSettingsTypeImpl.GLUESETTINGS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGlueSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.GLUESETTINGS$0) != 0;
        }
    }
    
    @Override
    public void setGlueSettings(final GlueSettingsType glueSettings) {
        this.generatedSetterHelperImpl((XmlObject)glueSettings, DocumentSettingsTypeImpl.GLUESETTINGS$0, 0, (short)1);
    }
    
    @Override
    public GlueSettingsType addNewGlueSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            GlueSettingsType target = null;
            target = (GlueSettingsType)this.get_store().add_element_user(DocumentSettingsTypeImpl.GLUESETTINGS$0);
            return target;
        }
    }
    
    @Override
    public void unsetGlueSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.GLUESETTINGS$0, 0);
        }
    }
    
    @Override
    public SnapSettingsType getSnapSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SnapSettingsType target = null;
            target = (SnapSettingsType)this.get_store().find_element_user(DocumentSettingsTypeImpl.SNAPSETTINGS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSnapSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.SNAPSETTINGS$2) != 0;
        }
    }
    
    @Override
    public void setSnapSettings(final SnapSettingsType snapSettings) {
        this.generatedSetterHelperImpl((XmlObject)snapSettings, DocumentSettingsTypeImpl.SNAPSETTINGS$2, 0, (short)1);
    }
    
    @Override
    public SnapSettingsType addNewSnapSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SnapSettingsType target = null;
            target = (SnapSettingsType)this.get_store().add_element_user(DocumentSettingsTypeImpl.SNAPSETTINGS$2);
            return target;
        }
    }
    
    @Override
    public void unsetSnapSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.SNAPSETTINGS$2, 0);
        }
    }
    
    @Override
    public SnapExtensionsType getSnapExtensions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SnapExtensionsType target = null;
            target = (SnapExtensionsType)this.get_store().find_element_user(DocumentSettingsTypeImpl.SNAPEXTENSIONS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSnapExtensions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.SNAPEXTENSIONS$4) != 0;
        }
    }
    
    @Override
    public void setSnapExtensions(final SnapExtensionsType snapExtensions) {
        this.generatedSetterHelperImpl((XmlObject)snapExtensions, DocumentSettingsTypeImpl.SNAPEXTENSIONS$4, 0, (short)1);
    }
    
    @Override
    public SnapExtensionsType addNewSnapExtensions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SnapExtensionsType target = null;
            target = (SnapExtensionsType)this.get_store().add_element_user(DocumentSettingsTypeImpl.SNAPEXTENSIONS$4);
            return target;
        }
    }
    
    @Override
    public void unsetSnapExtensions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.SNAPEXTENSIONS$4, 0);
        }
    }
    
    @Override
    public SnapAnglesType getSnapAngles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SnapAnglesType target = null;
            target = (SnapAnglesType)this.get_store().find_element_user(DocumentSettingsTypeImpl.SNAPANGLES$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSnapAngles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.SNAPANGLES$6) != 0;
        }
    }
    
    @Override
    public void setSnapAngles(final SnapAnglesType snapAngles) {
        this.generatedSetterHelperImpl((XmlObject)snapAngles, DocumentSettingsTypeImpl.SNAPANGLES$6, 0, (short)1);
    }
    
    @Override
    public SnapAnglesType addNewSnapAngles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SnapAnglesType target = null;
            target = (SnapAnglesType)this.get_store().add_element_user(DocumentSettingsTypeImpl.SNAPANGLES$6);
            return target;
        }
    }
    
    @Override
    public void unsetSnapAngles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.SNAPANGLES$6, 0);
        }
    }
    
    @Override
    public DynamicGridEnabledType getDynamicGridEnabled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DynamicGridEnabledType target = null;
            target = (DynamicGridEnabledType)this.get_store().find_element_user(DocumentSettingsTypeImpl.DYNAMICGRIDENABLED$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDynamicGridEnabled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.DYNAMICGRIDENABLED$8) != 0;
        }
    }
    
    @Override
    public void setDynamicGridEnabled(final DynamicGridEnabledType dynamicGridEnabled) {
        this.generatedSetterHelperImpl((XmlObject)dynamicGridEnabled, DocumentSettingsTypeImpl.DYNAMICGRIDENABLED$8, 0, (short)1);
    }
    
    @Override
    public DynamicGridEnabledType addNewDynamicGridEnabled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DynamicGridEnabledType target = null;
            target = (DynamicGridEnabledType)this.get_store().add_element_user(DocumentSettingsTypeImpl.DYNAMICGRIDENABLED$8);
            return target;
        }
    }
    
    @Override
    public void unsetDynamicGridEnabled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.DYNAMICGRIDENABLED$8, 0);
        }
    }
    
    @Override
    public ProtectStylesType getProtectStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ProtectStylesType target = null;
            target = (ProtectStylesType)this.get_store().find_element_user(DocumentSettingsTypeImpl.PROTECTSTYLES$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetProtectStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.PROTECTSTYLES$10) != 0;
        }
    }
    
    @Override
    public void setProtectStyles(final ProtectStylesType protectStyles) {
        this.generatedSetterHelperImpl((XmlObject)protectStyles, DocumentSettingsTypeImpl.PROTECTSTYLES$10, 0, (short)1);
    }
    
    @Override
    public ProtectStylesType addNewProtectStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ProtectStylesType target = null;
            target = (ProtectStylesType)this.get_store().add_element_user(DocumentSettingsTypeImpl.PROTECTSTYLES$10);
            return target;
        }
    }
    
    @Override
    public void unsetProtectStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.PROTECTSTYLES$10, 0);
        }
    }
    
    @Override
    public ProtectShapesType getProtectShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ProtectShapesType target = null;
            target = (ProtectShapesType)this.get_store().find_element_user(DocumentSettingsTypeImpl.PROTECTSHAPES$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetProtectShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.PROTECTSHAPES$12) != 0;
        }
    }
    
    @Override
    public void setProtectShapes(final ProtectShapesType protectShapes) {
        this.generatedSetterHelperImpl((XmlObject)protectShapes, DocumentSettingsTypeImpl.PROTECTSHAPES$12, 0, (short)1);
    }
    
    @Override
    public ProtectShapesType addNewProtectShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ProtectShapesType target = null;
            target = (ProtectShapesType)this.get_store().add_element_user(DocumentSettingsTypeImpl.PROTECTSHAPES$12);
            return target;
        }
    }
    
    @Override
    public void unsetProtectShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.PROTECTSHAPES$12, 0);
        }
    }
    
    @Override
    public ProtectMastersType getProtectMasters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ProtectMastersType target = null;
            target = (ProtectMastersType)this.get_store().find_element_user(DocumentSettingsTypeImpl.PROTECTMASTERS$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetProtectMasters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.PROTECTMASTERS$14) != 0;
        }
    }
    
    @Override
    public void setProtectMasters(final ProtectMastersType protectMasters) {
        this.generatedSetterHelperImpl((XmlObject)protectMasters, DocumentSettingsTypeImpl.PROTECTMASTERS$14, 0, (short)1);
    }
    
    @Override
    public ProtectMastersType addNewProtectMasters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ProtectMastersType target = null;
            target = (ProtectMastersType)this.get_store().add_element_user(DocumentSettingsTypeImpl.PROTECTMASTERS$14);
            return target;
        }
    }
    
    @Override
    public void unsetProtectMasters() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.PROTECTMASTERS$14, 0);
        }
    }
    
    @Override
    public ProtectBkgndsType getProtectBkgnds() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ProtectBkgndsType target = null;
            target = (ProtectBkgndsType)this.get_store().find_element_user(DocumentSettingsTypeImpl.PROTECTBKGNDS$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetProtectBkgnds() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.PROTECTBKGNDS$16) != 0;
        }
    }
    
    @Override
    public void setProtectBkgnds(final ProtectBkgndsType protectBkgnds) {
        this.generatedSetterHelperImpl((XmlObject)protectBkgnds, DocumentSettingsTypeImpl.PROTECTBKGNDS$16, 0, (short)1);
    }
    
    @Override
    public ProtectBkgndsType addNewProtectBkgnds() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ProtectBkgndsType target = null;
            target = (ProtectBkgndsType)this.get_store().add_element_user(DocumentSettingsTypeImpl.PROTECTBKGNDS$16);
            return target;
        }
    }
    
    @Override
    public void unsetProtectBkgnds() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.PROTECTBKGNDS$16, 0);
        }
    }
    
    @Override
    public CustomMenusFileType getCustomMenusFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CustomMenusFileType target = null;
            target = (CustomMenusFileType)this.get_store().find_element_user(DocumentSettingsTypeImpl.CUSTOMMENUSFILE$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomMenusFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.CUSTOMMENUSFILE$18) != 0;
        }
    }
    
    @Override
    public void setCustomMenusFile(final CustomMenusFileType customMenusFile) {
        this.generatedSetterHelperImpl((XmlObject)customMenusFile, DocumentSettingsTypeImpl.CUSTOMMENUSFILE$18, 0, (short)1);
    }
    
    @Override
    public CustomMenusFileType addNewCustomMenusFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CustomMenusFileType target = null;
            target = (CustomMenusFileType)this.get_store().add_element_user(DocumentSettingsTypeImpl.CUSTOMMENUSFILE$18);
            return target;
        }
    }
    
    @Override
    public void unsetCustomMenusFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.CUSTOMMENUSFILE$18, 0);
        }
    }
    
    @Override
    public CustomToolbarsFileType getCustomToolbarsFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CustomToolbarsFileType target = null;
            target = (CustomToolbarsFileType)this.get_store().find_element_user(DocumentSettingsTypeImpl.CUSTOMTOOLBARSFILE$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomToolbarsFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.CUSTOMTOOLBARSFILE$20) != 0;
        }
    }
    
    @Override
    public void setCustomToolbarsFile(final CustomToolbarsFileType customToolbarsFile) {
        this.generatedSetterHelperImpl((XmlObject)customToolbarsFile, DocumentSettingsTypeImpl.CUSTOMTOOLBARSFILE$20, 0, (short)1);
    }
    
    @Override
    public CustomToolbarsFileType addNewCustomToolbarsFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CustomToolbarsFileType target = null;
            target = (CustomToolbarsFileType)this.get_store().add_element_user(DocumentSettingsTypeImpl.CUSTOMTOOLBARSFILE$20);
            return target;
        }
    }
    
    @Override
    public void unsetCustomToolbarsFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.CUSTOMTOOLBARSFILE$20, 0);
        }
    }
    
    @Override
    public AttachedToolbarsType getAttachedToolbars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AttachedToolbarsType target = null;
            target = (AttachedToolbarsType)this.get_store().find_element_user(DocumentSettingsTypeImpl.ATTACHEDTOOLBARS$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAttachedToolbars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(DocumentSettingsTypeImpl.ATTACHEDTOOLBARS$22) != 0;
        }
    }
    
    @Override
    public void setAttachedToolbars(final AttachedToolbarsType attachedToolbars) {
        this.generatedSetterHelperImpl((XmlObject)attachedToolbars, DocumentSettingsTypeImpl.ATTACHEDTOOLBARS$22, 0, (short)1);
    }
    
    @Override
    public AttachedToolbarsType addNewAttachedToolbars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AttachedToolbarsType target = null;
            target = (AttachedToolbarsType)this.get_store().add_element_user(DocumentSettingsTypeImpl.ATTACHEDTOOLBARS$22);
            return target;
        }
    }
    
    @Override
    public void unsetAttachedToolbars() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(DocumentSettingsTypeImpl.ATTACHEDTOOLBARS$22, 0);
        }
    }
    
    @Override
    public long getTopPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.TOPPAGE$24);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetTopPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.TOPPAGE$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetTopPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(DocumentSettingsTypeImpl.TOPPAGE$24) != null;
        }
    }
    
    @Override
    public void setTopPage(final long topPage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.TOPPAGE$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(DocumentSettingsTypeImpl.TOPPAGE$24);
            }
            target.setLongValue(topPage);
        }
    }
    
    @Override
    public void xsetTopPage(final XmlUnsignedInt topPage) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.TOPPAGE$24);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(DocumentSettingsTypeImpl.TOPPAGE$24);
            }
            target.set(topPage);
        }
    }
    
    @Override
    public void unsetTopPage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(DocumentSettingsTypeImpl.TOPPAGE$24);
        }
    }
    
    @Override
    public long getDefaultTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTTEXTSTYLE$26);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetDefaultTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTTEXTSTYLE$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTTEXTSTYLE$26) != null;
        }
    }
    
    @Override
    public void setDefaultTextStyle(final long defaultTextStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTTEXTSTYLE$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(DocumentSettingsTypeImpl.DEFAULTTEXTSTYLE$26);
            }
            target.setLongValue(defaultTextStyle);
        }
    }
    
    @Override
    public void xsetDefaultTextStyle(final XmlUnsignedInt defaultTextStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTTEXTSTYLE$26);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(DocumentSettingsTypeImpl.DEFAULTTEXTSTYLE$26);
            }
            target.set(defaultTextStyle);
        }
    }
    
    @Override
    public void unsetDefaultTextStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(DocumentSettingsTypeImpl.DEFAULTTEXTSTYLE$26);
        }
    }
    
    @Override
    public long getDefaultLineStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTLINESTYLE$28);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetDefaultLineStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTLINESTYLE$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultLineStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTLINESTYLE$28) != null;
        }
    }
    
    @Override
    public void setDefaultLineStyle(final long defaultLineStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTLINESTYLE$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(DocumentSettingsTypeImpl.DEFAULTLINESTYLE$28);
            }
            target.setLongValue(defaultLineStyle);
        }
    }
    
    @Override
    public void xsetDefaultLineStyle(final XmlUnsignedInt defaultLineStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTLINESTYLE$28);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(DocumentSettingsTypeImpl.DEFAULTLINESTYLE$28);
            }
            target.set(defaultLineStyle);
        }
    }
    
    @Override
    public void unsetDefaultLineStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(DocumentSettingsTypeImpl.DEFAULTLINESTYLE$28);
        }
    }
    
    @Override
    public long getDefaultFillStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTFILLSTYLE$30);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetDefaultFillStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTFILLSTYLE$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultFillStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTFILLSTYLE$30) != null;
        }
    }
    
    @Override
    public void setDefaultFillStyle(final long defaultFillStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTFILLSTYLE$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(DocumentSettingsTypeImpl.DEFAULTFILLSTYLE$30);
            }
            target.setLongValue(defaultFillStyle);
        }
    }
    
    @Override
    public void xsetDefaultFillStyle(final XmlUnsignedInt defaultFillStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTFILLSTYLE$30);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(DocumentSettingsTypeImpl.DEFAULTFILLSTYLE$30);
            }
            target.set(defaultFillStyle);
        }
    }
    
    @Override
    public void unsetDefaultFillStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(DocumentSettingsTypeImpl.DEFAULTFILLSTYLE$30);
        }
    }
    
    @Override
    public long getDefaultGuideStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTGUIDESTYLE$32);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetDefaultGuideStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTGUIDESTYLE$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultGuideStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTGUIDESTYLE$32) != null;
        }
    }
    
    @Override
    public void setDefaultGuideStyle(final long defaultGuideStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTGUIDESTYLE$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(DocumentSettingsTypeImpl.DEFAULTGUIDESTYLE$32);
            }
            target.setLongValue(defaultGuideStyle);
        }
    }
    
    @Override
    public void xsetDefaultGuideStyle(final XmlUnsignedInt defaultGuideStyle) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(DocumentSettingsTypeImpl.DEFAULTGUIDESTYLE$32);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(DocumentSettingsTypeImpl.DEFAULTGUIDESTYLE$32);
            }
            target.set(defaultGuideStyle);
        }
    }
    
    @Override
    public void unsetDefaultGuideStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(DocumentSettingsTypeImpl.DEFAULTGUIDESTYLE$32);
        }
    }
    
    static {
        GLUESETTINGS$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "GlueSettings");
        SNAPSETTINGS$2 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "SnapSettings");
        SNAPEXTENSIONS$4 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "SnapExtensions");
        SNAPANGLES$6 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "SnapAngles");
        DYNAMICGRIDENABLED$8 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "DynamicGridEnabled");
        PROTECTSTYLES$10 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "ProtectStyles");
        PROTECTSHAPES$12 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "ProtectShapes");
        PROTECTMASTERS$14 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "ProtectMasters");
        PROTECTBKGNDS$16 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "ProtectBkgnds");
        CUSTOMMENUSFILE$18 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "CustomMenusFile");
        CUSTOMTOOLBARSFILE$20 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "CustomToolbarsFile");
        ATTACHEDTOOLBARS$22 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "AttachedToolbars");
        TOPPAGE$24 = new QName("", "TopPage");
        DEFAULTTEXTSTYLE$26 = new QName("", "DefaultTextStyle");
        DEFAULTLINESTYLE$28 = new QName("", "DefaultLineStyle");
        DEFAULTFILLSTYLE$30 = new QName("", "DefaultFillStyle");
        DEFAULTGUIDESTYLE$32 = new QName("", "DefaultGuideStyle");
    }
}
