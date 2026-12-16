// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller;

import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBElement;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.TransducedAccessor;

public class ValuePropertyLoader extends Loader
{
    private final TransducedAccessor xacc;
    
    public ValuePropertyLoader(final TransducedAccessor xacc) {
        super(true);
        this.xacc = xacc;
    }
    
    @Override
    public void text(final UnmarshallingContext.State state, final CharSequence text) throws SAXException {
        try {
            this.xacc.parse(state.getTarget(), text);
        }
        catch (final AccessorException e) {
            Loader.handleGenericException(e, true);
        }
        catch (final RuntimeException e2) {
            if (state.getPrev() != null) {
                if (!(state.getPrev().getTarget() instanceof JAXBElement)) {
                    Loader.handleParseConversionException(state, e2);
                }
            }
            else {
                Loader.handleParseConversionException(state, e2);
            }
        }
    }
}
