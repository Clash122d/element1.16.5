// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.impl.xb.xsdschema.DocumentationDocument;
import java.util.AbstractList;
import org.apache.xmlbeans.impl.xb.xsdschema.AppinfoDocument;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.xb.xsdschema.AnnotationDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class AnnotationDocumentImpl extends XmlComplexContentImpl implements AnnotationDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName ANNOTATION$0;
    
    public AnnotationDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Annotation getAnnotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Annotation target = null;
            target = (Annotation)this.get_store().find_element_user(AnnotationDocumentImpl.ANNOTATION$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAnnotation(final Annotation annotation) {
        this.generatedSetterHelperImpl(annotation, AnnotationDocumentImpl.ANNOTATION$0, 0, (short)1);
    }
    
    @Override
    public Annotation addNewAnnotation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Annotation target = null;
            target = (Annotation)this.get_store().add_element_user(AnnotationDocumentImpl.ANNOTATION$0);
            return target;
        }
    }
    
    static {
        ANNOTATION$0 = new QName("http://www.w3.org/2001/XMLSchema", "annotation");
    }
    
    public static class AnnotationImpl extends OpenAttrsImpl implements Annotation
    {
        private static final long serialVersionUID = 1L;
        private static final QName APPINFO$0;
        private static final QName DOCUMENTATION$2;
        private static final QName ID$4;
        
        public AnnotationImpl(final SchemaType sType) {
            super(sType);
        }
        
        @Override
        public List<AppinfoDocument.Appinfo> getAppinfoList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class AppinfoList extends AbstractList<AppinfoDocument.Appinfo>
                {
                    @Override
                    public AppinfoDocument.Appinfo get(final int i) {
                        return AnnotationImpl.this.getAppinfoArray(i);
                    }
                    
                    @Override
                    public AppinfoDocument.Appinfo set(final int i, final AppinfoDocument.Appinfo o) {
                        final AppinfoDocument.Appinfo old = AnnotationImpl.this.getAppinfoArray(i);
                        AnnotationImpl.this.setAppinfoArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final AppinfoDocument.Appinfo o) {
                        AnnotationImpl.this.insertNewAppinfo(i).set(o);
                    }
                    
                    @Override
                    public AppinfoDocument.Appinfo remove(final int i) {
                        final AppinfoDocument.Appinfo old = AnnotationImpl.this.getAppinfoArray(i);
                        AnnotationImpl.this.removeAppinfo(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return AnnotationImpl.this.sizeOfAppinfoArray();
                    }
                }
                return new AppinfoList();
            }
        }
        
        @Override
        public AppinfoDocument.Appinfo[] getAppinfoArray() {
            return this.getXmlObjectArray(AnnotationImpl.APPINFO$0, new AppinfoDocument.Appinfo[0]);
        }
        
        @Override
        public AppinfoDocument.Appinfo getAppinfoArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                AppinfoDocument.Appinfo target = null;
                target = (AppinfoDocument.Appinfo)this.get_store().find_element_user(AnnotationImpl.APPINFO$0, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfAppinfoArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(AnnotationImpl.APPINFO$0);
            }
        }
        
        @Override
        public void setAppinfoArray(final AppinfoDocument.Appinfo[] appinfoArray) {
            this.check_orphaned();
            this.arraySetterHelper(appinfoArray, AnnotationImpl.APPINFO$0);
        }
        
        @Override
        public void setAppinfoArray(final int i, final AppinfoDocument.Appinfo appinfo) {
            this.generatedSetterHelperImpl(appinfo, AnnotationImpl.APPINFO$0, i, (short)2);
        }
        
        @Override
        public AppinfoDocument.Appinfo insertNewAppinfo(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                AppinfoDocument.Appinfo target = null;
                target = (AppinfoDocument.Appinfo)this.get_store().insert_element_user(AnnotationImpl.APPINFO$0, i);
                return target;
            }
        }
        
        @Override
        public AppinfoDocument.Appinfo addNewAppinfo() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                AppinfoDocument.Appinfo target = null;
                target = (AppinfoDocument.Appinfo)this.get_store().add_element_user(AnnotationImpl.APPINFO$0);
                return target;
            }
        }
        
        @Override
        public void removeAppinfo(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(AnnotationImpl.APPINFO$0, i);
            }
        }
        
        @Override
        public List<DocumentationDocument.Documentation> getDocumentationList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class DocumentationList extends AbstractList<DocumentationDocument.Documentation>
                {
                    @Override
                    public DocumentationDocument.Documentation get(final int i) {
                        return AnnotationImpl.this.getDocumentationArray(i);
                    }
                    
                    @Override
                    public DocumentationDocument.Documentation set(final int i, final DocumentationDocument.Documentation o) {
                        final DocumentationDocument.Documentation old = AnnotationImpl.this.getDocumentationArray(i);
                        AnnotationImpl.this.setDocumentationArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final DocumentationDocument.Documentation o) {
                        AnnotationImpl.this.insertNewDocumentation(i).set(o);
                    }
                    
                    @Override
                    public DocumentationDocument.Documentation remove(final int i) {
                        final DocumentationDocument.Documentation old = AnnotationImpl.this.getDocumentationArray(i);
                        AnnotationImpl.this.removeDocumentation(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return AnnotationImpl.this.sizeOfDocumentationArray();
                    }
                }
                return new DocumentationList();
            }
        }
        
        @Override
        public DocumentationDocument.Documentation[] getDocumentationArray() {
            return this.getXmlObjectArray(AnnotationImpl.DOCUMENTATION$2, new DocumentationDocument.Documentation[0]);
        }
        
        @Override
        public DocumentationDocument.Documentation getDocumentationArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                DocumentationDocument.Documentation target = null;
                target = (DocumentationDocument.Documentation)this.get_store().find_element_user(AnnotationImpl.DOCUMENTATION$2, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfDocumentationArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(AnnotationImpl.DOCUMENTATION$2);
            }
        }
        
        @Override
        public void setDocumentationArray(final DocumentationDocument.Documentation[] documentationArray) {
            this.check_orphaned();
            this.arraySetterHelper(documentationArray, AnnotationImpl.DOCUMENTATION$2);
        }
        
        @Override
        public void setDocumentationArray(final int i, final DocumentationDocument.Documentation documentation) {
            this.generatedSetterHelperImpl(documentation, AnnotationImpl.DOCUMENTATION$2, i, (short)2);
        }
        
        @Override
        public DocumentationDocument.Documentation insertNewDocumentation(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                DocumentationDocument.Documentation target = null;
                target = (DocumentationDocument.Documentation)this.get_store().insert_element_user(AnnotationImpl.DOCUMENTATION$2, i);
                return target;
            }
        }
        
        @Override
        public DocumentationDocument.Documentation addNewDocumentation() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                DocumentationDocument.Documentation target = null;
                target = (DocumentationDocument.Documentation)this.get_store().add_element_user(AnnotationImpl.DOCUMENTATION$2);
                return target;
            }
        }
        
        @Override
        public void removeDocumentation(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(AnnotationImpl.DOCUMENTATION$2, i);
            }
        }
        
        @Override
        public String getId() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)this.get_store().find_attribute_user(AnnotationImpl.ID$4);
                if (target == null) {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        @Override
        public XmlID xgetId() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                XmlID target = null;
                target = (XmlID)this.get_store().find_attribute_user(AnnotationImpl.ID$4);
                return target;
            }
        }
        
        @Override
        public boolean isSetId() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().find_attribute_user(AnnotationImpl.ID$4) != null;
            }
        }
        
        @Override
        public void setId(final String id) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)this.get_store().find_attribute_user(AnnotationImpl.ID$4);
                if (target == null) {
                    target = (SimpleValue)this.get_store().add_attribute_user(AnnotationImpl.ID$4);
                }
                target.setStringValue(id);
            }
        }
        
        @Override
        public void xsetId(final XmlID id) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                XmlID target = null;
                target = (XmlID)this.get_store().find_attribute_user(AnnotationImpl.ID$4);
                if (target == null) {
                    target = (XmlID)this.get_store().add_attribute_user(AnnotationImpl.ID$4);
                }
                target.set(id);
            }
        }
        
        @Override
        public void unsetId() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_attribute(AnnotationImpl.ID$4);
            }
        }
        
        static {
            APPINFO$0 = new QName("http://www.w3.org/2001/XMLSchema", "appinfo");
            DOCUMENTATION$2 = new QName("http://www.w3.org/2001/XMLSchema", "documentation");
            ID$4 = new QName("", "id");
        }
    }
}
