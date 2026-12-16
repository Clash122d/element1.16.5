// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import java.util.Set;

public class UnexpectedOneOfSubtypeException extends Exception
{
    public UnexpectedOneOfSubtypeException(final String subtypeValue, final Class<?> oneOfType, final Set<String> allowed) {
        super("Unexpected subtype " + subtypeValue + " in OneOf " + oneOfType.toString() + ". Allowed subtype values: " + allowed.toString());
    }
}
