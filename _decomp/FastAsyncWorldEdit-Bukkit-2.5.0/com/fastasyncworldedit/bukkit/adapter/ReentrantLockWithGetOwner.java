// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockWithGetOwner extends ReentrantLock
{
    public Thread getOwner() {
        return super.getOwner();
    }
}
