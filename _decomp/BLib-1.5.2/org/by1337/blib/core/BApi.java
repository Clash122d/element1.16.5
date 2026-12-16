// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core;

import org.by1337.blib.core.command.BCommandUtil;
import org.by1337.blib.core.factory.AbstractPacketFactory;
import org.by1337.blib.inventory.FakeTitle;
import org.by1337.blib.core.unsafe.BLibUnsafeImpl;
import org.by1337.blib.unsafe.BLibUnsafe;
import org.by1337.blib.text.ComponentToANSI;
import org.by1337.blib.core.nbt.ParseCompoundTagManager;
import org.by1337.blib.nbt.ParseCompoundTag;
import java.util.logging.Logger;
import org.by1337.blib.factory.PacketEntityFactory;
import org.by1337.blib.translation.Translation;
import org.by1337.blib.core.factory.BlockReplacerFactory;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.io.File;
import org.by1337.blib.core.text.LegacyConvertorImpl;
import org.by1337.blib.core.factory.BBukkitCommandRegisterFactory;
import java.util.Objects;
import org.by1337.blib.nms.V1_21_4.inventory.InventoryUtilV1_21_4;
import org.by1337.blib.nms.V1_21_3.inventory.InventoryUtilV1_21_3;
import org.by1337.blib.nms.V1_21.inventory.InventoryUtilV1_21_1;
import org.by1337.blib.nms.V1_21.inventory.InventoryUtilV1_21;
import org.by1337.blib.nms.V1_20_6.inventory.InventoryUtilV1_20_6;
import org.by1337.blib.nms.v1_20_4.inventory.InventoryUtilV1_20_4;
import org.by1337.blib.nms.v1_20_2.inventory.InventoryUtilV1_20_2;
import org.by1337.blib.nms.v1_20_1.inventory.InventoryUtilV1_20_1;
import org.by1337.blib.nms.v1_19_4.inventory.InventoryUtilV1_19_4;
import org.by1337.blib.nms.v1_18_2.inventory.InventoryUtilV1_18_2;
import org.by1337.blib.nms.v1_17_1.inventory.InventoryUtilV1_17_1;
import org.by1337.blib.nms.v1_16_5.inventory.InventoryUtilV1_16_5;
import org.by1337.blib.util.Version;
import org.by1337.blib.core.inventory.ItemStackSerializeFactory;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.block.replacer.PooledBlockReplacer;
import org.by1337.blib.core.text.ComponentToANSIImpl;
import org.by1337.blib.text.LegacyConvertor;
import org.by1337.blib.command.BukkitCommandRegister;
import org.by1337.blib.inventory.FakeTitleFactory;
import org.by1337.blib.inventory.InventoryUtil;
import org.by1337.blib.inventory.ItemStackSerialize;
import org.by1337.blib.util.AsyncCatcher;
import org.by1337.blib.chat.util.Message;
import org.by1337.blib.command.CommandUtil;
import org.by1337.blib.factory.PacketFactory;
import org.by1337.blib.core.factory.BPacketEntityFactory;
import org.by1337.blib.Api;

public class BApi implements Api
{
    private static final BPacketEntityFactory entityFactory;
    private static final PacketFactory packetFactory;
    private static final CommandUtil commandUtil;
    private final Message message;
    private final AsyncCatcher asyncCatcher;
    private final ItemStackSerialize itemStackSerialize;
    private final InventoryUtil inventoryUtil;
    @Deprecated
    private final FakeTitleFactory fakeTitleFactory;
    private final BukkitCommandRegister register;
    private final LegacyConvertor legacyConvertor;
    private final ComponentToANSIImpl componentToANSI;
    private final PooledBlockReplacer pooledBlockReplacer;
    
