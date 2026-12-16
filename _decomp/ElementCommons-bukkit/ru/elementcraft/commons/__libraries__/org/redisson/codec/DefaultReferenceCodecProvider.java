// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RObjectField;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc.ClassUtils;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.REntity;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.util.concurrent.ConcurrentMap;

public class DefaultReferenceCodecProvider implements ReferenceCodecProvider
{
    private final ConcurrentMap<Class<? extends Codec>, Codec> codecCache;
    
    public DefaultReferenceCodecProvider() {
        this.codecCache = new ConcurrentHashMap<Class<? extends Codec>, Codec>();
    }
    
    @Override
    public <T extends Codec> T getCodec(final Class<T> codecClass) {
        Codec codec = this.codecCache.get(codecClass);
        if (codec == null) {
            try {
                codec = codecClass.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                this.codecCache.putIfAbsent(codecClass, codec);
            }
            catch (final Exception ex) {
                throw new RuntimeException(ex);
            }
        }
        return (T)codec;
    }
    
    @Override
    public <T extends Codec> T getCodec(final REntity anno, final Class<?> cls, final Config config) {
        if (!ClassUtils.isAnnotationPresent(cls, anno.annotationType())) {
            throw new IllegalArgumentException("Annotation REntity does not present on type [" + cls.getCanonicalName() + "]");
        }
        Class<?> codecClass;
        if (anno.codec() == REntity.DEFAULT.class) {
            codecClass = config.getCodec().getClass();
        }
        else {
            codecClass = anno.codec();
        }
        return this.getCodec(codecClass);
    }
    
    @Override
    public <T extends Codec, K extends RObject> T getCodec(final RObjectField anno, final Class<?> cls, final Class<K> rObjectClass, final String fieldName, final Config config) {
        if (!ClassUtils.isAnnotationPresent(cls, anno.annotationType())) {
            throw new IllegalArgumentException("Annotation RObjectField does not present on field " + fieldName + " of type [" + cls.getCanonicalName() + "]");
        }
        if (rObjectClass.isInterface()) {
            throw new IllegalArgumentException("Cannot lookup an interface class of RObject [" + rObjectClass.getCanonicalName() + "]. Concrete class only.");
        }
        Class<?> codecClass;
        if (anno.codec() == RObjectField.DEFAULT.class) {
            codecClass = config.getCodec().getClass();
        }
        else {
            codecClass = anno.codec();
        }
        return this.getCodec(codecClass);
    }
    
    @Override
    public <T extends Codec> void registerCodec(final Class<T> cls, final T codec) {
        if (!cls.isInstance(codec)) {
            throw new IllegalArgumentException("codec is not an instance of the class [" + cls.getCanonicalName() + "]");
        }
        this.codecCache.putIfAbsent(cls, codec);
    }
}
