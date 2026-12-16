// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.strategy;

import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.perc.PercInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.gcj.GCJInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.android.Android18Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.android.Android17Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.android.Android10Instantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.sun.UnsafeFactoryInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.sun.SunReflectionFactoryInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

public class StdInstantiatorStrategy extends BaseInstantiatorStrategy
{
    @Override
    public <T> ObjectInstantiator<T> newInstantiatorOf(final Class<T> type) {
        if (PlatformDescription.isThisJVM("Java HotSpot") || PlatformDescription.isThisJVM("OpenJDK")) {
            return new SunReflectionFactoryInstantiator<T>(type);
        }
        if (PlatformDescription.isThisJVM("Dalvik")) {
            if (PlatformDescription.isAndroidOpenJDK()) {
                return new UnsafeFactoryInstantiator<T>(type);
            }
            if (PlatformDescription.ANDROID_VERSION <= 10) {
                return new Android10Instantiator<T>(type);
            }
            if (PlatformDescription.ANDROID_VERSION <= 17) {
                return new Android17Instantiator<T>(type);
            }
            return new Android18Instantiator<T>(type);
        }
        else {
            if (PlatformDescription.isThisJVM("GNU libgcj")) {
                return new GCJInstantiator<T>(type);
            }
            if (PlatformDescription.isThisJVM("PERC")) {
                return new PercInstantiator<T>(type);
            }
            return new UnsafeFactoryInstantiator<T>(type);
        }
    }
}
