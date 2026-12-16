// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSettings;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.SettingsDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SettingsDocumentImpl extends XmlComplexContentImpl implements SettingsDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName SETTINGS$0;
    
    public SettingsDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTSettings getSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSettings target = null;
            target = (CTSettings)this.get_store().find_element_user(SettingsDocumentImpl.SETTINGS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSettings(final CTSettings settings) {
        this.generatedSetterHelperImpl(settings, SettingsDocumentImpl.SETTINGS$0, 0, (short)1);
    }
    
    @Override
    public CTSettings addNewSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSettings target = null;
            target = (CTSettings)this.get_store().add_element_user(SettingsDocumentImpl.SETTINGS$0);
            return target;
        }
    }
    
    static {
        SETTINGS$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "settings");
    }
}
