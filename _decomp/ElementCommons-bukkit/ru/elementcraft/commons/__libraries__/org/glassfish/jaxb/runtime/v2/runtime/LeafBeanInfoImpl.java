// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEvent;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventLocator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.helpers.ValidationEventImpl;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.UnmarshallingContext;
import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.XsiTypeLoader;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.TextLoader;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeTypeInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeLeafInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.Loader;

final class LeafBeanInfoImpl<BeanT> extends JaxBeanInfo<BeanT>
{
    private final Loader loader;
    private final Loader loaderWithSubst;
    private final Transducer<BeanT> xducer;
    private final Name tagName;
    
    public LeafBeanInfoImpl(final JAXBContextImpl grammar, final RuntimeLeafInfo li) {
        super(grammar, li, li.getClazz(), li.getTypeNames(), li.isElement(), true, false);
        this.xducer = li.getTransducer();
        this.loader = new TextLoader(this.xducer);
        this.loaderWithSubst = new XsiTypeLoader(this);
        if (this.isElement()) {
            this.tagName = grammar.nameBuilder.createElementName(li.getElementName());
        }
        else {
            this.tagName = null;
        }
    }
    
    @Override
    public QName getTypeName(final BeanT instance) {
        final QName tn = this.xducer.getTypeName(instance);
        if (tn != null) {
            return tn;
        }
        return super.getTypeName(instance);
    }
    
    @Override
    public String getElementNamespaceURI(final BeanT t) {
        return this.tagName.nsUri;
    }
    
    @Override
    public String getElementLocalName(final BeanT t) {
        return this.tagName.localName;
    }
    
    @Override
    public BeanT createInstance(final UnmarshallingContext context) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean reset(final BeanT bean, final UnmarshallingContext context) {
        return false;
    }
    
    @Override
    public String getId(final BeanT bean, final XMLSerializer target) {
        return null;
    }
    
    @Override
    public void serializeBody(final BeanT bean, final XMLSerializer w) throws SAXException, IOException, XMLStreamException {
        try {
            this.xducer.writeText(w, bean, null);
        }
        catch (final AccessorException e) {
            w.reportError(null, e);
        }
    }
    
    @Override
    public void serializeAttributes(final BeanT bean, final XMLSerializer target) {
    }
    
    @Override
    public void serializeRoot(final BeanT bean, final XMLSerializer target) throws SAXException, IOException, XMLStreamException {
        if (this.tagName == null) {
            target.reportError(new ValidationEventImpl(1, Messages.UNABLE_TO_MARSHAL_NON_ELEMENT.format(bean.getClass().getName()), null, null));
        }
        else {
            target.startElement(this.tagName, bean);
            target.childAsSoleContent(bean, null);
            target.endElement();
        }
    }
    
    @Override
    public void serializeURIs(final BeanT bean, final XMLSerializer target) throws SAXException {
        if (this.xducer.useNamespace()) {
            try {
                this.xducer.declareNamespace(bean, target);
            }
            catch (final AccessorException e) {
                target.reportError(null, e);
            }
        }
    }
    
    @Override
    public Loader getLoader(final JAXBContextImpl context, final boolean typeSubstitutionCapable) {
        if (typeSubstitutionCapable) {
            return this.loaderWithSubst;
        }
        return this.loader;
    }
    
    @Override
    public Transducer<BeanT> getTransducer() {
        return this.xducer;
    }
}
