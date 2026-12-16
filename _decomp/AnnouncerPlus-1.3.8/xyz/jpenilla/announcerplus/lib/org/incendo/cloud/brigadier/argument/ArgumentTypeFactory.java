// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument;

import com.mojang.brigadier.arguments.ArgumentType;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE, since = "2.0.0")
public interface ArgumentTypeFactory<T>
{
    ArgumentType<T> create();
}
