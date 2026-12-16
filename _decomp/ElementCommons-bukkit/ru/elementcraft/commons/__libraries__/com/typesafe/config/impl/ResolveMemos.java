// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.typesafe.config.impl;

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
