// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13;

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

public interface ClaimedRolesListType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("claimedroleslisttypef16etype");
    
    List<AnyType> getClaimedRoleList();
    
    AnyType[] getClaimedRoleArray();
    
    AnyType getClaimedRoleArray(final int p0);
    
    int sizeOfClaimedRoleArray();
    
    void setClaimedRoleArray(final AnyType[] p0);
    
    void setClaimedRoleArray(final int p0, final AnyType p1);
    
    AnyType insertNewClaimedRole(final int p0);
    
    AnyType addNewClaimedRole();
    
    void removeClaimedRole(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ClaimedRolesListType newInstance() {
            return (ClaimedRolesListType)getTypeLoader().newInstance(ClaimedRolesListType.type, null);
        }
        
        public static ClaimedRolesListType newInstance(final XmlOptions options) {
            return (ClaimedRolesListType)getTypeLoader().newInstance(ClaimedRolesListType.type, options);
        }
        
        public static ClaimedRolesListType parse(final String xmlAsString) throws XmlException {
            return (ClaimedRolesListType)getTypeLoader().parse(xmlAsString, ClaimedRolesListType.type, null);
        }
        
        public static ClaimedRolesListType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ClaimedRolesListType)getTypeLoader().parse(xmlAsString, ClaimedRolesListType.type, options);
        }
        
        public static ClaimedRolesListType parse(final File file) throws XmlException, IOException {
            return (ClaimedRolesListType)getTypeLoader().parse(file, ClaimedRolesListType.type, null);
        }
        
        public static ClaimedRolesListType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ClaimedRolesListType)getTypeLoader().parse(file, ClaimedRolesListType.type, options);
        }
        
        public static ClaimedRolesListType parse(final URL u) throws XmlException, IOException {
            return (ClaimedRolesListType)getTypeLoader().parse(u, ClaimedRolesListType.type, null);
        }
        
        public static ClaimedRolesListType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ClaimedRolesListType)getTypeLoader().parse(u, ClaimedRolesListType.type, options);
        }
        
        public static ClaimedRolesListType parse(final InputStream is) throws XmlException, IOException {
            return (ClaimedRolesListType)getTypeLoader().parse(is, ClaimedRolesListType.type, null);
        }
        
        public static ClaimedRolesListType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ClaimedRolesListType)getTypeLoader().parse(is, ClaimedRolesListType.type, options);
        }
        
        public static ClaimedRolesListType parse(final Reader r) throws XmlException, IOException {
            return (ClaimedRolesListType)getTypeLoader().parse(r, ClaimedRolesListType.type, null);
        }
        
        public static ClaimedRolesListType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ClaimedRolesListType)getTypeLoader().parse(r, ClaimedRolesListType.type, options);
        }
        
        public static ClaimedRolesListType parse(final XMLStreamReader sr) throws XmlException {
            return (ClaimedRolesListType)getTypeLoader().parse(sr, ClaimedRolesListType.type, null);
        }
        
        public static ClaimedRolesListType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ClaimedRolesListType)getTypeLoader().parse(sr, ClaimedRolesListType.type, options);
        }
        
        public static ClaimedRolesListType parse(final Node node) throws XmlException {
            return (ClaimedRolesListType)getTypeLoader().parse(node, ClaimedRolesListType.type, null);
        }
        
        public static ClaimedRolesListType parse(final Node node, final XmlOptions options) throws XmlException {
            return (ClaimedRolesListType)getTypeLoader().parse(node, ClaimedRolesListType.type, options);
        }
        
        private Factory() {
        }
    }
}
