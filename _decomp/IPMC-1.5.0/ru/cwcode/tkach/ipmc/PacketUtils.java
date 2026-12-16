// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.ipmc;

import java.lang.reflect.InvocationTargetException;

public class PacketUtils
{
    public static String extractChannel(final Class<? extends Packet> packetClass) {
        try {
            return ((Packet)packetClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0])).channel();
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static <T> T create(final Class<T> type) {
        try {
            return type.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Throwable $ex) {
            throw $ex;
        }
    }
}
