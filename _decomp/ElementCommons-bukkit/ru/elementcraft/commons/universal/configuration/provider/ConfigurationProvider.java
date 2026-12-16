// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.configuration.provider;

import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001e
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\r\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&J#\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000	2\u0006\u0010
                                                   \u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJ\b\u0010\u0007\u001a\u00020\u0006H&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\f\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "T", "", "get", "()Ljava/lang/Object;", "reload", "", "save", "clazz", "Ljava/lang/Class;", "data", "(Ljava/lang/Class;Ljava/lang/Object;)V", "universal" })
public interface ConfigurationProvider<T>
{
    T get();
    
    void reload();
    
    void save(@NotNull final Class<T> clazz, final T data);
    
    void save();
}
