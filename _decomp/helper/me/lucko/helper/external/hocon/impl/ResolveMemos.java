// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon.impl;

final class ResolveMemos
{
    private final BadMap<MemoKey, AbstractConfigValue> memos;
    
    private ResolveMemos(final BadMap<MemoKey, AbstractConfigValue> memos) {
        this.memos = memos;
    }
    
    ResolveMemos() {
        this(new BadMap<MemoKey, AbstractConfigValue>());
    }
    
    AbstractConfigValue get(final MemoKey key) {
        return this.memos.get(key);
    }
    
    ResolveMemos put(final MemoKey key, final AbstractConfigValue value) {
        return new ResolveMemos(this.memos.copyingPut(key, value));
    }
}
