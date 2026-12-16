// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.property;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.Adapter;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimePropertyInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.JAXBContextImpl;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Lister;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;

abstract class ArrayProperty<BeanT, ListT, ItemT> extends PropertyImpl<BeanT>
{
    protected final Accessor<BeanT, ListT> acc;
    protected final Lister<BeanT, ListT, ItemT, Object> lister;
    
    protected ArrayProperty(final JAXBContextImpl context, final RuntimePropertyInfo prop) {
        super(context, prop);
        assert prop.isCollection();
        this.lister = Lister.create(Utils.REFLECTION_NAVIGATOR.erasure(prop.getRawType()), prop.id(), (Adapter<Type, Class>)prop.getAdapter());
        assert this.lister != null;
        this.acc = prop.getAccessor().optimize(context);
        assert this.acc != null;
    }
    
    @Override
    public void reset(final BeanT o) throws AccessorException {
        this.lister.reset(o, this.acc);
    }
    
    @Override
    public final String getIdValue(final BeanT bean) {
        return null;
    }
}
