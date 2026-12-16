// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config.serializer;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.CommentedConfigurationNode;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.sound.Sound;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J'\u0010\u0013\u001a\u00020\u0011\"\b\b\u0000\u0010\u0014*\u00020\u000f2\u0006\u0010\u0015\u001a\u0002H\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018" }, d2 = { "Lxyz/jpenilla/announcerplus/config/serializer/SoundSerializer;", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/serialize/TypeSerializer;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound;", "<init>", "()V", "NAME", "", "SOURCE", "PITCH", "VOLUME", "SEED", "deserialize", "type", "Ljava/lang/reflect/Type;", "value", "Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "addComment", "N", "node", "comment", "(Lorg/spongepowered/configurate/ConfigurationNode;Ljava/lang/String;)V", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nSoundSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SoundSerializer.kt\nxyz/jpenilla/announcerplus/config/serializer/SoundSerializer\n+ 2 ConfigurationNodeExtensions.kt\norg/spongepowered/configurate/kotlin/extensions/ConfigurationNodeExtensionsKt\n+ 3 ObjectMapping.kt\norg/spongepowered/configurate/kotlin/ObjectMappingKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n61#2:105\n61#2:107\n118#2:110\n119#2:112\n118#2:113\n119#2:115\n76#3:106\n76#3:108\n76#3:111\n76#3:114\n1#4:109\n*S KotlinDebug\n*F\n+ 1 SoundSerializer.kt\nxyz/jpenilla/announcerplus/config/serializer/SoundSerializer\n*L\n49#1:105\n50#1:107\n74#1:110\n74#1:112\n78#1:113\n78#1:115\n49#1:106\n50#1:108\n74#1:111\n78#1:114\n*E\n" })
public final class SoundSerializer implements TypeSerializer<Sound>
{
    @NotNull
    public static final SoundSerializer INSTANCE;
    @NotNull
    private static final String NAME = "name";
    @NotNull
    private static final String SOURCE = "source";
    @NotNull
    private static final String PITCH = "pitch";
    @NotNull
    private static final String VOLUME = "volume";
    @NotNull
    private static final String SEED = "seed";
    
    private SoundSerializer() {
    }
    
