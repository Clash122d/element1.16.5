// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output;

import javax.xml.stream.XMLStreamException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.Base64Data;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.marshaller.CharacterEscapeHandler;
import javax.xml.stream.XMLStreamWriter;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.marshaller.NoEscapeHandler;
import org.jvnet.staxex.XMLStreamWriterEx;

public final class StAXExStreamWriterOutput extends XMLStreamWriterOutput
{
    private final XMLStreamWriterEx out;
    
    public StAXExStreamWriterOutput(final XMLStreamWriterEx out) {
        super((XMLStreamWriter)out, NoEscapeHandler.theInstance);
        this.out = out;
    }
    
    @Override
    public void text(final Pcdata value, final boolean needsSeparatingWhitespace) throws XMLStreamException {
        if (needsSeparatingWhitespace) {
            this.out.writeCharacters(" ");
        }
        if (!(value instanceof Base64Data)) {
            this.out.writeCharacters(value.toString());
        }
        else {
            final Base64Data v = (Base64Data)value;
            this.out.writeBinary(v.getDataHandler());
        }
    }
}
