// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDefinedName;
import org.apache.xmlbeans.impl.values.JavaStringHolderEx;

public class CTDefinedNameImpl extends JavaStringHolderEx implements CTDefinedName
{
    private static final long serialVersionUID = 1L;
    private static final QName NAME$0;
    private static final QName COMMENT$2;
    private static final QName CUSTOMMENU$4;
    private static final QName DESCRIPTION$6;
    private static final QName HELP$8;
    private static final QName STATUSBAR$10;
    private static final QName LOCALSHEETID$12;
    private static final QName HIDDEN$14;
    private static final QName FUNCTION$16;
    private static final QName VBPROCEDURE$18;
    private static final QName XLM$20;
    private static final QName FUNCTIONGROUPID$22;
    private static final QName SHORTCUTKEY$24;
    private static final QName PUBLISHTOSERVER$26;
    private static final QName WORKBOOKPARAMETER$28;
    
    public CTDefinedNameImpl(final SchemaType sType) {
        super(sType, true);
    }
    
    protected CTDefinedNameImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.NAME$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.NAME$0);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.NAME$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.NAME$0);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.NAME$0);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDefinedNameImpl.NAME$0);
            }
            target.set(name);
        }
    }
    
    @Override
    public String getComment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.COMMENT$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetComment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.COMMENT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetComment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.COMMENT$2) != null;
        }
    }
    
    @Override
    public void setComment(final String comment) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.COMMENT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.COMMENT$2);
            }
            target.setStringValue(comment);
        }
    }
    
    @Override
    public void xsetComment(final STXstring comment) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.COMMENT$2);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDefinedNameImpl.COMMENT$2);
            }
            target.set(comment);
        }
    }
    
    @Override
    public void unsetComment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.COMMENT$2);
        }
    }
    
    @Override
    public String getCustomMenu() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.CUSTOMMENU$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetCustomMenu() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.CUSTOMMENU$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomMenu() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.CUSTOMMENU$4) != null;
        }
    }
    
    @Override
    public void setCustomMenu(final String customMenu) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.CUSTOMMENU$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.CUSTOMMENU$4);
            }
            target.setStringValue(customMenu);
        }
    }
    
    @Override
    public void xsetCustomMenu(final STXstring customMenu) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.CUSTOMMENU$4);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDefinedNameImpl.CUSTOMMENU$4);
            }
            target.set(customMenu);
        }
    }
    
    @Override
    public void unsetCustomMenu() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.CUSTOMMENU$4);
        }
    }
    
    @Override
    public String getDescription() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.DESCRIPTION$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetDescription() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.DESCRIPTION$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetDescription() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.DESCRIPTION$6) != null;
        }
    }
    
    @Override
    public void setDescription(final String description) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.DESCRIPTION$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.DESCRIPTION$6);
            }
            target.setStringValue(description);
        }
    }
    
    @Override
    public void xsetDescription(final STXstring description) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.DESCRIPTION$6);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDefinedNameImpl.DESCRIPTION$6);
            }
            target.set(description);
        }
    }
    
    @Override
    public void unsetDescription() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.DESCRIPTION$6);
        }
    }
    
    @Override
    public String getHelp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.HELP$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetHelp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.HELP$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetHelp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.HELP$8) != null;
        }
    }
    
    @Override
    public void setHelp(final String help) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.HELP$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.HELP$8);
            }
            target.setStringValue(help);
        }
    }
    
    @Override
    public void xsetHelp(final STXstring help) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.HELP$8);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDefinedNameImpl.HELP$8);
            }
            target.set(help);
        }
    }
    
    @Override
    public void unsetHelp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.HELP$8);
        }
    }
    
    @Override
    public String getStatusBar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.STATUSBAR$10);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetStatusBar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.STATUSBAR$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetStatusBar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.STATUSBAR$10) != null;
        }
    }
    
    @Override
    public void setStatusBar(final String statusBar) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.STATUSBAR$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.STATUSBAR$10);
            }
            target.setStringValue(statusBar);
        }
    }
    
    @Override
    public void xsetStatusBar(final STXstring statusBar) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.STATUSBAR$10);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDefinedNameImpl.STATUSBAR$10);
            }
            target.set(statusBar);
        }
    }
    
    @Override
    public void unsetStatusBar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.STATUSBAR$10);
        }
    }
    
    @Override
    public long getLocalSheetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.LOCALSHEETID$12);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetLocalSheetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDefinedNameImpl.LOCALSHEETID$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetLocalSheetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.LOCALSHEETID$12) != null;
        }
    }
    
    @Override
    public void setLocalSheetId(final long localSheetId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.LOCALSHEETID$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.LOCALSHEETID$12);
            }
            target.setLongValue(localSheetId);
        }
    }
    
    @Override
    public void xsetLocalSheetId(final XmlUnsignedInt localSheetId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDefinedNameImpl.LOCALSHEETID$12);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDefinedNameImpl.LOCALSHEETID$12);
            }
            target.set(localSheetId);
        }
    }
    
    @Override
    public void unsetLocalSheetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.LOCALSHEETID$12);
        }
    }
    
    @Override
    public boolean getHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.HIDDEN$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDefinedNameImpl.HIDDEN$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.HIDDEN$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDefinedNameImpl.HIDDEN$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.HIDDEN$14) != null;
        }
    }
    
    @Override
    public void setHidden(final boolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.HIDDEN$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.HIDDEN$14);
            }
            target.setBooleanValue(hidden);
        }
    }
    
    @Override
    public void xsetHidden(final XmlBoolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.HIDDEN$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDefinedNameImpl.HIDDEN$14);
            }
            target.set(hidden);
        }
    }
    
    @Override
    public void unsetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.HIDDEN$14);
        }
    }
    
    @Override
    public boolean getFunction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.FUNCTION$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDefinedNameImpl.FUNCTION$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFunction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.FUNCTION$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDefinedNameImpl.FUNCTION$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFunction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.FUNCTION$16) != null;
        }
    }
    
    @Override
    public void setFunction(final boolean function) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.FUNCTION$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.FUNCTION$16);
            }
            target.setBooleanValue(function);
        }
    }
    
    @Override
    public void xsetFunction(final XmlBoolean function) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.FUNCTION$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDefinedNameImpl.FUNCTION$16);
            }
            target.set(function);
        }
    }
    
    @Override
    public void unsetFunction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.FUNCTION$16);
        }
    }
    
    @Override
    public boolean getVbProcedure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.VBPROCEDURE$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDefinedNameImpl.VBPROCEDURE$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetVbProcedure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.VBPROCEDURE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDefinedNameImpl.VBPROCEDURE$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVbProcedure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.VBPROCEDURE$18) != null;
        }
    }
    
    @Override
    public void setVbProcedure(final boolean vbProcedure) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.VBPROCEDURE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.VBPROCEDURE$18);
            }
            target.setBooleanValue(vbProcedure);
        }
    }
    
    @Override
    public void xsetVbProcedure(final XmlBoolean vbProcedure) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.VBPROCEDURE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDefinedNameImpl.VBPROCEDURE$18);
            }
            target.set(vbProcedure);
        }
    }
    
    @Override
    public void unsetVbProcedure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.VBPROCEDURE$18);
        }
    }
    
    @Override
    public boolean getXlm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.XLM$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDefinedNameImpl.XLM$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetXlm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.XLM$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDefinedNameImpl.XLM$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetXlm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.XLM$20) != null;
        }
    }
    
    @Override
    public void setXlm(final boolean xlm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.XLM$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.XLM$20);
            }
            target.setBooleanValue(xlm);
        }
    }
    
    @Override
    public void xsetXlm(final XmlBoolean xlm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.XLM$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDefinedNameImpl.XLM$20);
            }
            target.set(xlm);
        }
    }
    
    @Override
    public void unsetXlm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.XLM$20);
        }
    }
    
    @Override
    public long getFunctionGroupId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.FUNCTIONGROUPID$22);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFunctionGroupId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDefinedNameImpl.FUNCTIONGROUPID$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetFunctionGroupId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.FUNCTIONGROUPID$22) != null;
        }
    }
    
    @Override
    public void setFunctionGroupId(final long functionGroupId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.FUNCTIONGROUPID$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.FUNCTIONGROUPID$22);
            }
            target.setLongValue(functionGroupId);
        }
    }
    
    @Override
    public void xsetFunctionGroupId(final XmlUnsignedInt functionGroupId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDefinedNameImpl.FUNCTIONGROUPID$22);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDefinedNameImpl.FUNCTIONGROUPID$22);
            }
            target.set(functionGroupId);
        }
    }
    
    @Override
    public void unsetFunctionGroupId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.FUNCTIONGROUPID$22);
        }
    }
    
    @Override
    public String getShortcutKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.SHORTCUTKEY$24);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetShortcutKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.SHORTCUTKEY$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetShortcutKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.SHORTCUTKEY$24) != null;
        }
    }
    
    @Override
    public void setShortcutKey(final String shortcutKey) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.SHORTCUTKEY$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.SHORTCUTKEY$24);
            }
            target.setStringValue(shortcutKey);
        }
    }
    
    @Override
    public void xsetShortcutKey(final STXstring shortcutKey) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTDefinedNameImpl.SHORTCUTKEY$24);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTDefinedNameImpl.SHORTCUTKEY$24);
            }
            target.set(shortcutKey);
        }
    }
    
    @Override
    public void unsetShortcutKey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.SHORTCUTKEY$24);
        }
    }
    
    @Override
    public boolean getPublishToServer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.PUBLISHTOSERVER$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDefinedNameImpl.PUBLISHTOSERVER$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPublishToServer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.PUBLISHTOSERVER$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDefinedNameImpl.PUBLISHTOSERVER$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPublishToServer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.PUBLISHTOSERVER$26) != null;
        }
    }
    
    @Override
    public void setPublishToServer(final boolean publishToServer) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.PUBLISHTOSERVER$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.PUBLISHTOSERVER$26);
            }
            target.setBooleanValue(publishToServer);
        }
    }
    
    @Override
    public void xsetPublishToServer(final XmlBoolean publishToServer) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.PUBLISHTOSERVER$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDefinedNameImpl.PUBLISHTOSERVER$26);
            }
            target.set(publishToServer);
        }
    }
    
    @Override
    public void unsetPublishToServer() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.PUBLISHTOSERVER$26);
        }
    }
    
    @Override
    public boolean getWorkbookParameter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.WORKBOOKPARAMETER$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTDefinedNameImpl.WORKBOOKPARAMETER$28);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetWorkbookParameter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.WORKBOOKPARAMETER$28);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTDefinedNameImpl.WORKBOOKPARAMETER$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWorkbookParameter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDefinedNameImpl.WORKBOOKPARAMETER$28) != null;
        }
    }
    
    @Override
    public void setWorkbookParameter(final boolean workbookParameter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDefinedNameImpl.WORKBOOKPARAMETER$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDefinedNameImpl.WORKBOOKPARAMETER$28);
            }
            target.setBooleanValue(workbookParameter);
        }
    }
    
    @Override
    public void xsetWorkbookParameter(final XmlBoolean workbookParameter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTDefinedNameImpl.WORKBOOKPARAMETER$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTDefinedNameImpl.WORKBOOKPARAMETER$28);
            }
            target.set(workbookParameter);
        }
    }
    
    @Override
    public void unsetWorkbookParameter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDefinedNameImpl.WORKBOOKPARAMETER$28);
        }
    }
    
    static {
        NAME$0 = new QName("", "name");
        COMMENT$2 = new QName("", "comment");
        CUSTOMMENU$4 = new QName("", "customMenu");
        DESCRIPTION$6 = new QName("", "description");
        HELP$8 = new QName("", "help");
        STATUSBAR$10 = new QName("", "statusBar");
        LOCALSHEETID$12 = new QName("", "localSheetId");
        HIDDEN$14 = new QName("", "hidden");
        FUNCTION$16 = new QName("", "function");
        VBPROCEDURE$18 = new QName("", "vbProcedure");
        XLM$20 = new QName("", "xlm");
        FUNCTIONGROUPID$22 = new QName("", "functionGroupId");
        SHORTCUTKEY$24 = new QName("", "shortcutKey");
        PUBLISHTOSERVER$26 = new QName("", "publishToServer");
        WORKBOOKPARAMETER$28 = new QName("", "workbookParameter");
    }
}
