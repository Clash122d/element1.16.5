// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMapInfo;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.MapInfoDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class MapInfoDocumentImpl extends XmlComplexContentImpl implements MapInfoDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName MAPINFO$0;
    
    public MapInfoDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTMapInfo getMapInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMapInfo target = null;
            target = (CTMapInfo)this.get_store().find_element_user(MapInfoDocumentImpl.MAPINFO$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setMapInfo(final CTMapInfo mapInfo) {
        this.generatedSetterHelperImpl(mapInfo, MapInfoDocumentImpl.MAPINFO$0, 0, (short)1);
    }
    
    @Override
    public CTMapInfo addNewMapInfo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMapInfo target = null;
            target = (CTMapInfo)this.get_store().add_element_user(MapInfoDocumentImpl.MAPINFO$0);
            return target;
        }
    }
    
    static {
        MAPINFO$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "MapInfo");
    }
}
