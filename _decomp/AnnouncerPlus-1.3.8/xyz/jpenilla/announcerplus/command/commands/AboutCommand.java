// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command.commands;

import xyz.jpenilla.announcerplus.util.ExtensionsKt;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.ClickEvent;
import xyz.jpenilla.announcerplus.util.FunctionsKt;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.HoverEventSource;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandExecutionHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.CommandDescription;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.MutableCommandBuilder;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.command.Commands;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.command.BaseCommand;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/command/commands/AboutCommand;", "Lxyz/jpenilla/announcerplus/command/BaseCommand;", "<init>", "()V", "register", "", "execute", "ctx", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext;", "Lxyz/jpenilla/announcerplus/command/Commander;", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nAboutCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AboutCommand.kt\nxyz/jpenilla/announcerplus/command/commands/AboutCommand\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,74:1\n1317#2,2:75\n*S KotlinDebug\n*F\n+ 1 AboutCommand.kt\nxyz/jpenilla/announcerplus/command/commands/AboutCommand\n*L\n71#1:75,2\n*E\n" })
public final class AboutCommand extends BaseCommand
{
    @Override
    public void register() {
        Commands.registerSubcommand$default(this.getCommands(), "about", false, AboutCommand::register$lambda$0, 2, null);
    }
    
