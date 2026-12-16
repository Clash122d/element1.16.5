// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command.commands;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentBuilder;
import xyz.jpenilla.announcerplus.textanimation.AnimationHolder;
import xyz.jpenilla.announcerplus.util.FunctionsKt;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.extra.kotlin.StyleDSLKt;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.Style;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.ClickEvent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEventSource;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextDecoration;
import xyz.jpenilla.announcerplus.util.Constants;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.command.argument.MessageConfigParserKt;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandExecutionHandler;
import xyz.jpenilla.announcerplus.command.argument.ArgumentsKt;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.CommandDescription;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.MutableCommandBuilder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.NamedTextColor;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.extra.kotlin.ComponentDSLKt;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.config.message.Message;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.feature.pagination.Pagination;
import xyz.jpenilla.announcerplus.config.message.MessageConfig;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.command.Commands;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.command.BaseCommand;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\u0016\u0010\n\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\tH\u0002J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\tH\u0002J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\tH\u0002J&\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\tH\u0002J&\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\tH\u0002J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J,\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0014H\u0002J\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010!\u001a\u00020\u00152\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0002¨\u0006\"" }, d2 = { "Lxyz/jpenilla/announcerplus/command/commands/MessageConfigCommands;", "Lxyz/jpenilla/announcerplus/command/BaseCommand;", "<init>", "()V", "register", "", "executeInfo", "ctx", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext;", "Lxyz/jpenilla/announcerplus/command/Commander;", "executeMessages", "messagesPagination", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/feature/pagination/Pagination;", "Lxyz/jpenilla/announcerplus/config/message/Message;", "sender", "color", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;", "config", "Lxyz/jpenilla/announcerplus/config/message/MessageConfig;", "messageComponents", "", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;", "message", "chatMessages", "actionBar", "bossBar", "title", "toast", "sounds", "commands", "header", "", "sectionName", "colonSpace", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nMessageConfigCommands.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageConfigCommands.kt\nxyz/jpenilla/announcerplus/command/commands/MessageConfigCommands\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,401:1\n1863#2,2:402\n1863#2,2:404\n1557#2:406\n1628#2,3:407\n1557#2:410\n1628#2,3:411\n*S KotlinDebug\n*F\n+ 1 MessageConfigCommands.kt\nxyz/jpenilla/announcerplus/command/commands/MessageConfigCommands\n*L\n112#1:402,2\n119#1:404,2\n208#1:406\n208#1:407,3\n381#1:410\n381#1:411,3\n*E\n" })
public final class MessageConfigCommands extends BaseCommand
{
    @Override
    public void register() {
        Commands.registerSubcommand$default(this.getCommands(), "messageconfig", false, MessageConfigCommands::register$lambda$2, 2, null);
    }
    
    private final void executeInfo(final CommandContext<Commander> ctx) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "config"
        //     3: invokevirtual   xyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext.get:(Ljava/lang/String;)Ljava/lang/Object;
        //     6: dup            
        //     7: ldc             "get(...)"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: checkcast       Lxyz/jpenilla/announcerplus/config/message/MessageConfig;
        //    15: astore_2        /* config */
        //    16: invokestatic    xyz/jpenilla/announcerplus/util/FunctionsKt.randomColor:()Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;
        //    19: astore_3        /* color */
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/List;
        //    30: astore          out
        //    32: aload           out
        //    34: checkcast       Ljava/util/Collection;
        //    37: aload_0         /* this */
        //    38: aload_3         /* color */
        //    39: aload_2         /* config */
        //    40: invokedynamic   BootstrapMethod #1, invoke:(Lxyz/jpenilla/announcerplus/command/commands/MessageConfigCommands;Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;Lxyz/jpenilla/announcerplus/config/message/MessageConfig;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    45: invokestatic    xyz/jpenilla/announcerplus/lib/net/kyori/adventure/extra/kotlin/ComponentDSLKt.text:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent;
        //    48: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    53: pop            
        //    54: aload           out
        //    56: checkcast       Ljava/util/Collection;
        //    59: aload_0         /* this */
        //    60: aload_2         /* config */
        //    61: invokedynamic   BootstrapMethod #2, invoke:(Lxyz/jpenilla/announcerplus/command/commands/MessageConfigCommands;Lxyz/jpenilla/announcerplus/config/message/MessageConfig;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/net/kyori/adventure/extra/kotlin/ComponentDSLKt.text:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent;
        //    69: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    74: pop            
        //    75: aload           out
        //    77: checkcast       Ljava/util/Collection;
        //    80: aload_0         /* this */
        //    81: aload_2         /* config */
        //    82: invokedynamic   BootstrapMethod #3, invoke:(Lxyz/jpenilla/announcerplus/command/commands/MessageConfigCommands;Lxyz/jpenilla/announcerplus/config/message/MessageConfig;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    87: invokestatic    xyz/jpenilla/announcerplus/lib/net/kyori/adventure/extra/kotlin/ComponentDSLKt.text:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent;
        //    90: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    95: pop            
        //    96: aload           out
        //    98: checkcast       Ljava/lang/Iterable;
        //   101: astore          5
        //   103: aload_1         /* ctx */
        //   104: invokevirtual   xyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext.sender:()Ljava/lang/Object;
        //   107: checkcast       Lxyz/jpenilla/announcerplus/command/Commander;
        //   110: astore          6
        //   112: iconst_0       
        //   113: istore          $i$f$forEach
        //   115: aload           $this$forEach$iv
        //   117: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   122: astore          8
        //   124: aload           8
        //   126: invokeinterface java/util/Iterator.hasNext:()Z
        //   131: ifeq            166
        //   134: aload           8
        //   136: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   141: astore          element$iv
        //   143: aload           element$iv
        //   145: checkcast       Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //   148: astore          p0
        //   150: iconst_0       
        //   151: istore          $i$a$-forEach-MessageConfigCommands$executeInfo$4
        //   153: aload           6
        //   155: aload           p0
        //   157: invokeinterface xyz/jpenilla/announcerplus/command/Commander.sendMessage:(Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;)V
        //   162: nop            
        //   163: goto            124
        //   166: nop            
        //   167: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext<Lxyz/jpenilla/announcerplus/command/Commander;>;)V
        //    StackMapTable: 00 02 FF 00 7C 00 09 07 00 02 07 00 94 07 00 A2 07 00 DD 07 00 AD 07 00 D2 07 00 D7 01 07 00 DF 00 00 29
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void executeMessages(final CommandContext<Commander> ctx) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "config"
        //     3: invokevirtual   xyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext.get:(Ljava/lang/String;)Ljava/lang/Object;
        //     6: dup            
        //     7: ldc             "get(...)"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: checkcast       Lxyz/jpenilla/announcerplus/config/message/MessageConfig;
        //    15: astore_2        /* config */
        //    16: aload_0         /* this */
        //    17: aload_1         /* ctx */
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext.sender:()Ljava/lang/Object;
        //    21: dup            
        //    22: ldc             "sender(...)"
        //    24: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    27: checkcast       Lxyz/jpenilla/announcerplus/command/Commander;
        //    30: invokestatic    xyz/jpenilla/announcerplus/util/FunctionsKt.randomColor:()Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;
        //    33: aload_2         /* config */
        //    34: invokespecial   xyz/jpenilla/announcerplus/command/commands/MessageConfigCommands.messagesPagination:(Lxyz/jpenilla/announcerplus/command/Commander;Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;Lxyz/jpenilla/announcerplus/config/message/MessageConfig;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/feature/pagination/Pagination;
        //    37: aload_2         /* config */
        //    38: invokevirtual   xyz/jpenilla/announcerplus/config/message/MessageConfig.getMessages:()Ljava/util/ArrayList;
        //    41: checkcast       Ljava/util/Collection;
        //    44: aload_1         /* ctx */
        //    45: ldc_w           "message_number"
        //    48: iconst_1       
        //    49: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    52: invokevirtual   xyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext.getOrDefault:(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;
        //    55: dup            
        //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    59: checkcast       Ljava/lang/Number;
        //    62: invokevirtual   java/lang/Number.intValue:()I
        //    65: invokeinterface xyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/feature/pagination/Pagination.render:(Ljava/util/Collection;I)Ljava/util/List;
        //    70: astore_3       
        //    71: aload_3        
        //    72: ldc_w           "render(...)"
        //    75: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    78: aload_3        
        //    79: checkcast       Ljava/lang/Iterable;
        //    82: astore_3       
        //    83: aload_1         /* ctx */
        //    84: invokevirtual   xyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext.sender:()Ljava/lang/Object;
        //    87: checkcast       Lxyz/jpenilla/announcerplus/command/Commander;
        //    90: astore          4
        //    92: iconst_0       
        //    93: istore          $i$f$forEach
        //    95: aload_3         /* $this$forEach$iv */
        //    96: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   101: astore          6
        //   103: aload           6
        //   105: invokeinterface java/util/Iterator.hasNext:()Z
        //   110: ifeq            145
        //   113: aload           6
        //   115: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   120: astore          element$iv
        //   122: aload           element$iv
        //   124: checkcast       Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //   127: astore          p0
        //   129: iconst_0       
        //   130: istore          $i$a$-forEach-MessageConfigCommands$executeMessages$1
        //   132: aload           4
        //   134: aload           p0
        //   136: invokeinterface xyz/jpenilla/announcerplus/command/Commander.sendMessage:(Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;)V
        //   141: nop            
        //   142: goto            103
        //   145: nop            
        //   146: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext<Lxyz/jpenilla/announcerplus/command/Commander;>;)V
        //    StackMapTable: 00 02 FF 00 67 00 07 07 00 02 07 00 94 07 00 A2 07 00 D2 07 00 D7 01 07 00 DF 00 00 29
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Pagination<Message> messagesPagination(final Commander sender, final TextColor color, final MessageConfig config) {
        final Pagination<Object> build = (Pagination<Object>)Pagination.builder().resultsPerPage(1).width(53).line(MessageConfigCommands::messagesPagination$lambda$10).nextButton(MessageConfigCommands::messagesPagination$lambda$12).previousButton(MessageConfigCommands::messagesPagination$lambda$14).renderer((Pagination.Renderer)new MessageConfigCommands$messagesPagination.MessageConfigCommands$messagesPagination$4()).build(ComponentDSLKt.text(MessageConfigCommands::messagesPagination$lambda$16), MessageConfigCommands::messagesPagination$lambda$17, MessageConfigCommands::messagesPagination$lambda$18);
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return (Pagination<Message>)build;
    }
    
    private final List<Component> messageComponents(final Message message, final Commander sender, final TextColor color) {
        final List out = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)out, (Iterable<?>)this.chatMessages(message, color, sender));
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)out, (Iterable<?>)this.actionBar(message, color, sender));
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)out, (Iterable<?>)this.bossBar(message, color, sender));
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)out, (Iterable<?>)this.title(message, color, sender));
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)out, (Iterable<?>)this.toast(message, color, sender));
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)out, (Iterable<?>)this.sounds(message, color));
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)out, (Iterable<?>)this.commands(color, "Commands", message.getCommands()));
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)out, (Iterable<?>)this.commands(color, "Run for each player commands", message.getPerPlayerCommands()));
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)out, (Iterable<?>)this.commands(color, "Run as each player commands", message.getAsPlayerCommands()));
        if (out.isEmpty()) {
            out.add(Component.text("Empty message."));
        }
        return out;
    }
    
    private final List<Component> chatMessages(final Message message, final TextColor color, final Commander sender) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/config/message/Message.getMessageText:()Ljava/util/ArrayList;
        //     4: invokevirtual   java/util/ArrayList.size:()I
        //     7: ifgt            14
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    13: areturn        
        //    14: new             Ljava/util/ArrayList;
        //    17: dup            
        //    18: invokespecial   java/util/ArrayList.<init>:()V
        //    21: checkcast       Ljava/util/List;
        //    24: astore          out
        //    26: aload           out
        //    28: checkcast       Ljava/util/Collection;
        //    31: aload_0         /* this */
        //    32: ldc_w           "Chat messages"
        //    35: aload_2         /* color */
        //    36: invokespecial   xyz/jpenilla/announcerplus/command/commands/MessageConfigCommands.header:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //    39: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    44: pop            
        //    45: aload           out
        //    47: checkcast       Ljava/util/Collection;
        //    50: astore          5
        //    52: aload_1         /* message */
        //    53: invokevirtual   xyz/jpenilla/announcerplus/config/message/Message.getMessageText:()Ljava/util/ArrayList;
        //    56: checkcast       Ljava/lang/Iterable;
        //    59: astore          $this$map$iv
        //    61: iconst_0       
        //    62: istore          $i$f$map
        //    64: aload           $this$map$iv
        //    66: astore          8
        //    68: new             Ljava/util/ArrayList;
        //    71: dup            
        //    72: aload           $this$map$iv
        //    74: bipush          10
        //    76: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    79: invokespecial   java/util/ArrayList.<init>:(I)V
        //    82: checkcast       Ljava/util/Collection;
        //    85: astore          destination$iv$iv
        //    87: iconst_0       
        //    88: istore          $i$f$mapTo
        //    90: aload           $this$mapTo$iv$iv
        //    92: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    97: astore          11
        //    99: aload           11
        //   101: invokeinterface java/util/Iterator.hasNext:()Z
        //   106: ifeq            157
        //   109: aload           11
        //   111: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   116: astore          item$iv$iv
        //   118: aload           destination$iv$iv
        //   120: aload           item$iv$iv
        //   122: checkcast       Ljava/lang/String;
        //   125: astore          13
        //   127: astore          15
        //   129: iconst_0       
        //   130: istore          $i$a$-map-MessageConfigCommands$chatMessages$1
        //   132: aload_0         /* this */
        //   133: aload_3         /* sender */
        //   134: aload           line
        //   136: invokedynamic   BootstrapMethod #10, invoke:(Lxyz/jpenilla/announcerplus/command/commands/MessageConfigCommands;Lxyz/jpenilla/announcerplus/command/Commander;Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   141: invokestatic    xyz/jpenilla/announcerplus/lib/net/kyori/adventure/extra/kotlin/ComponentDSLKt.text:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent;
        //   144: nop            
        //   145: aload           15
        //   147: swap           
        //   148: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   153: pop            
        //   154: goto            99
        //   157: aload           destination$iv$iv
        //   159: checkcast       Ljava/util/List;
        //   162: nop            
        //   163: checkcast       Ljava/lang/Iterable;
        //   166: astore          6
        //   168: aload           5
        //   170: aload           6
        //   172: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   175: pop            
        //   176: aload           out
        //   178: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/config/message/Message;Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;Lxyz/jpenilla/announcerplus/command/Commander;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;>;
        //    StackMapTable: 00 03 0E FF 00 54 00 0C 07 00 02 07 01 8D 07 00 DD 07 00 D7 07 00 AD 07 00 AF 07 00 D2 01 07 00 D2 07 00 AF 01 07 00 DF 00 00 39
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final List<Component> actionBar(final Message message, final TextColor color, final Commander sender) {
        if (!message.getActionBar().isEnabled()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final List out = new ArrayList();
        out.add(this.header("Action bar", color));
        out.add(ComponentDSLKt.text(MessageConfigCommands::actionBar$lambda$21));
        out.add(ComponentDSLKt.text(MessageConfigCommands::actionBar$lambda$22));
        out.add(ComponentDSLKt.text(MessageConfigCommands::actionBar$lambda$23));
        return out;
    }
    
    private final List<Component> bossBar(final Message message, final TextColor color, final Commander sender) {
        if (!message.getBossBar().isEnabled()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final List out = new ArrayList();
        out.add(this.header("Boss bar", color));
        out.add(ComponentDSLKt.text(MessageConfigCommands::bossBar$lambda$24));
        out.add(ComponentDSLKt.text(MessageConfigCommands::bossBar$lambda$25));
        out.add(ComponentDSLKt.text(MessageConfigCommands::bossBar$lambda$26));
        out.add(ComponentDSLKt.text(MessageConfigCommands::bossBar$lambda$27));
        out.add(ComponentDSLKt.text(MessageConfigCommands::bossBar$lambda$28));
        return out;
    }
    
    private final List<Component> title(final Message message, final TextColor color, final Commander sender) {
        if (!message.getTitle().isEnabled()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final List out = new ArrayList();
        out.add(this.header("Title", color));
        out.add(ComponentDSLKt.text(MessageConfigCommands::title$lambda$29));
        out.add(ComponentDSLKt.text(MessageConfigCommands::title$lambda$30));
        out.add(ComponentDSLKt.text(MessageConfigCommands::title$lambda$31));
        out.add(ComponentDSLKt.text(MessageConfigCommands::title$lambda$32));
        out.add(ComponentDSLKt.text(MessageConfigCommands::title$lambda$33));
        return out;
    }
    
    private final List<Component> toast(final Message message, final TextColor color, final Commander sender) {
        if (!message.getToast().isEnabled()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final List out = new ArrayList();
        out.add(this.header("Toast", color));
        out.add(ComponentDSLKt.text(MessageConfigCommands::toast$lambda$34));
        out.add(ComponentDSLKt.text(MessageConfigCommands::toast$lambda$35));
        out.add(ComponentDSLKt.text(MessageConfigCommands::toast$lambda$36));
        out.add(ComponentDSLKt.text(MessageConfigCommands::toast$lambda$37));
        out.add(ComponentDSLKt.text(MessageConfigCommands::toast$lambda$38));
        out.add(ComponentDSLKt.text(MessageConfigCommands::toast$lambda$39));
        return out;
    }
    
    private final List<Component> sounds(final Message message, final TextColor color) {
        if (message.getSounds().isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        final List out = new ArrayList();
        out.add(this.header("Sounds", color));
        out.add(ComponentDSLKt.text(MessageConfigCommands::sounds$lambda$40));
        out.add(ComponentDSLKt.text(MessageConfigCommands::sounds$lambda$41));
        final Iterator<Sound> iterator = message.getSounds().iterator();
        Intrinsics.checkNotNullExpressionValue(iterator, "iterator(...)");
        final Iterator<Sound> iterator2 = iterator;
        while (iterator2.hasNext()) {
            final Sound next = iterator2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            final Sound sound = next;
            out.add(((ComponentBuilder<Object, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("    - ", color))).append(Component.text("key"))).append(colonSpace$default(this, null, 1, null))).append(Component.text(sound.name().toString()))).build());
            out.add(((ComponentBuilder<Object, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("      source"))).append(colonSpace$default(this, null, 1, null))).append(Component.text(sound.source().name()))).build());
            out.add(((ComponentBuilder<Object, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("      volume"))).append(colonSpace$default(this, null, 1, null))).append(Component.text(sound.volume()))).build());
            out.add(((ComponentBuilder<Object, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("      pitch"))).append(colonSpace$default(this, null, 1, null))).append(Component.text(sound.pitch()))).build());
            out.add(((ComponentBuilder<Object, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)Component.text()).append(Component.text("      seed"))).append(colonSpace$default(this, null, 1, null))).append(Component.text(sound.seed().isPresent() ? String.valueOf(sound.seed().getAsLong()) : "random"))).build());
        }
        return out;
    }
    
    private final List<Component> commands(final TextColor color, final String header, final List<String> commands) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface java/util/List.isEmpty:()Z
        //     6: ifeq            13
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    12: areturn        
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: invokespecial   java/util/ArrayList.<init>:()V
        //    20: checkcast       Ljava/util/List;
        //    23: astore          out
        //    25: aload           out
        //    27: checkcast       Ljava/util/Collection;
        //    30: aload_0         /* this */
        //    31: aload_2         /* header */
        //    32: aload_1         /* color */
        //    33: invokespecial   xyz/jpenilla/announcerplus/command/commands/MessageConfigCommands.header:(Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //    36: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    41: pop            
        //    42: aload           out
        //    44: checkcast       Ljava/util/Collection;
        //    47: astore          5
        //    49: aload_3         /* commands */
        //    50: checkcast       Ljava/lang/Iterable;
        //    53: astore          $this$map$iv
        //    55: iconst_0       
        //    56: istore          $i$f$map
        //    58: aload           $this$map$iv
        //    60: astore          8
        //    62: new             Ljava/util/ArrayList;
        //    65: dup            
        //    66: aload           $this$map$iv
        //    68: bipush          10
        //    70: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    73: invokespecial   java/util/ArrayList.<init>:(I)V
        //    76: checkcast       Ljava/util/Collection;
        //    79: astore          destination$iv$iv
        //    81: iconst_0       
        //    82: istore          $i$f$mapTo
        //    84: aload           $this$mapTo$iv$iv
        //    86: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    91: astore          11
        //    93: aload           11
        //    95: invokeinterface java/util/Iterator.hasNext:()Z
        //   100: ifeq            149
        //   103: aload           11
        //   105: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   110: astore          item$iv$iv
        //   112: aload           destination$iv$iv
        //   114: aload           item$iv$iv
        //   116: checkcast       Ljava/lang/String;
        //   119: astore          13
        //   121: astore          15
        //   123: iconst_0       
        //   124: istore          $i$a$-map-MessageConfigCommands$commands$1
        //   126: aload           command
        //   128: invokedynamic   BootstrapMethod #32, invoke:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   133: invokestatic    xyz/jpenilla/announcerplus/lib/net/kyori/adventure/extra/kotlin/ComponentDSLKt.text:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent;
        //   136: nop            
        //   137: aload           15
        //   139: swap           
        //   140: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   145: pop            
        //   146: goto            93
        //   149: aload           destination$iv$iv
        //   151: checkcast       Ljava/util/List;
        //   154: nop            
        //   155: checkcast       Ljava/lang/Iterable;
        //   158: astore          6
        //   160: aload           5
        //   162: aload           6
        //   164: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   167: pop            
        //   168: aload           out
        //   170: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;Ljava/lang/String;Ljava/util/List<Ljava/lang/String;>;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;>;
        //    StackMapTable: 00 03 0D FF 00 4F 00 0C 07 00 02 07 00 DD 07 01 BD 07 00 AD 07 00 AD 07 00 AF 07 00 D2 01 07 00 D2 07 00 AF 01 07 00 DF 00 00 37
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final Component header(final String sectionName, final TextColor color) {
        return ComponentDSLKt.text(MessageConfigCommands::header$lambda$44);
    }
    
    private final Component colonSpace(final TextColor color) {
        final TextComponent text = Component.text(": ", color);
        Intrinsics.checkNotNullExpressionValue(text, "text(...)");
        return text;
    }
    
    static /* synthetic */ Component colonSpace$default(final MessageConfigCommands messageConfigCommands, TextColor color, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            color = NamedTextColor.GRAY;
        }
        return messageConfigCommands.colonSpace(color);
    }
    
    private static final Unit register$lambda$2$lambda$1$lambda$0(final CommandComponent.Builder $this$optional) {
        Intrinsics.checkNotNullParameter($this$optional, "$this$optional");
        $this$optional.description(Description.description("Index of the message to show (1-indexed)"));
        return Unit.INSTANCE;
    }
    
    private static final Unit register$lambda$2$lambda$1(final MessageConfigCommands this$0, final MutableCommandBuilder $this$registerCopy) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerCopy, "$this$registerCopy");
        CommandDescription.commandDescription("Shows the messages in a message config.");
        MutableCommandBuilder.literal$default($this$registerCopy, "messages", null, new String[0], 2, null);
        $this$registerCopy.optional("message_number", ArgumentsKt.positiveInteger(), MessageConfigCommands::register$lambda$2$lambda$1$lambda$0);
        $this$registerCopy.handler(this$0::executeMessages);
        return Unit.INSTANCE;
    }
    
    private static final Unit register$lambda$2(final MessageConfigCommands this$0, final MutableCommandBuilder $this$registerSubcommand) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerSubcommand, "$this$registerSubcommand");
        $this$registerSubcommand.setPermission("announcerplus.command.messageconfig");
        final CommandDescription commandDescription = CommandDescription.commandDescription("Shows information about a message config.");
        Intrinsics.checkNotNullExpressionValue(commandDescription, "commandDescription(...)");
        $this$registerSubcommand.commandDescription(commandDescription);
        MutableCommandBuilder.required$default($this$registerSubcommand, "config", MessageConfigParserKt.messageConfigParser(), null, 4, null);
        $this$registerSubcommand.handler(this$0::executeInfo);
        $this$registerSubcommand.registerCopy(MessageConfigCommands::register$lambda$2$lambda$1);
        return Unit.INSTANCE;
    }
    
    private static final Unit executeInfo$lambda$3(final MessageConfigCommands this$0, final TextColor $color, final MessageConfig $config, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($color, "$color");
        Intrinsics.checkNotNullParameter($config, "$config");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.append(Constants.INSTANCE.getCHAT_PREFIX());
        $this$text.append(this$0.header("Message config", $color));
        $this$text.append(Component.text($config.getName()));
        return Unit.INSTANCE;
    }
    
    private static final Unit executeInfo$lambda$5$lambda$4(final MessageConfig $config, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter($config, "$config");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        final String permissionText = "announcerplus.messages." + $config.getName();
        $this$text.content(permissionText);
        $this$text.decorate(TextDecoration.ITALIC);
        $this$text.hoverEvent((HoverEventSource<?>)Component.text("Click to copy permission", NamedTextColor.WHITE));
        $this$text.clickEvent(ClickEvent.copyToClipboard(permissionText));
        return Unit.INSTANCE;
    }
    
    private static final Unit executeInfo$lambda$5(final MessageConfigCommands this$0, final MessageConfig $config, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($config, "$config");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        final String sectionName = "  Permission";
        final NamedTextColor white = NamedTextColor.WHITE;
        Intrinsics.checkNotNullExpressionValue(white, "WHITE");
        $this$text.append(this$0.header(sectionName, white));
        $this$text.append(ComponentDSLKt.text(MessageConfigCommands::executeInfo$lambda$5$lambda$4));
        return Unit.INSTANCE;
    }
    
    private static final Unit executeInfo$lambda$7$lambda$6(final MessageConfig $config, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter($config, "$config");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content(String.valueOf($config.getMessages().size()));
        $this$text.decorate(TextDecoration.ITALIC);
        $this$text.hoverEvent((HoverEventSource<?>)Component.text("Click to list messages", NamedTextColor.WHITE));
        $this$text.clickEvent(ClickEvent.runCommand("/announcerplus messageconfig " + $config.getName() + " messages"));
        return Unit.INSTANCE;
    }
    
    private static final Unit executeInfo$lambda$7(final MessageConfigCommands this$0, final MessageConfig $config, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($config, "$config");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        final String sectionName = "  Message count";
        final NamedTextColor white = NamedTextColor.WHITE;
        Intrinsics.checkNotNullExpressionValue(white, "WHITE");
        $this$text.append(this$0.header(sectionName, white));
        $this$text.append(ComponentDSLKt.text(MessageConfigCommands::executeInfo$lambda$7$lambda$6));
        return Unit.INSTANCE;
    }
    
    private static final Unit messagesPagination$lambda$10$lambda$9(final TextColor $color, final Style.Builder $this$style) {
        Intrinsics.checkNotNullParameter($color, "$color");
        Intrinsics.checkNotNullParameter($this$style, "$this$style");
        $this$style.color($color);
        $this$style.decorate(TextDecoration.STRIKETHROUGH);
        return Unit.INSTANCE;
    }
    
    private static final void messagesPagination$lambda$10(final TextColor $color, final Pagination.Builder.CharacterAndStyle characterAndStyle) {
        Intrinsics.checkNotNullParameter($color, "$color");
        characterAndStyle.character('-');
        characterAndStyle.style(StyleDSLKt.style(MessageConfigCommands::messagesPagination$lambda$10$lambda$9));
    }
    
    private static final Unit messagesPagination$lambda$12$lambda$11(final TextColor $color, final Style.Builder $this$style) {
        Intrinsics.checkNotNullParameter($color, "$color");
        Intrinsics.checkNotNullParameter($this$style, "$this$style");
        $this$style.decorate(TextDecoration.BOLD);
        $this$style.color($color);
        $this$style.hoverEvent((HoverEventSource<?>)Component.text("Next Page", NamedTextColor.GREEN));
        return Unit.INSTANCE;
    }
    
    private static final void messagesPagination$lambda$12(final TextColor $color, final Pagination.Builder.CharacterAndStyle characterAndStyle) {
        Intrinsics.checkNotNullParameter($color, "$color");
        characterAndStyle.style(StyleDSLKt.style(MessageConfigCommands::messagesPagination$lambda$12$lambda$11));
    }
    
    private static final Unit messagesPagination$lambda$14$lambda$13(final TextColor $color, final Style.Builder $this$style) {
        Intrinsics.checkNotNullParameter($color, "$color");
        Intrinsics.checkNotNullParameter($this$style, "$this$style");
        $this$style.decorate(TextDecoration.BOLD);
        $this$style.color($color);
        $this$style.hoverEvent((HoverEventSource<?>)Component.text("Previous Page", NamedTextColor.GOLD));
        return Unit.INSTANCE;
    }
    
    private static final void messagesPagination$lambda$14(final TextColor $color, final Pagination.Builder.CharacterAndStyle characterAndStyle) {
        Intrinsics.checkNotNullParameter($color, "$color");
        characterAndStyle.style(StyleDSLKt.style(MessageConfigCommands::messagesPagination$lambda$14$lambda$13));
    }
    
    private static final Unit messagesPagination$lambda$16$lambda$15(final MessageConfig $config, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter($config, "$config");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content($config.getName() + " config messages");
        $this$text.clickEvent(ClickEvent.runCommand("/announcerplus messageconfig " + $config.getName()));
        $this$text.hoverEvent((HoverEventSource<?>)Component.text("Click for info about this message config", NamedTextColor.WHITE));
        return Unit.INSTANCE;
    }
    
    private static final Unit messagesPagination$lambda$16(final MessageConfig $config, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter($config, "$config");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.append(Constants.INSTANCE.getCHAT_PREFIX());
        $this$text.append(ComponentDSLKt.text(MessageConfigCommands::messagesPagination$lambda$16$lambda$15));
        return Unit.INSTANCE;
    }
    
    private static final Collection messagesPagination$lambda$17(final MessageConfigCommands this$0, final Commander $sender, final TextColor $color, final Message value, final int n) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($sender, "$sender");
        Intrinsics.checkNotNullParameter($color, "$color");
        Intrinsics.checkNotNull(value);
        return this$0.messageComponents(value, $sender, $color);
    }
    
    private static final String messagesPagination$lambda$18(final MessageConfig $config, final int it) {
        Intrinsics.checkNotNullParameter($config, "$config");
        return "/announcerplus messageconfig " + $config.getName() + " messages " + it;
    }
    
    private static final Unit chatMessages$lambda$20$lambda$19(final MessageConfigCommands this$0, final Commander $sender, final String $line, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($sender, "$sender");
        Intrinsics.checkNotNullParameter($line, "$line");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.append(Component.text("  - ", NamedTextColor.GRAY));
        $this$text.append(Component.text('\"', NamedTextColor.WHITE));
        $this$text.append(FunctionsKt.miniMessage(this$0.getConfigManager().parse($sender, $line)));
        $this$text.append(Component.text('\"', NamedTextColor.WHITE));
        return Unit.INSTANCE;
    }
    
    private static final Unit actionBar$lambda$21(final MessageConfigCommands this$0, final Commander $sender, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($sender, "$sender");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Text content");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(FunctionsKt.miniMessage(AnimationHolder.parseCurrent$default(AnimationHolder.Companion.create($sender, $message.getActionBar().getText()), null, 1, null)));
        return Unit.INSTANCE;
    }
    
    private static final Unit actionBar$lambda$22(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Duration");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getActionBar().getDurationSeconds() + " seconds"));
        return Unit.INSTANCE;
    }
    
    private static final Unit actionBar$lambda$23(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Fade out enabled");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getActionBar().getEnableFadeOut()));
        return Unit.INSTANCE;
    }
    
    private static final Unit bossBar$lambda$24(final MessageConfigCommands this$0, final Commander $sender, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($sender, "$sender");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Text content");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(FunctionsKt.miniMessage(AnimationHolder.parseCurrent$default(AnimationHolder.Companion.create($sender, $message.getBossBar().getText()), null, 1, null)));
        return Unit.INSTANCE;
    }
    
    private static final Unit bossBar$lambda$25(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Duration");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getBossBar().getDurationSeconds() + " seconds"));
        return Unit.INSTANCE;
    }
    
    private static final Unit bossBar$lambda$26(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Color");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getBossBar().getColor()));
        return Unit.INSTANCE;
    }
    
    private static final Unit bossBar$lambda$27(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Overlay");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getBossBar().getOverlay().name()));
        return Unit.INSTANCE;
    }
    
    private static final Unit bossBar$lambda$28(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Fill mode");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getBossBar().getFillMode().name()));
        return Unit.INSTANCE;
    }
    
    private static final Unit title$lambda$29(final MessageConfigCommands this$0, final Commander $sender, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($sender, "$sender");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Title text");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(FunctionsKt.miniMessage(AnimationHolder.parseCurrent$default(AnimationHolder.Companion.create($sender, $message.getTitle().getTitle()), null, 1, null)));
        return Unit.INSTANCE;
    }
    
    private static final Unit title$lambda$30(final MessageConfigCommands this$0, final Commander $sender, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($sender, "$sender");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Subtitle text");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(FunctionsKt.miniMessage(AnimationHolder.parseCurrent$default(AnimationHolder.Companion.create($sender, $message.getTitle().getSubtitle()), null, 1, null)));
        return Unit.INSTANCE;
    }
    
    private static final Unit title$lambda$31(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Fade in duration");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getTitle().getFadeInSeconds() + " seconds"));
        return Unit.INSTANCE;
    }
    
    private static final Unit title$lambda$32(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Stay duration");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getTitle().getDurationSeconds() + " seconds"));
        return Unit.INSTANCE;
    }
    
    private static final Unit title$lambda$33(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Fade out duration");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getTitle().getFadeOutSeconds() + " seconds"));
        return Unit.INSTANCE;
    }
    
    private static final Unit toast$lambda$34(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Icon material");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getToast().getIcon().name()));
        return Unit.INSTANCE;
    }
    
    private static final Unit toast$lambda$35(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Icon enchanted");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getToast().getIconEnchanted()));
        return Unit.INSTANCE;
    }
    
    private static final Unit toast$lambda$36(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Icon custom model data");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getToast().getIconCustomModelData()));
        return Unit.INSTANCE;
    }
    
    private static final Unit toast$lambda$37(final MessageConfigCommands this$0, final Commander $sender, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($sender, "$sender");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Header text");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(FunctionsKt.miniMessage(this$0.getConfigManager().parse($sender, $message.getToast().getHeader())));
        return Unit.INSTANCE;
    }
    
    private static final Unit toast$lambda$38(final MessageConfigCommands this$0, final Commander $sender, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($sender, "$sender");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Footer text");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(FunctionsKt.miniMessage(this$0.getConfigManager().parse($sender, $message.getToast().getFooter())));
        return Unit.INSTANCE;
    }
    
    private static final Unit toast$lambda$39(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Frame type");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getToast().getFrame().name()));
        return Unit.INSTANCE;
    }
    
    private static final Unit sounds$lambda$40(final MessageConfigCommands this$0, final Message $message, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($message, "$message");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  Randomized");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        $this$text.append(Component.text($message.getSoundsRandomized()));
        return Unit.INSTANCE;
    }
    
    private static final Unit sounds$lambda$41(final MessageConfigCommands this$0, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  List");
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        return Unit.INSTANCE;
    }
    
    private static final Unit commands$lambda$43$lambda$42(final String $command, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter($command, "$command");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("  - ");
        $this$text.color((TextColor)NamedTextColor.GRAY);
        $this$text.append(Component.text('\"', NamedTextColor.WHITE));
        $this$text.append(Component.text($command));
        $this$text.append(Component.text('\"', NamedTextColor.WHITE));
        return Unit.INSTANCE;
    }
    
    private static final Unit header$lambda$44(final String $sectionName, final TextColor $color, final MessageConfigCommands this$0, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter($sectionName, "$sectionName");
        Intrinsics.checkNotNullParameter($color, "$color");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content($sectionName);
        $this$text.color($color);
        $this$text.append(colonSpace$default(this$0, null, 1, null));
        return Unit.INSTANCE;
    }
}
