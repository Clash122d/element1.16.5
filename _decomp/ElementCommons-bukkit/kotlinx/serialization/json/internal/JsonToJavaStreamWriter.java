// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.io.OutputStream;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0015H\u0002J\u0018\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002J\b\u0010\u001d\u001a\u00020\rH\u0016J\b\u0010\u001e\u001a\u00020\rH\u0002J\u0011\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000bH\u0082\bJ\u0011\u0010\u0013\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000bH\u0082\bJ\t\u0010\"\u001a\u00020\u000bH\u0082\bJ\u0018\u0010#\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u000bH\u0002J\u0010\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'" }, d2 = { "Lkotlinx/serialization/json/internal/JsonToJavaStreamWriter;", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "stream", "Ljava/io/OutputStream;", "<init>", "(Ljava/io/OutputStream;)V", "buffer", "", "charArray", "", "indexInBuffer", "", "writeLong", "", "value", "", "writeChar", "char", "", "write", "text", "", "writeQuoted", "appendStringSlowPath", "currentSize", "string", "ensureTotalCapacity", "oldSize", "additional", "release", "flush", "ensure", "bytesCount", "byte", "rest", "writeUtf8", "count", "writeUtf8CodePoint", "codePoint", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nJvmJsonStreams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmJsonStreams.kt\nkotlinx/serialization/json/internal/JsonToJavaStreamWriter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n130#1:269\n117#1:271\n130#1:272\n118#1,3:273\n125#1,2:276\n130#1:278\n125#1,2:279\n117#1:281\n130#1:282\n118#1,3:283\n125#1,2:286\n125#1,2:288\n117#1:290\n130#1:291\n118#1,3:292\n125#1,2:295\n125#1,2:297\n125#1,2:299\n117#1:301\n130#1:302\n118#1,3:303\n125#1,2:306\n117#1:308\n130#1:309\n118#1,3:310\n125#1,2:313\n125#1,2:315\n125#1,2:317\n125#1,2:319\n117#1:321\n130#1:322\n118#1,3:323\n125#1,2:326\n117#1:328\n130#1:329\n118#1,3:330\n125#1,2:333\n125#1,2:335\n117#1:337\n130#1:338\n118#1,3:339\n125#1,2:342\n117#1:344\n130#1:345\n118#1,3:346\n125#1,2:349\n125#1,2:351\n125#1,2:353\n117#1:355\n130#1:356\n118#1,3:357\n125#1,2:360\n125#1,2:362\n125#1,2:364\n125#1,2:366\n1#2:270\n*S KotlinDebug\n*F\n+ 1 JvmJsonStreams.kt\nkotlinx/serialization/json/internal/JsonToJavaStreamWriter\n*L\n117#1:269\n148#1:271\n148#1:272\n148#1:273,3\n149#1:276,2\n151#1:278\n158#1:279,2\n165#1:281\n165#1:282\n165#1:283,3\n166#1:286,2\n167#1:288,2\n173#1:290\n173#1:291\n173#1:292,3\n174#1:295,2\n175#1:297,2\n176#1:299,2\n186#1:301\n186#1:302\n186#1:303,3\n187#1:306,2\n196#1:308\n196#1:309\n196#1:310,3\n197#1:313,2\n198#1:315,2\n199#1:317,2\n200#1:319,2\n215#1:321\n215#1:322\n215#1:323,3\n216#1:326,2\n221#1:328\n221#1:329\n221#1:330,3\n222#1:333,2\n223#1:335,2\n228#1:337\n228#1:338\n228#1:339,3\n229#1:342,2\n234#1:344\n234#1:345\n234#1:346,3\n235#1:349,2\n236#1:351,2\n237#1:353,2\n242#1:355\n242#1:356\n242#1:357,3\n243#1:360,2\n244#1:362,2\n245#1:364,2\n246#1:366,2\n*E\n" })
public final class JsonToJavaStreamWriter implements InternalJsonWriter
{
    @NotNull
    private final OutputStream stream;
    @NotNull
    private final byte[] buffer;
    @NotNull
    private char[] charArray;
    private int indexInBuffer;
    
    public JsonToJavaStreamWriter(@NotNull final OutputStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        this.stream = stream;
        this.buffer = ByteArrayPool.INSTANCE.take();
        this.charArray = CharArrayPool.INSTANCE.take();
    }
    
    @Override
    public void writeLong(final long value) {
        this.write(String.valueOf(value));
    }
    
    @Override
    public void writeChar(final char char) {
        this.writeUtf8CodePoint(char);
    }
    
    @Override
    public void write(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        final int length = text.length();
        this.ensureTotalCapacity(0, length);
        text.getChars(0, length, this.charArray, 0);
        this.writeUtf8(this.charArray, length);
    }
    
    @Override
    public void writeQuoted(@NotNull final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.ensureTotalCapacity(0, text.length() + 2);
        final char[] arr = this.charArray;
        arr[0] = '\"';
        final int length = text.length();
        text.getChars(0, length, arr, 1);
        for (int i = 1; i < 1 + length; ++i) {
            final int ch = arr[i];
            if (ch < StringOpsKt.getESCAPE_MARKERS().length && StringOpsKt.getESCAPE_MARKERS()[ch] != 0) {
                this.appendStringSlowPath(i, text);
                return;
            }
        }
        arr[length + 1] = '\"';
        this.writeUtf8(arr, length + 2);
        this.flush();
    }
    
