// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.service;

import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableUtils;
import kotlin.jvm.internal.Intrinsics;
import me.lucko.helper.terminable.TerminableConsumer;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.enderchest.data.PlayerStorage;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.ConnectionSource;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.enderchest.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import me.lucko.helper.terminable.module.TerminableModule;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010	\u001a\u00020
                                                   2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0006\u0010\u0013\u001a\u00020
                                                   J\u000e\u0010\u0013\u001a\u00020
                                                   2\u0006\u0010\u0014\u001a\u00020\u0012J\u0019\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0002\u0010\u0018J!\u0010\u0019\u001a\u00020
                                                   2\u0006\u0010\u0014\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/enderchest/service/StorageService;", "Lme/lucko/helper/terminable/module/TerminableModule;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/enderchest/configuration/Configuration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;)V", "setup", "", "consumer", "Lme/lucko/helper/terminable/TerminableConsumer;", "connection", "Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;", "dao", "Lru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/Dao;", "Lru/elementcraft/enderchest/data/PlayerStorage;", "", "clear", "username", "load", "", "Lorg/bukkit/inventory/ItemStack;", "(Ljava/lang/String;)[Lorg/bukkit/inventory/ItemStack;", "save", "items", "(Ljava/lang/String;[Lorg/bukkit/inventory/ItemStack;)V", "element-ender-chest" })
public final class StorageService implements TerminableModule
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ConnectionSource connection;
    @NotNull
    private final Dao<PlayerStorage, String> dao;
    
    @Inject
    public StorageService(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Plugin plugin) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "configurationProvider"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* plugin */
        //     7: ldc             "plugin"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   java/lang/Object.<init>:()V
        //    16: aload_0         /* this */
        //    17: aload_1         /* configurationProvider */
        //    18: putfield        ru/elementcraft/enderchest/service/StorageService.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    21: aload_0         /* this */
        //    22: aload_2         /* plugin */
        //    23: putfield        ru/elementcraft/enderchest/service/StorageService.plugin:Lorg/bukkit/plugin/Plugin;
        //    26: aload_0         /* this */
        //    27: getstatic       ru/elementcraft/commons/universal/database/DatabaseHelper.Companion:Lru/elementcraft/commons/universal/database/DatabaseHelper$Companion;
        //    30: aload_0         /* this */
        //    31: getfield        ru/elementcraft/enderchest/service/StorageService.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //    34: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //    39: checkcast       Lru/elementcraft/enderchest/configuration/Configuration;
        //    42: invokevirtual   ru/elementcraft/enderchest/configuration/Configuration.getMariadb:()Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;
        //    45: invokevirtual   ru/elementcraft/commons/universal/database/DatabaseHelper$Companion.mariadbConnectionSource:(Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;)Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;
        //    48: astore_3       
        //    49: aload_3        
        //    50: astore          4
        //    52: astore          6
        //    54: iconst_0       
        //    55: istore          $i$a$-apply-StorageService$connection$1
        //    57: aload           $this$connection_u24lambda_u240
        //    59: ldc             Lru/elementcraft/enderchest/data/PlayerStorage;.class
        //    61: invokestatic    ru/elementcraft/commons/__libraries__/com/j256/ormlite/table/TableUtils.createTableIfNotExists:(Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;Ljava/lang/Class;)I
        //    64: pop            
        //    65: nop            
        //    66: aload           6
        //    68: aload_3        
        //    69: putfield        ru/elementcraft/enderchest/service/StorageService.connection:Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;
        //    72: aload_0         /* this */
        //    73: aload_0         /* this */
        //    74: getfield        ru/elementcraft/enderchest/service/StorageService.connection:Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;
        //    77: ldc             Lru/elementcraft/enderchest/data/PlayerStorage;.class
        //    79: invokestatic    ru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/DaoManager.createDao:(Lru/elementcraft/commons/__libraries__/com/j256/ormlite/support/ConnectionSource;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/Dao;
        //    82: dup            
        //    83: ldc             "createDao(...)"
        //    85: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    88: putfield        ru/elementcraft/enderchest/service/StorageService.dao:Lru/elementcraft/commons/__libraries__/com/j256/ormlite/dao/Dao;
        //    91: return         
        //    Signature:
        //  (Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider<Lru/elementcraft/enderchest/configuration/Configuration;>;Lorg/bukkit/plugin/Plugin;)V
        //    MethodParameters:
        //  Name                   Flags  
        //  ---------------------  -----
        //  configurationProvider  
        //  plugin                 
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public void setup(@NotNull final TerminableConsumer consumer) {
        Intrinsics.checkNotNullParameter((Object)consumer, "consumer");
    }
    
    public final void clear() {
        TableUtils.clearTable(this.connection, (Class)PlayerStorage.class);
        TableUtils.createTableIfNotExists(this.connection, (Class)PlayerStorage.class);
    }
    
    public final void clear(@NotNull final String username) {
        Intrinsics.checkNotNullParameter((Object)username, "username");
        this.dao.deleteById((Object)username);
    }
    
    @NotNull
    public final ItemStack[] load(@NotNull final String username) {
        Intrinsics.checkNotNullParameter((Object)username, "username");
        final PlayerStorage playerStorage = (PlayerStorage)this.dao.queryForId((Object)username);
        if (playerStorage != null) {
            final String storage2 = playerStorage.getStorage();
            if (storage2 != null) {
                final String storage = storage2;
                final ItemStack[] array = NBT.itemStackArrayFromNBT((ReadableNBT)NBT.parseNBT(storage));
                ItemStack[] array2;
                if ((array2 = array) == null) {
                    array2 = new ItemStack[0];
                }
                return array2;
            }
        }
        return new ItemStack[0];
    }
    
    public final void save(@NotNull final String username, @NotNull final ItemStack[] items) {
        Intrinsics.checkNotNullParameter((Object)username, "username");
        Intrinsics.checkNotNullParameter((Object)items, "items");
        final String encodedString = NBT.itemStackArrayToNBT(items).toString();
        this.dao.createOrUpdate((Object)new PlayerStorage(username, encodedString));
    }
}