    private final void execute(final CommandContext<Commander> ctx) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext.sender:()Ljava/lang/Object;
        //     4: dup            
        //     5: ldc             "sender(...)"
        //     7: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    10: checkcast       Lxyz/jpenilla/announcerplus/command/Commander;
        //    13: astore_2        /* audience */
        //    14: invokestatic    xyz/jpenilla/announcerplus/util/FunctionsKt.randomColor:()Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;
        //    17: astore_3        /* color */
        //    18: aload_0         /* this */
        //    19: aload_3         /* color */
        //    20: invokedynamic   BootstrapMethod #1, invoke:(Lxyz/jpenilla/announcerplus/command/commands/AboutCommand;Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    25: invokestatic    xyz/jpenilla/announcerplus/lib/net/kyori/adventure/extra/kotlin/ComponentDSLKt.text:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent;
        //    28: astore          nameAndVersion
        //    30: ldc             " "
        //    32: checkcast       Ljava/lang/CharSequence;
        //    35: aload           nameAndVersion
        //    37: checkcast       Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //    40: aconst_null    
        //    41: iconst_1       
        //    42: aconst_null    
        //    43: invokestatic    xyz/jpenilla/announcerplus/util/ExtensionsKt.measurePlain$default:(Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/flattener/ComponentFlattener;ILjava/lang/Object;)I
        //    46: i2d            
        //    47: ldc2_w          1.5
        //    50: dmul           
        //    51: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/math/MathKt.roundToInt:(D)I
        //    54: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.repeat:(Ljava/lang/CharSequence;I)Ljava/lang/String;
        //    57: astore          spaces
        //    59: new             Ljava/lang/StringBuilder;
        //    62: dup            
        //    63: invokespecial   java/lang/StringBuilder.<init>:()V
        //    66: ldc             "<gradient:"
        //    68: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    71: aload_3         /* color */
        //    72: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    75: ldc             ":white:"
        //    77: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    80: aload_3         /* color */
        //    81: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    84: ldc             "><strikethrough>"
        //    86: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    89: aload           spaces
        //    91: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    94: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    97: invokestatic    xyz/jpenilla/announcerplus/util/FunctionsKt.miniMessage:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //   100: invokestatic    xyz/jpenilla/announcerplus/util/ExtensionsKt.center:(Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //   103: astore          header
        //   105: iconst_4       
        //   106: anewarray       Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //   109: astore          7
        //   111: aload           7
        //   113: iconst_0       
        //   114: aload           header
        //   116: aastore        
        //   117: aload           7
        //   119: iconst_1       
        //   120: aload           nameAndVersion
        //   122: checkcast       Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //   125: invokestatic    xyz/jpenilla/announcerplus/util/ExtensionsKt.center:(Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //   128: aastore        
        //   129: aload           7
        //   131: iconst_2       
        //   132: aload_3         /* color */
        //   133: invokedynamic   BootstrapMethod #2, invoke:(Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/format/TextColor;)Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   138: invokestatic    xyz/jpenilla/announcerplus/lib/net/kyori/adventure/extra/kotlin/ComponentDSLKt.text:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/TextComponent;
        //   141: checkcast       Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //   144: invokestatic    xyz/jpenilla/announcerplus/util/ExtensionsKt.center:(Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;)Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //   147: aastore        
        //   148: aload           7
        //   150: iconst_3       
        //   151: aload           header
        //   153: aastore        
        //   154: aload           7
        //   156: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.sequenceOf:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //   159: astore          7
        //   161: nop            
        //   162: iconst_0       
        //   163: istore          $i$f$forEach
        //   165: aload           $this$forEach$iv
        //   167: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   172: astore          9
        //   174: aload           9
        //   176: invokeinterface java/util/Iterator.hasNext:()Z
        //   181: ifeq            215
        //   184: aload           9
        //   186: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   191: astore          element$iv
        //   193: aload           element$iv
        //   195: checkcast       Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;
        //   198: astore          p0
        //   200: iconst_0       
        //   201: istore          $i$a$-forEach-AboutCommand$execute$2
        //   203: aload_2         /* audience */
        //   204: aload           p0
        //   206: invokeinterface xyz/jpenilla/announcerplus/command/Commander.sendMessage:(Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;)V
        //   211: nop            
        //   212: goto            174
        //   215: nop            
        //   216: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext<Lxyz/jpenilla/announcerplus/command/Commander;>;)V
        //    StackMapTable: 00 02 FF 00 AE 00 0A 07 00 02 07 00 4A 07 00 58 07 00 BA 07 00 22 07 00 BC 07 00 74 07 00 B4 01 07 00 BE 00 00 28
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Unit register$lambda$0(final AboutCommand this$0, final MutableCommandBuilder $this$registerSubcommand) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerSubcommand, "$this$registerSubcommand");
        $this$registerSubcommand.setPermission("announcerplus.command.about");
        final CommandDescription commandDescription = CommandDescription.commandDescription("Prints some information about AnnouncerPlus.");
        Intrinsics.checkNotNullExpressionValue(commandDescription, "commandDescription(...)");
        $this$registerSubcommand.commandDescription(commandDescription);
        $this$registerSubcommand.handler(this$0::execute);
        return Unit.INSTANCE;
    }
    
    private static final Unit execute$lambda$1(final AboutCommand this$0, final TextColor $color, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($color, "$color");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.hoverEvent((HoverEventSource<?>)FunctionsKt.miniMessage("<rainbow>click me!"));
        final String website = this$0.getAnnouncerPlus().getDescription().getWebsite();
        Intrinsics.checkNotNull(website);
        $this$text.clickEvent(ClickEvent.openUrl(website));
        $this$text.append(Component.text(this$0.getAnnouncerPlus().getDescription().getName()));
        $this$text.append(Component.space());
        final TextColor lightenedColor = ExtensionsKt.modifyHSV$default($color, 0.0f, 0.3f, 2.0f, 1, null);
        $this$text.append(FunctionsKt.miniMessage("<gradient:" + $color + ':' + lightenedColor + '>' + this$0.getAnnouncerPlus().getDescription().getVersion()));
        return Unit.INSTANCE;
    }
    
    private static final Unit execute$lambda$2(final TextColor $color, final TextComponent.Builder $this$text) {
        Intrinsics.checkNotNullParameter($color, "$color");
        Intrinsics.checkNotNullParameter($this$text, "$this$text");
        $this$text.content("By ");
        $this$text.append(Component.text("jmp", $color));
        return Unit.INSTANCE;
    }
}
