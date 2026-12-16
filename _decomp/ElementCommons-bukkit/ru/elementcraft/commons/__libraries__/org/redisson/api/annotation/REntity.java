// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.annotation;

import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Encoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.Decoder;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.BaseCodec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.DefaultNamingScheme;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver.NamingScheme;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface REntity {
    Class<? extends NamingScheme> namingScheme() default DefaultNamingScheme.class;
    
    Class<? extends Codec> codec() default DEFAULT.class;
    
    TransformationMode fieldTransformation() default TransformationMode.ANNOTATION_BASED;
    
    public enum TransformationMode
    {
        IMPLEMENTATION_BASED, 
        ANNOTATION_BASED;
    }
    
    public static final class DEFAULT extends BaseCodec
    {
        @Override
        public Decoder<Object> getValueDecoder() {
            return null;
        }
        
        @Override
        public Encoder getValueEncoder() {
            return null;
        }
    }
}
