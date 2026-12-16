// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.internal.LazyServiceResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

@JavaServiceLoadable
public interface DialectSelector extends Service, LazyServiceResolver<Dialect>
{
}
