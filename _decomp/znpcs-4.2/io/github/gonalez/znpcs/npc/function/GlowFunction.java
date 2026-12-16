// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.function;

import io.github.gonalez.znpcs.npc.FunctionFactory;
import java.lang.reflect.Constructor;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Method;
import io.github.gonalez.znpcs.npc.FunctionContext;
import io.github.gonalez.znpcs.npc.NPC;
import io.github.gonalez.znpcs.npc.NPCFunction;

public class GlowFunction extends NPCFunction
{
    public GlowFunction() {
        super("glow");
    }
    
    @Override
    protected ResultType runFunction(final NPC npc, final FunctionContext functionContext) {
        if (!(functionContext instanceof FunctionContext.ContextWithValue)) {
            throw new IllegalStateException("invalid context type, " + functionContext.getClass().getSimpleName() + ", expected ContextWithValue.");
        }
        final String glowColorName = ((FunctionContext.ContextWithValue)functionContext).getValue();
        try {
            final Object glowColor = CacheRegistry.ENUM_CHAT_FORMAT_FIND.load().invoke(null, (glowColorName == null || glowColorName.length() == 0) ? "WHITE" : glowColorName);
            if (glowColor == null) {
                return ResultType.FAIL;
            }
            npc.getNpcPojo().setGlowName(glowColorName);
            npc.setGlowColor(glowColor);
            CacheRegistry.SET_DATA_WATCHER_METHOD.load().invoke(CacheRegistry.GET_DATA_WATCHER_METHOD.load().invoke(npc.getNmsEntity(), new Object[0]), CacheRegistry.DATA_WATCHER_OBJECT_CONSTRUCTOR.load().newInstance(0, CacheRegistry.DATA_WATCHER_REGISTER_FIELD.load()), (byte)(FunctionFactory.isTrue(npc, this) ? 0 : 64));
            npc.getPackets().getProxyInstance().update(npc.getPackets());
            npc.deleteViewers();
            return ResultType.SUCCESS;
        }
        catch (final ReflectiveOperationException operationException) {
            return ResultType.FAIL;
        }
    }
    
    @Override
    protected boolean allow(final NPC npc) {
        return npc.getPackets().getProxyInstance().allowGlowColor();
    }
    
    public ResultType resolve(final NPC npc) {
        return this.runFunction(npc, new FunctionContext.ContextWithValue(npc, npc.getNpcPojo().getGlowName()));
    }
}
