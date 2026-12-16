// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller;

import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.Transducer;

public class TextLoader extends Loader
{
    private final Transducer xducer;
    
    public TextLoader(final Transducer xducer) {
        super(true);
        this.xducer = xducer;
    }
    
    @Override
    public void text(final UnmarshallingContext.State state, final CharSequence text) throws SAXException {
        try {
            state.setTarget(this.xducer.parse(text));
        }
        catch (final AccessorException e) {
            Loader.handleGenericException(e, true);
        }
        catch (final RuntimeException e2) {
            Loader.handleParseConversionException(state, e2);
        }
    }
}
