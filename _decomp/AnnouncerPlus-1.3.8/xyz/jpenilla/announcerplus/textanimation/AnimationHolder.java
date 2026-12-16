// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.textanimation;

import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.config.ConfigManager;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinScopeComponent;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.command.BukkitCommander;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.command.Commander;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.Locale;
import java.util.Collection;
import java.util.List;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.regex.Pattern;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinComponent;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0010\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003J\u0010\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/AnimationHolder;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;", "message", "", "stringProcessor", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "animations", "", "Lxyz/jpenilla/announcerplus/textanimation/TextAnimation;", "findAnimations", "parseNext", "text", "parseCurrent", "Companion", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nAnimationHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationHolder.kt\nxyz/jpenilla/announcerplus/textanimation/AnimationHolder\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,84:1\n216#2,2:85\n216#2,2:87\n*S KotlinDebug\n*F\n+ 1 AnimationHolder.kt\nxyz/jpenilla/announcerplus/textanimation/AnimationHolder\n*L\n70#1:85,2\n78#1:87,2\n*E\n" })
public final class AnimationHolder implements KoinComponent
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String message;
    @NotNull
    private final Function1<String, String> stringProcessor;
    @NotNull
    private final Map<String, TextAnimation> animations;
    @NotNull
    private static final Pattern pattern;
    
    public AnimationHolder(@NotNull final String message, @NotNull final Function1<? super String, String> stringProcessor) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stringProcessor, "stringProcessor");
        this.message = message;
        this.stringProcessor = (Function1<String, String>)stringProcessor;
        this.animations = this.findAnimations();
    }
    
    private final Map<String, TextAnimation> findAnimations() {
        final Map map = new HashMap();
        final Matcher matcher = AnimationHolder.pattern.matcher(this.message);
        while (matcher.find()) {
            final String group = matcher.group(1);
            Intrinsics.checkNotNullExpressionValue(group, "group(...)");
            final List split = StringsKt__StringsKt.split$default(group, new String[] { ":" }, false, 0, 6, null);
            final String s = CollectionsKt___CollectionsKt.getOrNull((List<? extends String>)split, 0);
            if (s == null) {
                continue;
            }
            final String typeName = s;
            final List tokens = CollectionsKt___CollectionsKt.toMutableList((Collection<?>)split.subList(1, split.size()));
            final Map<String, TextAnimation.Factory> types = TextAnimation.Companion.getTypes();
            final String lowerCase = typeName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            final TextAnimation.Factory factory = types.get(lowerCase);
            if (factory == null) {
                continue;
            }
            final TextAnimation create = factory.create(this.stringProcessor, tokens);
            if (create == null) {
                continue;
            }
            final TextAnimation animation = create;
            map.put(matcher.group(), animation);
        }
        return map;
    }
    
    @NotNull
    public final String parseNext(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Object msg = null;
        msg = text;
        final Map $this$forEach$iv = this.animations;
        final int $i$f$forEach = 0;
        for (final Map.Entry animation : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = animation;
            final int n = 0;
            msg = StringsKt__StringsJVMKt.replace$default((String)msg, animation.getKey(), animation.getValue().nextValue(), false, 4, null);
        }
        return this.stringProcessor.invoke((String)msg);
    }
    
    @NotNull
    public final String parseCurrent(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Object msg = null;
        msg = text;
        final Map $this$forEach$iv = this.animations;
        final int $i$f$forEach = 0;
        for (final Map.Entry animation : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = animation;
            final int n = 0;
            msg = StringsKt__StringsJVMKt.replace$default((String)msg, animation.getKey(), animation.getValue().getValue(), false, 4, null);
        }
        return this.stringProcessor.invoke((String)msg);
    }
    
    @NotNull
    @Override
    public Koin getKoin() {
        return DefaultImpls.getKoin(this);
    }
    
    static {
        Companion = new Companion(null);
        final Pattern compile = Pattern.compile("\\{animate:/?([a-z][^}]*)/?}?", 0);
        Intrinsics.checkNotNullExpressionValue(compile, "compile(...)");
        pattern = compile;
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/textanimation/AnimationHolder$Companion;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;", "<init>", "()V", "create", "Lxyz/jpenilla/announcerplus/textanimation/AnimationHolder;", "sender", "Lxyz/jpenilla/announcerplus/command/Commander;", "message", "", "Lorg/bukkit/command/CommandSender;", "pattern", "Ljava/util/regex/Pattern;", "AnnouncerPlus" })
    @SourceDebugExtension({ "SMAP\nAnimationHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationHolder.kt\nxyz/jpenilla/announcerplus/textanimation/AnimationHolder$Companion\n+ 2 KoinComponent.kt\norg/koin/core/component/KoinComponentKt\n+ 3 Scope.kt\norg/koin/core/scope/Scope\n+ 4 Koin.kt\norg/koin/core/Koin\n*L\n1#1,84:1\n41#2,6:85\n48#2:92\n136#3:91\n108#4:93\n*S KotlinDebug\n*F\n+ 1 AnimationHolder.kt\nxyz/jpenilla/announcerplus/textanimation/AnimationHolder$Companion\n*L\n42#1:85,6\n42#1:92\n42#1:91\n42#1:93\n*E\n" })
    public static final class Companion implements KoinComponent
    {
        private Companion() {
        }
        
        @NotNull
        public final AnimationHolder create(@Nullable final Commander sender, @NotNull final String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            final BukkitCommander bukkitCommander = (BukkitCommander)sender;
            return this.create((bukkitCommander != null) ? bukkitCommander.getCommandSender() : null, message);
        }
        
        @NotNull
        public final AnimationHolder create(@Nullable final CommandSender sender, @NotNull final String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            final KoinComponent $this$get_u24default$iv = this;
            final Qualifier qualifier$iv = null;
            final Function0 parameters$iv = null;
            final int $i$f$get = 0;
            ConfigManager configManager2;
            if ($this$get_u24default$iv instanceof KoinScopeComponent) {
                final Scope this_$iv$iv = ((KoinScopeComponent)$this$get_u24default$iv).getScope();
                final int $i$f$get2 = 0;
                configManager2 = this_$iv$iv.get(Reflection.getOrCreateKotlinClass(ConfigManager.class), qualifier$iv, parameters$iv);
            }
            else {
                final Koin this_$iv$iv2 = $this$get_u24default$iv.getKoin();
                final int $i$f$get2 = 0;
                final Scope this_$iv$iv$iv = this_$iv$iv2.getScopeRegistry().getRootScope();
                final int $i$f$get3 = 0;
                configManager2 = this_$iv$iv$iv.get(Reflection.getOrCreateKotlinClass(ConfigManager.class), qualifier$iv, parameters$iv);
            }
            final ConfigManager configManager = configManager2;
            return new AnimationHolder(message, Companion::create$lambda$0);
        }
        
        @NotNull
        @Override
        public Koin getKoin() {
            return DefaultImpls.getKoin(this);
        }
        
        private static final String create$lambda$0(final ConfigManager $configManager, final CommandSender $sender, final String it) {
            Intrinsics.checkNotNullParameter($configManager, "$configManager");
            Intrinsics.checkNotNullParameter(it, "it");
            return $configManager.parse($sender, it);
        }
    }
}
