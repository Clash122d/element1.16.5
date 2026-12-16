// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

@SourceDebugExtension({ "SMAP\nJvmNameResolverBase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmNameResolverBase.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolverBase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1216#2,2:107\n1246#2,4:109\n*S KotlinDebug\n*F\n+ 1 JvmNameResolverBase.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolverBase\n*L\n101#1:107,2\n101#1:109,4\n*E\n" })
public class JvmNameResolverBase implements NameResolver
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String[] strings;
    @NotNull
    private final Set<Integer> localNameIndices;
    @NotNull
    private final List<JvmProtoBuf.StringTableTypes.Record> records;
    @NotNull
    private static final String kotlin;
    @NotNull
    private static final List<String> PREDEFINED_STRINGS;
    @NotNull
    private static final Map<String, Integer> PREDEFINED_STRINGS_MAP;
    
    public JvmNameResolverBase(@NotNull final String[] strings, @NotNull final Set<Integer> localNameIndices, @NotNull final List<JvmProtoBuf.StringTableTypes.Record> records) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(localNameIndices, "localNameIndices");
        Intrinsics.checkNotNullParameter(records, "records");
        this.strings = strings;
        this.localNameIndices = localNameIndices;
        this.records = records;
    }
    
    @NotNull
    @Override
    public String getString(final int index) {
        final JvmProtoBuf.StringTableTypes.Record record = this.records.get(index);
        String string2 = null;
        Label_0104: {
            if (record.hasString()) {
                string2 = record.getString();
            }
            else {
                if (record.hasPredefinedIndex()) {
                    final int size = JvmNameResolverBase.PREDEFINED_STRINGS.size();
                    final int predefinedIndex = record.getPredefinedIndex();
                    if (0 <= predefinedIndex && predefinedIndex < size) {
                        string2 = JvmNameResolverBase.PREDEFINED_STRINGS.get(record.getPredefinedIndex());
                        break Label_0104;
                    }
                }
                string2 = this.strings[index];
            }
        }
        String string = string2;
        if (record.getSubstringIndexCount() >= 2) {
            final List<Integer> substringIndexList = record.getSubstringIndexList();
            Intrinsics.checkNotNull(substringIndexList);
            final Integer begin = substringIndexList.get(0);
            final Integer end = substringIndexList.get(1);
            if (0 <= begin && begin <= end && end <= string.length()) {
                final String object = string;
                Intrinsics.checkNotNull(object);
                final String s = object;
                Intrinsics.checkNotNull(begin);
                final int intValue = begin;
                Intrinsics.checkNotNull(end);
                final String substring = s.substring(intValue, end);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                string = substring;
            }
        }
        if (record.getReplaceCharCount() >= 2) {
            final List<Integer> replaceCharList = record.getReplaceCharList();
            Intrinsics.checkNotNull(replaceCharList);
            final Integer from = replaceCharList.get(0);
            final Integer to = replaceCharList.get(1);
            final String object2 = string;
            Intrinsics.checkNotNull(object2);
            string = StringsKt__StringsJVMKt.replace$default(object2, (char)(int)from, (char)(int)to, false, 4, null);
        }
        JvmProtoBuf.StringTableTypes.Record.Operation operation;
        if ((operation = record.getOperation()) == null) {
            operation = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[operation.ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                final String object3 = string;
                Intrinsics.checkNotNull(object3);
                string = StringsKt__StringsJVMKt.replace$default(object3, '$', '.', false, 4, null);
                break;
            }
            case 3: {
                if (string.length() >= 2) {
                    final String object4 = string;
                    Intrinsics.checkNotNull(object4);
                    final String substring2 = object4.substring(1, string.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    string = substring2;
                }
                final String object5 = string;
                Intrinsics.checkNotNull(object5);
                string = StringsKt__StringsJVMKt.replace$default(object5, '$', '.', false, 4, null);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        final String object6 = string;
        Intrinsics.checkNotNull(object6);
        return object6;
    }
    
    @NotNull
    @Override
    public String getQualifiedClassName(final int index) {
        return this.getString(index);
    }
    
    @Override
    public boolean isLocalClassName(final int index) {
        return this.localNameIndices.contains(index);
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aconst_null    
        //     5: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase$Companion.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //     8: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase$Companion;
        //    11: bipush          6
        //    13: anewarray       Ljava/lang/Character;
        //    16: astore_0       
        //    17: aload_0        
        //    18: iconst_0       
        //    19: bipush          107
        //    21: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //    24: aastore        
        //    25: aload_0        
        //    26: iconst_1       
        //    27: bipush          111
        //    29: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //    32: aastore        
        //    33: aload_0        
        //    34: iconst_2       
        //    35: bipush          116
        //    37: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //    40: aastore        
        //    41: aload_0        
        //    42: iconst_3       
        //    43: bipush          108
        //    45: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //    48: aastore        
        //    49: aload_0        
        //    50: iconst_4       
        //    51: bipush          105
        //    53: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //    56: aastore        
        //    57: aload_0        
        //    58: iconst_5       
        //    59: bipush          110
        //    61: invokestatic    java/lang/Character.valueOf:(C)Ljava/lang/Character;
        //    64: aastore        
        //    65: aload_0        
        //    66: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //    69: checkcast       Ljava/lang/Iterable;
        //    72: ldc             ""
        //    74: checkcast       Ljava/lang/CharSequence;
        //    77: aconst_null    
        //    78: aconst_null    
        //    79: iconst_0       
        //    80: aconst_null    
        //    81: aconst_null    
        //    82: bipush          62
        //    84: aconst_null    
        //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //    88: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //    91: bipush          44
        //    93: anewarray       Ljava/lang/String;
        //    96: astore_0       
        //    97: aload_0        
        //    98: iconst_0       
        //    99: new             Ljava/lang/StringBuilder;
        //   102: dup            
        //   103: invokespecial   java/lang/StringBuilder.<init>:()V
        //   106: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   109: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   112: ldc             "/Any"
        //   114: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   117: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   120: aastore        
        //   121: aload_0        
        //   122: iconst_1       
        //   123: new             Ljava/lang/StringBuilder;
        //   126: dup            
        //   127: invokespecial   java/lang/StringBuilder.<init>:()V
        //   130: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   133: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   136: ldc             "/Nothing"
        //   138: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   141: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   144: aastore        
        //   145: aload_0        
        //   146: iconst_2       
        //   147: new             Ljava/lang/StringBuilder;
        //   150: dup            
        //   151: invokespecial   java/lang/StringBuilder.<init>:()V
        //   154: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   157: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   160: ldc             "/Unit"
        //   162: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   165: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   168: aastore        
        //   169: aload_0        
        //   170: iconst_3       
        //   171: new             Ljava/lang/StringBuilder;
        //   174: dup            
        //   175: invokespecial   java/lang/StringBuilder.<init>:()V
        //   178: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   181: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   184: ldc             "/Throwable"
        //   186: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   189: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   192: aastore        
        //   193: aload_0        
        //   194: iconst_4       
        //   195: new             Ljava/lang/StringBuilder;
        //   198: dup            
        //   199: invokespecial   java/lang/StringBuilder.<init>:()V
        //   202: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   205: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   208: ldc             "/Number"
        //   210: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   213: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   216: aastore        
        //   217: aload_0        
        //   218: iconst_5       
        //   219: new             Ljava/lang/StringBuilder;
        //   222: dup            
        //   223: invokespecial   java/lang/StringBuilder.<init>:()V
        //   226: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   229: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   232: ldc             "/Byte"
        //   234: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   237: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   240: aastore        
        //   241: aload_0        
        //   242: bipush          6
        //   244: new             Ljava/lang/StringBuilder;
        //   247: dup            
        //   248: invokespecial   java/lang/StringBuilder.<init>:()V
        //   251: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   254: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   257: ldc             "/Double"
        //   259: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   262: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   265: aastore        
        //   266: aload_0        
        //   267: bipush          7
        //   269: new             Ljava/lang/StringBuilder;
        //   272: dup            
        //   273: invokespecial   java/lang/StringBuilder.<init>:()V
        //   276: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   279: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   282: ldc             "/Float"
        //   284: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   287: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   290: aastore        
        //   291: aload_0        
        //   292: bipush          8
        //   294: new             Ljava/lang/StringBuilder;
        //   297: dup            
        //   298: invokespecial   java/lang/StringBuilder.<init>:()V
        //   301: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   304: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   307: ldc             "/Int"
        //   309: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   312: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   315: aastore        
        //   316: aload_0        
        //   317: bipush          9
        //   319: new             Ljava/lang/StringBuilder;
        //   322: dup            
        //   323: invokespecial   java/lang/StringBuilder.<init>:()V
        //   326: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   329: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   332: ldc             "/Long"
        //   334: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   337: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   340: aastore        
        //   341: aload_0        
        //   342: bipush          10
        //   344: new             Ljava/lang/StringBuilder;
        //   347: dup            
        //   348: invokespecial   java/lang/StringBuilder.<init>:()V
        //   351: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   354: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   357: ldc             "/Short"
        //   359: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   362: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   365: aastore        
        //   366: aload_0        
        //   367: bipush          11
        //   369: new             Ljava/lang/StringBuilder;
        //   372: dup            
        //   373: invokespecial   java/lang/StringBuilder.<init>:()V
        //   376: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   379: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   382: ldc             "/Boolean"
        //   384: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   387: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   390: aastore        
        //   391: aload_0        
        //   392: bipush          12
        //   394: new             Ljava/lang/StringBuilder;
        //   397: dup            
        //   398: invokespecial   java/lang/StringBuilder.<init>:()V
        //   401: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   404: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   407: ldc             "/Char"
        //   409: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   412: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   415: aastore        
        //   416: aload_0        
        //   417: bipush          13
        //   419: new             Ljava/lang/StringBuilder;
        //   422: dup            
        //   423: invokespecial   java/lang/StringBuilder.<init>:()V
        //   426: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   429: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   432: ldc             "/CharSequence"
        //   434: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   437: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   440: aastore        
        //   441: aload_0        
        //   442: bipush          14
        //   444: new             Ljava/lang/StringBuilder;
        //   447: dup            
        //   448: invokespecial   java/lang/StringBuilder.<init>:()V
        //   451: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   454: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   457: ldc             "/String"
        //   459: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   462: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   465: aastore        
        //   466: aload_0        
        //   467: bipush          15
        //   469: new             Ljava/lang/StringBuilder;
        //   472: dup            
        //   473: invokespecial   java/lang/StringBuilder.<init>:()V
        //   476: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   479: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   482: ldc             "/Comparable"
        //   484: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   487: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   490: aastore        
        //   491: aload_0        
        //   492: bipush          16
        //   494: new             Ljava/lang/StringBuilder;
        //   497: dup            
        //   498: invokespecial   java/lang/StringBuilder.<init>:()V
        //   501: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   504: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   507: ldc             "/Enum"
        //   509: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   512: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   515: aastore        
        //   516: aload_0        
        //   517: bipush          17
        //   519: new             Ljava/lang/StringBuilder;
        //   522: dup            
        //   523: invokespecial   java/lang/StringBuilder.<init>:()V
        //   526: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   529: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   532: ldc_w           "/Array"
        //   535: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   538: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   541: aastore        
        //   542: aload_0        
        //   543: bipush          18
        //   545: new             Ljava/lang/StringBuilder;
        //   548: dup            
        //   549: invokespecial   java/lang/StringBuilder.<init>:()V
        //   552: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   555: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   558: ldc_w           "/ByteArray"
        //   561: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   564: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   567: aastore        
        //   568: aload_0        
        //   569: bipush          19
        //   571: new             Ljava/lang/StringBuilder;
        //   574: dup            
        //   575: invokespecial   java/lang/StringBuilder.<init>:()V
        //   578: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   581: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   584: ldc_w           "/DoubleArray"
        //   587: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   590: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   593: aastore        
        //   594: aload_0        
        //   595: bipush          20
        //   597: new             Ljava/lang/StringBuilder;
        //   600: dup            
        //   601: invokespecial   java/lang/StringBuilder.<init>:()V
        //   604: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   607: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   610: ldc_w           "/FloatArray"
        //   613: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   616: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   619: aastore        
        //   620: aload_0        
        //   621: bipush          21
        //   623: new             Ljava/lang/StringBuilder;
        //   626: dup            
        //   627: invokespecial   java/lang/StringBuilder.<init>:()V
        //   630: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   633: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   636: ldc_w           "/IntArray"
        //   639: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   642: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   645: aastore        
        //   646: aload_0        
        //   647: bipush          22
        //   649: new             Ljava/lang/StringBuilder;
        //   652: dup            
        //   653: invokespecial   java/lang/StringBuilder.<init>:()V
        //   656: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   659: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   662: ldc_w           "/LongArray"
        //   665: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   668: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   671: aastore        
        //   672: aload_0        
        //   673: bipush          23
        //   675: new             Ljava/lang/StringBuilder;
        //   678: dup            
        //   679: invokespecial   java/lang/StringBuilder.<init>:()V
        //   682: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   685: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   688: ldc_w           "/ShortArray"
        //   691: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   694: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   697: aastore        
        //   698: aload_0        
        //   699: bipush          24
        //   701: new             Ljava/lang/StringBuilder;
        //   704: dup            
        //   705: invokespecial   java/lang/StringBuilder.<init>:()V
        //   708: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   711: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   714: ldc_w           "/BooleanArray"
        //   717: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   720: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   723: aastore        
        //   724: aload_0        
        //   725: bipush          25
        //   727: new             Ljava/lang/StringBuilder;
        //   730: dup            
        //   731: invokespecial   java/lang/StringBuilder.<init>:()V
        //   734: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   737: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   740: ldc_w           "/CharArray"
        //   743: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   746: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   749: aastore        
        //   750: aload_0        
        //   751: bipush          26
        //   753: new             Ljava/lang/StringBuilder;
        //   756: dup            
        //   757: invokespecial   java/lang/StringBuilder.<init>:()V
        //   760: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   763: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   766: ldc_w           "/Cloneable"
        //   769: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   772: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   775: aastore        
        //   776: aload_0        
        //   777: bipush          27
        //   779: new             Ljava/lang/StringBuilder;
        //   782: dup            
        //   783: invokespecial   java/lang/StringBuilder.<init>:()V
        //   786: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   789: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   792: ldc_w           "/Annotation"
        //   795: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   798: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   801: aastore        
        //   802: aload_0        
        //   803: bipush          28
        //   805: new             Ljava/lang/StringBuilder;
        //   808: dup            
        //   809: invokespecial   java/lang/StringBuilder.<init>:()V
        //   812: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   815: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   818: ldc_w           "/collections/Iterable"
        //   821: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   824: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   827: aastore        
        //   828: aload_0        
        //   829: bipush          29
        //   831: new             Ljava/lang/StringBuilder;
        //   834: dup            
        //   835: invokespecial   java/lang/StringBuilder.<init>:()V
        //   838: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   841: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   844: ldc_w           "/collections/MutableIterable"
        //   847: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   850: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   853: aastore        
        //   854: aload_0        
        //   855: bipush          30
        //   857: new             Ljava/lang/StringBuilder;
        //   860: dup            
        //   861: invokespecial   java/lang/StringBuilder.<init>:()V
        //   864: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   867: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   870: ldc_w           "/collections/Collection"
        //   873: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   876: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   879: aastore        
        //   880: aload_0        
        //   881: bipush          31
        //   883: new             Ljava/lang/StringBuilder;
        //   886: dup            
        //   887: invokespecial   java/lang/StringBuilder.<init>:()V
        //   890: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   893: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   896: ldc_w           "/collections/MutableCollection"
        //   899: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   902: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   905: aastore        
        //   906: aload_0        
        //   907: bipush          32
        //   909: new             Ljava/lang/StringBuilder;
        //   912: dup            
        //   913: invokespecial   java/lang/StringBuilder.<init>:()V
        //   916: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   919: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   922: ldc_w           "/collections/List"
        //   925: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   928: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   931: aastore        
        //   932: aload_0        
        //   933: bipush          33
        //   935: new             Ljava/lang/StringBuilder;
        //   938: dup            
        //   939: invokespecial   java/lang/StringBuilder.<init>:()V
        //   942: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   945: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   948: ldc_w           "/collections/MutableList"
        //   951: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   954: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   957: aastore        
        //   958: aload_0        
        //   959: bipush          34
        //   961: new             Ljava/lang/StringBuilder;
        //   964: dup            
        //   965: invokespecial   java/lang/StringBuilder.<init>:()V
        //   968: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   971: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   974: ldc_w           "/collections/Set"
        //   977: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   980: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   983: aastore        
        //   984: aload_0        
        //   985: bipush          35
        //   987: new             Ljava/lang/StringBuilder;
        //   990: dup            
        //   991: invokespecial   java/lang/StringBuilder.<init>:()V
        //   994: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //   997: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1000: ldc_w           "/collections/MutableSet"
        //  1003: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1006: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1009: aastore        
        //  1010: aload_0        
        //  1011: bipush          36
        //  1013: new             Ljava/lang/StringBuilder;
        //  1016: dup            
        //  1017: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1020: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //  1023: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1026: ldc_w           "/collections/Map"
        //  1029: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1032: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1035: aastore        
        //  1036: aload_0        
        //  1037: bipush          37
        //  1039: new             Ljava/lang/StringBuilder;
        //  1042: dup            
        //  1043: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1046: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //  1049: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1052: ldc_w           "/collections/MutableMap"
        //  1055: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1058: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1061: aastore        
        //  1062: aload_0        
        //  1063: bipush          38
        //  1065: new             Ljava/lang/StringBuilder;
        //  1068: dup            
        //  1069: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1072: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //  1075: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1078: ldc_w           "/collections/Map.Entry"
        //  1081: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1084: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1087: aastore        
        //  1088: aload_0        
        //  1089: bipush          39
        //  1091: new             Ljava/lang/StringBuilder;
        //  1094: dup            
        //  1095: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1098: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //  1101: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1104: ldc_w           "/collections/MutableMap.MutableEntry"
        //  1107: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1110: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1113: aastore        
        //  1114: aload_0        
        //  1115: bipush          40
        //  1117: new             Ljava/lang/StringBuilder;
        //  1120: dup            
        //  1121: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1124: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //  1127: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1130: ldc_w           "/collections/Iterator"
        //  1133: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1136: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1139: aastore        
        //  1140: aload_0        
        //  1141: bipush          41
        //  1143: new             Ljava/lang/StringBuilder;
        //  1146: dup            
        //  1147: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1150: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //  1153: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1156: ldc_w           "/collections/MutableIterator"
        //  1159: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1162: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1165: aastore        
        //  1166: aload_0        
        //  1167: bipush          42
        //  1169: new             Ljava/lang/StringBuilder;
        //  1172: dup            
        //  1173: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1176: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //  1179: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1182: ldc_w           "/collections/ListIterator"
        //  1185: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1188: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1191: aastore        
        //  1192: aload_0        
        //  1193: bipush          43
        //  1195: new             Ljava/lang/StringBuilder;
        //  1198: dup            
        //  1199: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1202: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.kotlin:Ljava/lang/String;
        //  1205: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1208: ldc_w           "/collections/MutableListIterator"
        //  1211: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1214: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1217: aastore        
        //  1218: aload_0        
        //  1219: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //  1222: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.PREDEFINED_STRINGS:Ljava/util/List;
        //  1225: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.PREDEFINED_STRINGS:Ljava/util/List;
        //  1228: checkcast       Ljava/lang/Iterable;
        //  1231: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.withIndex:(Ljava/lang/Iterable;)Ljava/lang/Iterable;
        //  1234: astore_0        /* $this$associateBy$iv */
        //  1235: iconst_0       
        //  1236: istore_1        /* $i$f$associateBy */
        //  1237: aload_0         /* $this$associateBy$iv */
        //  1238: bipush          10
        //  1240: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1243: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //  1246: bipush          16
        //  1248: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //  1251: istore_2        /* capacity$iv */
        //  1252: aload_0         /* $this$associateBy$iv */
        //  1253: astore_3       
        //  1254: new             Ljava/util/LinkedHashMap;
        //  1257: dup            
        //  1258: iload_2         /* capacity$iv */
        //  1259: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //  1262: checkcast       Ljava/util/Map;
        //  1265: astore          destination$iv$iv
        //  1267: iconst_0       
        //  1268: istore          $i$f$associateByTo
        //  1270: aload_3         /* $this$associateByTo$iv$iv */
        //  1271: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1276: astore          6
        //  1278: aload           6
        //  1280: invokeinterface java/util/Iterator.hasNext:()Z
        //  1285: ifeq            1361
        //  1288: aload           6
        //  1290: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1295: astore          element$iv$iv
        //  1297: aload           destination$iv$iv
        //  1299: aload           element$iv$iv
        //  1301: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue;
        //  1304: astore          8
        //  1306: astore          10
        //  1308: iconst_0       
        //  1309: istore          $i$a$-associateBy-JvmNameResolverBase$Companion$PREDEFINED_STRINGS_MAP$1
        //  1311: aload           it
        //  1313: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue.getValue:()Ljava/lang/Object;
        //  1316: checkcast       Ljava/lang/String;
        //  1319: aload           10
        //  1321: swap           
        //  1322: aload           element$iv$iv
        //  1324: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue;
        //  1327: astore          8
        //  1329: astore          11
        //  1331: astore          10
        //  1333: iconst_0       
        //  1334: istore          $i$a$-associateBy-JvmNameResolverBase$Companion$PREDEFINED_STRINGS_MAP$2
        //  1336: aload           it
        //  1338: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue.getIndex:()I
        //  1341: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //  1344: astore          12
        //  1346: aload           10
        //  1348: aload           11
        //  1350: aload           12
        //  1352: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1357: pop            
        //  1358: goto            1278
        //  1361: aload           destination$iv$iv
        //  1363: nop            
        //  1364: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.PREDEFINED_STRINGS_MAP:Ljava/util/Map;
        //  1367: return         
        //    StackMapTable: 00 02 FF 04 FE 00 07 00 00 00 00 07 01 4F 00 07 01 55 00 00 F9 00 52
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
