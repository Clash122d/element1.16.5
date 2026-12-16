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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTLTimeConditionList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttltimeconditionlistebbbtype");
    
    List<CTTLTimeCondition> getCondList();
    
    CTTLTimeCondition[] getCondArray();
    
    CTTLTimeCondition getCondArray(final int p0);
    
    int sizeOfCondArray();
    
    void setCondArray(final CTTLTimeCondition[] p0);
    
    void setCondArray(final int p0, final CTTLTimeCondition p1);
    
    CTTLTimeCondition insertNewCond(final int p0);
    
    CTTLTimeCondition addNewCond();
    
    void removeCond(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTLTimeConditionList newInstance() {
            return (CTTLTimeConditionList)getTypeLoader().newInstance(CTTLTimeConditionList.type, null);
        }
        
        public static CTTLTimeConditionList newInstance(final XmlOptions options) {
            return (CTTLTimeConditionList)getTypeLoader().newInstance(CTTLTimeConditionList.type, options);
        }
        
        public static CTTLTimeConditionList parse(final String xmlAsString) throws XmlException {
            return (CTTLTimeConditionList)getTypeLoader().parse(xmlAsString, CTTLTimeConditionList.type, null);
        }
        
        public static CTTLTimeConditionList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTLTimeConditionList)getTypeLoader().parse(xmlAsString, CTTLTimeConditionList.type, options);
        }
        
        public static CTTLTimeConditionList parse(final File file) throws XmlException, IOException {
            return (CTTLTimeConditionList)getTypeLoader().parse(file, CTTLTimeConditionList.type, null);
        }
        
        public static CTTLTimeConditionList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeConditionList)getTypeLoader().parse(file, CTTLTimeConditionList.type, options);
        }
        
        public static CTTLTimeConditionList parse(final URL u) throws XmlException, IOException {
            return (CTTLTimeConditionList)getTypeLoader().parse(u, CTTLTimeConditionList.type, null);
        }
        
        public static CTTLTimeConditionList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeConditionList)getTypeLoader().parse(u, CTTLTimeConditionList.type, options);
        }
        
        public static CTTLTimeConditionList parse(final InputStream is) throws XmlException, IOException {
            return (CTTLTimeConditionList)getTypeLoader().parse(is, CTTLTimeConditionList.type, null);
        }
        
        public static CTTLTimeConditionList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeConditionList)getTypeLoader().parse(is, CTTLTimeConditionList.type, options);
        }
        
        public static CTTLTimeConditionList parse(final Reader r) throws XmlException, IOException {
            return (CTTLTimeConditionList)getTypeLoader().parse(r, CTTLTimeConditionList.type, null);
        }
        
        public static CTTLTimeConditionList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeConditionList)getTypeLoader().parse(r, CTTLTimeConditionList.type, options);
        }
        
        public static CTTLTimeConditionList parse(final XMLStreamReader sr) throws XmlException {
            return (CTTLTimeConditionList)getTypeLoader().parse(sr, CTTLTimeConditionList.type, null);
        }
        
        public static CTTLTimeConditionList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTLTimeConditionList)getTypeLoader().parse(sr, CTTLTimeConditionList.type, options);
        }
        
        public static CTTLTimeConditionList parse(final Node node) throws XmlException {
            return (CTTLTimeConditionList)getTypeLoader().parse(node, CTTLTimeConditionList.type, null);
        }
        
        public static CTTLTimeConditionList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTLTimeConditionList)getTypeLoader().parse(node, CTTLTimeConditionList.type, options);
        }
        
        private Factory() {
        }
    }
}
