// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;

public final class TargetType
{
    public static final TypeDescription DESCRIPTION;
    
    @SuppressFBWarnings(value = { "NP_NULL_ON_SOME_PATH_FROM_RETURN_VALUE" }, justification = "Assuming component type for array type.")
    public static TypeDescription resolve(final TypeDescription typeDescription, final TypeDescription targetType) {
        int arity;
        TypeDescription componentType;
        for (arity = 0, componentType = typeDescription; componentType.isArray(); componentType = componentType.getComponentType(), ++arity) {}
        return componentType.represents(TargetType.class) ? TypeDescription.ArrayProjection.of(targetType, arity) : typeDescription;
    }
    
    private TargetType() {
        throw new UnsupportedOperationException("This class only serves as a marker type and should not be instantiated");
    }
    
    static {
        DESCRIPTION = TypeDescription.ForLoadedType.of(TargetType.class);
    }
}
