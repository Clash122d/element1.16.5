// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.core;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.RuntimeType;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc.ClassUtils;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.FieldValue;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.This;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.AllArguments;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bind.annotation.Origin;
import java.lang.reflect.Method;

public class FieldAccessorInterceptor
{
    @RuntimeType
    public static Object intercept(@Origin final Method method, @AllArguments final Object[] args, @This final Object me, @FieldValue("liveObjectLiveMap") final RMap<?, ?> map) throws Exception {
        if (args.length >= 1 && String.class.isAssignableFrom(args[0].getClass())) {
            final String name = ((String)args[0]).substring(0, 1).toUpperCase(Locale.ENGLISH) + ((String)args[0]).substring(1);
            if ("get".equals(method.getName()) && args.length == 1) {
                try {
                    return me.getClass().getMethod("get" + name, (Class<?>[])new Class[0]).invoke(me, new Object[0]);
                }
                catch (final NoSuchMethodException noSuchMethodException) {
                    throw new NoSuchFieldException((String)args[0]);
                }
            }
            if ("set".equals(method.getName()) && args.length == 2) {
                final Method m = ClassUtils.searchForMethod(me.getClass(), "set" + name, new Class[] { args[1].getClass() });
                if (m != null) {
                    return m.invoke(me, args[1]);
                }
                throw new NoSuchFieldException((String)args[0]);
            }
        }
        throw new NoSuchMethodException(method.getName() + " has wrong signature");
    }
}
