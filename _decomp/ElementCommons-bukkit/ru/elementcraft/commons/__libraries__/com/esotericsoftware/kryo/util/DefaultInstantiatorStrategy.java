// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.reflectasm.ConstructorAccess;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;
import ru.elementcraft.commons.__libraries__.org.objenesis.strategy.InstantiatorStrategy;

public class DefaultInstantiatorStrategy implements InstantiatorStrategy
{
    private InstantiatorStrategy fallbackStrategy;
    
    public DefaultInstantiatorStrategy() {
    }
    
    public DefaultInstantiatorStrategy(final InstantiatorStrategy fallbackStrategy) {
        this.fallbackStrategy = fallbackStrategy;
    }
    
    public void setFallbackInstantiatorStrategy(final InstantiatorStrategy fallbackStrategy) {
        this.fallbackStrategy = fallbackStrategy;
    }
    
    public InstantiatorStrategy getFallbackInstantiatorStrategy() {
        return this.fallbackStrategy;
    }
    
    @Override
    public ObjectInstantiator newInstantiatorOf(final Class type) {
        Label_0062: {
            if (Util.isAndroid) {
                break Label_0062;
            }
            final Class enclosingType = type.getEnclosingClass();
            final boolean isNonStaticMemberClass = enclosingType != null && type.isMemberClass() && !Modifier.isStatic(type.getModifiers());
            if (isNonStaticMemberClass) {
                break Label_0062;
            }
            try {
                final ConstructorAccess access = ConstructorAccess.get((Class<Object>)type);
                return new ObjectInstantiator() {
                    @Override
                    public Object newInstance() {
                        try {
                            return access.newInstance();
                        }
                        catch (final Exception ex) {
                            throw new KryoException("Error constructing instance of class: " + Util.className(type), ex);
                        }
                    }
                };
            }
            catch (final Exception ex2) {}
            try {
                Constructor ctor;
                try {
                    ctor = type.getConstructor((Class[])null);
                }
                catch (final Exception ex) {
                    ctor = type.getDeclaredConstructor((Class[])null);
                    ctor.setAccessible(true);
                }
                final Constructor constructor = ctor;
                return new ObjectInstantiator() {
                    @Override
                    public Object newInstance() {
                        try {
                            return constructor.newInstance(new Object[0]);
                        }
                        catch (final Exception ex) {
                            throw new KryoException("Error constructing instance of class: " + Util.className(type), ex);
                        }
                    }
                };
            }
            catch (final Exception ex3) {
                if (this.fallbackStrategy != null) {
                    return this.fallbackStrategy.newInstantiatorOf((Class<Object>)type);
                }
                if (type.isMemberClass() && !Modifier.isStatic(type.getModifiers())) {
                    throw new KryoException("Class cannot be created (non-static member class): " + Util.className(type));
                }
                final StringBuilder message = new StringBuilder("Class cannot be created (missing no-arg constructor): " + Util.className(type));
                if (type.getSimpleName().equals("")) {
                    message.append("\nNote: This is an anonymous class, which is not serializable by default in Kryo. Possible solutions:\n").append("1. Remove uses of anonymous classes, including double brace initialization, from the containing\n").append("class. This is the safest solution, as anonymous classes don't have predictable names for serialization.\n").append("2. Register a FieldSerializer for the containing class and call FieldSerializer\n").append("setIgnoreSyntheticFields(false) on it. This is not safe but may be sufficient temporarily.");
                }
                throw new KryoException(message.toString());
            }
        }
    }
}
