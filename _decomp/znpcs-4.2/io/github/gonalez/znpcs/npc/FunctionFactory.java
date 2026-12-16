// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

import java.util.function.Function;
import io.github.gonalez.znpcs.npc.function.GlowFunction;
import java.util.stream.Collector;
import io.github.gonalez.znpcs.utility.GuavaCollectors;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableList;

public final class FunctionFactory
{
    public static ImmutableList<NPCFunction> WITHOUT_FUNCTION;
    public static ImmutableList<NPCFunction> WITH_FUNCTION;
    public static ImmutableList<NPCFunction> ALL;
    public static ImmutableMap<String, NPCFunction> BY_NAME;
    
    public static NPCFunction findFunctionForName(final String name) {
        return (NPCFunction)FunctionFactory.BY_NAME.get((Object)name);
    }
    
    public static ImmutableList<NPCFunction> findFunctionsForNpc(final NPC npc) {
        return (ImmutableList<NPCFunction>)FunctionFactory.ALL.stream().filter(function -> isTrue(npc, function)).collect((Collector<? super Object, ?, com.google.common.collect.ImmutableList<Object>>)GuavaCollectors.toImmutableList());
    }
    
    public static boolean isTrue(final NPC npc, final NPCFunction function) {
        return npc.getNpcPojo().getFunctions().getOrDefault(function.getName(), Boolean.FALSE);
    }
    
    public static boolean isTrue(final NPC npc, final String function) {
        return isTrue(npc, findFunctionForName(function));
    }
    
    static {
        FunctionFactory.WITHOUT_FUNCTION = (ImmutableList<NPCFunction>)ImmutableList.of((Object)new NPCFunction.WithoutFunction("look"), (Object)new NPCFunction.WithoutFunctionSelfUpdate("holo"), (Object)new NPCFunction.WithoutFunctionSelfUpdate("mirror"));
        FunctionFactory.WITH_FUNCTION = (ImmutableList<NPCFunction>)ImmutableList.of((Object)new GlowFunction());
        FunctionFactory.ALL = (ImmutableList<NPCFunction>)ImmutableList.builder().addAll((Iterable)FunctionFactory.WITHOUT_FUNCTION).addAll((Iterable)FunctionFactory.WITH_FUNCTION).build();
        FunctionFactory.BY_NAME = (ImmutableMap<String, NPCFunction>)FunctionFactory.ALL.stream().collect(GuavaCollectors.toImmutableMap((Function<? super Object, ?>)NPCFunction::getName, function -> function));
    }
}
