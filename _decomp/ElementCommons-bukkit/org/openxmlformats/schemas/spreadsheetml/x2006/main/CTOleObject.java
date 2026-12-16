// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTOleObject extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctoleobjectd866type");
    
    CTObjectPr getObjectPr();
    
    boolean isSetObjectPr();
    
    void setObjectPr(final CTObjectPr p0);
    
    CTObjectPr addNewObjectPr();
    
    void unsetObjectPr();
    
    String getProgId();
    
    XmlString xgetProgId();
    
    boolean isSetProgId();
    
    void setProgId(final String p0);
    
    void xsetProgId(final XmlString p0);
    
    void unsetProgId();
    
    STDvAspect.Enum getDvAspect();
    
    STDvAspect xgetDvAspect();
    
    boolean isSetDvAspect();
    
    void setDvAspect(final STDvAspect.Enum p0);
    
    void xsetDvAspect(final STDvAspect p0);
    
    void unsetDvAspect();
    
    String getLink();
    
    STXstring xgetLink();
    
    boolean isSetLink();
    
    void setLink(final String p0);
    
    void xsetLink(final STXstring p0);
    
    void unsetLink();
    
    STOleUpdate.Enum getOleUpdate();
    
    STOleUpdate xgetOleUpdate();
    
    boolean isSetOleUpdate();
    
    void setOleUpdate(final STOleUpdate.Enum p0);
    
    void xsetOleUpdate(final STOleUpdate p0);
    
    void unsetOleUpdate();
    
    boolean getAutoLoad();
    
    XmlBoolean xgetAutoLoad();
    
    boolean isSetAutoLoad();
    
    void setAutoLoad(final boolean p0);
    
    void xsetAutoLoad(final XmlBoolean p0);
    
    void unsetAutoLoad();
    
    long getShapeId();
    
    XmlUnsignedInt xgetShapeId();
    
    void setShapeId(final long p0);
    
    void xsetShapeId(final XmlUnsignedInt p0);
    
    String getId();
    
    STRelationshipId xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    void unsetId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOleObject newInstance() {
            return (CTOleObject)getTypeLoader().newInstance(CTOleObject.type, null);
        }
        
        public static CTOleObject newInstance(final XmlOptions options) {
            return (CTOleObject)getTypeLoader().newInstance(CTOleObject.type, options);
        }
        
        public static CTOleObject parse(final String xmlAsString) throws XmlException {
            return (CTOleObject)getTypeLoader().parse(xmlAsString, CTOleObject.type, null);
        }
        
        public static CTOleObject parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOleObject)getTypeLoader().parse(xmlAsString, CTOleObject.type, options);
        }
        
        public static CTOleObject parse(final File file) throws XmlException, IOException {
            return (CTOleObject)getTypeLoader().parse(file, CTOleObject.type, null);
        }
        
        public static CTOleObject parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOleObject)getTypeLoader().parse(file, CTOleObject.type, options);
        }
        
        public static CTOleObject parse(final URL u) throws XmlException, IOException {
            return (CTOleObject)getTypeLoader().parse(u, CTOleObject.type, null);
        }
        
        public static CTOleObject parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOleObject)getTypeLoader().parse(u, CTOleObject.type, options);
        }
        
        public static CTOleObject parse(final InputStream is) throws XmlException, IOException {
            return (CTOleObject)getTypeLoader().parse(is, CTOleObject.type, null);
        }
        
        public static CTOleObject parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOleObject)getTypeLoader().parse(is, CTOleObject.type, options);
        }
        
        public static CTOleObject parse(final Reader r) throws XmlException, IOException {
            return (CTOleObject)getTypeLoader().parse(r, CTOleObject.type, null);
        }
        
        public static CTOleObject parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOleObject)getTypeLoader().parse(r, CTOleObject.type, options);
        }
        
        public static CTOleObject parse(final XMLStreamReader sr) throws XmlException {
            return (CTOleObject)getTypeLoader().parse(sr, CTOleObject.type, null);
        }
        
        public static CTOleObject parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOleObject)getTypeLoader().parse(sr, CTOleObject.type, options);
        }
        
        public static CTOleObject parse(final Node node) throws XmlException {
            return (CTOleObject)getTypeLoader().parse(node, CTOleObject.type, null);
        }
        
        public static CTOleObject parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOleObject)getTypeLoader().parse(node, CTOleObject.type, options);
        }
        
        private Factory() {
        }
    }
}
