// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.attachment.AttachmentMarshaller;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.attachment.AttachmentUnmarshaller;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.UnmarshallingContext;
import ru.elementcraft.commons.__libraries__.jakarta.activation.DataHandler;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;

public final class SwaRefAdapter extends XmlAdapter<String, DataHandler>
{
    @Override
    public DataHandler unmarshal(final String cid) {
        final AttachmentUnmarshaller au = UnmarshallingContext.getInstance().parent.getAttachmentUnmarshaller();
        return au.getAttachmentAsDataHandler(cid);
    }
    
    @Override
    public String marshal(final DataHandler data) {
        if (data == null) {
            return null;
        }
        final AttachmentMarshaller am = XMLSerializer.getInstance().attachmentMarshaller;
        return am.addSwaRefAttachment(data);
    }
}
