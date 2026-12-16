// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataBinding;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMap;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTMapImpl extends XmlComplexContentImpl implements CTMap
{
    private static final long serialVersionUID = 1L;
    private static final QName DATABINDING$0;
    private static final QName ID$2;
    private static final QName NAME$4;
    private static final QName ROOTELEMENT$6;
    private static final QName SCHEMAID$8;
    private static final QName SHOWIMPORTEXPORTVALIDATIONERRORS$10;
    private static final QName AUTOFIT$12;
    private static final QName APPEND$14;
    private static final QName PRESERVESORTAFLAYOUT$16;
    private static final QName PRESERVEFORMAT$18;
    
    public CTMapImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTDataBinding getDataBinding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataBinding target = null;
            target = (CTDataBinding)this.get_store().find_element_user(CTMapImpl.DATABINDING$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDataBinding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTMapImpl.DATABINDING$0) != 0;
        }
    }
    
    @Override
    public void setDataBinding(final CTDataBinding dataBinding) {
        this.generatedSetterHelperImpl((XmlObject)dataBinding, CTMapImpl.DATABINDING$0, 0, (short)1);
    }
    
    @Override
    public CTDataBinding addNewDataBinding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataBinding target = null;
            target = (CTDataBinding)this.get_store().add_element_user(CTMapImpl.DATABINDING$0);
            return target;
        }
    }
    
    @Override
    public void unsetDataBinding() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTMapImpl.DATABINDING$0, 0);
        }
    }
    
    @Override
    public long getID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.ID$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTMapImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public void setID(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMapImpl.ID$2);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetID(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTMapImpl.ID$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTMapImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.NAME$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTMapImpl.NAME$4);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.NAME$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMapImpl.NAME$4);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTMapImpl.NAME$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTMapImpl.NAME$4);
            }
            target.set(name);
        }
    }
    
    @Override
    public String getRootElement() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.ROOTELEMENT$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetRootElement() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTMapImpl.ROOTELEMENT$6);
            return target;
        }
    }
    
    @Override
    public void setRootElement(final String rootElement) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.ROOTELEMENT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMapImpl.ROOTELEMENT$6);
            }
            target.setStringValue(rootElement);
        }
    }
    
    @Override
    public void xsetRootElement(final XmlString rootElement) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTMapImpl.ROOTELEMENT$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTMapImpl.ROOTELEMENT$6);
            }
            target.set(rootElement);
        }
    }
    
    @Override
    public String getSchemaID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.SCHEMAID$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSchemaID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTMapImpl.SCHEMAID$8);
            return target;
        }
    }
    
    @Override
    public void setSchemaID(final String schemaID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.SCHEMAID$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMapImpl.SCHEMAID$8);
            }
            target.setStringValue(schemaID);
        }
    }
    
    @Override
    public void xsetSchemaID(final XmlString schemaID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTMapImpl.SCHEMAID$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTMapImpl.SCHEMAID$8);
            }
            target.set(schemaID);
        }
    }
    
    @Override
    public boolean getShowImportExportValidationErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.SHOWIMPORTEXPORTVALIDATIONERRORS$10);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowImportExportValidationErrors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTMapImpl.SHOWIMPORTEXPORTVALIDATIONERRORS$10);
            return target;
        }
    }
    
    @Override
    public void setShowImportExportValidationErrors(final boolean showImportExportValidationErrors) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.SHOWIMPORTEXPORTVALIDATIONERRORS$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMapImpl.SHOWIMPORTEXPORTVALIDATIONERRORS$10);
            }
            target.setBooleanValue(showImportExportValidationErrors);
        }
    }
    
    @Override
    public void xsetShowImportExportValidationErrors(final XmlBoolean showImportExportValidationErrors) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTMapImpl.SHOWIMPORTEXPORTVALIDATIONERRORS$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTMapImpl.SHOWIMPORTEXPORTVALIDATIONERRORS$10);
            }
            target.set(showImportExportValidationErrors);
        }
    }
    
    @Override
    public boolean getAutoFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.AUTOFIT$12);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAutoFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTMapImpl.AUTOFIT$12);
            return target;
        }
    }
    
    @Override
    public void setAutoFit(final boolean autoFit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.AUTOFIT$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMapImpl.AUTOFIT$12);
            }
            target.setBooleanValue(autoFit);
        }
    }
    
    @Override
    public void xsetAutoFit(final XmlBoolean autoFit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTMapImpl.AUTOFIT$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTMapImpl.AUTOFIT$12);
            }
            target.set(autoFit);
        }
    }
    
    @Override
    public boolean getAppend() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.APPEND$14);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAppend() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTMapImpl.APPEND$14);
            return target;
        }
    }
    
    @Override
    public void setAppend(final boolean append) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.APPEND$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMapImpl.APPEND$14);
            }
            target.setBooleanValue(append);
        }
    }
    
    @Override
    public void xsetAppend(final XmlBoolean append) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTMapImpl.APPEND$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTMapImpl.APPEND$14);
            }
            target.set(append);
        }
    }
    
    @Override
    public boolean getPreserveSortAFLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.PRESERVESORTAFLAYOUT$16);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPreserveSortAFLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTMapImpl.PRESERVESORTAFLAYOUT$16);
            return target;
        }
    }
    
    @Override
    public void setPreserveSortAFLayout(final boolean preserveSortAFLayout) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.PRESERVESORTAFLAYOUT$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMapImpl.PRESERVESORTAFLAYOUT$16);
            }
            target.setBooleanValue(preserveSortAFLayout);
        }
    }
    
    @Override
    public void xsetPreserveSortAFLayout(final XmlBoolean preserveSortAFLayout) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTMapImpl.PRESERVESORTAFLAYOUT$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTMapImpl.PRESERVESORTAFLAYOUT$16);
            }
            target.set(preserveSortAFLayout);
        }
    }
    
    @Override
    public boolean getPreserveFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.PRESERVEFORMAT$18);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPreserveFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTMapImpl.PRESERVEFORMAT$18);
            return target;
        }
    }
    
    @Override
    public void setPreserveFormat(final boolean preserveFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMapImpl.PRESERVEFORMAT$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMapImpl.PRESERVEFORMAT$18);
            }
            target.setBooleanValue(preserveFormat);
        }
    }
    
    @Override
    public void xsetPreserveFormat(final XmlBoolean preserveFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTMapImpl.PRESERVEFORMAT$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTMapImpl.PRESERVEFORMAT$18);
            }
            target.set(preserveFormat);
        }
    }
    
    static {
        DATABINDING$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "DataBinding");
        ID$2 = new QName("", "ID");
        NAME$4 = new QName("", "Name");
        ROOTELEMENT$6 = new QName("", "RootElement");
        SCHEMAID$8 = new QName("", "SchemaID");
        SHOWIMPORTEXPORTVALIDATIONERRORS$10 = new QName("", "ShowImportExportValidationErrors");
        AUTOFIT$12 = new QName("", "AutoFit");
        APPEND$14 = new QName("", "Append");
        PRESERVESORTAFLAYOUT$16 = new QName("", "PreserveSortAFLayout");
        PRESERVEFORMAT$18 = new QName("", "PreserveFormat");
    }
}
