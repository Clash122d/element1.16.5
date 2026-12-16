// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core;

import ru.elementcraft.commons.__libraries__.com.sun.istack.Nullable;
import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.jakarta.activation.MimeType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.AnnotationSource;

public interface PropertyInfo<T, C> extends AnnotationSource
{
    TypeInfo<T, C> parent();
    
    String getName();
    
    String displayName();
    
    boolean isCollection();
    
    Collection<? extends TypeInfo<T, C>> ref();
    
    PropertyKind kind();
    
    Adapter<T, C> getAdapter();
    
    ID id();
    
    MimeType getExpectedMimeType();
    
    boolean inlineBinaryData();
    
    @Nullable
    QName getSchemaType();
}