    public BApi() {
        this.asyncCatcher = new AsyncCatcher() {
            @Override
            public void catchOp(@NotNull final String identifier) {
                super.catchOp(identifier);
            }
        };
        this.itemStackSerialize = ItemStackSerializeFactory.create();
        this.inventoryUtil = switch (Version.VERSION) {
            case V1_16_5 -> new InventoryUtilV1_16_5();
            case V1_17_1 -> new InventoryUtilV1_17_1();
            case V1_18_2 -> new InventoryUtilV1_18_2();
            case V1_19_4 -> new InventoryUtilV1_19_4();
            case V1_20_1 -> new InventoryUtilV1_20_1();
            case V1_20_2 -> new InventoryUtilV1_20_2();
            case V1_20_4,  V1_20_3 -> new InventoryUtilV1_20_4();
            case V1_20_5,  V1_20_6 -> new InventoryUtilV1_20_6();
            case V1_21 -> new InventoryUtilV1_21();
            case V1_21_1 -> new InventoryUtilV1_21_1();
            case V1_21_3 -> new InventoryUtilV1_21_3();
            case V1_21_4 -> new InventoryUtilV1_21_4();
            default -> throw new IllegalStateException("Unsupported version: " + String.valueOf(Version.VERSION));
        };
        this.fakeTitleFactory = (() -> {
            final InventoryUtil inventoryUtil2 = this.inventoryUtil;
            Objects.requireNonNull(inventoryUtil2);
            return inventoryUtil2::sendFakeTitle;
        });
        this.register = new BBukkitCommandRegisterFactory().create();
        this.legacyConvertor = new LegacyConvertorImpl();
        this.componentToANSI = new ComponentToANSIImpl();
        final File file = new File(BLib.getInstance().getDataFolder(), "translation.json");
        if (!file.exists()) {
            BLib.getInstance().saveResource("translation.json", false);
        }
        try (final FileReader reader = new FileReader(file, StandardCharsets.UTF_8)) {
            this.message = new Message(BLib.getInstance().getLogger(), reader);
            final Translation translation = this.message.getTranslation();
            try (final InputStreamReader in = new InputStreamReader(BLib.getInstance().getResource("translation.json"), StandardCharsets.UTF_8)) {
                translation.saveDefaults(in);
            }
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        this.pooledBlockReplacer = new PooledBlockReplacer(BLib.getInstance(), 15L, BlockReplacerFactory.create(), this.message);
    }
    
    @NotNull
    @Override
    public PacketEntityFactory getPacketEntityFactory() {
        return BApi.entityFactory;
    }
    
    @NotNull
    @Override
    public Logger getLogger() {
        return BLib.getInstance().getLogger();
    }
    
    @Deprecated
    @NotNull
    @Override
    public PacketFactory getPacketFactory() {
        return BApi.packetFactory;
    }
    
    @NotNull
    @Override
    public CommandUtil getCommandUtil() {
        return BApi.commandUtil;
    }
    
    @NotNull
    @Override
    public AsyncCatcher getAsyncCatcher() {
        return this.asyncCatcher;
    }
    
    @NotNull
    @Override
    public Message getMessage() {
        return this.message;
    }
    
    @NotNull
    @Override
    public ItemStackSerialize getItemStackSerialize() {
        return this.itemStackSerialize;
    }
    
    @NotNull
    @Override
    public FakeTitleFactory getFakeTitleFactory() {
        return this.fakeTitleFactory;
    }
    
    @NotNull
    @Override
    public BukkitCommandRegister getBukkitCommandRegister() {
        return this.register;
    }
    
    @NotNull
    @Override
    public ParseCompoundTag getParseCompoundTag() {
        return ParseCompoundTagManager.get();
    }
    
    @NotNull
    @Override
    public LegacyConvertor getLegacyConvertor() {
        return this.legacyConvertor;
    }
    
    @NotNull
    @Override
    public ComponentToANSI getComponentToANSI() {
        return this.componentToANSI;
    }
    
    @NotNull
    @Override
    public PooledBlockReplacer getPooledBlockReplacer() {
        return this.pooledBlockReplacer;
    }
    
    @NotNull
    @Override
    public BLibUnsafe getUnsafe() {
        return BLibUnsafeImpl.INSTANCE;
    }
    
    @NotNull
    @Override
    public InventoryUtil getInventoryUtil() {
        return this.inventoryUtil;
    }
    
    static {
        entityFactory = new BPacketEntityFactory();
        packetFactory = AbstractPacketFactory.create();
        commandUtil = new BCommandUtil();
    }
}
