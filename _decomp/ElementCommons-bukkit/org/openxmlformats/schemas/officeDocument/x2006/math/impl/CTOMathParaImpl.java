// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.math.impl;

import java.util.AbstractList;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMath;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMathParaPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.officeDocument.x2006.math.CTOMathPara;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTOMathParaImpl extends XmlComplexContentImpl implements CTOMathPara
{
    private static final long serialVersionUID = 1L;
    private static final QName OMATHPARAPR$0;
    private static final QName OMATH$2;
    
    public CTOMathParaImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTOMathParaPr getOMathParaPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathParaPr target = null;
            target = (CTOMathParaPr)this.get_store().find_element_user(CTOMathParaImpl.OMATHPARAPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOMathParaPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTOMathParaImpl.OMATHPARAPR$0) != 0;
        }
    }
    
    @Override
    public void setOMathParaPr(final CTOMathParaPr oMathParaPr) {
        this.generatedSetterHelperImpl((XmlObject)oMathParaPr, CTOMathParaImpl.OMATHPARAPR$0, 0, (short)1);
    }
    
    @Override
    public CTOMathParaPr addNewOMathParaPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMathParaPr target = null;
            target = (CTOMathParaPr)this.get_store().add_element_user(CTOMathParaImpl.OMATHPARAPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetOMathParaPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathParaImpl.OMATHPARAPR$0, 0);
        }
    }
    
    @Override
    public List<CTOMath> getOMathList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OMathList extends AbstractList<CTOMath>
            {
                @Override
                public CTOMath get(final int i) {
                    return CTOMathParaImpl.this.getOMathArray(i);
                }
                
                @Override
                public CTOMath set(final int i, final CTOMath o) {
                    final CTOMath old = CTOMathParaImpl.this.getOMathArray(i);
                    CTOMathParaImpl.this.setOMathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOMath o) {
                    CTOMathParaImpl.this.insertNewOMath(i).set(o);
                }
                
                @Override
                public CTOMath remove(final int i) {
                    final CTOMath old = CTOMathParaImpl.this.getOMathArray(i);
                    CTOMathParaImpl.this.removeOMath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOMathParaImpl.this.sizeOfOMathArray();
                }
            }
            return new OMathList();
        }
    }
    
    @Override
    public CTOMath[] getOMathArray() {
        return this.getXmlObjectArray(CTOMathParaImpl.OMATH$2, new CTOMath[0]);
    }
    
    @Override
    public CTOMath getOMathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().find_element_user(CTOMathParaImpl.OMATH$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOMathArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTOMathParaImpl.OMATH$2);
        }
    }
    
    @Override
    public void setOMathArray(final CTOMath[] oMathArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathArray, CTOMathParaImpl.OMATH$2);
    }
    
    @Override
    public void setOMathArray(final int i, final CTOMath oMath) {
        this.generatedSetterHelperImpl(oMath, CTOMathParaImpl.OMATH$2, i, (short)2);
    }
    
    @Override
    public CTOMath insertNewOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().insert_element_user(CTOMathParaImpl.OMATH$2, i);
            return target;
        }
    }
    
    @Override
    public CTOMath addNewOMath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOMath target = null;
            target = (CTOMath)this.get_store().add_element_user(CTOMathParaImpl.OMATH$2);
            return target;
        }
    }
    
    @Override
    public void removeOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOMathParaImpl.OMATH$2, i);
        }
    }
    
    static {
        OMATHPARAPR$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "oMathParaPr");
        OMATH$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/math", "oMath");
    }
}
