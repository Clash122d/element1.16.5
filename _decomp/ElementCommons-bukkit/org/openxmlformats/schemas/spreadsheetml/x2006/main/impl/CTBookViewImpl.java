// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STVisibility;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBookView;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBookViewImpl extends XmlComplexContentImpl implements CTBookView
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName VISIBILITY$2;
    private static final QName MINIMIZED$4;
    private static final QName SHOWHORIZONTALSCROLL$6;
    private static final QName SHOWVERTICALSCROLL$8;
    private static final QName SHOWSHEETTABS$10;
    private static final QName XWINDOW$12;
    private static final QName YWINDOW$14;
    private static final QName WINDOWWIDTH$16;
    private static final QName WINDOWHEIGHT$18;
    private static final QName TABRATIO$20;
    private static final QName FIRSTSHEET$22;
    private static final QName ACTIVETAB$24;
    private static final QName AUTOFILTERDATEGROUPING$26;
    
    public CTBookViewImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTBookViewImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTBookViewImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTBookViewImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTBookViewImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBookViewImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public STVisibility.Enum getVisibility() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.VISIBILITY$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBookViewImpl.VISIBILITY$2);
            }
            if (target == null) {
                return null;
            }
            return (STVisibility.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STVisibility xgetVisibility() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVisibility target = null;
            target = (STVisibility)this.get_store().find_attribute_user(CTBookViewImpl.VISIBILITY$2);
            if (target == null) {
                target = (STVisibility)this.get_default_attribute_value(CTBookViewImpl.VISIBILITY$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVisibility() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.VISIBILITY$2) != null;
        }
    }
    
    @Override
    public void setVisibility(final STVisibility.Enum visibility) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.VISIBILITY$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.VISIBILITY$2);
            }
            target.setEnumValue((StringEnumAbstractBase)visibility);
        }
    }
    
    @Override
    public void xsetVisibility(final STVisibility visibility) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STVisibility target = null;
            target = (STVisibility)this.get_store().find_attribute_user(CTBookViewImpl.VISIBILITY$2);
            if (target == null) {
                target = (STVisibility)this.get_store().add_attribute_user(CTBookViewImpl.VISIBILITY$2);
            }
            target.set((XmlObject)visibility);
        }
    }
    
    @Override
    public void unsetVisibility() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.VISIBILITY$2);
        }
    }
    
    @Override
    public boolean getMinimized() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.MINIMIZED$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBookViewImpl.MINIMIZED$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMinimized() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBookViewImpl.MINIMIZED$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTBookViewImpl.MINIMIZED$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMinimized() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.MINIMIZED$4) != null;
        }
    }
    
    @Override
    public void setMinimized(final boolean minimized) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.MINIMIZED$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.MINIMIZED$4);
            }
            target.setBooleanValue(minimized);
        }
    }
    
    @Override
    public void xsetMinimized(final XmlBoolean minimized) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBookViewImpl.MINIMIZED$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBookViewImpl.MINIMIZED$4);
            }
            target.set(minimized);
        }
    }
    
    @Override
    public void unsetMinimized() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.MINIMIZED$4);
        }
    }
    
    @Override
    public boolean getShowHorizontalScroll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.SHOWHORIZONTALSCROLL$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBookViewImpl.SHOWHORIZONTALSCROLL$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowHorizontalScroll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBookViewImpl.SHOWHORIZONTALSCROLL$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTBookViewImpl.SHOWHORIZONTALSCROLL$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowHorizontalScroll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.SHOWHORIZONTALSCROLL$6) != null;
        }
    }
    
    @Override
    public void setShowHorizontalScroll(final boolean showHorizontalScroll) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.SHOWHORIZONTALSCROLL$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.SHOWHORIZONTALSCROLL$6);
            }
            target.setBooleanValue(showHorizontalScroll);
        }
    }
    
    @Override
    public void xsetShowHorizontalScroll(final XmlBoolean showHorizontalScroll) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBookViewImpl.SHOWHORIZONTALSCROLL$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBookViewImpl.SHOWHORIZONTALSCROLL$6);
            }
            target.set(showHorizontalScroll);
        }
    }
    
    @Override
    public void unsetShowHorizontalScroll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.SHOWHORIZONTALSCROLL$6);
        }
    }
    
    @Override
    public boolean getShowVerticalScroll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.SHOWVERTICALSCROLL$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBookViewImpl.SHOWVERTICALSCROLL$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowVerticalScroll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBookViewImpl.SHOWVERTICALSCROLL$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTBookViewImpl.SHOWVERTICALSCROLL$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowVerticalScroll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.SHOWVERTICALSCROLL$8) != null;
        }
    }
    
    @Override
    public void setShowVerticalScroll(final boolean showVerticalScroll) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.SHOWVERTICALSCROLL$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.SHOWVERTICALSCROLL$8);
            }
            target.setBooleanValue(showVerticalScroll);
        }
    }
    
    @Override
    public void xsetShowVerticalScroll(final XmlBoolean showVerticalScroll) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBookViewImpl.SHOWVERTICALSCROLL$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBookViewImpl.SHOWVERTICALSCROLL$8);
            }
            target.set(showVerticalScroll);
        }
    }
    
    @Override
    public void unsetShowVerticalScroll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.SHOWVERTICALSCROLL$8);
        }
    }
    
    @Override
    public boolean getShowSheetTabs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.SHOWSHEETTABS$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBookViewImpl.SHOWSHEETTABS$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowSheetTabs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBookViewImpl.SHOWSHEETTABS$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTBookViewImpl.SHOWSHEETTABS$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowSheetTabs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.SHOWSHEETTABS$10) != null;
        }
    }
    
    @Override
    public void setShowSheetTabs(final boolean showSheetTabs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.SHOWSHEETTABS$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.SHOWSHEETTABS$10);
            }
            target.setBooleanValue(showSheetTabs);
        }
    }
    
    @Override
    public void xsetShowSheetTabs(final XmlBoolean showSheetTabs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBookViewImpl.SHOWSHEETTABS$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBookViewImpl.SHOWSHEETTABS$10);
            }
            target.set(showSheetTabs);
        }
    }
    
    @Override
    public void unsetShowSheetTabs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.SHOWSHEETTABS$10);
        }
    }
    
    @Override
    public int getXWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.XWINDOW$12);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetXWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTBookViewImpl.XWINDOW$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetXWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.XWINDOW$12) != null;
        }
    }
    
    @Override
    public void setXWindow(final int xWindow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.XWINDOW$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.XWINDOW$12);
            }
            target.setIntValue(xWindow);
        }
    }
    
    @Override
    public void xsetXWindow(final XmlInt xWindow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTBookViewImpl.XWINDOW$12);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTBookViewImpl.XWINDOW$12);
            }
            target.set(xWindow);
        }
    }
    
    @Override
    public void unsetXWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.XWINDOW$12);
        }
    }
    
    @Override
    public int getYWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.YWINDOW$14);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetYWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTBookViewImpl.YWINDOW$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetYWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.YWINDOW$14) != null;
        }
    }
    
    @Override
    public void setYWindow(final int yWindow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.YWINDOW$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.YWINDOW$14);
            }
            target.setIntValue(yWindow);
        }
    }
    
    @Override
    public void xsetYWindow(final XmlInt yWindow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTBookViewImpl.YWINDOW$14);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTBookViewImpl.YWINDOW$14);
            }
            target.set(yWindow);
        }
    }
    
    @Override
    public void unsetYWindow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.YWINDOW$14);
        }
    }
    
    @Override
    public long getWindowWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.WINDOWWIDTH$16);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetWindowWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBookViewImpl.WINDOWWIDTH$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetWindowWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.WINDOWWIDTH$16) != null;
        }
    }
    
    @Override
    public void setWindowWidth(final long windowWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.WINDOWWIDTH$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.WINDOWWIDTH$16);
            }
            target.setLongValue(windowWidth);
        }
    }
    
    @Override
    public void xsetWindowWidth(final XmlUnsignedInt windowWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBookViewImpl.WINDOWWIDTH$16);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTBookViewImpl.WINDOWWIDTH$16);
            }
            target.set(windowWidth);
        }
    }
    
    @Override
    public void unsetWindowWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.WINDOWWIDTH$16);
        }
    }
    
    @Override
    public long getWindowHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.WINDOWHEIGHT$18);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetWindowHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBookViewImpl.WINDOWHEIGHT$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetWindowHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.WINDOWHEIGHT$18) != null;
        }
    }
    
    @Override
    public void setWindowHeight(final long windowHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.WINDOWHEIGHT$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.WINDOWHEIGHT$18);
            }
            target.setLongValue(windowHeight);
        }
    }
    
    @Override
    public void xsetWindowHeight(final XmlUnsignedInt windowHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBookViewImpl.WINDOWHEIGHT$18);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTBookViewImpl.WINDOWHEIGHT$18);
            }
            target.set(windowHeight);
        }
    }
    
    @Override
    public void unsetWindowHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.WINDOWHEIGHT$18);
        }
    }
    
    @Override
    public long getTabRatio() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.TABRATIO$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBookViewImpl.TABRATIO$20);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetTabRatio() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBookViewImpl.TABRATIO$20);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTBookViewImpl.TABRATIO$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTabRatio() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.TABRATIO$20) != null;
        }
    }
    
    @Override
    public void setTabRatio(final long tabRatio) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.TABRATIO$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.TABRATIO$20);
            }
            target.setLongValue(tabRatio);
        }
    }
    
    @Override
    public void xsetTabRatio(final XmlUnsignedInt tabRatio) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBookViewImpl.TABRATIO$20);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTBookViewImpl.TABRATIO$20);
            }
            target.set(tabRatio);
        }
    }
    
    @Override
    public void unsetTabRatio() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.TABRATIO$20);
        }
    }
    
    @Override
    public long getFirstSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.FIRSTSHEET$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBookViewImpl.FIRSTSHEET$22);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFirstSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBookViewImpl.FIRSTSHEET$22);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTBookViewImpl.FIRSTSHEET$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.FIRSTSHEET$22) != null;
        }
    }
    
    @Override
    public void setFirstSheet(final long firstSheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.FIRSTSHEET$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.FIRSTSHEET$22);
            }
            target.setLongValue(firstSheet);
        }
    }
    
    @Override
    public void xsetFirstSheet(final XmlUnsignedInt firstSheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBookViewImpl.FIRSTSHEET$22);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTBookViewImpl.FIRSTSHEET$22);
            }
            target.set(firstSheet);
        }
    }
    
    @Override
    public void unsetFirstSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.FIRSTSHEET$22);
        }
    }
    
    @Override
    public long getActiveTab() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.ACTIVETAB$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBookViewImpl.ACTIVETAB$24);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetActiveTab() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBookViewImpl.ACTIVETAB$24);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTBookViewImpl.ACTIVETAB$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetActiveTab() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.ACTIVETAB$24) != null;
        }
    }
    
    @Override
    public void setActiveTab(final long activeTab) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.ACTIVETAB$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.ACTIVETAB$24);
            }
            target.setLongValue(activeTab);
        }
    }
    
    @Override
    public void xsetActiveTab(final XmlUnsignedInt activeTab) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBookViewImpl.ACTIVETAB$24);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTBookViewImpl.ACTIVETAB$24);
            }
            target.set(activeTab);
        }
    }
    
    @Override
    public void unsetActiveTab() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.ACTIVETAB$24);
        }
    }
    
    @Override
    public boolean getAutoFilterDateGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.AUTOFILTERDATEGROUPING$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBookViewImpl.AUTOFILTERDATEGROUPING$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAutoFilterDateGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBookViewImpl.AUTOFILTERDATEGROUPING$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTBookViewImpl.AUTOFILTERDATEGROUPING$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoFilterDateGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBookViewImpl.AUTOFILTERDATEGROUPING$26) != null;
        }
    }
    
    @Override
    public void setAutoFilterDateGrouping(final boolean autoFilterDateGrouping) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBookViewImpl.AUTOFILTERDATEGROUPING$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBookViewImpl.AUTOFILTERDATEGROUPING$26);
            }
            target.setBooleanValue(autoFilterDateGrouping);
        }
    }
    
    @Override
    public void xsetAutoFilterDateGrouping(final XmlBoolean autoFilterDateGrouping) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBookViewImpl.AUTOFILTERDATEGROUPING$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBookViewImpl.AUTOFILTERDATEGROUPING$26);
            }
            target.set(autoFilterDateGrouping);
        }
    }
    
    @Override
    public void unsetAutoFilterDateGrouping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBookViewImpl.AUTOFILTERDATEGROUPING$26);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        VISIBILITY$2 = new QName("", "visibility");
        MINIMIZED$4 = new QName("", "minimized");
        SHOWHORIZONTALSCROLL$6 = new QName("", "showHorizontalScroll");
        SHOWVERTICALSCROLL$8 = new QName("", "showVerticalScroll");
        SHOWSHEETTABS$10 = new QName("", "showSheetTabs");
        XWINDOW$12 = new QName("", "xWindow");
        YWINDOW$14 = new QName("", "yWindow");
        WINDOWWIDTH$16 = new QName("", "windowWidth");
        WINDOWHEIGHT$18 = new QName("", "windowHeight");
        TABRATIO$20 = new QName("", "tabRatio");
        FIRSTSHEET$22 = new QName("", "firstSheet");
        ACTIVETAB$24 = new QName("", "activeTab");
        AUTOFILTERDATEGROUPING$26 = new QName("", "autoFilterDateGrouping");
    }
}
