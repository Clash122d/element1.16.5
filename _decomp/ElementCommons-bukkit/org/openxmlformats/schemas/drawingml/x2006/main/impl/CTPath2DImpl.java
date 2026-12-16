// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STPathFillMode;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DCubicBezierTo;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DQuadBezierTo;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DArcTo;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DLineTo;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DMoveTo;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DClose;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2D;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPath2DImpl extends XmlComplexContentImpl implements CTPath2D
{
    private static final long serialVersionUID = 1L;
    private static final QName CLOSE$0;
    private static final QName MOVETO$2;
    private static final QName LNTO$4;
    private static final QName ARCTO$6;
    private static final QName QUADBEZTO$8;
    private static final QName CUBICBEZTO$10;
    private static final QName W$12;
    private static final QName H$14;
    private static final QName FILL$16;
    private static final QName STROKE$18;
    private static final QName EXTRUSIONOK$20;
    
    public CTPath2DImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTPath2DClose> getCloseList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CloseList extends AbstractList<CTPath2DClose>
            {
                @Override
                public CTPath2DClose get(final int i) {
                    return CTPath2DImpl.this.getCloseArray(i);
                }
                
                @Override
                public CTPath2DClose set(final int i, final CTPath2DClose o) {
                    final CTPath2DClose old = CTPath2DImpl.this.getCloseArray(i);
                    CTPath2DImpl.this.setCloseArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPath2DClose o) {
                    CTPath2DImpl.this.insertNewClose(i).set(o);
                }
                
                @Override
                public CTPath2DClose remove(final int i) {
                    final CTPath2DClose old = CTPath2DImpl.this.getCloseArray(i);
                    CTPath2DImpl.this.removeClose(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPath2DImpl.this.sizeOfCloseArray();
                }
            }
            return new CloseList();
        }
    }
    
    @Override
    public CTPath2DClose[] getCloseArray() {
        return this.getXmlObjectArray(CTPath2DImpl.CLOSE$0, new CTPath2DClose[0]);
    }
    
    @Override
    public CTPath2DClose getCloseArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DClose target = null;
            target = (CTPath2DClose)this.get_store().find_element_user(CTPath2DImpl.CLOSE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCloseArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPath2DImpl.CLOSE$0);
        }
    }
    
    @Override
    public void setCloseArray(final CTPath2DClose[] closeArray) {
        this.check_orphaned();
        this.arraySetterHelper(closeArray, CTPath2DImpl.CLOSE$0);
    }
    
    @Override
    public void setCloseArray(final int i, final CTPath2DClose close) {
        this.generatedSetterHelperImpl(close, CTPath2DImpl.CLOSE$0, i, (short)2);
    }
    
    @Override
    public CTPath2DClose insertNewClose(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DClose target = null;
            target = (CTPath2DClose)this.get_store().insert_element_user(CTPath2DImpl.CLOSE$0, i);
            return target;
        }
    }
    
    @Override
    public CTPath2DClose addNewClose() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DClose target = null;
            target = (CTPath2DClose)this.get_store().add_element_user(CTPath2DImpl.CLOSE$0);
            return target;
        }
    }
    
    @Override
    public void removeClose(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPath2DImpl.CLOSE$0, i);
        }
    }
    
    @Override
    public List<CTPath2DMoveTo> getMoveToList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MoveToList extends AbstractList<CTPath2DMoveTo>
            {
                @Override
                public CTPath2DMoveTo get(final int i) {
                    return CTPath2DImpl.this.getMoveToArray(i);
                }
                
                @Override
                public CTPath2DMoveTo set(final int i, final CTPath2DMoveTo o) {
                    final CTPath2DMoveTo old = CTPath2DImpl.this.getMoveToArray(i);
                    CTPath2DImpl.this.setMoveToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPath2DMoveTo o) {
                    CTPath2DImpl.this.insertNewMoveTo(i).set(o);
                }
                
                @Override
                public CTPath2DMoveTo remove(final int i) {
                    final CTPath2DMoveTo old = CTPath2DImpl.this.getMoveToArray(i);
                    CTPath2DImpl.this.removeMoveTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPath2DImpl.this.sizeOfMoveToArray();
                }
            }
            return new MoveToList();
        }
    }
    
    @Override
    public CTPath2DMoveTo[] getMoveToArray() {
        return this.getXmlObjectArray(CTPath2DImpl.MOVETO$2, new CTPath2DMoveTo[0]);
    }
    
    @Override
    public CTPath2DMoveTo getMoveToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DMoveTo target = null;
            target = (CTPath2DMoveTo)this.get_store().find_element_user(CTPath2DImpl.MOVETO$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMoveToArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPath2DImpl.MOVETO$2);
        }
    }
    
    @Override
    public void setMoveToArray(final CTPath2DMoveTo[] moveToArray) {
        this.check_orphaned();
        this.arraySetterHelper(moveToArray, CTPath2DImpl.MOVETO$2);
    }
    
    @Override
    public void setMoveToArray(final int i, final CTPath2DMoveTo moveTo) {
        this.generatedSetterHelperImpl(moveTo, CTPath2DImpl.MOVETO$2, i, (short)2);
    }
    
    @Override
    public CTPath2DMoveTo insertNewMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DMoveTo target = null;
            target = (CTPath2DMoveTo)this.get_store().insert_element_user(CTPath2DImpl.MOVETO$2, i);
            return target;
        }
    }
    
    @Override
    public CTPath2DMoveTo addNewMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DMoveTo target = null;
            target = (CTPath2DMoveTo)this.get_store().add_element_user(CTPath2DImpl.MOVETO$2);
            return target;
        }
    }
    
    @Override
    public void removeMoveTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPath2DImpl.MOVETO$2, i);
        }
    }
    
    @Override
    public List<CTPath2DLineTo> getLnToList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LnToList extends AbstractList<CTPath2DLineTo>
            {
                @Override
                public CTPath2DLineTo get(final int i) {
                    return CTPath2DImpl.this.getLnToArray(i);
                }
                
                @Override
                public CTPath2DLineTo set(final int i, final CTPath2DLineTo o) {
                    final CTPath2DLineTo old = CTPath2DImpl.this.getLnToArray(i);
                    CTPath2DImpl.this.setLnToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPath2DLineTo o) {
                    CTPath2DImpl.this.insertNewLnTo(i).set(o);
                }
                
                @Override
                public CTPath2DLineTo remove(final int i) {
                    final CTPath2DLineTo old = CTPath2DImpl.this.getLnToArray(i);
                    CTPath2DImpl.this.removeLnTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPath2DImpl.this.sizeOfLnToArray();
                }
            }
            return new LnToList();
        }
    }
    
    @Override
    public CTPath2DLineTo[] getLnToArray() {
        return this.getXmlObjectArray(CTPath2DImpl.LNTO$4, new CTPath2DLineTo[0]);
    }
    
    @Override
    public CTPath2DLineTo getLnToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DLineTo target = null;
            target = (CTPath2DLineTo)this.get_store().find_element_user(CTPath2DImpl.LNTO$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLnToArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPath2DImpl.LNTO$4);
        }
    }
    
    @Override
    public void setLnToArray(final CTPath2DLineTo[] lnToArray) {
        this.check_orphaned();
        this.arraySetterHelper(lnToArray, CTPath2DImpl.LNTO$4);
    }
    
    @Override
    public void setLnToArray(final int i, final CTPath2DLineTo lnTo) {
        this.generatedSetterHelperImpl(lnTo, CTPath2DImpl.LNTO$4, i, (short)2);
    }
    
    @Override
    public CTPath2DLineTo insertNewLnTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DLineTo target = null;
            target = (CTPath2DLineTo)this.get_store().insert_element_user(CTPath2DImpl.LNTO$4, i);
            return target;
        }
    }
    
    @Override
    public CTPath2DLineTo addNewLnTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DLineTo target = null;
            target = (CTPath2DLineTo)this.get_store().add_element_user(CTPath2DImpl.LNTO$4);
            return target;
        }
    }
    
    @Override
    public void removeLnTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPath2DImpl.LNTO$4, i);
        }
    }
    
    @Override
    public List<CTPath2DArcTo> getArcToList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ArcToList extends AbstractList<CTPath2DArcTo>
            {
                @Override
                public CTPath2DArcTo get(final int i) {
                    return CTPath2DImpl.this.getArcToArray(i);
                }
                
                @Override
                public CTPath2DArcTo set(final int i, final CTPath2DArcTo o) {
                    final CTPath2DArcTo old = CTPath2DImpl.this.getArcToArray(i);
                    CTPath2DImpl.this.setArcToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPath2DArcTo o) {
                    CTPath2DImpl.this.insertNewArcTo(i).set((XmlObject)o);
                }
                
                @Override
                public CTPath2DArcTo remove(final int i) {
                    final CTPath2DArcTo old = CTPath2DImpl.this.getArcToArray(i);
                    CTPath2DImpl.this.removeArcTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPath2DImpl.this.sizeOfArcToArray();
                }
            }
            return new ArcToList();
        }
    }
    
    @Override
    public CTPath2DArcTo[] getArcToArray() {
        return this.getXmlObjectArray(CTPath2DImpl.ARCTO$6, new CTPath2DArcTo[0]);
    }
    
    @Override
    public CTPath2DArcTo getArcToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DArcTo target = null;
            target = (CTPath2DArcTo)this.get_store().find_element_user(CTPath2DImpl.ARCTO$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfArcToArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPath2DImpl.ARCTO$6);
        }
    }
    
    @Override
    public void setArcToArray(final CTPath2DArcTo[] arcToArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])arcToArray, CTPath2DImpl.ARCTO$6);
    }
    
    @Override
    public void setArcToArray(final int i, final CTPath2DArcTo arcTo) {
        this.generatedSetterHelperImpl((XmlObject)arcTo, CTPath2DImpl.ARCTO$6, i, (short)2);
    }
    
    @Override
    public CTPath2DArcTo insertNewArcTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DArcTo target = null;
            target = (CTPath2DArcTo)this.get_store().insert_element_user(CTPath2DImpl.ARCTO$6, i);
            return target;
        }
    }
    
    @Override
    public CTPath2DArcTo addNewArcTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DArcTo target = null;
            target = (CTPath2DArcTo)this.get_store().add_element_user(CTPath2DImpl.ARCTO$6);
            return target;
        }
    }
    
    @Override
    public void removeArcTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPath2DImpl.ARCTO$6, i);
        }
    }
    
    @Override
    public List<CTPath2DQuadBezierTo> getQuadBezToList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class QuadBezToList extends AbstractList<CTPath2DQuadBezierTo>
            {
                @Override
                public CTPath2DQuadBezierTo get(final int i) {
                    return CTPath2DImpl.this.getQuadBezToArray(i);
                }
                
                @Override
                public CTPath2DQuadBezierTo set(final int i, final CTPath2DQuadBezierTo o) {
                    final CTPath2DQuadBezierTo old = CTPath2DImpl.this.getQuadBezToArray(i);
                    CTPath2DImpl.this.setQuadBezToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPath2DQuadBezierTo o) {
                    CTPath2DImpl.this.insertNewQuadBezTo(i).set(o);
                }
                
                @Override
                public CTPath2DQuadBezierTo remove(final int i) {
                    final CTPath2DQuadBezierTo old = CTPath2DImpl.this.getQuadBezToArray(i);
                    CTPath2DImpl.this.removeQuadBezTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPath2DImpl.this.sizeOfQuadBezToArray();
                }
            }
            return new QuadBezToList();
        }
    }
    
    @Override
    public CTPath2DQuadBezierTo[] getQuadBezToArray() {
        return this.getXmlObjectArray(CTPath2DImpl.QUADBEZTO$8, new CTPath2DQuadBezierTo[0]);
    }
    
    @Override
    public CTPath2DQuadBezierTo getQuadBezToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DQuadBezierTo target = null;
            target = (CTPath2DQuadBezierTo)this.get_store().find_element_user(CTPath2DImpl.QUADBEZTO$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfQuadBezToArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPath2DImpl.QUADBEZTO$8);
        }
    }
    
    @Override
    public void setQuadBezToArray(final CTPath2DQuadBezierTo[] quadBezToArray) {
        this.check_orphaned();
        this.arraySetterHelper(quadBezToArray, CTPath2DImpl.QUADBEZTO$8);
    }
    
    @Override
    public void setQuadBezToArray(final int i, final CTPath2DQuadBezierTo quadBezTo) {
        this.generatedSetterHelperImpl(quadBezTo, CTPath2DImpl.QUADBEZTO$8, i, (short)2);
    }
    
    @Override
    public CTPath2DQuadBezierTo insertNewQuadBezTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DQuadBezierTo target = null;
            target = (CTPath2DQuadBezierTo)this.get_store().insert_element_user(CTPath2DImpl.QUADBEZTO$8, i);
            return target;
        }
    }
    
    @Override
    public CTPath2DQuadBezierTo addNewQuadBezTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DQuadBezierTo target = null;
            target = (CTPath2DQuadBezierTo)this.get_store().add_element_user(CTPath2DImpl.QUADBEZTO$8);
            return target;
        }
    }
    
    @Override
    public void removeQuadBezTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPath2DImpl.QUADBEZTO$8, i);
        }
    }
    
    @Override
    public List<CTPath2DCubicBezierTo> getCubicBezToList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CubicBezToList extends AbstractList<CTPath2DCubicBezierTo>
            {
                @Override
                public CTPath2DCubicBezierTo get(final int i) {
                    return CTPath2DImpl.this.getCubicBezToArray(i);
                }
                
                @Override
                public CTPath2DCubicBezierTo set(final int i, final CTPath2DCubicBezierTo o) {
                    final CTPath2DCubicBezierTo old = CTPath2DImpl.this.getCubicBezToArray(i);
                    CTPath2DImpl.this.setCubicBezToArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPath2DCubicBezierTo o) {
                    CTPath2DImpl.this.insertNewCubicBezTo(i).set(o);
                }
                
                @Override
                public CTPath2DCubicBezierTo remove(final int i) {
                    final CTPath2DCubicBezierTo old = CTPath2DImpl.this.getCubicBezToArray(i);
                    CTPath2DImpl.this.removeCubicBezTo(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPath2DImpl.this.sizeOfCubicBezToArray();
                }
            }
            return new CubicBezToList();
        }
    }
    
    @Override
    public CTPath2DCubicBezierTo[] getCubicBezToArray() {
        return this.getXmlObjectArray(CTPath2DImpl.CUBICBEZTO$10, new CTPath2DCubicBezierTo[0]);
    }
    
    @Override
    public CTPath2DCubicBezierTo getCubicBezToArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DCubicBezierTo target = null;
            target = (CTPath2DCubicBezierTo)this.get_store().find_element_user(CTPath2DImpl.CUBICBEZTO$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCubicBezToArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPath2DImpl.CUBICBEZTO$10);
        }
    }
    
    @Override
    public void setCubicBezToArray(final CTPath2DCubicBezierTo[] cubicBezToArray) {
        this.check_orphaned();
        this.arraySetterHelper(cubicBezToArray, CTPath2DImpl.CUBICBEZTO$10);
    }
    
    @Override
    public void setCubicBezToArray(final int i, final CTPath2DCubicBezierTo cubicBezTo) {
        this.generatedSetterHelperImpl(cubicBezTo, CTPath2DImpl.CUBICBEZTO$10, i, (short)2);
    }
    
    @Override
    public CTPath2DCubicBezierTo insertNewCubicBezTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DCubicBezierTo target = null;
            target = (CTPath2DCubicBezierTo)this.get_store().insert_element_user(CTPath2DImpl.CUBICBEZTO$10, i);
            return target;
        }
    }
    
    @Override
    public CTPath2DCubicBezierTo addNewCubicBezTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DCubicBezierTo target = null;
            target = (CTPath2DCubicBezierTo)this.get_store().add_element_user(CTPath2DImpl.CUBICBEZTO$10);
            return target;
        }
    }
    
    @Override
    public void removeCubicBezTo(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPath2DImpl.CUBICBEZTO$10, i);
        }
    }
    
    @Override
    public long getW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPath2DImpl.W$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPath2DImpl.W$12);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STPositiveCoordinate xgetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTPath2DImpl.W$12);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_default_attribute_value(CTPath2DImpl.W$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPath2DImpl.W$12) != null;
        }
    }
    
    @Override
    public void setW(final long w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPath2DImpl.W$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPath2DImpl.W$12);
            }
            target.setLongValue(w);
        }
    }
    
    @Override
    public void xsetW(final STPositiveCoordinate w) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTPath2DImpl.W$12);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_store().add_attribute_user(CTPath2DImpl.W$12);
            }
            target.set(w);
        }
    }
    
    @Override
    public void unsetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPath2DImpl.W$12);
        }
    }
    
    @Override
    public long getH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPath2DImpl.H$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPath2DImpl.H$14);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STPositiveCoordinate xgetH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTPath2DImpl.H$14);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_default_attribute_value(CTPath2DImpl.H$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPath2DImpl.H$14) != null;
        }
    }
    
    @Override
    public void setH(final long h) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPath2DImpl.H$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPath2DImpl.H$14);
            }
            target.setLongValue(h);
        }
    }
    
    @Override
    public void xsetH(final STPositiveCoordinate h) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTPath2DImpl.H$14);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_store().add_attribute_user(CTPath2DImpl.H$14);
            }
            target.set(h);
        }
    }
    
    @Override
    public void unsetH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPath2DImpl.H$14);
        }
    }
    
    @Override
    public STPathFillMode.Enum getFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPath2DImpl.FILL$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPath2DImpl.FILL$16);
            }
            if (target == null) {
                return null;
            }
            return (STPathFillMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPathFillMode xgetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPathFillMode target = null;
            target = (STPathFillMode)this.get_store().find_attribute_user(CTPath2DImpl.FILL$16);
            if (target == null) {
                target = (STPathFillMode)this.get_default_attribute_value(CTPath2DImpl.FILL$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPath2DImpl.FILL$16) != null;
        }
    }
    
    @Override
    public void setFill(final STPathFillMode.Enum fill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPath2DImpl.FILL$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPath2DImpl.FILL$16);
            }
            target.setEnumValue((StringEnumAbstractBase)fill);
        }
    }
    
    @Override
    public void xsetFill(final STPathFillMode fill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPathFillMode target = null;
            target = (STPathFillMode)this.get_store().find_attribute_user(CTPath2DImpl.FILL$16);
            if (target == null) {
                target = (STPathFillMode)this.get_store().add_attribute_user(CTPath2DImpl.FILL$16);
            }
            target.set((XmlObject)fill);
        }
    }
    
    @Override
    public void unsetFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPath2DImpl.FILL$16);
        }
    }
    
    @Override
    public boolean getStroke() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPath2DImpl.STROKE$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPath2DImpl.STROKE$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetStroke() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPath2DImpl.STROKE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPath2DImpl.STROKE$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStroke() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPath2DImpl.STROKE$18) != null;
        }
    }
    
    @Override
    public void setStroke(final boolean stroke) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPath2DImpl.STROKE$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPath2DImpl.STROKE$18);
            }
            target.setBooleanValue(stroke);
        }
    }
    
    @Override
    public void xsetStroke(final XmlBoolean stroke) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPath2DImpl.STROKE$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPath2DImpl.STROKE$18);
            }
            target.set(stroke);
        }
    }
    
    @Override
    public void unsetStroke() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPath2DImpl.STROKE$18);
        }
    }
    
    @Override
    public boolean getExtrusionOk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPath2DImpl.EXTRUSIONOK$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPath2DImpl.EXTRUSIONOK$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetExtrusionOk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPath2DImpl.EXTRUSIONOK$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPath2DImpl.EXTRUSIONOK$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtrusionOk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPath2DImpl.EXTRUSIONOK$20) != null;
        }
    }
    
    @Override
    public void setExtrusionOk(final boolean extrusionOk) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPath2DImpl.EXTRUSIONOK$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPath2DImpl.EXTRUSIONOK$20);
            }
            target.setBooleanValue(extrusionOk);
        }
    }
    
    @Override
    public void xsetExtrusionOk(final XmlBoolean extrusionOk) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPath2DImpl.EXTRUSIONOK$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPath2DImpl.EXTRUSIONOK$20);
            }
            target.set(extrusionOk);
        }
    }
    
    @Override
    public void unsetExtrusionOk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPath2DImpl.EXTRUSIONOK$20);
        }
    }
    
    static {
        CLOSE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "close");
        MOVETO$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "moveTo");
        LNTO$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lnTo");
        ARCTO$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "arcTo");
        QUADBEZTO$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "quadBezTo");
        CUBICBEZTO$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cubicBezTo");
        W$12 = new QName("", "w");
        H$14 = new QName("", "h");
        FILL$16 = new QName("", "fill");
        STROKE$18 = new QName("", "stroke");
        EXTRUSIONOK$20 = new QName("", "extrusionOk");
    }
}