    private final void appendStringSlowPath(final int currentSize, final String string) {
        int sz = currentSize;
        for (int i = currentSize - 1; i < string.length(); ++i) {
            sz = this.ensureTotalCapacity(sz, 2);
            final int ch = string.charAt(i);
            if (ch < StringOpsKt.getESCAPE_MARKERS().length) {
                final byte marker = StringOpsKt.getESCAPE_MARKERS()[ch];
                if (marker == 0) {
                    this.charArray[sz++] = (char)ch;
                }
                else if (marker == 1) {
                    final String object = StringOpsKt.getESCAPE_STRINGS()[ch];
                    Intrinsics.checkNotNull(object);
                    final String escapedString = object;
                    sz = this.ensureTotalCapacity(sz, escapedString.length());
                    escapedString.getChars(0, escapedString.length(), this.charArray, sz);
                    sz += escapedString.length();
                }
                else {
                    this.charArray[sz] = '\\';
                    this.charArray[sz + 1] = (char)marker;
                    sz += 2;
                }
            }
            else {
                this.charArray[sz++] = (char)ch;
            }
        }
        this.ensureTotalCapacity(sz, 1);
        this.charArray[sz++] = '\"';
        this.writeUtf8(this.charArray, sz);
        this.flush();
    }
    
    private final int ensureTotalCapacity(final int oldSize, final int additional) {
        final int newSize = oldSize + additional;
        if (this.charArray.length <= newSize) {
            final char[] copy = Arrays.copyOf(this.charArray, RangesKt___RangesKt.coerceAtLeast(newSize, oldSize * 2));
            Intrinsics.checkNotNullExpressionValue(copy, "copyOf(...)");
            this.charArray = copy;
        }
        return oldSize;
    }
    
    @Override
    public void release() {
        this.flush();
        CharArrayPool.INSTANCE.release(this.charArray);
        ByteArrayPool.INSTANCE.release(this.buffer);
    }
    
    private final void flush() {
        this.stream.write(this.buffer, 0, this.indexInBuffer);
        this.indexInBuffer = 0;
    }
    
    private final void ensure(final int bytesCount) {
        final int $i$f$ensure = 0;
        final JsonToJavaStreamWriter this_$iv = this;
        final int $i$f$rest = 0;
        if (this_$iv.buffer.length - this_$iv.indexInBuffer < bytesCount) {
            this.flush();
        }
    }
    
    private final void write(final int byte) {
        final int $i$f$write = 0;
        this.buffer[this.indexInBuffer++] = (byte)byte;
    }
    
    private final int rest() {
        final int $i$f$rest = 0;
        return this.buffer.length - this.indexInBuffer;
    }
    
