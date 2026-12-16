// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.office.visio.x2012.main.ShapesType;
import com.microsoft.schemas.office.visio.x2012.main.ForeignDataType;
import com.microsoft.schemas.office.visio.x2012.main.DataType;
import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.visio.x2012.main.TextType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.ShapeSheetType;

public class ShapeSheetTypeImpl extends SheetTypeImpl implements ShapeSheetType
{
    private static final long serialVersionUID = 1L;
    private static final QName TEXT$0;
    private static final QName DATA1$2;
    private static final QName DATA2$4;
    private static final QName DATA3$6;
    private static final QName FOREIGNDATA$8;
    private static final QName SHAPES$10;
    private static final QName ID$12;
    private static final QName ORIGINALID$14;
    private static final QName DEL$16;
    private static final QName MASTERSHAPE$18;
    private static final QName UNIQUEID$20;
    private static final QName NAME$22;
    private static final QName NAMEU$24;
    private static final QName ISCUSTOMNAME$26;
    private static final QName ISCUSTOMNAMEU$28;
    private static final QName MASTER$30;
    private static final QName TYPE$32;
    
    public ShapeSheetTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public TextType getText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TextType target = null;
            target = (TextType)this.get_store().find_element_user(ShapeSheetTypeImpl.TEXT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ShapeSheetTypeImpl.TEXT$0) != 0;
        }
    }
    
    @Override
    public void setText(final TextType text) {
        this.generatedSetterHelperImpl(text, ShapeSheetTypeImpl.TEXT$0, 0, (short)1);
    }
    
    @Override
    public TextType addNewText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TextType target = null;
            target = (TextType)this.get_store().add_element_user(ShapeSheetTypeImpl.TEXT$0);
            return target;
        }
    }
    
    @Override
    public void unsetText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ShapeSheetTypeImpl.TEXT$0, 0);
        }
    }
    
    @Override
    public DataType getData1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DataType target = null;
            target = (DataType)this.get_store().find_element_user(ShapeSheetTypeImpl.DATA1$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetData1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ShapeSheetTypeImpl.DATA1$2) != 0;
        }
    }
    
    @Override
    public void setData1(final DataType data1) {
        this.generatedSetterHelperImpl((XmlObject)data1, ShapeSheetTypeImpl.DATA1$2, 0, (short)1);
    }
    
    @Override
    public DataType addNewData1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DataType target = null;
            target = (DataType)this.get_store().add_element_user(ShapeSheetTypeImpl.DATA1$2);
            return target;
        }
    }
    
    @Override
    public void unsetData1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ShapeSheetTypeImpl.DATA1$2, 0);
        }
    }
    
    @Override
    public DataType getData2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DataType target = null;
            target = (DataType)this.get_store().find_element_user(ShapeSheetTypeImpl.DATA2$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetData2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ShapeSheetTypeImpl.DATA2$4) != 0;
        }
    }
    
    @Override
    public void setData2(final DataType data2) {
        this.generatedSetterHelperImpl((XmlObject)data2, ShapeSheetTypeImpl.DATA2$4, 0, (short)1);
    }
    
    @Override
    public DataType addNewData2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DataType target = null;
            target = (DataType)this.get_store().add_element_user(ShapeSheetTypeImpl.DATA2$4);
            return target;
        }
    }
    
    @Override
    public void unsetData2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ShapeSheetTypeImpl.DATA2$4, 0);
        }
    }
    
    @Override
    public DataType getData3() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DataType target = null;
            target = (DataType)this.get_store().find_element_user(ShapeSheetTypeImpl.DATA3$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetData3() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ShapeSheetTypeImpl.DATA3$6) != 0;
        }
    }
    
    @Override
    public void setData3(final DataType data3) {
        this.generatedSetterHelperImpl((XmlObject)data3, ShapeSheetTypeImpl.DATA3$6, 0, (short)1);
    }
    
    @Override
    public DataType addNewData3() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            DataType target = null;
            target = (DataType)this.get_store().add_element_user(ShapeSheetTypeImpl.DATA3$6);
            return target;
        }
    }
    
    @Override
    public void unsetData3() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ShapeSheetTypeImpl.DATA3$6, 0);
        }
    }
    
    @Override
    public ForeignDataType getForeignData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ForeignDataType target = null;
            target = (ForeignDataType)this.get_store().find_element_user(ShapeSheetTypeImpl.FOREIGNDATA$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetForeignData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ShapeSheetTypeImpl.FOREIGNDATA$8) != 0;
        }
    }
    
    @Override
    public void setForeignData(final ForeignDataType foreignData) {
        this.generatedSetterHelperImpl((XmlObject)foreignData, ShapeSheetTypeImpl.FOREIGNDATA$8, 0, (short)1);
    }
    
    @Override
    public ForeignDataType addNewForeignData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ForeignDataType target = null;
            target = (ForeignDataType)this.get_store().add_element_user(ShapeSheetTypeImpl.FOREIGNDATA$8);
            return target;
        }
    }
    
    @Override
    public void unsetForeignData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ShapeSheetTypeImpl.FOREIGNDATA$8, 0);
        }
    }
    
    @Override
    public ShapesType getShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ShapesType target = null;
            target = (ShapesType)this.get_store().find_element_user(ShapeSheetTypeImpl.SHAPES$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(ShapeSheetTypeImpl.SHAPES$10) != 0;
        }
    }
    
    @Override
    public void setShapes(final ShapesType shapes) {
        this.generatedSetterHelperImpl(shapes, ShapeSheetTypeImpl.SHAPES$10, 0, (short)1);
    }
    
    @Override
    public ShapesType addNewShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ShapesType target = null;
            target = (ShapesType)this.get_store().add_element_user(ShapeSheetTypeImpl.SHAPES$10);
            return target;
        }
    }
    
    @Override
    public void unsetShapes() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(ShapeSheetTypeImpl.SHAPES$10, 0);
        }
    }
    
    @Override
    public long getID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ID$12);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ID$12);
            return target;
        }
    }
    
    @Override
    public void setID(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ID$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.ID$12);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetID(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ID$12);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(ShapeSheetTypeImpl.ID$12);
            }
            target.set(id);
        }
    }
    
    @Override
    public long getOriginalID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ORIGINALID$14);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetOriginalID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ORIGINALID$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetOriginalID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ShapeSheetTypeImpl.ORIGINALID$14) != null;
        }
    }
    
    @Override
    public void setOriginalID(final long originalID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ORIGINALID$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.ORIGINALID$14);
            }
            target.setLongValue(originalID);
        }
    }
    
    @Override
    public void xsetOriginalID(final XmlUnsignedInt originalID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ORIGINALID$14);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(ShapeSheetTypeImpl.ORIGINALID$14);
            }
            target.set(originalID);
        }
    }
    
    @Override
    public void unsetOriginalID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ShapeSheetTypeImpl.ORIGINALID$14);
        }
    }
    
    @Override
    public boolean getDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.DEL$16);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(ShapeSheetTypeImpl.DEL$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ShapeSheetTypeImpl.DEL$16) != null;
        }
    }
    
    @Override
    public void setDel(final boolean del) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.DEL$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.DEL$16);
            }
            target.setBooleanValue(del);
        }
    }
    
    @Override
    public void xsetDel(final XmlBoolean del) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(ShapeSheetTypeImpl.DEL$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(ShapeSheetTypeImpl.DEL$16);
            }
            target.set(del);
        }
    }
    
    @Override
    public void unsetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ShapeSheetTypeImpl.DEL$16);
        }
    }
    
    @Override
    public long getMasterShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.MASTERSHAPE$18);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetMasterShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ShapeSheetTypeImpl.MASTERSHAPE$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetMasterShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ShapeSheetTypeImpl.MASTERSHAPE$18) != null;
        }
    }
    
    @Override
    public void setMasterShape(final long masterShape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.MASTERSHAPE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.MASTERSHAPE$18);
            }
            target.setLongValue(masterShape);
        }
    }
    
    @Override
    public void xsetMasterShape(final XmlUnsignedInt masterShape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ShapeSheetTypeImpl.MASTERSHAPE$18);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(ShapeSheetTypeImpl.MASTERSHAPE$18);
            }
            target.set(masterShape);
        }
    }
    
    @Override
    public void unsetMasterShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ShapeSheetTypeImpl.MASTERSHAPE$18);
        }
    }
    
    @Override
    public String getUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.UNIQUEID$20);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ShapeSheetTypeImpl.UNIQUEID$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ShapeSheetTypeImpl.UNIQUEID$20) != null;
        }
    }
    
    @Override
    public void setUniqueID(final String uniqueID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.UNIQUEID$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.UNIQUEID$20);
            }
            target.setStringValue(uniqueID);
        }
    }
    
    @Override
    public void xsetUniqueID(final XmlString uniqueID) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ShapeSheetTypeImpl.UNIQUEID$20);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(ShapeSheetTypeImpl.UNIQUEID$20);
            }
            target.set(uniqueID);
        }
    }
    
    @Override
    public void unsetUniqueID() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ShapeSheetTypeImpl.UNIQUEID$20);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.NAME$22);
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
            target = (XmlString)this.get_store().find_attribute_user(ShapeSheetTypeImpl.NAME$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ShapeSheetTypeImpl.NAME$22) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.NAME$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.NAME$22);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final XmlString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ShapeSheetTypeImpl.NAME$22);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(ShapeSheetTypeImpl.NAME$22);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ShapeSheetTypeImpl.NAME$22);
        }
    }
    
    @Override
    public String getNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.NAMEU$24);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ShapeSheetTypeImpl.NAMEU$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ShapeSheetTypeImpl.NAMEU$24) != null;
        }
    }
    
    @Override
    public void setNameU(final String nameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.NAMEU$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.NAMEU$24);
            }
            target.setStringValue(nameU);
        }
    }
    
    @Override
    public void xsetNameU(final XmlString nameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ShapeSheetTypeImpl.NAMEU$24);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(ShapeSheetTypeImpl.NAMEU$24);
            }
            target.set(nameU);
        }
    }
    
    @Override
    public void unsetNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ShapeSheetTypeImpl.NAMEU$24);
        }
    }
    
    @Override
    public boolean getIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAME$26);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAME$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAME$26) != null;
        }
    }
    
    @Override
    public void setIsCustomName(final boolean isCustomName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAME$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAME$26);
            }
            target.setBooleanValue(isCustomName);
        }
    }
    
    @Override
    public void xsetIsCustomName(final XmlBoolean isCustomName) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAME$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAME$26);
            }
            target.set(isCustomName);
        }
    }
    
    @Override
    public void unsetIsCustomName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ShapeSheetTypeImpl.ISCUSTOMNAME$26);
        }
    }
    
    @Override
    public boolean getIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAMEU$28);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAMEU$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAMEU$28) != null;
        }
    }
    
    @Override
    public void setIsCustomNameU(final boolean isCustomNameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAMEU$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAMEU$28);
            }
            target.setBooleanValue(isCustomNameU);
        }
    }
    
    @Override
    public void xsetIsCustomNameU(final XmlBoolean isCustomNameU) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAMEU$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(ShapeSheetTypeImpl.ISCUSTOMNAMEU$28);
            }
            target.set(isCustomNameU);
        }
    }
    
    @Override
    public void unsetIsCustomNameU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ShapeSheetTypeImpl.ISCUSTOMNAMEU$28);
        }
    }
    
    @Override
    public long getMaster() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.MASTER$30);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetMaster() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ShapeSheetTypeImpl.MASTER$30);
            return target;
        }
    }
    
    @Override
    public boolean isSetMaster() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ShapeSheetTypeImpl.MASTER$30) != null;
        }
    }
    
    @Override
    public void setMaster(final long master) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.MASTER$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.MASTER$30);
            }
            target.setLongValue(master);
        }
    }
    
    @Override
    public void xsetMaster(final XmlUnsignedInt master) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ShapeSheetTypeImpl.MASTER$30);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(ShapeSheetTypeImpl.MASTER$30);
            }
            target.set(master);
        }
    }
    
    @Override
    public void unsetMaster() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ShapeSheetTypeImpl.MASTER$30);
        }
    }
    
    @Override
    public String getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.TYPE$32);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlToken xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_attribute_user(ShapeSheetTypeImpl.TYPE$32);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ShapeSheetTypeImpl.TYPE$32) != null;
        }
    }
    
    @Override
    public void setType(final String type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ShapeSheetTypeImpl.TYPE$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ShapeSheetTypeImpl.TYPE$32);
            }
            target.setStringValue(type);
        }
    }
    
    @Override
    public void xsetType(final XmlToken type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlToken target = null;
            target = (XmlToken)this.get_store().find_attribute_user(ShapeSheetTypeImpl.TYPE$32);
            if (target == null) {
                target = (XmlToken)this.get_store().add_attribute_user(ShapeSheetTypeImpl.TYPE$32);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ShapeSheetTypeImpl.TYPE$32);
        }
    }
    
    static {
        TEXT$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Text");
        DATA1$2 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Data1");
        DATA2$4 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Data2");
        DATA3$6 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Data3");
        FOREIGNDATA$8 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "ForeignData");
        SHAPES$10 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Shapes");
        ID$12 = new QName("", "ID");
        ORIGINALID$14 = new QName("", "OriginalID");
        DEL$16 = new QName("", "Del");
        MASTERSHAPE$18 = new QName("", "MasterShape");
        UNIQUEID$20 = new QName("", "UniqueID");
        NAME$22 = new QName("", "Name");
        NAMEU$24 = new QName("", "NameU");
        ISCUSTOMNAME$26 = new QName("", "IsCustomName");
        ISCUSTOMNAMEU$28 = new QName("", "IsCustomNameU");
        MASTER$30 = new QName("", "Master");
        TYPE$32 = new QName("", "Type");
    }
}
