// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEvent;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventLocator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.helpers.ValidationEventImpl;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import org.xml.sax.SAXException;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.WhiteSpaceProcessor;
import ru.elementcraft.commons.__libraries__.com.sun.istack.FinalArrayList;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.UnmarshallingContext;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeTypeInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.Loader;

final class ValueListBeanInfoImpl extends JaxBeanInfo
{
    private final Class itemType;
    private final Transducer xducer;
    private final Loader loader;
    
    public ValueListBeanInfoImpl(final JAXBContextImpl owner, final Class arrayType) throws JAXBException {
        super(owner, null, arrayType, false, true, false);
        this.loader = new Loader(true) {
            @Override
            public void text(final UnmarshallingContext.State state, final CharSequence text) throws SAXException {
                final List<Object> r = new FinalArrayList<Object>();
                int idx = 0;
                final int len = text.length();
                while (true) {
                    int p;
                    for (p = idx; p < len && !WhiteSpaceProcessor.isWhiteSpace(text.charAt(p)); ++p) {}
                    final CharSequence token = text.subSequence(idx, p);
                    if (!token.equals("")) {
                        try {
                            r.add(ValueListBeanInfoImpl.this.xducer.parse(token));
                        }
                        catch (final AccessorException e) {
                            Loader.handleGenericException(e, true);
                            continue;
                        }
                    }
                    if (p == len) {
                        break;
                    }
                    while (p < len && WhiteSpaceProcessor.isWhiteSpace(text.charAt(p))) {
                        ++p;
                    }
                    if (p == len) {
                        break;
                    }
                    idx = p;
                }
                state.setTarget(ValueListBeanInfoImpl.this.toArray(r));
            }
        };
        this.itemType = this.jaxbType.getComponentType();
        this.xducer = owner.getBeanInfo(arrayType.getComponentType(), true).getTransducer();
        assert this.xducer != null;
    }
    
    private Object toArray(final List list) {
        final int len = list.size();
        final Object array = Array.newInstance(this.itemType, len);
        for (int i = 0; i < len; ++i) {
            Array.set(array, i, list.get(i));
        }
        return array;
    }
    
    @Override
    public void serializeBody(final Object array, final XMLSerializer target) throws SAXException, IOException, XMLStreamException {
        for (int len = Array.getLength(array), i = 0; i < len; ++i) {
            final Object item = Array.get(array, i);
            try {
                this.xducer.writeText(target, item, "arrayItem");
            }
            catch (final AccessorException e) {
                target.reportError("arrayItem", e);
            }
        }
    }
    
    @Override
    public void serializeURIs(final Object array, final XMLSerializer target) throws SAXException {
        if (this.xducer.useNamespace()) {
            for (int len = Array.getLength(array), i = 0; i < len; ++i) {
                final Object item = Array.get(array, i);
                try {
                    this.xducer.declareNamespace(item, target);
                }
                catch (final AccessorException e) {
                    target.reportError("arrayItem", e);
                }
            }
        }
    }
    
    @Override
    public String getElementNamespaceURI(final Object array) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public String getElementLocalName(final Object array) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Object createInstance(final UnmarshallingContext context) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean reset(final Object array, final UnmarshallingContext context) {
        return false;
    }
    
    @Override
    public String getId(final Object array, final XMLSerializer target) {
        return null;
    }
    
    @Override
    public void serializeAttributes(final Object array, final XMLSerializer target) {
    }
    
    @Override
    public void serializeRoot(final Object array, final XMLSerializer target) throws SAXException {
        target.reportError(new ValidationEventImpl(1, Messages.UNABLE_TO_MARSHAL_NON_ELEMENT.format(array.getClass().getName()), null, null));
    }
    
    @Override
    public Transducer getTransducer() {
        return null;
    }
    
    @Override
    public Loader getLoader(final JAXBContextImpl context, final boolean typeSubstitutionCapable) {
        return this.loader;
    }
}
