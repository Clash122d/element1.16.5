// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotCache;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotCaches;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPivotCachesImpl extends XmlComplexContentImpl implements CTPivotCaches
{
    private static final long serialVersionUID = 1L;
    private static final QName PIVOTCACHE$0;
    
    public CTPivotCachesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTPivotCache> getPivotCacheList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PivotCacheList extends AbstractList<CTPivotCache>
            {
                @Override
                public CTPivotCache get(final int i) {
                    return CTPivotCachesImpl.this.getPivotCacheArray(i);
                }
                
                @Override
                public CTPivotCache set(final int i, final CTPivotCache o) {
                    final CTPivotCache old = CTPivotCachesImpl.this.getPivotCacheArray(i);
                    CTPivotCachesImpl.this.setPivotCacheArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPivotCache o) {
                    CTPivotCachesImpl.this.insertNewPivotCache(i).set(o);
                }
                
                @Override
                public CTPivotCache remove(final int i) {
                    final CTPivotCache old = CTPivotCachesImpl.this.getPivotCacheArray(i);
                    CTPivotCachesImpl.this.removePivotCache(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPivotCachesImpl.this.sizeOfPivotCacheArray();
                }
            }
            return new PivotCacheList();
        }
    }
    
    @Override
    public CTPivotCache[] getPivotCacheArray() {
        return this.getXmlObjectArray(CTPivotCachesImpl.PIVOTCACHE$0, new CTPivotCache[0]);
    }
    
    @Override
    public CTPivotCache getPivotCacheArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotCache target = null;
            target = (CTPivotCache)this.get_store().find_element_user(CTPivotCachesImpl.PIVOTCACHE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPivotCacheArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotCachesImpl.PIVOTCACHE$0);
        }
    }
    
    @Override
    public void setPivotCacheArray(final CTPivotCache[] pivotCacheArray) {
        this.check_orphaned();
        this.arraySetterHelper(pivotCacheArray, CTPivotCachesImpl.PIVOTCACHE$0);
    }
    
    @Override
    public void setPivotCacheArray(final int i, final CTPivotCache pivotCache) {
        this.generatedSetterHelperImpl(pivotCache, CTPivotCachesImpl.PIVOTCACHE$0, i, (short)2);
    }
    
    @Override
    public CTPivotCache insertNewPivotCache(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotCache target = null;
            target = (CTPivotCache)this.get_store().insert_element_user(CTPivotCachesImpl.PIVOTCACHE$0, i);
            return target;
        }
    }
    
    @Override
    public CTPivotCache addNewPivotCache() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotCache target = null;
            target = (CTPivotCache)this.get_store().add_element_user(CTPivotCachesImpl.PIVOTCACHE$0);
            return target;
        }
    }
    
    @Override
    public void removePivotCache(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCachesImpl.PIVOTCACHE$0, i);
        }
    }
    
    static {
        PIVOTCACHE$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pivotCache");
    }
}
