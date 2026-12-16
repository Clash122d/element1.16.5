// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.gcj;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.objenesis.ObjenesisException;
import java.io.ObjectInputStream;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

public abstract class GCJInstantiatorBase<T> implements ObjectInstantiator<T>
{
    static Method newObjectMethod;
    static ObjectInputStream dummyStream;
    protected final Class<T> type;
    
    private static void initialize() {
        if (GCJInstantiatorBase.newObjectMethod == null) {
            try {
                (GCJInstantiatorBase.newObjectMethod = ObjectInputStream.class.getDeclaredMethod("newObject", Class.class, Class.class)).setAccessible(true);
                GCJInstantiatorBase.dummyStream = new DummyStream();
            }
            catch (final RuntimeException | NoSuchMethodException | IOException e) {
                throw new ObjenesisException(e);
            }
        }
    }
    
    public GCJInstantiatorBase(final Class<T> type) {
        this.type = type;
        initialize();
    }
    
    @Override
    public abstract T newInstance();
    
    static {
        GCJInstantiatorBase.newObjectMethod = null;
    }
    
    private static class DummyStream extends ObjectInputStream
    {
        public DummyStream() throws IOException {
        }
    }
}
