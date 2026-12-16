// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.shared;

import ru.elementcraft.commons.__libraries__.panda_std.Result;

public final class EnumUtil
{
    private EnumUtil() {
    }
    
    public static Result<Enum<?>, Exception> parse(final Class<?> type, final String argument) {
        return (Result<Enum<?>, Exception>)Result.supplyThrowing(Exception.class, () -> Enum.valueOf((Class<Enum>)type, argument));
    }
}
