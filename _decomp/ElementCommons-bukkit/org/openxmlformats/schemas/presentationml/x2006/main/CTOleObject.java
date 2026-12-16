// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveCoordinate32;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.drawingml.x2006.main.STShapeID;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTOleObject extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctoleobject5da8type");
    
    CTOleObjectEmbed getEmbed();
    
    boolean isSetEmbed();
    
    void setEmbed(final CTOleObjectEmbed p0);
    
    CTOleObjectEmbed addNewEmbed();
    
    void unsetEmbed();
    
    CTOleObjectLink getLink();
    
    boolean isSetLink();
    
    void setLink(final CTOleObjectLink p0);
    
    CTOleObjectLink addNewLink();
    
    void unsetLink();
    
    CTPicture getPic();
    
    boolean isSetPic();
    
    void setPic(final CTPicture p0);
    
    CTPicture addNewPic();
    
    void unsetPic();
    
    String getSpid();
    
    STShapeID xgetSpid();
    
    boolean isSetSpid();
    
    void setSpid(final String p0);
    
    void xsetSpid(final STShapeID p0);
    
    void unsetSpid();
    
    String getName();
    
    XmlString xgetName();
    
    boolean isSetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    void unsetName();
    
    boolean getShowAsIcon();
    
    XmlBoolean xgetShowAsIcon();
    
    boolean isSetShowAsIcon();
    
    void setShowAsIcon(final boolean p0);
    
    void xsetShowAsIcon(final XmlBoolean p0);
    
    void unsetShowAsIcon();
    
    String getId();
    
    STRelationshipId xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    void unsetId();
    
    int getImgW();
    
    STPositiveCoordinate32 xgetImgW();
    
    boolean isSetImgW();
    
    void setImgW(final int p0);
    
    void xsetImgW(final STPositiveCoordinate32 p0);
    
    void unsetImgW();
    
    int getImgH();
    
    STPositiveCoordinate32 xgetImgH();
    
    boolean isSetImgH();
    
    void setImgH(final int p0);
    
    void xsetImgH(final STPositiveCoordinate32 p0);
    
    void unsetImgH();
    
    String getProgId();
    
    XmlString xgetProgId();
    
    boolean isSetProgId();
    
    void setProgId(final String p0);
    
    void xsetProgId(final XmlString p0);
    
    void unsetProgId();
    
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
