// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.parser;

import com.mojang.brigadier.arguments.ArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument.BrigadierMappingBuilder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import com.mojang.brigadier.arguments.StringArgumentType;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument.BrigadierMappingContributor;

@API(status = API.Status.INTERNAL)
public final class ComponentBrigadierContributor implements BrigadierMappingContributor
{
    @Override
    public <C, S> void contribute(final CommandManager<C> manager, final CloudBrigadierManager<C, S> brigadierManager) {
        brigadierManager.registerMapping((TypeToken<ArgumentParser>)new TypeToken<ComponentParser<C>>() {}, builder -> builder.cloudSuggestions().to(argument -> {
            switch (argument.stringMode()) {
                case QUOTED: {
                    return (ArgumentType<?>)(ArgumentType<?>)StringArgumentType.string();
                }
                case GREEDY:
                case GREEDY_FLAG_YIELDING: {
                    return (ArgumentType<?>)(ArgumentType<?>)StringArgumentType.greedyString();
                }
                default: {
                    return (ArgumentType<?>)(ArgumentType<?>)StringArgumentType.word();
                }
            }
        }));
    }
}
