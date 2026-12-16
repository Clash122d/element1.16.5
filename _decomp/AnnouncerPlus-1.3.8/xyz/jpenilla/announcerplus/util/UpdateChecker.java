// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.util;

import com.google.gson.GsonBuilder;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import com.google.gson.Gson;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.AnnouncerPlus;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/util/UpdateChecker;", "", "plugin", "Lxyz/jpenilla/announcerplus/AnnouncerPlus;", "githubRepo", "", "<init>", "(Lxyz/jpenilla/announcerplus/AnnouncerPlus;Ljava/lang/String;)V", "gson", "Lcom/google/gson/Gson;", "run", "", "updateCheck", "AnnouncerPlus" })
@SourceDebugExtension({ "SMAP\nUpdateChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdateChecker.kt\nxyz/jpenilla/announcerplus/util/UpdateChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1863#2,2:74\n*S KotlinDebug\n*F\n+ 1 UpdateChecker.kt\nxyz/jpenilla/announcerplus/util/UpdateChecker\n*L\n55#1:74,2\n*E\n" })
public final class UpdateChecker
{
    @NotNull
    private final AnnouncerPlus plugin;
    @NotNull
    private final String githubRepo;
    @NotNull
    private final Gson gson;
    
    public UpdateChecker(@NotNull final AnnouncerPlus plugin, @NotNull final String githubRepo) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(githubRepo, "githubRepo");
        this.plugin = plugin;
        this.githubRepo = githubRepo;
        final Gson create = new GsonBuilder().create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        this.gson = create;
    }
    
    public final void run() {
        ExtensionsKt.scheduleAsync$default(this.plugin, 0L, UpdateChecker::run$lambda$0, 1, null);
    }
    
    private final void updateCheck() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: new             Ljava/io/BufferedReader;
        //     4: dup            
        //     5: new             Ljava/io/InputStreamReader;
        //     8: dup            
        //     9: new             Ljava/net/URL;
        //    12: dup            
        //    13: new             Ljava/lang/StringBuilder;
        //    16: dup            
        //    17: invokespecial   java/lang/StringBuilder.<init>:()V
        //    20: ldc             "https://api.github.com/repos/"
        //    22: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    25: aload_0         /* this */
        //    26: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.githubRepo:Ljava/lang/String;
        //    29: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    32: ldc             "/releases"
        //    34: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    37: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    40: invokespecial   java/net/URL.<init>:(Ljava/lang/String;)V
        //    43: invokevirtual   java/net/URL.openStream:()Ljava/io/InputStream;
        //    46: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/text/Charsets.UTF_8:Ljava/nio/charset/Charset;
        //    49: invokespecial   java/io/InputStreamReader.<init>:(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
        //    52: checkcast       Ljava/io/Reader;
        //    55: invokespecial   java/io/BufferedReader.<init>:(Ljava/io/Reader;)V
        //    58: checkcast       Ljava/io/Closeable;
        //    61: astore_2       
        //    62: aconst_null    
        //    63: astore_3       
        //    64: nop            
        //    65: aload_2        
        //    66: checkcast       Ljava/io/BufferedReader;
        //    69: astore          it
        //    71: iconst_0       
        //    72: istore          $i$a$-use-UpdateChecker$updateCheck$result$1
        //    74: aload_0         /* this */
        //    75: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.gson:Lcom/google/gson/Gson;
        //    78: aload           it
        //    80: checkcast       Ljava/io/Reader;
        //    83: ldc             Lcom/google/gson/JsonArray;.class
        //    85: invokevirtual   com/google/gson/Gson.fromJson:(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;
        //    88: checkcast       Lcom/google/gson/JsonArray;
        //    91: astore          null
        //    93: aload_2        
        //    94: aload_3        
        //    95: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    98: aload           4
        //   100: goto            121
        //   103: astore          4
        //   105: aload           4
        //   107: astore_3       
        //   108: aload           4
        //   110: athrow         
        //   111: astore          4
        //   113: aload_2        
        //   114: aload_3        
        //   115: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   118: aload           4
        //   120: athrow         
        //   121: astore_2       
        //   122: goto            159
        //   125: astore_3        /* exception */
        //   126: aload_0         /* this */
        //   127: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.plugin:Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   130: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getLogger:()Ljava/util/logging/Logger;
        //   133: new             Ljava/lang/StringBuilder;
        //   136: dup            
        //   137: invokespecial   java/lang/StringBuilder.<init>:()V
        //   140: ldc             "Cannot look for updates: "
        //   142: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   145: aload_3         /* exception */
        //   146: invokevirtual   java/io/IOException.getMessage:()Ljava/lang/String;
        //   149: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   152: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   155: invokevirtual   java/util/logging/Logger.info:(Ljava/lang/String;)V
        //   158: return         
        //   159: aload_2        
        //   160: astore_1        /* result */
        //   161: new             Ljava/util/LinkedHashMap;
        //   164: dup            
        //   165: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   168: astore_2        /* versionMap */
        //   169: aload_1         /* result */
        //   170: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   173: aload_1         /* result */
        //   174: checkcast       Ljava/lang/Iterable;
        //   177: astore_3        /* $this$forEach$iv */
        //   178: iconst_0       
        //   179: istore          $i$f$forEach
        //   181: aload_3         /* $this$forEach$iv */
        //   182: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   187: astore          5
        //   189: aload           5
        //   191: invokeinterface java/util/Iterator.hasNext:()Z
        //   196: ifeq            259
        //   199: aload           5
        //   201: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   206: astore          element$iv
        //   208: aload           element$iv
        //   210: checkcast       Lcom/google/gson/JsonElement;
        //   213: astore          it
        //   215: iconst_0       
        //   216: istore          $i$a$-forEach-UpdateChecker$updateCheck$1
        //   218: aload_2         /* versionMap */
        //   219: checkcast       Ljava/util/Map;
        //   222: aload           it
        //   224: invokevirtual   com/google/gson/JsonElement.getAsJsonObject:()Lcom/google/gson/JsonObject;
        //   227: ldc             "tag_name"
        //   229: invokevirtual   com/google/gson/JsonObject.get:(Ljava/lang/String;)Lcom/google/gson/JsonElement;
        //   232: invokevirtual   com/google/gson/JsonElement.getAsString:()Ljava/lang/String;
        //   235: aload           it
        //   237: invokevirtual   com/google/gson/JsonElement.getAsJsonObject:()Lcom/google/gson/JsonObject;
        //   240: ldc             "html_url"
        //   242: invokevirtual   com/google/gson/JsonObject.get:(Ljava/lang/String;)Lcom/google/gson/JsonElement;
        //   245: invokevirtual   com/google/gson/JsonElement.getAsString:()Ljava/lang/String;
        //   248: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   253: pop            
        //   254: nop            
        //   255: nop            
        //   256: goto            189
        //   259: nop            
        //   260: new             Ljava/util/LinkedList;
        //   263: dup            
        //   264: aload_2         /* versionMap */
        //   265: invokevirtual   java/util/LinkedHashMap.keySet:()Ljava/util/Set;
        //   268: checkcast       Ljava/util/Collection;
        //   271: invokespecial   java/util/LinkedList.<init>:(Ljava/util/Collection;)V
        //   274: astore_3        /* versionList */
        //   275: new             Ljava/lang/StringBuilder;
        //   278: dup            
        //   279: invokespecial   java/lang/StringBuilder.<init>:()V
        //   282: bipush          118
        //   284: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   287: aload_0         /* this */
        //   288: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.plugin:Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   291: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getDescription:()Lorg/bukkit/plugin/PluginDescriptionFile;
        //   294: invokevirtual   org/bukkit/plugin/PluginDescriptionFile.getVersion:()Ljava/lang/String;
        //   297: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   300: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   303: astore          currentVersion
        //   305: aload_3         /* versionList */
        //   306: iconst_0       
        //   307: invokevirtual   java/util/LinkedList.get:(I)Ljava/lang/Object;
        //   310: aload           currentVersion
        //   312: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   315: ifeq            319
        //   318: return         
        //   319: aload           currentVersion
        //   321: checkcast       Ljava/lang/CharSequence;
        //   324: ldc             "SNAPSHOT"
        //   326: checkcast       Ljava/lang/CharSequence;
        //   329: iconst_0       
        //   330: iconst_2       
        //   331: aconst_null    
        //   332: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
        //   335: ifeq            427
        //   338: aload_0         /* this */
        //   339: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.plugin:Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   342: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getLogger:()Ljava/util/logging/Logger;
        //   345: new             Ljava/lang/StringBuilder;
        //   348: dup            
        //   349: invokespecial   java/lang/StringBuilder.<init>:()V
        //   352: ldc             "This server is running a development build of "
        //   354: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   357: aload_0         /* this */
        //   358: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.plugin:Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   361: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getName:()Ljava/lang/String;
        //   364: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   367: ldc_w           "! ("
        //   370: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   373: aload           currentVersion
        //   375: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   378: bipush          41
        //   380: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   383: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   386: invokevirtual   java/util/logging/Logger.info:(Ljava/lang/String;)V
        //   389: aload_0         /* this */
        //   390: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.plugin:Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   393: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getLogger:()Ljava/util/logging/Logger;
        //   396: new             Ljava/lang/StringBuilder;
        //   399: dup            
        //   400: invokespecial   java/lang/StringBuilder.<init>:()V
        //   403: ldc_w           "The latest official release is "
        //   406: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   409: aload_3         /* versionList */
        //   410: iconst_0       
        //   411: invokevirtual   java/util/LinkedList.get:(I)Ljava/lang/Object;
        //   414: checkcast       Ljava/lang/String;
        //   417: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   420: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   423: invokevirtual   java/util/logging/Logger.info:(Ljava/lang/String;)V
        //   426: return         
        //   427: aload_3         /* versionList */
        //   428: aload           currentVersion
        //   430: invokevirtual   java/util/LinkedList.indexOf:(Ljava/lang/Object;)I
        //   433: istore          versionsBehind
        //   435: aload_0         /* this */
        //   436: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.plugin:Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   439: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getLogger:()Ljava/util/logging/Logger;
        //   442: new             Ljava/lang/StringBuilder;
        //   445: dup            
        //   446: invokespecial   java/lang/StringBuilder.<init>:()V
        //   449: ldc_w           "There is an update available for "
        //   452: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   455: aload_0         /* this */
        //   456: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.plugin:Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   459: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getName:()Ljava/lang/String;
        //   462: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   465: bipush          33
        //   467: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   470: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   473: invokevirtual   java/util/logging/Logger.info:(Ljava/lang/String;)V
        //   476: aload_0         /* this */
        //   477: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.plugin:Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   480: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getLogger:()Ljava/util/logging/Logger;
        //   483: new             Ljava/lang/StringBuilder;
        //   486: dup            
        //   487: invokespecial   java/lang/StringBuilder.<init>:()V
        //   490: ldc_w           "This server is running version "
        //   493: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   496: aload           currentVersion
        //   498: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   501: ldc_w           ", which is "
        //   504: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   507: iload           versionsBehind
        //   509: iconst_m1      
        //   510: if_icmpne       519
        //   513: ldc_w           "UNKNOWN"
        //   516: goto            524
        //   519: iload           versionsBehind
        //   521: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   524: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   527: ldc_w           " versions outdated."
        //   530: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   533: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   536: invokevirtual   java/util/logging/Logger.info:(Ljava/lang/String;)V
        //   539: aload_0         /* this */
        //   540: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.plugin:Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   543: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getLogger:()Ljava/util/logging/Logger;
        //   546: new             Ljava/lang/StringBuilder;
        //   549: dup            
        //   550: invokespecial   java/lang/StringBuilder.<init>:()V
        //   553: ldc_w           "Download the latest version, "
        //   556: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   559: aload_3         /* versionList */
        //   560: iconst_0       
        //   561: invokevirtual   java/util/LinkedList.get:(I)Ljava/lang/Object;
        //   564: checkcast       Ljava/lang/String;
        //   567: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   570: ldc_w           " from GitHub at the link below:"
        //   573: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   576: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   579: invokevirtual   java/util/logging/Logger.info:(Ljava/lang/String;)V
        //   582: aload_0         /* this */
        //   583: getfield        xyz/jpenilla/announcerplus/util/UpdateChecker.plugin:Lxyz/jpenilla/announcerplus/AnnouncerPlus;
        //   586: invokevirtual   xyz/jpenilla/announcerplus/AnnouncerPlus.getLogger:()Ljava/util/logging/Logger;
        //   589: aload_2         /* versionMap */
        //   590: aload_3         /* versionList */
        //   591: iconst_0       
        //   592: invokevirtual   java/util/LinkedList.get:(I)Ljava/lang/Object;
        //   595: invokevirtual   java/util/LinkedHashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   598: checkcast       Ljava/lang/String;
        //   601: invokevirtual   java/util/logging/Logger.info:(Ljava/lang/String;)V
        //   604: return         
        //    StackMapTable: 00 0B FF 00 67 00 04 07 00 02 00 07 00 85 05 00 01 07 00 57 FF 00 07 00 04 07 00 02 00 07 00 85 07 00 57 00 01 07 00 57 FF 00 09 00 06 07 00 02 00 07 00 85 05 07 00 87 01 00 01 07 00 87 FF 00 03 00 01 07 00 02 00 01 07 00 59 FF 00 21 00 06 07 00 02 00 07 00 87 05 07 00 87 01 00 00 FF 00 1D 00 06 07 00 02 07 00 87 07 00 A5 07 00 AC 01 07 00 B2 00 00 FB 00 45 FF 00 3B 00 06 07 00 02 07 00 87 07 00 A5 07 00 D5 07 00 F3 07 00 B2 00 00 FB 00 6B FF 00 5B 00 06 07 00 02 07 00 87 07 00 A5 07 00 D5 07 00 F3 01 00 02 07 00 A0 07 00 61 FF 00 04 00 06 07 00 02 07 00 87 07 00 A5 07 00 D5 07 00 F3 01 00 03 07 00 A0 07 00 61 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  64     93     103    111    Ljava/lang/Throwable;
        //  64     93     111    121    Any
        //  103    111    111    121    Any
        //  111    113    111    121    Any
        //  0      122    125    159    Ljava/io/IOException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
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
    
    private static final void run$lambda$0(final UpdateChecker this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateCheck();
    }
}
