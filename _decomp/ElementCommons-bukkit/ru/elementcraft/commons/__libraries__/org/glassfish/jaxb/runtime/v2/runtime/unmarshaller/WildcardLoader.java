// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller;

import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.DomHandler;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.WildcardMode;

public final class WildcardLoader extends ProxyLoader
{
    private final DomLoader dom;
    private final WildcardMode mode;
    
    public WildcardLoader(final DomHandler dom, final WildcardMode mode) {
        this.dom = new DomLoader(dom);
        this.mode = mode;
    }
    
    @Override
    protected Loader selectLoader(final UnmarshallingContext.State state, final TagName tag) throws SAXException {
        final UnmarshallingContext context = state.getContext();
        if (this.mode.allowTypedObject) {
            final Loader l = context.selectRootLoader(state, tag);
            if (l != null) {
                return l;
            }
        }
        if (this.mode.allowDom) {
            return this.dom;
        }
        return Discarder.INSTANCE;
    }
}
