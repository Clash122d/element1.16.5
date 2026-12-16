// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.picture.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.picture.CTPicture;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.picture.PicDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class PicDocumentImpl extends XmlComplexContentImpl implements PicDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName PIC$0;
    
    public PicDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPicture getPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().find_element_user(PicDocumentImpl.PIC$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPic(final CTPicture pic) {
        this.generatedSetterHelperImpl(pic, PicDocumentImpl.PIC$0, 0, (short)1);
    }
    
    @Override
    public CTPicture addNewPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().add_element_user(PicDocumentImpl.PIC$0);
            return target;
        }
    }
    
    static {
        PIC$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/picture", "pic");
    }
}
