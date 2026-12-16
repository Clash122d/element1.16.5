// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib;

import org.by1337.blib.inventory.InventoryUtil;
import org.by1337.blib.unsafe.BLibUnsafe;
import org.by1337.blib.block.replacer.PooledBlockReplacer;
import org.by1337.blib.text.ComponentToANSI;
import org.by1337.blib.text.LegacyConvertor;
import org.by1337.blib.nbt.ParseCompoundTag;
import org.by1337.blib.command.BukkitCommandRegister;
import org.by1337.blib.inventory.FakeTitleFactory;
import org.by1337.blib.inventory.ItemStackSerialize;
import org.by1337.blib.chat.util.Message;
import org.by1337.blib.util.AsyncCatcher;
import org.by1337.blib.command.CommandUtil;
import org.by1337.blib.factory.PacketFactory;
import java.util.logging.Logger;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.factory.PacketEntityFactory;

public interface Api
{
    @NotNull
    PacketEntityFactory getPacketEntityFactory();
    
    @NotNull
    Logger getLogger();
    
    @NotNull
    PacketFactory getPacketFactory();
    
    @NotNull
    CommandUtil getCommandUtil();
    
    @NotNull
    AsyncCatcher getAsyncCatcher();
    
    @NotNull
    Message getMessage();
    
    @NotNull
    ItemStackSerialize getItemStackSerialize();
    
    @Deprecated
    @NotNull
    FakeTitleFactory getFakeTitleFactory();
    
    @NotNull
    BukkitCommandRegister getBukkitCommandRegister();
    
    @NotNull
    ParseCompoundTag getParseCompoundTag();
    
    @NotNull
    LegacyConvertor getLegacyConvertor();
    
    @NotNull
    ComponentToANSI getComponentToANSI();
    
    @NotNull
    PooledBlockReplacer getPooledBlockReplacer();
    
    @NotNull
    BLibUnsafe getUnsafe();
    
    @NotNull
    InventoryUtil getInventoryUtil();
}
