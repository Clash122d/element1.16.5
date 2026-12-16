// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.setting;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface Configurable<S extends Setting>
{
    default <E extends Enum<E> & Setting> Configurable<E> enumConfigurable(final Class<E> enumClass) {
        return new EnumConfigurable<E>(enumClass);
    }
    
    Configurable<S> set(final S setting, final boolean value);
    
    boolean get(final S setting);
}
