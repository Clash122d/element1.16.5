// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.PostLoad;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PostRemove;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PreRemove;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PostPersist;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PrePersist;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PostUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PreUpdate;
import java.lang.annotation.Annotation;

public enum CallbackType
{
    PRE_UPDATE((Class<? extends Annotation>)PreUpdate.class), 
    POST_UPDATE((Class<? extends Annotation>)PostUpdate.class), 
    PRE_PERSIST((Class<? extends Annotation>)PrePersist.class), 
    POST_PERSIST((Class<? extends Annotation>)PostPersist.class), 
    PRE_REMOVE((Class<? extends Annotation>)PreRemove.class), 
    POST_REMOVE((Class<? extends Annotation>)PostRemove.class), 
    POST_LOAD((Class<? extends Annotation>)PostLoad.class);
    
    private final Class<? extends Annotation> callbackAnnotation;
    
    private CallbackType(final Class<? extends Annotation> callbackAnnotation) {
        this.callbackAnnotation = callbackAnnotation;
    }
    
    public Class<? extends Annotation> getCallbackAnnotation() {
        return this.callbackAnnotation;
    }
}
