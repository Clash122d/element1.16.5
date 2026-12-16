// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import com.microsoft.schemas.office.visio.x2012.main.FldType;
import com.microsoft.schemas.office.visio.x2012.main.TpType;
import com.microsoft.schemas.office.visio.x2012.main.PpType;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.office.visio.x2012.main.CpType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.TextType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class TextTypeImpl extends XmlComplexContentImpl implements TextType
{
    private static final long serialVersionUID = 1L;
    private static final QName CP$0;
    private static final QName PP$2;
    private static final QName TP$4;
    private static final QName FLD$6;
    
    public TextTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CpType> getCpList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CpList extends AbstractList<CpType>
            {
                @Override
                public CpType get(final int i) {
                    return TextTypeImpl.this.getCpArray(i);
                }
                
                @Override
                public CpType set(final int i, final CpType o) {
                    final CpType old = TextTypeImpl.this.getCpArray(i);
                    TextTypeImpl.this.setCpArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CpType o) {
                    TextTypeImpl.this.insertNewCp(i).set((XmlObject)o);
                }
                
                @Override
                public CpType remove(final int i) {
                    final CpType old = TextTypeImpl.this.getCpArray(i);
                    TextTypeImpl.this.removeCp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return TextTypeImpl.this.sizeOfCpArray();
                }
            }
            return new CpList();
        }
    }
    
    @Override
    public CpType[] getCpArray() {
        return this.getXmlObjectArray(TextTypeImpl.CP$0, new CpType[0]);
    }
    
    @Override
    public CpType getCpArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CpType target = null;
            target = (CpType)this.get_store().find_element_user(TextTypeImpl.CP$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCpArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(TextTypeImpl.CP$0);
        }
    }
    
    @Override
    public void setCpArray(final CpType[] cpArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])cpArray, TextTypeImpl.CP$0);
    }
    
    @Override
    public void setCpArray(final int i, final CpType cp) {
        this.generatedSetterHelperImpl((XmlObject)cp, TextTypeImpl.CP$0, i, (short)2);
    }
    
    @Override
    public CpType insertNewCp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CpType target = null;
            target = (CpType)this.get_store().insert_element_user(TextTypeImpl.CP$0, i);
            return target;
        }
    }
    
    @Override
    public CpType addNewCp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CpType target = null;
            target = (CpType)this.get_store().add_element_user(TextTypeImpl.CP$0);
            return target;
        }
    }
    
    @Override
    public void removeCp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(TextTypeImpl.CP$0, i);
        }
    }
    
    @Override
    public List<PpType> getPpList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PpList extends AbstractList<PpType>
            {
                @Override
                public PpType get(final int i) {
                    return TextTypeImpl.this.getPpArray(i);
                }
                
                @Override
                public PpType set(final int i, final PpType o) {
                    final PpType old = TextTypeImpl.this.getPpArray(i);
                    TextTypeImpl.this.setPpArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final PpType o) {
                    TextTypeImpl.this.insertNewPp(i).set((XmlObject)o);
                }
                
                @Override
                public PpType remove(final int i) {
                    final PpType old = TextTypeImpl.this.getPpArray(i);
                    TextTypeImpl.this.removePp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return TextTypeImpl.this.sizeOfPpArray();
                }
            }
            return new PpList();
        }
    }
    
    @Override
    public PpType[] getPpArray() {
        return this.getXmlObjectArray(TextTypeImpl.PP$2, new PpType[0]);
    }
    
    @Override
    public PpType getPpArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PpType target = null;
            target = (PpType)this.get_store().find_element_user(TextTypeImpl.PP$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPpArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(TextTypeImpl.PP$2);
        }
    }
    
    @Override
    public void setPpArray(final PpType[] ppArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])ppArray, TextTypeImpl.PP$2);
    }
    
    @Override
    public void setPpArray(final int i, final PpType pp) {
        this.generatedSetterHelperImpl((XmlObject)pp, TextTypeImpl.PP$2, i, (short)2);
    }
    
    @Override
    public PpType insertNewPp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PpType target = null;
            target = (PpType)this.get_store().insert_element_user(TextTypeImpl.PP$2, i);
            return target;
        }
    }
    
    @Override
    public PpType addNewPp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PpType target = null;
            target = (PpType)this.get_store().add_element_user(TextTypeImpl.PP$2);
            return target;
        }
    }
    
    @Override
    public void removePp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(TextTypeImpl.PP$2, i);
        }
    }
    
    @Override
    public List<TpType> getTpList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TpList extends AbstractList<TpType>
            {
                @Override
                public TpType get(final int i) {
                    return TextTypeImpl.this.getTpArray(i);
                }
                
                @Override
                public TpType set(final int i, final TpType o) {
                    final TpType old = TextTypeImpl.this.getTpArray(i);
                    TextTypeImpl.this.setTpArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final TpType o) {
                    TextTypeImpl.this.insertNewTp(i).set((XmlObject)o);
                }
                
                @Override
                public TpType remove(final int i) {
                    final TpType old = TextTypeImpl.this.getTpArray(i);
                    TextTypeImpl.this.removeTp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return TextTypeImpl.this.sizeOfTpArray();
                }
            }
            return new TpList();
        }
    }
    
    @Override
    public TpType[] getTpArray() {
        return this.getXmlObjectArray(TextTypeImpl.TP$4, new TpType[0]);
    }
    
    @Override
    public TpType getTpArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TpType target = null;
            target = (TpType)this.get_store().find_element_user(TextTypeImpl.TP$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTpArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(TextTypeImpl.TP$4);
        }
    }
    
    @Override
    public void setTpArray(final TpType[] tpArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])tpArray, TextTypeImpl.TP$4);
    }
    
    @Override
    public void setTpArray(final int i, final TpType tp) {
        this.generatedSetterHelperImpl((XmlObject)tp, TextTypeImpl.TP$4, i, (short)2);
    }
    
    @Override
    public TpType insertNewTp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TpType target = null;
            target = (TpType)this.get_store().insert_element_user(TextTypeImpl.TP$4, i);
            return target;
        }
    }
    
    @Override
    public TpType addNewTp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TpType target = null;
            target = (TpType)this.get_store().add_element_user(TextTypeImpl.TP$4);
            return target;
        }
    }
    
    @Override
    public void removeTp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(TextTypeImpl.TP$4, i);
        }
    }
    
    @Override
    public List<FldType> getFldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FldList extends AbstractList<FldType>
            {
                @Override
                public FldType get(final int i) {
                    return TextTypeImpl.this.getFldArray(i);
                }
                
                @Override
                public FldType set(final int i, final FldType o) {
                    final FldType old = TextTypeImpl.this.getFldArray(i);
                    TextTypeImpl.this.setFldArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final FldType o) {
                    TextTypeImpl.this.insertNewFld(i).set((XmlObject)o);
                }
                
                @Override
                public FldType remove(final int i) {
                    final FldType old = TextTypeImpl.this.getFldArray(i);
                    TextTypeImpl.this.removeFld(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return TextTypeImpl.this.sizeOfFldArray();
                }
            }
            return new FldList();
        }
    }
    
    @Override
    public FldType[] getFldArray() {
        return this.getXmlObjectArray(TextTypeImpl.FLD$6, new FldType[0]);
    }
    
    @Override
    public FldType getFldArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            FldType target = null;
            target = (FldType)this.get_store().find_element_user(TextTypeImpl.FLD$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFldArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(TextTypeImpl.FLD$6);
        }
    }
    
    @Override
    public void setFldArray(final FldType[] fldArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])fldArray, TextTypeImpl.FLD$6);
    }
    
    @Override
    public void setFldArray(final int i, final FldType fld) {
        this.generatedSetterHelperImpl((XmlObject)fld, TextTypeImpl.FLD$6, i, (short)2);
    }
    
    @Override
    public FldType insertNewFld(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            FldType target = null;
            target = (FldType)this.get_store().insert_element_user(TextTypeImpl.FLD$6, i);
            return target;
        }
    }
    
    @Override
    public FldType addNewFld() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            FldType target = null;
            target = (FldType)this.get_store().add_element_user(TextTypeImpl.FLD$6);
            return target;
        }
    }
    
    @Override
    public void removeFld(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(TextTypeImpl.FLD$6, i);
        }
    }
    
    static {
        CP$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "cp");
        PP$2 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "pp");
        TP$4 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "tp");
        FLD$6 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "fld");
    }
}