    private final void writeUtf8(final char[] string, final int count) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iflt            8
        //     4: iconst_1       
        //     5: goto            9
        //     8: iconst_0       
        //     9: ifne            32
        //    12: iconst_0       
        //    13: istore          $i$a$-require-JsonToJavaStreamWriter$writeUtf8$1
        //    15: ldc             "count < 0"
        //    17: astore          null
        //    19: new             Ljava/lang/IllegalArgumentException;
        //    22: dup            
        //    23: aload           4
        //    25: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    28: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    31: athrow         
        //    32: iload_2         /* count */
        //    33: aload_1         /* string */
        //    34: arraylength    
        //    35: if_icmpgt       42
        //    38: iconst_1       
        //    39: goto            43
        //    42: iconst_0       
        //    43: ifne            93
        //    46: iconst_0       
        //    47: istore          $i$a$-require-JsonToJavaStreamWriter$writeUtf8$2
        //    49: new             Ljava/lang/StringBuilder;
        //    52: dup            
        //    53: invokespecial   java/lang/StringBuilder.<init>:()V
        //    56: ldc             "count > string.length: "
        //    58: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    61: iload_2         /* count */
        //    62: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    65: ldc             " > "
        //    67: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    70: aload_1         /* string */
        //    71: arraylength    
        //    72: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    75: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    78: astore          null
        //    80: new             Ljava/lang/IllegalArgumentException;
        //    83: dup            
        //    84: aload           4
        //    86: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    89: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    92: athrow         
        //    93: iconst_0       
        //    94: istore_3        /* i */
        //    95: iload_3         /* i */
        //    96: iload_2         /* count */
        //    97: if_icmpge       1013
        //   100: aload_1         /* string */
        //   101: iload_3         /* i */
        //   102: caload         
        //   103: istore          c
        //   105: nop            
        //   106: iload           c
        //   108: sipush          128
        //   111: if_icmpge       279
        //   114: aload_0         /* this */
        //   115: astore          5
        //   117: iconst_1       
        //   118: istore          bytesCount$iv
        //   120: iconst_0       
        //   121: istore          $i$f$ensure
        //   123: aload           this_$iv
        //   125: astore          this_$iv$iv
        //   127: iconst_0       
        //   128: istore          $i$f$rest
        //   130: aload           this_$iv$iv
        //   132: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   135: arraylength    
        //   136: aload           this_$iv$iv
        //   138: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   141: isub           
        //   142: iload           bytesCount$iv
        //   144: if_icmpge       152
        //   147: aload           this_$iv
        //   149: invokespecial   kotlinx/serialization/json/internal/JsonToJavaStreamWriter.flush:()V
        //   152: nop            
        //   153: aload_0         /* this */
        //   154: astore          this_$iv
        //   156: iconst_0       
        //   157: istore          $i$f$write
        //   159: aload           this_$iv
        //   161: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   164: aload           this_$iv
        //   166: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   169: istore          7
        //   171: aload           this_$iv
        //   173: iload           7
        //   175: iconst_1       
        //   176: iadd           
        //   177: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   180: iload           7
        //   182: iload           c
        //   184: i2b            
        //   185: bastore        
        //   186: nop            
        //   187: iinc            i, 1
        //   190: iload_3         /* i */
        //   191: aload_0         /* this */
        //   192: astore          this_$iv
        //   194: iconst_0       
        //   195: istore          $i$f$rest
        //   197: aload           this_$iv
        //   199: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   202: arraylength    
        //   203: aload           this_$iv
        //   205: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   208: isub           
        //   209: iadd           
        //   210: istore          6
        //   212: iload_2         /* count */
        //   213: iload           6
        //   215: invokestatic    java/lang/Math.min:(II)I
        //   218: istore          runLimit
        //   220: iload_3         /* i */
        //   221: iload           runLimit
        //   223: if_icmpge       95
        //   226: aload_1         /* string */
        //   227: iload_3         /* i */
        //   228: caload         
        //   229: istore          c
        //   231: iload           c
        //   233: sipush          128
        //   236: if_icmpge       95
        //   239: aload_0         /* this */
        //   240: astore          this_$iv
        //   242: iconst_0       
        //   243: istore          $i$f$write
        //   245: aload           this_$iv
        //   247: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   250: aload           this_$iv
        //   252: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   255: istore          8
        //   257: aload           this_$iv
        //   259: iload           8
        //   261: iconst_1       
        //   262: iadd           
        //   263: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   266: iload           8
        //   268: iload           c
        //   270: i2b            
        //   271: bastore        
        //   272: nop            
        //   273: iinc            i, 1
        //   276: goto            220
        //   279: iload           c
        //   281: sipush          2048
        //   284: if_icmpge       424
        //   287: aload_0         /* this */
        //   288: astore          5
        //   290: iconst_2       
        //   291: istore          bytesCount$iv
        //   293: iconst_0       
        //   294: istore          $i$f$ensure
        //   296: aload           this_$iv
        //   298: astore          this_$iv$iv
        //   300: iconst_0       
        //   301: istore          $i$f$rest
        //   303: aload           this_$iv$iv
        //   305: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   308: arraylength    
        //   309: aload           this_$iv$iv
        //   311: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   314: isub           
        //   315: iload           bytesCount$iv
        //   317: if_icmpge       325
        //   320: aload           this_$iv
        //   322: invokespecial   kotlinx/serialization/json/internal/JsonToJavaStreamWriter.flush:()V
        //   325: nop            
        //   326: aload_0         /* this */
        //   327: astore          5
        //   329: iload           c
        //   331: bipush          6
        //   333: ishr           
        //   334: sipush          192
        //   337: ior            
        //   338: istore          byte$iv
        //   340: iconst_0       
        //   341: istore          $i$f$write
        //   343: aload           this_$iv
        //   345: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   348: aload           this_$iv
        //   350: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   353: istore          8
        //   355: aload           this_$iv
        //   357: iload           8
        //   359: iconst_1       
        //   360: iadd           
        //   361: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   364: iload           8
        //   366: iload           byte$iv
        //   368: i2b            
        //   369: bastore        
        //   370: nop            
        //   371: aload_0         /* this */
        //   372: astore          5
        //   374: iload           c
        //   376: bipush          63
        //   378: iand           
        //   379: sipush          128
        //   382: ior            
        //   383: istore          byte$iv
        //   385: iconst_0       
        //   386: istore          $i$f$write
        //   388: aload           this_$iv
        //   390: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   393: aload           this_$iv
        //   395: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   398: istore          8
        //   400: aload           this_$iv
        //   402: iload           8
        //   404: iconst_1       
        //   405: iadd           
        //   406: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   409: iload           8
        //   411: iload           byte$iv
        //   413: i2b            
        //   414: bastore        
        //   415: nop            
        //   416: iload_3         /* i */
        //   417: iinc            i, 1
        //   420: pop            
        //   421: goto            95
        //   424: iload           c
        //   426: ldc             55296
        //   428: if_icmplt       438
        //   431: iload           c
        //   433: ldc             57343
        //   435: if_icmple       623
        //   438: aload_0         /* this */
        //   439: astore          5
        //   441: iconst_3       
        //   442: istore          bytesCount$iv
        //   444: iconst_0       
        //   445: istore          $i$f$ensure
        //   447: aload           this_$iv
        //   449: astore          this_$iv$iv
        //   451: iconst_0       
        //   452: istore          $i$f$rest
        //   454: aload           this_$iv$iv
        //   456: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   459: arraylength    
        //   460: aload           this_$iv$iv
        //   462: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   465: isub           
        //   466: iload           bytesCount$iv
        //   468: if_icmpge       476
        //   471: aload           this_$iv
        //   473: invokespecial   kotlinx/serialization/json/internal/JsonToJavaStreamWriter.flush:()V
        //   476: nop            
        //   477: aload_0         /* this */
        //   478: astore          5
        //   480: iload           c
        //   482: bipush          12
        //   484: ishr           
        //   485: sipush          224
        //   488: ior            
        //   489: istore          byte$iv
        //   491: iconst_0       
        //   492: istore          $i$f$write
        //   494: aload           this_$iv
        //   496: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   499: aload           this_$iv
        //   501: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   504: istore          8
        //   506: aload           this_$iv
        //   508: iload           8
        //   510: iconst_1       
        //   511: iadd           
        //   512: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   515: iload           8
        //   517: iload           byte$iv
        //   519: i2b            
        //   520: bastore        
        //   521: nop            
        //   522: aload_0         /* this */
        //   523: astore          5
        //   525: iload           c
        //   527: bipush          6
        //   529: ishr           
        //   530: bipush          63
        //   532: iand           
        //   533: sipush          128
        //   536: ior            
        //   537: istore          byte$iv
        //   539: iconst_0       
        //   540: istore          $i$f$write
        //   542: aload           this_$iv
        //   544: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   547: aload           this_$iv
        //   549: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   552: istore          8
        //   554: aload           this_$iv
        //   556: iload           8
        //   558: iconst_1       
        //   559: iadd           
        //   560: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   563: iload           8
        //   565: iload           byte$iv
        //   567: i2b            
        //   568: bastore        
        //   569: nop            
        //   570: aload_0         /* this */
        //   571: astore          5
        //   573: iload           c
        //   575: bipush          63
        //   577: iand           
        //   578: sipush          128
        //   581: ior            
        //   582: istore          byte$iv
        //   584: iconst_0       
        //   585: istore          $i$f$write
        //   587: aload           this_$iv
        //   589: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   592: aload           this_$iv
        //   594: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   597: istore          8
        //   599: aload           this_$iv
        //   601: iload           8
        //   603: iconst_1       
        //   604: iadd           
        //   605: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   608: iload           8
        //   610: iload           byte$iv
        //   612: i2b            
        //   613: bastore        
        //   614: nop            
        //   615: iload_3         /* i */
        //   616: iinc            i, 1
        //   619: pop            
        //   620: goto            95
        //   623: iload_3         /* i */
        //   624: iconst_1       
        //   625: iadd           
        //   626: iload_2         /* count */
        //   627: if_icmpge       638
        //   630: aload_1         /* string */
        //   631: iload_3         /* i */
        //   632: iconst_1       
        //   633: iadd           
        //   634: caload         
        //   635: goto            639
        //   638: iconst_0       
        //   639: istore          low
        //   641: iload           c
        //   643: ldc             56319
        //   645: if_icmpgt       674
        //   648: ldc             56320
        //   650: iload           low
        //   652: if_icmpgt       670
        //   655: iload           low
        //   657: ldc             57344
        //   659: if_icmpge       666
        //   662: iconst_1       
        //   663: goto            671
        //   666: iconst_0       
        //   667: goto            671
        //   670: iconst_0       
        //   671: ifne            759
        //   674: aload_0         /* this */
        //   675: astore          6
        //   677: iconst_1       
        //   678: istore          bytesCount$iv
        //   680: iconst_0       
        //   681: istore          $i$f$ensure
        //   683: aload           this_$iv
        //   685: astore          this_$iv$iv
        //   687: iconst_0       
        //   688: istore          $i$f$rest
        //   690: aload           this_$iv$iv
        //   692: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   695: arraylength    
        //   696: aload           this_$iv$iv
        //   698: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   701: isub           
        //   702: iload           bytesCount$iv
        //   704: if_icmpge       712
        //   707: aload           this_$iv
        //   709: invokespecial   kotlinx/serialization/json/internal/JsonToJavaStreamWriter.flush:()V
        //   712: nop            
        //   713: aload_0         /* this */
        //   714: astore          6
        //   716: bipush          63
        //   718: istore          byte$iv
        //   720: iconst_0       
        //   721: istore          $i$f$write
        //   723: aload           this_$iv
        //   725: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   728: aload           this_$iv
        //   730: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   733: istore          9
        //   735: aload           this_$iv
        //   737: iload           9
        //   739: iconst_1       
        //   740: iadd           
        //   741: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   744: iload           9
        //   746: iload           byte$iv
        //   748: i2b            
        //   749: bastore        
        //   750: nop            
        //   751: iload_3         /* i */
        //   752: iinc            i, 1
        //   755: pop            
        //   756: goto            95
        //   759: ldc             65536
        //   761: iload           c
        //   763: sipush          1023
        //   766: iand           
        //   767: bipush          10
        //   769: ishl           
        //   770: iload           low
        //   772: sipush          1023
        //   775: iand           
        //   776: ior            
        //   777: iadd           
        //   778: istore          codePoint
        //   780: aload_0         /* this */
        //   781: astore          7
        //   783: iconst_4       
        //   784: istore          bytesCount$iv
        //   786: iconst_0       
        //   787: istore          $i$f$ensure
        //   789: aload           this_$iv
        //   791: astore          this_$iv$iv
        //   793: iconst_0       
        //   794: istore          $i$f$rest
        //   796: aload           this_$iv$iv
        //   798: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   801: arraylength    
        //   802: aload           this_$iv$iv
        //   804: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   807: isub           
        //   808: iload           bytesCount$iv
        //   810: if_icmpge       818
        //   813: aload           this_$iv
        //   815: invokespecial   kotlinx/serialization/json/internal/JsonToJavaStreamWriter.flush:()V
        //   818: nop            
        //   819: aload_0         /* this */
        //   820: astore          7
        //   822: iload           codePoint
        //   824: bipush          18
        //   826: ishr           
        //   827: sipush          240
        //   830: ior            
        //   831: istore          byte$iv
        //   833: iconst_0       
        //   834: istore          $i$f$write
        //   836: aload           this_$iv
        //   838: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   841: aload           this_$iv
        //   843: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   846: istore          10
        //   848: aload           this_$iv
        //   850: iload           10
        //   852: iconst_1       
        //   853: iadd           
        //   854: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   857: iload           10
        //   859: iload           byte$iv
        //   861: i2b            
        //   862: bastore        
        //   863: nop            
        //   864: aload_0         /* this */
        //   865: astore          7
        //   867: iload           codePoint
        //   869: bipush          12
        //   871: ishr           
        //   872: bipush          63
        //   874: iand           
        //   875: sipush          128
        //   878: ior            
        //   879: istore          byte$iv
        //   881: iconst_0       
        //   882: istore          $i$f$write
        //   884: aload           this_$iv
        //   886: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   889: aload           this_$iv
        //   891: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   894: istore          10
        //   896: aload           this_$iv
        //   898: iload           10
        //   900: iconst_1       
        //   901: iadd           
        //   902: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   905: iload           10
        //   907: iload           byte$iv
        //   909: i2b            
        //   910: bastore        
        //   911: nop            
        //   912: aload_0         /* this */
        //   913: astore          7
        //   915: iload           codePoint
        //   917: bipush          6
        //   919: ishr           
        //   920: bipush          63
        //   922: iand           
        //   923: sipush          128
        //   926: ior            
        //   927: istore          byte$iv
        //   929: iconst_0       
        //   930: istore          $i$f$write
        //   932: aload           this_$iv
        //   934: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   937: aload           this_$iv
        //   939: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   942: istore          10
        //   944: aload           this_$iv
        //   946: iload           10
        //   948: iconst_1       
        //   949: iadd           
        //   950: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   953: iload           10
        //   955: iload           byte$iv
        //   957: i2b            
        //   958: bastore        
        //   959: nop            
        //   960: aload_0         /* this */
        //   961: astore          7
        //   963: iload           codePoint
        //   965: bipush          63
        //   967: iand           
        //   968: sipush          128
        //   971: ior            
        //   972: istore          byte$iv
        //   974: iconst_0       
        //   975: istore          $i$f$write
        //   977: aload           this_$iv
        //   979: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   982: aload           this_$iv
        //   984: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   987: istore          10
        //   989: aload           this_$iv
        //   991: iload           10
        //   993: iconst_1       
        //   994: iadd           
        //   995: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   998: iload           10
        //  1000: iload           byte$iv
        //  1002: i2b            
        //  1003: bastore        
        //  1004: nop            
        //  1005: iinc            i, 2
        //  1008: iload_3         /* i */
        //  1009: pop            
        //  1010: goto            95
        //  1013: return         
        //    StackMapTable: 00 19 08 40 01 16 09 40 01 31 FC 00 01 01 FF 00 38 00 0A 07 00 02 07 00 7E 01 01 01 07 00 02 01 01 07 00 02 01 00 00 FF 00 43 00 0A 07 00 02 07 00 7E 01 01 01 01 00 01 00 01 00 00 FF 00 3A 00 05 07 00 02 07 00 7E 01 01 01 00 00 FF 00 2D 00 0A 07 00 02 07 00 7E 01 01 01 07 00 02 01 01 07 00 02 01 00 00 FF 00 62 00 05 07 00 02 07 00 7E 01 01 01 00 00 0D FF 00 25 00 0A 07 00 02 07 00 7E 01 01 01 07 00 02 01 01 07 00 02 01 00 00 FF 00 92 00 05 07 00 02 07 00 7E 01 01 01 00 00 0E 40 01 FC 00 1A 01 03 40 01 02 FF 00 25 00 0B 07 00 02 07 00 7E 01 01 01 01 07 00 02 01 01 07 00 02 01 00 00 FF 00 2E 00 06 07 00 02 07 00 7E 01 01 01 01 00 00 FF 00 3A 00 0C 07 00 02 07 00 7E 01 01 01 01 01 07 00 02 01 01 07 00 02 01 00 00 FF 00 C2 00 04 07 00 02 07 00 7E 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void writeUtf8CodePoint(final int codePoint) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iload_1         /* codePoint */
        //     2: sipush          128
        //     5: if_icmpge       73
        //     8: aload_0         /* this */
        //     9: astore_2       
        //    10: iconst_1       
        //    11: istore_3        /* bytesCount$iv */
        //    12: iconst_0       
        //    13: istore          $i$f$ensure
        //    15: aload_2         /* this_$iv */
        //    16: astore          this_$iv$iv
        //    18: iconst_0       
        //    19: istore          $i$f$rest
        //    21: aload           this_$iv$iv
        //    23: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //    26: arraylength    
        //    27: aload           this_$iv$iv
        //    29: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //    32: isub           
        //    33: iload_3         /* bytesCount$iv */
        //    34: if_icmpge       41
        //    37: aload_2         /* this_$iv */
        //    38: invokespecial   kotlinx/serialization/json/internal/JsonToJavaStreamWriter.flush:()V
        //    41: nop            
        //    42: aload_0         /* this */
        //    43: astore_2        /* this_$iv */
        //    44: iconst_0       
        //    45: istore_3        /* $i$f$write */
        //    46: aload_2         /* this_$iv */
        //    47: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //    50: aload_2         /* this_$iv */
        //    51: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //    54: istore          4
        //    56: aload_2         /* this_$iv */
        //    57: iload           4
        //    59: iconst_1       
        //    60: iadd           
        //    61: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //    64: iload           4
        //    66: iload_1         /* codePoint */
        //    67: i2b            
        //    68: bastore        
        //    69: nop            
        //    70: goto            674
        //    73: iload_1         /* codePoint */
        //    74: sipush          2048
        //    77: if_icmpge       193
        //    80: aload_0         /* this */
        //    81: astore_2       
        //    82: iconst_2       
        //    83: istore_3        /* bytesCount$iv */
        //    84: iconst_0       
        //    85: istore          $i$f$ensure
        //    87: aload_2         /* this_$iv */
        //    88: astore          this_$iv$iv
        //    90: iconst_0       
        //    91: istore          $i$f$rest
        //    93: aload           this_$iv$iv
        //    95: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //    98: arraylength    
        //    99: aload           this_$iv$iv
        //   101: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   104: isub           
        //   105: iload_3         /* bytesCount$iv */
        //   106: if_icmpge       113
        //   109: aload_2         /* this_$iv */
        //   110: invokespecial   kotlinx/serialization/json/internal/JsonToJavaStreamWriter.flush:()V
        //   113: nop            
        //   114: aload_0         /* this */
        //   115: astore_2       
        //   116: iload_1         /* codePoint */
        //   117: bipush          6
        //   119: ishr           
        //   120: sipush          192
        //   123: ior            
        //   124: istore_3        /* byte$iv */
        //   125: iconst_0       
        //   126: istore          $i$f$write
        //   128: aload_2         /* this_$iv */
        //   129: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   132: aload_2         /* this_$iv */
        //   133: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   136: istore          5
        //   138: aload_2         /* this_$iv */
        //   139: iload           5
        //   141: iconst_1       
        //   142: iadd           
        //   143: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   146: iload           5
        //   148: iload_3         /* byte$iv */
        //   149: i2b            
        //   150: bastore        
        //   151: nop            
        //   152: aload_0         /* this */
        //   153: astore_2       
        //   154: iload_1         /* codePoint */
        //   155: bipush          63
        //   157: iand           
        //   158: sipush          128
        //   161: ior            
        //   162: istore_3        /* byte$iv */
        //   163: iconst_0       
        //   164: istore          $i$f$write
        //   166: aload_2         /* this_$iv */
        //   167: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   170: aload_2         /* this_$iv */
        //   171: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   174: istore          5
        //   176: aload_2         /* this_$iv */
        //   177: iload           5
        //   179: iconst_1       
        //   180: iadd           
        //   181: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   184: iload           5
        //   186: iload_3         /* byte$iv */
        //   187: i2b            
        //   188: bastore        
        //   189: nop            
        //   190: goto            674
        //   193: ldc             55296
        //   195: iload_1         /* codePoint */
        //   196: if_icmpgt       213
        //   199: iload_1         /* codePoint */
        //   200: ldc             57344
        //   202: if_icmpge       209
        //   205: iconst_1       
        //   206: goto            214
        //   209: iconst_0       
        //   210: goto            214
        //   213: iconst_0       
        //   214: ifeq            286
        //   217: aload_0         /* this */
        //   218: astore_2       
        //   219: iconst_1       
        //   220: istore_3        /* bytesCount$iv */
        //   221: iconst_0       
        //   222: istore          $i$f$ensure
        //   224: aload_2         /* this_$iv */
        //   225: astore          this_$iv$iv
        //   227: iconst_0       
        //   228: istore          $i$f$rest
        //   230: aload           this_$iv$iv
        //   232: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   235: arraylength    
        //   236: aload           this_$iv$iv
        //   238: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   241: isub           
        //   242: iload_3         /* bytesCount$iv */
        //   243: if_icmpge       250
        //   246: aload_2         /* this_$iv */
        //   247: invokespecial   kotlinx/serialization/json/internal/JsonToJavaStreamWriter.flush:()V
        //   250: nop            
        //   251: aload_0         /* this */
        //   252: astore_2       
        //   253: bipush          63
        //   255: istore_3        /* byte$iv */
        //   256: iconst_0       
        //   257: istore          $i$f$write
        //   259: aload_2         /* this_$iv */
        //   260: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   263: aload_2         /* this_$iv */
        //   264: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   267: istore          5
        //   269: aload_2         /* this_$iv */
        //   270: iload           5
        //   272: iconst_1       
        //   273: iadd           
        //   274: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   277: iload           5
        //   279: iload_3         /* byte$iv */
        //   280: i2b            
        //   281: bastore        
        //   282: nop            
        //   283: goto            674
        //   286: iload_1         /* codePoint */
        //   287: ldc             65536
        //   289: if_icmpge       446
        //   292: aload_0         /* this */
        //   293: astore_2       
        //   294: iconst_3       
        //   295: istore_3        /* bytesCount$iv */
        //   296: iconst_0       
        //   297: istore          $i$f$ensure
        //   299: aload_2         /* this_$iv */
        //   300: astore          this_$iv$iv
        //   302: iconst_0       
        //   303: istore          $i$f$rest
        //   305: aload           this_$iv$iv
        //   307: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   310: arraylength    
        //   311: aload           this_$iv$iv
        //   313: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   316: isub           
        //   317: iload_3         /* bytesCount$iv */
        //   318: if_icmpge       325
        //   321: aload_2         /* this_$iv */
        //   322: invokespecial   kotlinx/serialization/json/internal/JsonToJavaStreamWriter.flush:()V
        //   325: nop            
        //   326: aload_0         /* this */
        //   327: astore_2       
        //   328: iload_1         /* codePoint */
        //   329: bipush          12
        //   331: ishr           
        //   332: sipush          224
        //   335: ior            
        //   336: istore_3        /* byte$iv */
        //   337: iconst_0       
        //   338: istore          $i$f$write
        //   340: aload_2         /* this_$iv */
        //   341: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   344: aload_2         /* this_$iv */
        //   345: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   348: istore          5
        //   350: aload_2         /* this_$iv */
        //   351: iload           5
        //   353: iconst_1       
        //   354: iadd           
        //   355: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   358: iload           5
        //   360: iload_3         /* byte$iv */
        //   361: i2b            
        //   362: bastore        
        //   363: nop            
        //   364: aload_0         /* this */
        //   365: astore_2       
        //   366: iload_1         /* codePoint */
        //   367: bipush          6
        //   369: ishr           
        //   370: bipush          63
        //   372: iand           
        //   373: sipush          128
        //   376: ior            
        //   377: istore_3        /* byte$iv */
        //   378: iconst_0       
        //   379: istore          $i$f$write
        //   381: aload_2         /* this_$iv */
        //   382: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   385: aload_2         /* this_$iv */
        //   386: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   389: istore          5
        //   391: aload_2         /* this_$iv */
        //   392: iload           5
        //   394: iconst_1       
        //   395: iadd           
        //   396: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   399: iload           5
        //   401: iload_3         /* byte$iv */
        //   402: i2b            
        //   403: bastore        
        //   404: nop            
        //   405: aload_0         /* this */
        //   406: astore_2       
        //   407: iload_1         /* codePoint */
        //   408: bipush          63
        //   410: iand           
        //   411: sipush          128
        //   414: ior            
        //   415: istore_3        /* byte$iv */
        //   416: iconst_0       
        //   417: istore          $i$f$write
        //   419: aload_2         /* this_$iv */
        //   420: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   423: aload_2         /* this_$iv */
        //   424: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   427: istore          5
        //   429: aload_2         /* this_$iv */
        //   430: iload           5
        //   432: iconst_1       
        //   433: iadd           
        //   434: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   437: iload           5
        //   439: iload_3         /* byte$iv */
        //   440: i2b            
        //   441: bastore        
        //   442: nop            
        //   443: goto            674
        //   446: iload_1         /* codePoint */
        //   447: ldc             1114111
        //   449: if_icmpgt       647
        //   452: aload_0         /* this */
        //   453: astore_2       
        //   454: iconst_4       
        //   455: istore_3        /* bytesCount$iv */
        //   456: iconst_0       
        //   457: istore          $i$f$ensure
        //   459: aload_2         /* this_$iv */
        //   460: astore          this_$iv$iv
        //   462: iconst_0       
        //   463: istore          $i$f$rest
        //   465: aload           this_$iv$iv
        //   467: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   470: arraylength    
        //   471: aload           this_$iv$iv
        //   473: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   476: isub           
        //   477: iload_3         /* bytesCount$iv */
        //   478: if_icmpge       485
        //   481: aload_2         /* this_$iv */
        //   482: invokespecial   kotlinx/serialization/json/internal/JsonToJavaStreamWriter.flush:()V
        //   485: nop            
        //   486: aload_0         /* this */
        //   487: astore_2       
        //   488: iload_1         /* codePoint */
        //   489: bipush          18
        //   491: ishr           
        //   492: sipush          240
        //   495: ior            
        //   496: istore_3        /* byte$iv */
        //   497: iconst_0       
        //   498: istore          $i$f$write
        //   500: aload_2         /* this_$iv */
        //   501: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   504: aload_2         /* this_$iv */
        //   505: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   508: istore          5
        //   510: aload_2         /* this_$iv */
        //   511: iload           5
        //   513: iconst_1       
        //   514: iadd           
        //   515: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   518: iload           5
        //   520: iload_3         /* byte$iv */
        //   521: i2b            
        //   522: bastore        
        //   523: nop            
        //   524: aload_0         /* this */
        //   525: astore_2       
        //   526: iload_1         /* codePoint */
        //   527: bipush          12
        //   529: ishr           
        //   530: bipush          63
        //   532: iand           
        //   533: sipush          128
        //   536: ior            
        //   537: istore_3        /* byte$iv */
        //   538: iconst_0       
        //   539: istore          $i$f$write
        //   541: aload_2         /* this_$iv */
        //   542: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   545: aload_2         /* this_$iv */
        //   546: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   549: istore          5
        //   551: aload_2         /* this_$iv */
        //   552: iload           5
        //   554: iconst_1       
        //   555: iadd           
        //   556: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   559: iload           5
        //   561: iload_3         /* byte$iv */
        //   562: i2b            
        //   563: bastore        
        //   564: nop            
        //   565: aload_0         /* this */
        //   566: astore_2       
        //   567: iload_1         /* codePoint */
        //   568: bipush          6
        //   570: ishr           
        //   571: bipush          63
        //   573: iand           
        //   574: sipush          128
        //   577: ior            
        //   578: istore_3        /* byte$iv */
        //   579: iconst_0       
        //   580: istore          $i$f$write
        //   582: aload_2         /* this_$iv */
        //   583: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   586: aload_2         /* this_$iv */
        //   587: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   590: istore          5
        //   592: aload_2         /* this_$iv */
        //   593: iload           5
        //   595: iconst_1       
        //   596: iadd           
        //   597: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   600: iload           5
        //   602: iload_3         /* byte$iv */
        //   603: i2b            
        //   604: bastore        
        //   605: nop            
        //   606: aload_0         /* this */
        //   607: astore_2       
        //   608: iload_1         /* codePoint */
        //   609: bipush          63
        //   611: iand           
        //   612: sipush          128
        //   615: ior            
        //   616: istore_3        /* byte$iv */
        //   617: iconst_0       
        //   618: istore          $i$f$write
        //   620: aload_2         /* this_$iv */
        //   621: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.buffer:[B
        //   624: aload_2         /* this_$iv */
        //   625: getfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   628: istore          5
        //   630: aload_2         /* this_$iv */
        //   631: iload           5
        //   633: iconst_1       
        //   634: iadd           
        //   635: putfield        kotlinx/serialization/json/internal/JsonToJavaStreamWriter.indexInBuffer:I
        //   638: iload           5
        //   640: iload_3         /* byte$iv */
        //   641: i2b            
        //   642: bastore        
        //   643: nop            
        //   644: goto            674
        //   647: new             Lkotlinx/serialization/json/internal/JsonEncodingException;
        //   650: dup            
        //   651: new             Ljava/lang/StringBuilder;
        //   654: dup            
        //   655: invokespecial   java/lang/StringBuilder.<init>:()V
        //   658: ldc             "Unexpected code point: "
        //   660: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   663: iload_1         /* codePoint */
        //   664: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   667: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   670: invokespecial   kotlinx/serialization/json/internal/JsonEncodingException.<init>:(Ljava/lang/String;)V
        //   673: athrow         
        //   674: return         
        //    StackMapTable: 00 0E FF 00 29 00 07 07 00 02 01 07 00 02 01 01 07 00 02 01 00 00 FF 00 1F 00 02 07 00 02 01 00 00 FF 00 27 00 07 07 00 02 01 07 00 02 01 01 07 00 02 01 00 00 FF 00 4F 00 02 07 00 02 01 00 00 0F 03 40 01 FF 00 23 00 07 07 00 02 01 07 00 02 01 01 07 00 02 01 00 00 FF 00 23 00 02 07 00 02 01 00 00 FF 00 26 00 07 07 00 02 01 07 00 02 01 01 07 00 02 01 00 00 FF 00 78 00 02 07 00 02 01 00 00 FF 00 26 00 07 07 00 02 01 07 00 02 01 01 07 00 02 01 00 00 FF 00 A1 00 02 07 00 02 01 00 00 FF 00 1A 00 07 07 00 02 01 07 00 02 01 01 00 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
