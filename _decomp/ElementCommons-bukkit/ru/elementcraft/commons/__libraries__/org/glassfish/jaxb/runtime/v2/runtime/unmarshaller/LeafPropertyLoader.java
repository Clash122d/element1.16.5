// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller;

import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.TransducedAccessor;

public class LeafPropertyLoader extends Loader
{
    private final TransducedAccessor xacc;
    
    public LeafPropertyLoader(final TransducedAccessor xacc) {
        super(true);
        this.xacc = xacc;
    }
    
    @Override
    public void text(final UnmarshallingContext.State state, final CharSequence text) throws SAXException {
        try {
            this.xacc.parse(state.getPrev().getTarget(), text);
        }
        catch (final AccessorException e) {
            Loader.handleGenericException(e, true);
        }
        catch (final RuntimeException e2) {
            Loader.handleParseConversionException(state, e2);
        }
    }
}