    @Nullable
    @Override
    public Sound deserialize(@NotNull final Type type, @NotNull final ConfigurationNode value) throws SerializationException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.empty()) {
            return null;
        }
        final ConfigurationNode node = value.node("name");
        Intrinsics.checkNotNullExpressionValue(node, "node(...)");
        final ConfigurationNode $this$get$iv = node;
        final int $i$f$get = 0;
        final ConfigurationNode configurationNode = $this$get$iv;
        final int $i$f$typeTokenOf = 0;
        final Key name = configurationNode.get((TypeToken<Key>)new TypeToken<Key>() {});
        final ConfigurationNode node2 = value.node("source");
        Intrinsics.checkNotNullExpressionValue(node2, "node(...)");
        final ConfigurationNode $this$get$iv2 = node2;
        final int $i$f$get2 = 0;
        final ConfigurationNode configurationNode2 = $this$get$iv2;
        final int $i$f$typeTokenOf2 = 0;
        final Sound.Source source = configurationNode2.get((TypeToken<Sound.Source>)new TypeToken<Sound.Source>() {});
        final float pitch = value.node("pitch").getFloat(1.0f);
        final float volume = value.node("volume").getFloat(1.0f);
        final ConfigurationNode it = value.node("seed");
        final int n = 0;
        final ConfigurationNode configurationNode3 = it.virtual() ? null : it;
        final Long seed = (configurationNode3 != null) ? Long.valueOf(configurationNode3.getLong()) : null;
        if (name == null || source == null) {
            throw new SerializationException("A name and source are required to deserialize a Sound");
        }
        return Sound.sound(SoundSerializer::deserialize$lambda$2);
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final Sound obj, @NotNull final ConfigurationNode value) throws SerializationException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "type"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_3         /* value */
        //     7: ldc             "value"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* obj */
        //    13: ifnonnull       25
        //    16: aload_3         /* value */
        //    17: aconst_null    
        //    18: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.set:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //    23: pop            
        //    24: return         
        //    25: aload_3         /* value */
        //    26: iconst_1       
        //    27: anewarray       Ljava/lang/Object;
        //    30: astore          5
        //    32: aload           5
        //    34: iconst_0       
        //    35: ldc             "name"
        //    37: aastore        
        //    38: aload           5
        //    40: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.node:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //    45: astore          nameNode
        //    47: aload           nameNode
        //    49: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    52: aload           nameNode
        //    54: astore          5
        //    56: aload_2         /* obj */
        //    57: invokeinterface xyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound.name:()Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/key/Key;
        //    62: astore          value$iv
        //    64: iconst_0       
        //    65: istore          $i$f$typedSet
        //    67: aload           $this$typedSet$iv
        //    69: iconst_0       
        //    70: istore          $i$f$typeTokenOf
        //    72: new             Lxyz/jpenilla/announcerplus/config/serializer/SoundSerializer$serialize$$inlined$typedSet$1;
        //    75: dup            
        //    76: invokespecial   xyz/jpenilla/announcerplus/config/serializer/SoundSerializer$serialize$$inlined$typedSet$1.<init>:()V
        //    79: checkcast       Lxyz/jpenilla/announcerplus/lib/io/leangen/geantyref/TypeToken;
        //    82: aload           value$iv
        //    84: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.set:(Lxyz/jpenilla/announcerplus/lib/io/leangen/geantyref/TypeToken;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //    89: pop            
        //    90: nop            
        //    91: aload_0         /* this */
        //    92: aload           nameNode
        //    94: ldc             "The resource location of this sound (e.g 'minecraft:ambient.cave' or 'my_plugin:custom_sound')."
        //    96: invokespecial   xyz/jpenilla/announcerplus/config/serializer/SoundSerializer.addComment:(Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;Ljava/lang/String;)V
        //    99: aload_3         /* value */
        //   100: iconst_1       
        //   101: anewarray       Ljava/lang/Object;
        //   104: astore          6
        //   106: aload           6
        //   108: iconst_0       
        //   109: ldc             "source"
        //   111: aastore        
        //   112: aload           6
        //   114: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.node:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //   119: astore          sourceNode
        //   121: aload           sourceNode
        //   123: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   126: aload           sourceNode
        //   128: astore          6
        //   130: aload_2         /* obj */
        //   131: invokeinterface xyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound.source:()Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound$Source;
        //   136: astore          value$iv
        //   138: iconst_0       
        //   139: istore          $i$f$typedSet
        //   141: aload           $this$typedSet$iv
        //   143: iconst_0       
        //   144: istore          $i$f$typeTokenOf
        //   146: new             Lxyz/jpenilla/announcerplus/config/serializer/SoundSerializer$serialize$$inlined$typedSet$2;
        //   149: dup            
        //   150: invokespecial   xyz/jpenilla/announcerplus/config/serializer/SoundSerializer$serialize$$inlined$typedSet$2.<init>:()V
        //   153: checkcast       Lxyz/jpenilla/announcerplus/lib/io/leangen/geantyref/TypeToken;
        //   156: aload           value$iv
        //   158: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.set:(Lxyz/jpenilla/announcerplus/lib/io/leangen/geantyref/TypeToken;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //   163: pop            
        //   164: nop            
        //   165: aload_0         /* this */
        //   166: aload           sourceNode
        //   168: new             Ljava/lang/StringBuilder;
        //   171: dup            
        //   172: invokespecial   java/lang/StringBuilder.<init>:()V
        //   175: ldc             "A Sound Source telling the game where the sound is coming from. Possible values: "
        //   177: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   180: getstatic       xyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound$Source.NAMES:Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/util/Index;
        //   183: invokevirtual   xyz/jpenilla/announcerplus/lib/net/kyori/adventure/util/Index.keys:()Ljava/util/Set;
        //   186: dup            
        //   187: ldc             "keys(...)"
        //   189: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   192: checkcast       Ljava/lang/Iterable;
        //   195: ldc             ", "
        //   197: checkcast       Ljava/lang/CharSequence;
        //   200: ldc             "["
        //   202: checkcast       Ljava/lang/CharSequence;
        //   205: ldc             "]"
        //   207: checkcast       Ljava/lang/CharSequence;
        //   210: iconst_0       
        //   211: aconst_null    
        //   212: aconst_null    
        //   213: bipush          56
        //   215: aconst_null    
        //   216: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   219: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   222: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   225: invokespecial   xyz/jpenilla/announcerplus/config/serializer/SoundSerializer.addComment:(Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;Ljava/lang/String;)V
        //   228: aload_3         /* value */
        //   229: iconst_1       
        //   230: anewarray       Ljava/lang/Object;
        //   233: astore          7
        //   235: aload           7
        //   237: iconst_0       
        //   238: ldc             "pitch"
        //   240: aastore        
        //   241: aload           7
        //   243: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.node:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //   248: astore          pitchNode
        //   250: aload           pitchNode
        //   252: aload_2         /* obj */
        //   253: invokeinterface xyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound.pitch:()F
        //   258: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   261: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.set:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //   266: pop            
        //   267: aload_0         /* this */
        //   268: aload           pitchNode
        //   270: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   273: aload           pitchNode
        //   275: ldc             "A floating-point number in the range [0.0f,2.0f] representing which pitch the sound should be played at."
        //   277: invokespecial   xyz/jpenilla/announcerplus/config/serializer/SoundSerializer.addComment:(Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;Ljava/lang/String;)V
        //   280: aload_3         /* value */
        //   281: iconst_1       
        //   282: anewarray       Ljava/lang/Object;
        //   285: astore          8
        //   287: aload           8
        //   289: iconst_0       
        //   290: ldc             "volume"
        //   292: aastore        
        //   293: aload           8
        //   295: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.node:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //   300: astore          volumeNode
        //   302: aload           volumeNode
        //   304: aload_2         /* obj */
        //   305: invokeinterface xyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound.volume:()F
        //   310: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   313: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.set:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //   318: pop            
        //   319: aload_0         /* this */
        //   320: aload           volumeNode
        //   322: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   325: aload           volumeNode
        //   327: ldc             "A floating-point number in the range [0.0f,\u221e) representing how loud the sound should be played. Increasing volume does not actually play the sound louder, but increases the radius of where it can be heard."
        //   329: invokespecial   xyz/jpenilla/announcerplus/config/serializer/SoundSerializer.addComment:(Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;Ljava/lang/String;)V
        //   332: aload_3         /* value */
        //   333: iconst_1       
        //   334: anewarray       Ljava/lang/Object;
        //   337: astore          9
        //   339: aload           9
        //   341: iconst_0       
        //   342: ldc             "seed"
        //   344: aastore        
        //   345: aload           9
        //   347: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.node:([Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //   352: astore          seedNode
        //   354: aload_2         /* obj */
        //   355: invokeinterface xyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound.seed:()Ljava/util/OptionalLong;
        //   360: invokevirtual   java/util/OptionalLong.isPresent:()Z
        //   363: ifeq            403
        //   366: aload           seedNode
        //   368: aload_2         /* obj */
        //   369: invokeinterface xyz/jpenilla/announcerplus/lib/net/kyori/adventure/sound/Sound.seed:()Ljava/util/OptionalLong;
        //   374: invokevirtual   java/util/OptionalLong.getAsLong:()J
        //   377: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   380: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.set:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //   385: pop            
        //   386: aload_0         /* this */
        //   387: aload           seedNode
        //   389: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   392: aload           seedNode
        //   394: ldc_w           "The seed used for playback of weighted sound effects. When the seed is not provided, a random one will be used instead."
        //   397: invokespecial   xyz/jpenilla/announcerplus/config/serializer/SoundSerializer.addComment:(Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;Ljava/lang/String;)V
        //   400: goto            412
        //   403: aload           seedNode
        //   405: aconst_null    
        //   406: invokeinterface xyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode.set:(Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/org/spongepowered/configurate/ConfigurationNode;
        //   411: pop            
        //   412: return         
        //    Exceptions:
        //  throws xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException
        //    StackMapTable: 00 03 19 FF 01 79 00 0A 07 00 02 07 00 76 07 00 31 07 00 53 07 00 53 07 00 53 07 00 53 07 00 53 07 00 53 07 00 78 00 00 08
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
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
    
    private final <N extends ConfigurationNode> void addComment(final N node, final String comment) {
        if (node instanceof CommentedConfigurationNode) {
            ((CommentedConfigurationNode)node).comment(comment);
        }
    }
    
    private static final void deserialize$lambda$2(final Key $name, final Sound.Source $source, final float $volume, final float $pitch, final Long $seed, final Sound.Builder sound) {
        sound.type($name);
        sound.source($source);
        sound.volume($volume);
        sound.pitch($pitch);
        if ($seed != null) {
            final long it = $seed.longValue();
            final int n = 0;
            sound.seed(it);
        }
    }
    
    static {
        INSTANCE = new SoundSerializer();
    }
}
