// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.strategy;

import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.perc.PercSerializationInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.gcj.GCJSerializationInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.android.AndroidSerializationInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.basic.ObjectStreamClassInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.sun.SunReflectionFactorySerializationInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.io.NotSerializableException;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

public class SerializingInstantiatorStrategy extends BaseInstantiatorStrategy
{
    @Override
    public <T> ObjectInstantiator<T> newInstantiatorOf(final Class<T> type) {
        if (!Serializable.class.isAssignableFrom(type)) {
            throw new ObjenesisException(new NotSerializableException(type + " not serializable"));
        }
        if (PlatformDescription.JVM_NAME.startsWith("Java HotSpot") || PlatformDescription.isThisJVM("OpenJDK")) {
            return new SunReflectionFactorySerializationInstantiator<T>(type);
        }
        if (PlatformDescription.JVM_NAME.startsWith("Dalvik")) {
            if (PlatformDescription.isAndroidOpenJDK()) {
                return new ObjectStreamClassInstantiator<T>(type);
            }
            return new AndroidSerializationInstantiator<T>(type);
        }
        else {
            if (PlatformDescription.JVM_NAME.startsWith("GNU libgcj")) {
                return new GCJSerializationInstantiator<T>(type);
            }
            if (PlatformDescription.JVM_NAME.startsWith("PERC")) {
                return new PercSerializationInstantiator<T>(type);
            }
            return new SunReflectionFactorySerializationInstantiator<T>(type);
        }
    }
}
