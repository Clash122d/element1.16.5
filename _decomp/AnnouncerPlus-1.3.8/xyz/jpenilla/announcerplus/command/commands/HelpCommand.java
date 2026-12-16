// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.command.commands;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandExecutionHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.CommandDescription;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.MutableCommandBuilder;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.DefaultValue;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.StringParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.TypedCommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.ImmutableMinecraftHelp;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.NamedTextColor;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextColor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.AudienceProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.command.Commands;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.MinecraftHelp;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.command.BaseCommand;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J1\u0010\r\u001a#\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00100\u00100\u000e¢\u0006\u0002\b\u00112\u0006\u0010\u0012\u001a\u00020\u0010H\u0002J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018" }, d2 = { "Lxyz/jpenilla/announcerplus/command/commands/HelpCommand;", "Lxyz/jpenilla/announcerplus/command/BaseCommand;", "<init>", "()V", "help", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/minecraft/extras/MinecraftHelp;", "Lxyz/jpenilla/announcerplus/command/Commander;", "register", "", "execute", "ctx", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext;", "createHelp", "helpQueryArgument", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/component/TypedCommandComponent;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "", "Lorg/checkerframework/checker/nullness/qual/NonNull;", "name", "suggestHelpQueries", "", "context", "input", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandInput;", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nHelpCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HelpCommand.kt\nxyz/jpenilla/announcerplus/command/commands/HelpCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n1557#2:90\n1628#2,3:91\n*S KotlinDebug\n*F\n+ 1 HelpCommand.kt\nxyz/jpenilla/announcerplus/command/commands/HelpCommand\n*L\n86#1:90\n86#1:91,3\n*E\n" })
public final class HelpCommand extends BaseCommand
{
    @NotNull
    private final MinecraftHelp<Commander> help;
    
    public HelpCommand() {
        this.help = this.createHelp();
    }
    
    @Override
    public void register() {
        Commands.registerSubcommand$default(this.getCommands(), "help", false, HelpCommand::register$lambda$0, 2, null);
    }
    
    private final void execute(final CommandContext<Commander> ctx) {
        this.help.queryCommands(ctx.get("query"), ctx.sender());
    }
    
    private final MinecraftHelp<Commander> createHelp() {
        final ImmutableMinecraftHelp<Object> build = MinecraftHelp.builder().commandManager((CommandManager<Object>)this.getCommands().getCommandManager()).audienceProvider(AudienceProvider.nativeAudience()).commandPrefix("/announcerplus help").messages("help", "AnnouncerPlus Help").colors(MinecraftHelp.helpColors(TextColor.color(41983), NamedTextColor.WHITE, TextColor.color(2641919), NamedTextColor.GRAY, NamedTextColor.DARK_GRAY)).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return (MinecraftHelp<Commander>)build;
    }
    
    private final TypedCommandComponent<Commander, String> helpQueryArgument(final String name) {
        final TypedCommandComponent<Object, String> build = (TypedCommandComponent<Object, String>)CommandComponent.builder(name, StringParser.greedyStringParser()).optional().defaultValue(DefaultValue.constant("")).suggestionProvider(SuggestionProvider.blockingStrings(this::suggestHelpQueries)).description(Description.description("Help Query")).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return (TypedCommandComponent<Commander, String>)build;
    }
    
    private final List<String> suggestHelpQueries(final CommandContext<Commander> context, final CommandInput input) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/command/commands/HelpCommand.getCommands:()Lxyz/jpenilla/announcerplus/command/Commands;
        //     4: invokevirtual   xyz/jpenilla/announcerplus/command/Commands.getCommandManager:()Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/paper/LegacyPaperCommandManager;
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/org/incendo/cloud/paper/LegacyPaperCommandManager.createHelpHandler:()Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/help/HelpHandler;
        //    10: aload_1         /* context */
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext.sender:()Ljava/lang/Object;
        //    14: invokeinterface xyz/jpenilla/announcerplus/lib/org/incendo/cloud/help/HelpHandler.queryRootIndex:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/help/result/IndexCommandResult;
        //    19: dup            
        //    20: ldc_w           "queryRootIndex(...)"
        //    23: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: astore_3        /* helpTopic */
        //    27: aload_3         /* helpTopic */
        //    28: invokeinterface xyz/jpenilla/announcerplus/lib/org/incendo/cloud/help/result/IndexCommandResult.entries:()Ljava/util/List;
        //    33: dup            
        //    34: ldc_w           "entries(...)"
        //    37: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: checkcast       Ljava/lang/Iterable;
        //    43: astore          $this$map$iv
        //    45: iconst_0       
        //    46: istore          $i$f$map
        //    48: aload           $this$map$iv
        //    50: astore          6
        //    52: new             Ljava/util/ArrayList;
        //    55: dup            
        //    56: aload           $this$map$iv
        //    58: bipush          10
        //    60: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    63: invokespecial   java/util/ArrayList.<init>:(I)V
        //    66: checkcast       Ljava/util/Collection;
        //    69: astore          destination$iv$iv
        //    71: iconst_0       
        //    72: istore          $i$f$mapTo
        //    74: aload           $this$mapTo$iv$iv
        //    76: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    81: astore          9
        //    83: aload           9
        //    85: invokeinterface java/util/Iterator.hasNext:()Z
        //    90: ifeq            135
        //    93: aload           9
        //    95: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   100: astore          item$iv$iv
        //   102: aload           destination$iv$iv
        //   104: aload           item$iv$iv
        //   106: checkcast       Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/help/result/CommandEntry;
        //   109: astore          11
        //   111: astore          13
        //   113: iconst_0       
        //   114: istore          $i$a$-map-HelpCommand$suggestHelpQueries$1
        //   116: aload           it
        //   118: invokeinterface xyz/jpenilla/announcerplus/lib/org/incendo/cloud/help/result/CommandEntry.syntax:()Ljava/lang/String;
        //   123: aload           13
        //   125: swap           
        //   126: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   131: pop            
        //   132: goto            83
        //   135: aload           destination$iv$iv
        //   137: checkcast       Ljava/util/List;
        //   140: nop            
        //   141: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandContext<Lxyz/jpenilla/announcerplus/command/Commander;>;Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/context/CommandInput;)Ljava/util/List<Ljava/lang/String;>;
        //    StackMapTable: 00 02 FF 00 53 00 0A 07 00 02 07 00 76 07 01 3A 07 01 1F 07 01 27 01 07 01 27 07 01 34 01 07 01 3C 00 00 33
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Unit register$lambda$0(final HelpCommand this$0, final MutableCommandBuilder $this$registerSubcommand) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$registerSubcommand, "$this$registerSubcommand");
        $this$registerSubcommand.setPermission("announcerplus.command.help");
        final CommandDescription commandDescription = CommandDescription.commandDescription("Shows help for AnnouncerPlus commands.");
        Intrinsics.checkNotNullExpressionValue(commandDescription, "commandDescription(...)");
        $this$registerSubcommand.commandDescription(commandDescription);
        $this$registerSubcommand.argument(this$0.helpQueryArgument("query"));
        $this$registerSubcommand.handler(this$0::execute);
        return Unit.INSTANCE;
    }
}
