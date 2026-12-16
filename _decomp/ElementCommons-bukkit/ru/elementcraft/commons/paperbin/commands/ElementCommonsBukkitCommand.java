// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paperbin.commands;

import java.util.Collection;
import kotlin.Unit;
import ru.elementcraft.commons.__libraries__.okhttp3.ResponseBody;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.elementcraft.commons.__libraries__.litecommands.command.async.Async;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import ru.elementcraft.commons.__libraries__.okhttp3.MediaType;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import ru.elementcraft.commons.__libraries__.okhttp3.RequestBody;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import org.bukkit.command.CommandSender;
import kotlin.jvm.functions.Function0;
import ru.elementcraft.commons.paper.ExtensionsKt;
import org.bukkit.inventory.ItemStack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;

@Permission({ "ElementCommonsBukkit.command.elementcommonsbukkit" })
@Route(name = "elementcommonsbukkit")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u001a\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010	\u001a\u00020
                                                   H\u0007¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/commons/paperbin/commands/ElementCommonsBukkitCommand;", "", "<init>", "()V", "nbt plain save", "", "sender", "Lorg/bukkit/entity/Player;", "nbt plain load", "keyOrUrl", "", "paper-bin" })
@SourceDebugExtension({ """
                        SMAP
                        ElementCommonsBukkitCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ElementCommonsBukkitCommand.kt
                        ru/elementcraft/commons/paperbin/commands/ElementCommonsBukkitCommand
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,70:1
                        1#2:71
                        *E
                        """ })
public final class ElementCommonsBukkitCommand
{
    @Async
    @Execute(route = "nbt plain save")
    public final void nbt plain save(@NotNull final Player sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        final ItemStack itemStack = (ItemStack)ExtensionsKt.runSync((Function0<?>)ElementCommonsBukkitCommand::nbt_plain_save$lambda$1).join();
        if (itemStack == null) {
            final ElementCommonsBukkitCommand $this$nbt_plain_save_u24lambda_u242 = this;
            final int n = 0;
            AdventureExtensionsKt.sendChatMiniMessage((CommandSender)sender, "<red>\u0412\u043e\u0437\u044c\u043c\u0438\u0442\u0435 \u043f\u0440\u0435\u0434\u043c\u0435\u0442 \u0432 \u0440\u0443\u043a\u0443.");
            return;
        }
        final ItemStack item = itemStack;
        final Request it = new Request.Builder().url("https://api.pastes.dev/post").post(RequestBody.Companion.create$default(RequestBody.Companion, NBT.itemStackToNBT(item).toString(), null, 1, null)).addHeader("Content-Type", "text/json").addHeader("User-Agent", "okhttp/4.12.0").build();
        final int n2 = 0;
        final Response it2 = new OkHttpClient().newCall(it).execute();
        final int n3 = 0;
        final String key = it2.headers().get("Location");
        final String url = "https://pastes.dev/" + key;
        sender.sendMessage(ExtensionsKt.parseMiniMessage$default("<green>\u041f\u0440\u0435\u0434\u043c\u0435\u0442 \u043e\u0442\u043f\u0440\u0430\u0432\u043b\u0435\u043d <gray>(" + url + ")</gray>", new TagResolver[0], (MiniMessage)null, 2, (Object)null).clickEvent(ClickEvent.openUrl(url)));
    }
    
    @Async
    @Execute(route = "nbt plain load")
    public final void nbt plain load(@NotNull final Player sender, @Arg @NotNull final String keyOrUrl) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(keyOrUrl, "keyOrUrl");
        final String substring = keyOrUrl.substring(StringsKt__StringsKt.lastIndexOf$default(keyOrUrl, '/', 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        final String key = substring;
        final Request it = new Request.Builder().url("https://api.pastes.dev/" + key).get().addHeader("User-Agent", "okhttp/4.12.0").build();
        final int n = 0;
        final Response it2 = new OkHttpClient().newCall(it).execute();
        final int n2 = 0;
        final ResponseBody body = it2.body();
        Intrinsics.checkNotNull(body);
        final String it3 = body.string();
        final int n3 = 0;
        final ItemStack itemStackFromNBT = NBT.itemStackFromNBT(NBT.parseNBT(it3));
        Intrinsics.checkNotNull(itemStackFromNBT);
        final ItemStack item = itemStackFromNBT;
        ExtensionsKt.runSync((Function0<?>)ElementCommonsBukkitCommand::nbt_plain_load$lambda$8).join();
    }
    
    private static final ItemStack nbt_plain_save$lambda$1(final Player $sender) {
        final ItemStack it = $sender.getInventory().getItemInMainHand();
        final int n = 0;
        final ItemStack itemStack = ExtensionsKt.isValid(it) ? it : null;
        return (itemStack != null) ? itemStack.clone() : null;
    }
    
    private static final Unit nbt_plain_load$lambda$8(final Player $sender, final ItemStack $item) {
        ExtensionsKt.addOrDropItems($sender, CollectionsKt__CollectionsJVMKt.listOf($item));
        AdventureExtensionsKt.sendChatMiniMessage((CommandSender)$sender, "<green>\u041f\u0440\u0435\u0434\u043c\u0435\u0442 \u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d \u0438 \u0432\u044b\u0434\u0430\u043d.");
        return Unit.INSTANCE;
    }
}
