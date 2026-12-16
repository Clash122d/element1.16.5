// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RObjectRx;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObjectReactive;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RObject;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc.ClassUtils;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.REntity;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import java.io.Serializable;

public class RedissonReference implements Serializable
{
    private static final long serialVersionUID = -2378564460151709127L;
    private String type;
    private String keyName;
    private String codec;
    
    public RedissonReference() {
    }
    
    public RedissonReference(final Class<?> type, final String keyName) {
        this(type, keyName, null);
    }
    
    public RedissonReference(final Class<?> type, final String keyName, final Codec codec) {
        if (!ClassUtils.isAnnotationPresent(type, REntity.class) && !RObject.class.isAssignableFrom(type) && !RObjectReactive.class.isAssignableFrom(type) && !RObjectRx.class.isAssignableFrom(type)) {
            throw new IllegalArgumentException("Class reference has to be a type of either RObject/RLiveObject/RObjectReactive/RObjectRx");
        }
        if (RObjectReactive.class.isAssignableFrom(type)) {
            final String t = type.getName().replaceFirst("Reactive", "");
            if (!this.isAvailable(t)) {
                throw new IllegalArgumentException("There is no compatible type for " + type);
            }
            this.type = t;
        }
        else if (RObjectRx.class.isAssignableFrom(type)) {
            final String t = type.getName().replaceFirst("Rx", "");
            if (!this.isAvailable(t)) {
                throw new IllegalArgumentException("There is no compatible type for " + type);
            }
            this.type = t;
        }
        else {
            this.type = type.getName();
        }
        this.keyName = keyName;
        if (codec != null) {
            this.codec = codec.getClass().getName();
        }
    }
    
    public Class<?> getType() throws ClassNotFoundException {
        return Class.forName(this.type);
    }
    
    public Class<?> getRxJavaType() throws ClassNotFoundException {
        final String rxName = this.type + "Rx";
        if (this.isAvailable(rxName)) {
            return Class.forName(rxName);
        }
        throw new ClassNotFoundException("There is no RxJava compatible type for " + this.type);
    }
    
    public Class<?> getReactiveType() throws ClassNotFoundException {
        final String reactiveName = this.type + "Reactive";
        if (this.isAvailable(reactiveName)) {
            return Class.forName(reactiveName);
        }
        throw new ClassNotFoundException("There is no Reactive compatible type for " + this.type);
    }
    
    public String getTypeName() {
        return this.type;
    }
    
    public String getKeyName() {
        return this.keyName;
    }
    
    public void setKeyName(final String keyName) {
        this.keyName = keyName;
    }
    
    public String getCodec() {
        return this.codec;
    }
    
    public Class<? extends Codec> getCodecType() throws ClassNotFoundException {
        if (this.codec != null) {
            return (Class<? extends Codec>)Class.forName(this.codec);
        }
        return null;
    }
    
    private boolean isAvailable(final String type) {
        try {
            Class.forName(type);
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
}
