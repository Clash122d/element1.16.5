// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

public abstract class NPCFunction
{
    private final String name;
    
    public NPCFunction(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    protected abstract boolean allow(final NPC p0);
    
    protected abstract ResultType runFunction(final NPC p0, final FunctionContext p1);
    
    public void doRunFunction(final NPC npc, final FunctionContext functionContext) {
        if (!this.allow(npc)) {
            return;
        }
        final ResultType resultType = this.runFunction(npc, functionContext);
        if (resultType == ResultType.SUCCESS) {
            npc.getNpcPojo().getFunctions().put(this.getName(), !this.isTrue(npc));
        }
    }
    
    protected ResultType resolve(final NPC npc) {
        throw new IllegalStateException("resolve is not implemented.");
    }
    
    public boolean isTrue(final NPC npc) {
        return FunctionFactory.isTrue(npc, this);
    }
    
    public enum ResultType
    {
        SUCCESS, 
        FAIL;
    }
    
    public static class WithoutFunction extends NPCFunction
    {
        public WithoutFunction(final String name) {
            super(name);
        }
        
        @Override
        protected ResultType runFunction(final NPC npc, final FunctionContext functionContext) {
            return ResultType.SUCCESS;
        }
        
        @Override
        protected boolean allow(final NPC npc) {
            return true;
        }
        
        @Override
        protected ResultType resolve(final NPC npc) {
            return ResultType.SUCCESS;
        }
    }
    
    public static class WithoutFunctionSelfUpdate extends WithoutFunction
    {
        public WithoutFunctionSelfUpdate(final String name) {
            super(name);
        }
        
        @Override
        protected ResultType runFunction(final NPC npc, final FunctionContext functionContext) {
            npc.deleteViewers();
            return ResultType.SUCCESS;
        }
    }
}
