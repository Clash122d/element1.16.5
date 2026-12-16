// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.boundingbox;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.LinkedHashMap;
import java.util.Map;
import ac.vulcan.anticheat.Vulcan_Qh;
import org.bukkit.block.BlockFace;
import org.bukkit.util.NumberConversions;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.block.Block;
import java.util.Objects;
import org.bukkit.Location;
import ac.vulcan.anticheat.Vulcan__W;
import ac.vulcan.anticheat.Vulcan_sl;
import org.bukkit.util.Vector;
import org.bukkit.configuration.serialization.SerializableAs;
import org.bukkit.configuration.serialization.ConfigurationSerializable;

@SerializableAs("BoundingBox")
public class BoundingBox implements Cloneable, ConfigurationSerializable
{
    private double minX;
    private double minY;
    private double minZ;
    private double maxX;
    private double maxY;
    private double maxZ;
    private static final long a;
    
    @Vulcan_sl
    public static BoundingBox Vulcan_W(final short n, final int n2, @Vulcan_sl final Vector vector, @Vulcan_sl final Vector vector2, final short n3) {
        final long n4 = ((long)n << 48 | (long)n2 << 32 >>> 16 | (long)n3 << 48 >>> 48) ^ BoundingBox.a ^ 0x546F20851FAL;
        Vulcan__W.Vulcan_O(new Object[] { n4, vector, "Corner1 is null!" });
        Vulcan__W.Vulcan_O(new Object[] { n4, vector2, "Corner2 is null!" });
        return new BoundingBox(vector.getX(), vector.getY(), vector.getZ(), vector2.getX(), vector2.getY(), vector2.getZ());
    }
    
    @Vulcan_sl
    public static BoundingBox Vulcan_M(long n, @Vulcan_sl final Location location, @Vulcan_sl final Location location2) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x2C2D7A1ADEC9L;
        final long n3 = n2 ^ 0xFEDEB9A75C0L;
        Vulcan__W.Vulcan_O(new Object[] { n3, location, "Corner1 is null!" });
        Vulcan__W.Vulcan_O(new Object[] { n3, location2, "Corner2 is null!" });
        Vulcan__W.Vulcan_e(new Object[] { Objects.equals(location.getWorld(), location2.getWorld()), "Locations from different worlds!", l });
        return new BoundingBox(location.getX(), location.getY(), location.getZ(), location2.getX(), location2.getY(), location2.getZ());
    }
    
    @Vulcan_sl
    public static BoundingBox Vulcan_d(long n, @Vulcan_sl final Block block, @Vulcan_sl final Block block2) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x1272321DE4FFL;
        final long n3 = n2 ^ 0x31B2A39D4FF6L;
        Vulcan__W.Vulcan_O(new Object[] { n3, block, "Corner1 is null!" });
        Vulcan__W.Vulcan_O(new Object[] { n3, block2, "Corner2 is null!" });
        Vulcan__W.Vulcan_e(new Object[] { Objects.equals(block.getWorld(), block2.getWorld()), "Blocks from different worlds!", l });
        final int x = block.getX();
        final int y = block.getY();
        final int z = block.getZ();
        final int x2 = block2.getX();
        final int y2 = block2.getY();
        final int z2 = block2.getZ();
        RayTraceResult.Vulcan_l();
        final int min = Math.min(x, x2);
        final int min2 = Math.min(y, y2);
        final int min3 = Math.min(z, z2);
        final int n4 = Math.max(x, x2) + 1;
        final int n5 = Math.max(y, y2) + 1;
        final int n6 = Math.max(z, z2) + 1;
        BoundingBox boundingBox;
        try {
            boundingBox = new BoundingBox(min, min2, min3, n4, n5, n6);
            if (AbstractCheck.Vulcan_U() == 0) {
                RayTraceResult.Vulcan_M(new String[1]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return boundingBox;
    }
    
    @Vulcan_sl
    public static BoundingBox Vulcan_T(@Vulcan_sl final Block block, long n) {
        n ^= BoundingBox.a;
        Vulcan__W.Vulcan_O(new Object[] { n ^ 0x20CC1518F84BL, block, "Block is null!" });
        return new BoundingBox(block.getX(), block.getY(), block.getZ(), block.getX() + 1, block.getY() + 1, block.getZ() + 1);
    }
    
    @Vulcan_sl
    public static BoundingBox Vulcan_O(long n, @Vulcan_sl final Vector vector, final double n2, final double n3, final double n4) {
        n ^= BoundingBox.a;
        Vulcan__W.Vulcan_O(new Object[] { n ^ 0x1BC71880C1L, vector, "Center is null!" });
        return new BoundingBox(vector.getX() - n2, vector.getY() - n3, vector.getZ() - n4, vector.getX() + n2, vector.getY() + n3, vector.getZ() + n4);
    }
    
    @Vulcan_sl
    public static BoundingBox Vulcan_Y(final long n, @Vulcan_sl final Location location, final int n2, final double n3, final double n4, final double n5) {
        Vulcan__W.Vulcan_O(new Object[] { (n << 32 | (long)n2 << 32 >>> 32) ^ BoundingBox.a ^ 0x5290884FDBC8L, location, "Center is null!" });
        return new BoundingBox(location.getX() - n3, location.getY() - n4, location.getZ() - n5, location.getX() + n3, location.getY() + n4, location.getZ() + n5);
    }
    
    public BoundingBox() {
        this.Vulcan_B(new Object[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0 });
    }
    
    public BoundingBox(final double d, final double d2, final double d3, final double d4, final double d5, final double d6) {
        this.Vulcan_B(new Object[] { d, d2, d3, d4, d5, d6 });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_B(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        final double doubleValue4 = (double)array[3];
        final double doubleValue5 = (double)array[4];
        final double doubleValue6 = (double)array[5];
        NumberConversions.checkFinite(doubleValue, "x1 not finite");
        NumberConversions.checkFinite(doubleValue2, "y1 not finite");
        NumberConversions.checkFinite(doubleValue3, "z1 not finite");
        NumberConversions.checkFinite(doubleValue4, "x2 not finite");
        NumberConversions.checkFinite(doubleValue5, "y2 not finite");
        NumberConversions.checkFinite(doubleValue6, "z2 not finite");
        this.minX = Math.min(doubleValue, doubleValue4);
        this.minY = Math.min(doubleValue2, doubleValue5);
        this.minZ = Math.min(doubleValue3, doubleValue6);
        this.maxX = Math.max(doubleValue, doubleValue4);
        this.maxY = Math.max(doubleValue2, doubleValue5);
        this.maxZ = Math.max(doubleValue3, doubleValue6);
        return this;
    }
    
    public double Vulcan_L(final Object[] array) {
        return this.minX;
    }
    
    public double Vulcan_V(final Object[] array) {
        return this.minY;
    }
    
    public double Vulcan_S(final Object[] array) {
        return this.minZ;
    }
    
    @Vulcan_sl
    public Vector Vulcan_P(final Object[] array) {
        return new Vector(this.minX, this.minY, this.minZ);
    }
    
    public double Vulcan_j(final Object[] array) {
        return this.maxX;
    }
    
    public double Vulcan_w(final Object[] array) {
        return this.maxY;
    }
    
    public double Vulcan_J(final Object[] array) {
        return this.maxZ;
    }
    
    @Vulcan_sl
    public Vector Vulcan_d(final Object[] array) {
        return new Vector(this.maxX, this.maxY, this.maxZ);
    }
    
    public double Vulcan_Z(final Object[] array) {
        return this.maxX - this.minX;
    }
    
    public double Vulcan_z(final Object[] array) {
        return this.maxZ - this.minZ;
    }
    
    public double Vulcan_e(final Object[] array) {
        return this.maxY - this.minY;
    }
    
    public double Vulcan_H(final Object[] array) {
        return this.Vulcan_e(new Object[0]) * this.Vulcan_Z(new Object[0]) * this.Vulcan_z(new Object[0]);
    }
    
    public double Vulcan_D(final Object[] array) {
        return this.minX + this.Vulcan_Z(new Object[0]) * 0.5;
    }
    
    public double Vulcan_f(final Object[] array) {
        return this.minY + this.Vulcan_e(new Object[0]) * 0.5;
    }
    
    public double Vulcan_u(final Object[] array) {
        return this.minZ + this.Vulcan_z(new Object[0]) * 0.5;
    }
    
    @Vulcan_sl
    public Vector Vulcan_A(final Object[] array) {
        return new Vector(this.Vulcan_D(new Object[0]), this.Vulcan_f(new Object[0]), this.Vulcan_u(new Object[0]));
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_V(final int n, @Vulcan_sl final BoundingBox boundingBox, final int n2, final int n3) {
        Vulcan__W.Vulcan_O(new Object[] { ((long)n << 32 | (long)n2 << 48 >>> 32 | (long)n3 << 48 >>> 48) ^ BoundingBox.a ^ 0x42887FAB8551L, boundingBox, "Other bounding box is null!" });
        return this.Vulcan_B(new Object[] { boundingBox.Vulcan_L(new Object[0]), boundingBox.Vulcan_V(new Object[0]), boundingBox.Vulcan_S(new Object[0]), boundingBox.Vulcan_j(new Object[0]), boundingBox.Vulcan_w(new Object[0]), boundingBox.Vulcan_J(new Object[0]) });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_S(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Double;
        //     7: invokevirtual   java/lang/Double.doubleValue:()D
        //    10: dstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Double;
        //    17: invokevirtual   java/lang/Double.doubleValue:()D
        //    20: dstore          4
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Long;
        //    28: invokevirtual   java/lang/Long.longValue:()J
        //    31: lstore          6
        //    33: dup            
        //    34: iconst_3       
        //    35: aaload         
        //    36: checkcast       Ljava/lang/Double;
        //    39: invokevirtual   java/lang/Double.doubleValue:()D
        //    42: dstore          8
        //    44: dup            
        //    45: iconst_4       
        //    46: aaload         
        //    47: checkcast       Ljava/lang/Double;
        //    50: invokevirtual   java/lang/Double.doubleValue:()D
        //    53: dstore          10
        //    55: dup            
        //    56: iconst_5       
        //    57: aaload         
        //    58: checkcast       Ljava/lang/Double;
        //    61: invokevirtual   java/lang/Double.doubleValue:()D
        //    64: dstore          12
        //    66: dup            
        //    67: bipush          6
        //    69: aaload         
        //    70: checkcast       Ljava/lang/Double;
        //    73: invokevirtual   java/lang/Double.doubleValue:()D
        //    76: dstore          14
        //    78: pop            
        //    79: getstatic       io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:J
        //    82: lload           6
        //    84: lxor           
        //    85: lstore          6
        //    87: invokestatic    io/github/repooper/packetevents/utils/boundingbox/RayTraceResult.Vulcan_l:()[Ljava/lang/String;
        //    90: astore          16
        //    92: dload_2        
        //    93: dconst_0       
        //    94: aload           16
        //    96: ifnonnull       258
        //    99: dcmpl          
        //   100: ifne            253
        //   103: goto            110
        //   106: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: dload           4
        //   112: dconst_0       
        //   113: aload           16
        //   115: ifnonnull       258
        //   118: goto            125
        //   121: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   124: athrow         
        //   125: dcmpl          
        //   126: ifne            253
        //   129: goto            136
        //   132: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   135: athrow         
        //   136: dload           8
        //   138: dconst_0       
        //   139: aload           16
        //   141: ifnonnull       258
        //   144: goto            151
        //   147: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   150: athrow         
        //   151: dcmpl          
        //   152: ifne            253
        //   155: goto            162
        //   158: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   161: athrow         
        //   162: dload           10
        //   164: dconst_0       
        //   165: aload           16
        //   167: ifnonnull       258
        //   170: goto            177
        //   173: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   176: athrow         
        //   177: dcmpl          
        //   178: ifne            253
        //   181: goto            188
        //   184: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   187: athrow         
        //   188: dload           12
        //   190: dconst_0       
        //   191: aload           16
        //   193: ifnonnull       258
        //   196: goto            203
        //   199: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   202: athrow         
        //   203: dcmpl          
        //   204: ifne            253
        //   207: goto            214
        //   210: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   213: athrow         
        //   214: dload           14
        //   216: lload           6
        //   218: lconst_0       
        //   219: lcmp           
        //   220: iflt            259
        //   223: dconst_0       
        //   224: aload           16
        //   226: ifnonnull       258
        //   229: goto            236
        //   232: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   235: athrow         
        //   236: dcmpl          
        //   237: ifne            253
        //   240: goto            247
        //   243: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   246: athrow         
        //   247: aload_0        
        //   248: areturn        
        //   249: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   252: athrow         
        //   253: aload_0        
        //   254: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.minX:D
        //   257: dload_2        
        //   258: dsub           
        //   259: dstore          17
        //   261: aload_0        
        //   262: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.minY:D
        //   265: dload           4
        //   267: dsub           
        //   268: dstore          19
        //   270: aload_0        
        //   271: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.minZ:D
        //   274: dload           8
        //   276: dsub           
        //   277: dstore          21
        //   279: aload_0        
        //   280: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.maxX:D
        //   283: dload           10
        //   285: dadd           
        //   286: dstore          23
        //   288: aload_0        
        //   289: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.maxY:D
        //   292: dload           12
        //   294: dadd           
        //   295: dstore          25
        //   297: aload_0        
        //   298: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.maxZ:D
        //   301: dload           14
        //   303: dadd           
        //   304: dstore          27
        //   306: dload           17
        //   308: dload           23
        //   310: dcmpl          
        //   311: aload           16
        //   313: lload           6
        //   315: lconst_0       
        //   316: lcmp           
        //   317: iflt            444
        //   320: ifnonnull       435
        //   323: ifle            430
        //   326: goto            333
        //   329: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   332: athrow         
        //   333: aload_0        
        //   334: iconst_0       
        //   335: anewarray       Ljava/lang/Object;
        //   338: invokevirtual   io/github/repooper/packetevents/utils/boundingbox/BoundingBox.Vulcan_D:([Ljava/lang/Object;)D
        //   341: dstore          29
        //   343: dload           23
        //   345: dload           29
        //   347: dcmpl          
        //   348: aload           16
        //   350: ifnonnull       403
        //   353: iflt            379
        //   356: goto            363
        //   359: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   362: athrow         
        //   363: dload           23
        //   365: lload           6
        //   367: lconst_0       
        //   368: lcmp           
        //   369: iflt            432
        //   372: dstore          17
        //   374: aload           16
        //   376: ifnull          430
        //   379: dload           17
        //   381: aload           16
        //   383: ifnonnull       428
        //   386: goto            393
        //   389: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   392: athrow         
        //   393: dload           29
        //   395: dcmpg          
        //   396: goto            403
        //   399: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   402: athrow         
        //   403: ifgt            422
        //   406: dload           17
        //   408: lload           6
        //   410: lconst_0       
        //   411: lcmp           
        //   412: iflt            432
        //   415: dstore          23
        //   417: aload           16
        //   419: ifnull          430
        //   422: dload           29
        //   424: dstore          17
        //   426: dload           29
        //   428: dstore          23
        //   430: dload           19
        //   432: dload           25
        //   434: dcmpl          
        //   435: lload           6
        //   437: lconst_0       
        //   438: lcmp           
        //   439: ifle            571
        //   442: aload           16
        //   444: ifnonnull       571
        //   447: ifle            554
        //   450: goto            457
        //   453: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   456: athrow         
        //   457: aload_0        
        //   458: iconst_0       
        //   459: anewarray       Ljava/lang/Object;
        //   462: invokevirtual   io/github/repooper/packetevents/utils/boundingbox/BoundingBox.Vulcan_f:([Ljava/lang/Object;)D
        //   465: dstore          29
        //   467: dload           25
        //   469: dload           29
        //   471: dcmpl          
        //   472: aload           16
        //   474: ifnonnull       527
        //   477: iflt            503
        //   480: goto            487
        //   483: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   486: athrow         
        //   487: dload           25
        //   489: dstore          19
        //   491: lload           6
        //   493: lconst_0       
        //   494: lcmp           
        //   495: iflt            554
        //   498: aload           16
        //   500: ifnull          554
        //   503: dload           19
        //   505: aload           16
        //   507: ifnonnull       552
        //   510: goto            517
        //   513: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   516: athrow         
        //   517: dload           29
        //   519: dcmpg          
        //   520: goto            527
        //   523: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   526: athrow         
        //   527: ifgt            546
        //   530: dload           19
        //   532: dstore          25
        //   534: lload           6
        //   536: lconst_0       
        //   537: lcmp           
        //   538: iflt            554
        //   541: aload           16
        //   543: ifnull          554
        //   546: dload           29
        //   548: dstore          19
        //   550: dload           29
        //   552: dstore          25
        //   554: dload           21
        //   556: aload           16
        //   558: ifnonnull       589
        //   561: dload           27
        //   563: dcmpl          
        //   564: goto            571
        //   567: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   570: athrow         
        //   571: ifle            678
        //   574: aload_0        
        //   575: iconst_0       
        //   576: anewarray       Ljava/lang/Object;
        //   579: invokevirtual   io/github/repooper/packetevents/utils/boundingbox/BoundingBox.Vulcan_u:([Ljava/lang/Object;)D
        //   582: goto            589
        //   585: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   588: athrow         
        //   589: dstore          29
        //   591: dload           27
        //   593: dload           29
        //   595: dcmpl          
        //   596: aload           16
        //   598: ifnonnull       651
        //   601: iflt            627
        //   604: goto            611
        //   607: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   610: athrow         
        //   611: dload           27
        //   613: dstore          21
        //   615: lload           6
        //   617: lconst_0       
        //   618: lcmp           
        //   619: ifle            627
        //   622: aload           16
        //   624: ifnull          678
        //   627: dload           21
        //   629: aload           16
        //   631: ifnonnull       676
        //   634: goto            641
        //   637: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   640: athrow         
        //   641: dload           29
        //   643: dcmpg          
        //   644: goto            651
        //   647: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   650: athrow         
        //   651: ifgt            670
        //   654: dload           21
        //   656: dstore          27
        //   658: lload           6
        //   660: lconst_0       
        //   661: lcmp           
        //   662: iflt            674
        //   665: aload           16
        //   667: ifnull          678
        //   670: dload           29
        //   672: dstore          21
        //   674: dload           29
        //   676: dstore          27
        //   678: aload_0        
        //   679: dload           17
        //   681: dload           19
        //   683: dload           21
        //   685: dload           23
        //   687: dload           25
        //   689: dload           27
        //   691: bipush          6
        //   693: anewarray       Ljava/lang/Object;
        //   696: dup_x2         
        //   697: dup_x2         
        //   698: pop            
        //   699: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   702: iconst_5       
        //   703: swap           
        //   704: aastore        
        //   705: dup_x2         
        //   706: dup_x2         
        //   707: pop            
        //   708: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   711: iconst_4       
        //   712: swap           
        //   713: aastore        
        //   714: dup_x2         
        //   715: dup_x2         
        //   716: pop            
        //   717: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   720: iconst_3       
        //   721: swap           
        //   722: aastore        
        //   723: dup_x2         
        //   724: dup_x2         
        //   725: pop            
        //   726: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   729: iconst_2       
        //   730: swap           
        //   731: aastore        
        //   732: dup_x2         
        //   733: dup_x2         
        //   734: pop            
        //   735: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   738: iconst_1       
        //   739: swap           
        //   740: aastore        
        //   741: dup_x2         
        //   742: dup_x2         
        //   743: pop            
        //   744: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   747: iconst_0       
        //   748: swap           
        //   749: aastore        
        //   750: invokevirtual   io/github/repooper/packetevents/utils/boundingbox/BoundingBox.Vulcan_B:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/boundingbox/BoundingBox;
        //   753: areturn        
        //    RuntimeInvisibleTypeAnnotations: 00 01 14 00 00 18 00 00
        //    StackMapTable: 00 44 FF 00 6A 00 0A 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 00 01 07 00 5F 03 4A 07 00 5F FF 00 03 00 0A 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 00 02 03 03 46 07 00 5F 03 4A 07 00 5F FF 00 03 00 0A 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 00 02 03 03 46 07 00 5F 03 4A 07 00 5F FF 00 03 00 0A 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 00 02 03 03 46 07 00 5F 03 4A 07 00 5F FF 00 03 00 0A 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 00 02 03 03 46 07 00 5F 03 51 07 00 5F FF 00 03 00 0A 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 00 02 03 03 46 07 00 5F 03 41 07 00 5F 03 FF 00 04 00 0A 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 00 02 03 03 40 03 FF 00 45 00 10 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 03 03 03 03 03 03 00 01 07 00 5F 03 FF 00 19 00 11 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 03 03 03 03 03 03 03 00 01 07 00 5F 03 0F 49 07 00 5F 43 03 45 07 00 5F 43 01 12 45 03 FA 00 01 41 03 42 01 FF 00 08 00 10 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 03 03 03 03 03 03 00 02 01 07 00 8A 48 07 00 5F 03 FF 00 19 00 11 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 03 03 03 03 03 03 03 00 01 07 00 5F 03 0F 49 07 00 5F 43 03 45 07 00 5F 43 01 12 45 03 FA 00 01 4C 07 00 5F 43 01 4D 07 00 5F 43 03 FF 00 11 00 11 07 00 02 07 01 06 03 03 04 03 03 03 03 07 00 8A 03 03 03 03 03 03 03 00 01 07 00 5F 03 0F 49 07 00 5F 43 03 45 07 00 5F 43 01 12 03 41 03 FA 00 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  92     103    106    110    Ljava/lang/RuntimeException;
        //  99     118    121    125    Ljava/lang/RuntimeException;
        //  110    129    132    136    Ljava/lang/RuntimeException;
        //  125    144    147    151    Ljava/lang/RuntimeException;
        //  136    155    158    162    Ljava/lang/RuntimeException;
        //  151    170    173    177    Ljava/lang/RuntimeException;
        //  162    181    184    188    Ljava/lang/RuntimeException;
        //  177    196    199    203    Ljava/lang/RuntimeException;
        //  188    207    210    214    Ljava/lang/RuntimeException;
        //  203    229    232    236    Ljava/lang/RuntimeException;
        //  214    240    243    247    Ljava/lang/RuntimeException;
        //  236    249    249    253    Ljava/lang/RuntimeException;
        //  306    326    329    333    Ljava/lang/RuntimeException;
        //  343    356    359    363    Ljava/lang/RuntimeException;
        //  374    386    389    393    Ljava/lang/RuntimeException;
        //  379    396    399    403    Ljava/lang/RuntimeException;
        //  435    450    453    457    Ljava/lang/RuntimeException;
        //  467    480    483    487    Ljava/lang/RuntimeException;
        //  491    510    513    517    Ljava/lang/RuntimeException;
        //  503    520    523    527    Ljava/lang/RuntimeException;
        //  554    564    567    571    Ljava/lang/RuntimeException;
        //  571    582    585    589    Ljava/lang/RuntimeException;
        //  591    604    607    611    Ljava/lang/RuntimeException;
        //  615    634    637    641    Ljava/lang/RuntimeException;
        //  627    644    647    651    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0110:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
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
    
    @Vulcan_sl
    public BoundingBox Vulcan_D(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final long longValue = (long)array[2];
        final double doubleValue3 = (double)array[3];
        return this.Vulcan_S(new Object[] { doubleValue, doubleValue2, BoundingBox.a ^ longValue ^ 0x27DD042568FBL, doubleValue3, doubleValue, doubleValue2, doubleValue3 });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_O(long n, @Vulcan_sl final Vector vector) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x3CC86298CB48L;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x54A4FED2CEDBL, vector, "Expansion is null!" });
        final double x = vector.getX();
        final double y = vector.getY();
        final double z = vector.getZ();
        return this.Vulcan_S(new Object[] { x, y, l, z, x, y, z });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_g(final Object[] array) {
        final long longValue = (long)array[0];
        final double doubleValue = (double)array[1];
        return this.Vulcan_S(new Object[] { doubleValue, doubleValue, BoundingBox.a ^ longValue ^ 0x6A940DBFA91CL, doubleValue, doubleValue, doubleValue, doubleValue });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_Y(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Double;
        //     7: invokevirtual   java/lang/Double.doubleValue:()D
        //    10: dstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Double;
        //    17: invokevirtual   java/lang/Double.doubleValue:()D
        //    20: dstore          4
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Long;
        //    28: invokevirtual   java/lang/Long.longValue:()J
        //    31: lstore          6
        //    33: dup            
        //    34: iconst_3       
        //    35: aaload         
        //    36: checkcast       Ljava/lang/Double;
        //    39: invokevirtual   java/lang/Double.doubleValue:()D
        //    42: dstore          8
        //    44: dup            
        //    45: iconst_4       
        //    46: aaload         
        //    47: checkcast       Ljava/lang/Double;
        //    50: invokevirtual   java/lang/Double.doubleValue:()D
        //    53: dstore          10
        //    55: pop            
        //    56: getstatic       io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:J
        //    59: lload           6
        //    61: lxor           
        //    62: lstore          6
        //    64: lload           6
        //    66: dup2           
        //    67: ldc2_w          25731758714957
        //    70: lxor           
        //    71: lstore          12
        //    73: pop2           
        //    74: invokestatic    io/github/repooper/packetevents/utils/boundingbox/RayTraceResult.Vulcan_l:()[Ljava/lang/String;
        //    77: astore          14
        //    79: dload           10
        //    81: dconst_0       
        //    82: dcmpl          
        //    83: aload           14
        //    85: ifnonnull       107
        //    88: ifne            104
        //    91: goto            98
        //    94: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    97: athrow         
        //    98: aload_0        
        //    99: areturn        
        //   100: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   103: athrow         
        //   104: dload_2        
        //   105: dconst_0       
        //   106: dcmpl          
        //   107: aload           14
        //   109: ifnonnull       209
        //   112: ifne            187
        //   115: goto            122
        //   118: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   121: athrow         
        //   122: dload           4
        //   124: dconst_0       
        //   125: dcmpl          
        //   126: aload           14
        //   128: ifnonnull       209
        //   131: goto            138
        //   134: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: ifne            187
        //   141: goto            148
        //   144: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   147: athrow         
        //   148: dload           8
        //   150: dconst_0       
        //   151: dcmpl          
        //   152: lload           6
        //   154: lconst_0       
        //   155: lcmp           
        //   156: iflt            209
        //   159: aload           14
        //   161: ifnonnull       209
        //   164: goto            171
        //   167: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   170: athrow         
        //   171: ifne            187
        //   174: goto            181
        //   177: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: aload_0        
        //   182: areturn        
        //   183: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   186: athrow         
        //   187: dload_2        
        //   188: lload           6
        //   190: lconst_0       
        //   191: lcmp           
        //   192: ifle            224
        //   195: dconst_0       
        //   196: aload           14
        //   198: ifnonnull       223
        //   201: dcmpg          
        //   202: goto            209
        //   205: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   208: athrow         
        //   209: ifge            227
        //   212: dload_2        
        //   213: dneg           
        //   214: dload           10
        //   216: goto            223
        //   219: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   222: athrow         
        //   223: dmul           
        //   224: goto            228
        //   227: dconst_0       
        //   228: dstore          15
        //   230: dload           4
        //   232: lload           6
        //   234: lconst_0       
        //   235: lcmp           
        //   236: iflt            269
        //   239: dconst_0       
        //   240: aload           14
        //   242: ifnonnull       268
        //   245: dcmpg          
        //   246: ifge            272
        //   249: goto            256
        //   252: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   255: athrow         
        //   256: dload           4
        //   258: dneg           
        //   259: dload           10
        //   261: goto            268
        //   264: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   267: athrow         
        //   268: dmul           
        //   269: goto            273
        //   272: dconst_0       
        //   273: dstore          17
        //   275: dload           8
        //   277: lload           6
        //   279: lconst_0       
        //   280: lcmp           
        //   281: iflt            314
        //   284: dconst_0       
        //   285: aload           14
        //   287: ifnonnull       313
        //   290: dcmpg          
        //   291: ifge            317
        //   294: goto            301
        //   297: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   300: athrow         
        //   301: dload           8
        //   303: dneg           
        //   304: dload           10
        //   306: goto            313
        //   309: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   312: athrow         
        //   313: dmul           
        //   314: goto            318
        //   317: dconst_0       
        //   318: dstore          19
        //   320: dload_2        
        //   321: lload           6
        //   323: lconst_0       
        //   324: lcmp           
        //   325: iflt            356
        //   328: dconst_0       
        //   329: aload           14
        //   331: ifnonnull       355
        //   334: dcmpl          
        //   335: ifle            359
        //   338: goto            345
        //   341: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   344: athrow         
        //   345: dload_2        
        //   346: dload           10
        //   348: goto            355
        //   351: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   354: athrow         
        //   355: dmul           
        //   356: goto            360
        //   359: dconst_0       
        //   360: dstore          21
        //   362: dload           4
        //   364: lload           6
        //   366: lconst_0       
        //   367: lcmp           
        //   368: iflt            400
        //   371: dconst_0       
        //   372: aload           14
        //   374: ifnonnull       399
        //   377: dcmpl          
        //   378: ifle            403
        //   381: goto            388
        //   384: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   387: athrow         
        //   388: dload           4
        //   390: dload           10
        //   392: goto            399
        //   395: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   398: athrow         
        //   399: dmul           
        //   400: goto            404
        //   403: dconst_0       
        //   404: dstore          23
        //   406: dload           8
        //   408: lload           6
        //   410: lconst_0       
        //   411: lcmp           
        //   412: iflt            444
        //   415: dconst_0       
        //   416: aload           14
        //   418: ifnonnull       443
        //   421: dcmpl          
        //   422: ifle            447
        //   425: goto            432
        //   428: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   431: athrow         
        //   432: dload           8
        //   434: dload           10
        //   436: goto            443
        //   439: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   442: athrow         
        //   443: dmul           
        //   444: goto            448
        //   447: dconst_0       
        //   448: dstore          25
        //   450: aload_0        
        //   451: dload           15
        //   453: dload           17
        //   455: lload           12
        //   457: dload           19
        //   459: dload           21
        //   461: dload           23
        //   463: dload           25
        //   465: bipush          7
        //   467: anewarray       Ljava/lang/Object;
        //   470: dup_x2         
        //   471: dup_x2         
        //   472: pop            
        //   473: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   476: bipush          6
        //   478: swap           
        //   479: aastore        
        //   480: dup_x2         
        //   481: dup_x2         
        //   482: pop            
        //   483: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   486: iconst_5       
        //   487: swap           
        //   488: aastore        
        //   489: dup_x2         
        //   490: dup_x2         
        //   491: pop            
        //   492: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   495: iconst_4       
        //   496: swap           
        //   497: aastore        
        //   498: dup_x2         
        //   499: dup_x2         
        //   500: pop            
        //   501: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   504: iconst_3       
        //   505: swap           
        //   506: aastore        
        //   507: dup_x2         
        //   508: dup_x2         
        //   509: pop            
        //   510: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   513: iconst_2       
        //   514: swap           
        //   515: aastore        
        //   516: dup_x2         
        //   517: dup_x2         
        //   518: pop            
        //   519: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   522: iconst_1       
        //   523: swap           
        //   524: aastore        
        //   525: dup_x2         
        //   526: dup_x2         
        //   527: pop            
        //   528: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   531: iconst_0       
        //   532: swap           
        //   533: aastore        
        //   534: invokevirtual   io/github/repooper/packetevents/utils/boundingbox/BoundingBox.Vulcan_S:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/boundingbox/BoundingBox;
        //   537: areturn        
        //    RuntimeInvisibleTypeAnnotations: 00 01 14 00 00 18 00 00
        //    StackMapTable: 00 3B FF 00 5E 00 09 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 00 01 07 00 5F 03 41 07 00 5F 03 42 01 4A 07 00 5F 03 4B 07 00 5F 43 01 45 07 00 5F 03 52 07 00 5F 43 01 45 07 00 5F 03 41 07 00 5F 03 51 07 00 5F 43 01 49 07 00 5F FF 00 03 00 09 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 00 02 03 03 40 03 02 40 03 FF 00 17 00 0A 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 03 00 01 07 00 5F 03 47 07 00 5F FF 00 03 00 0A 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 03 00 02 03 03 40 03 02 40 03 FF 00 17 00 0B 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 03 03 00 01 07 00 5F 03 47 07 00 5F FF 00 03 00 0B 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 03 03 00 02 03 03 40 03 02 40 03 FF 00 16 00 0C 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 03 03 03 00 01 07 00 5F 03 45 07 00 5F FF 00 03 00 0C 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 03 03 03 00 02 03 03 40 03 02 40 03 FF 00 17 00 0D 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 03 03 03 03 00 01 07 00 5F 03 46 07 00 5F FF 00 03 00 0D 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 03 03 03 03 00 02 03 03 40 03 02 40 03 FF 00 17 00 0E 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 03 03 03 03 03 00 01 07 00 5F 03 46 07 00 5F FF 00 03 00 0E 07 00 02 07 01 06 03 03 04 03 03 04 07 00 8A 03 03 03 03 03 00 02 03 03 40 03 02 40 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  79     91     94     98     Ljava/lang/RuntimeException;
        //  88     100    100    104    Ljava/lang/RuntimeException;
        //  107    115    118    122    Ljava/lang/RuntimeException;
        //  112    131    134    138    Ljava/lang/RuntimeException;
        //  122    141    144    148    Ljava/lang/RuntimeException;
        //  138    164    167    171    Ljava/lang/RuntimeException;
        //  148    174    177    181    Ljava/lang/RuntimeException;
        //  171    183    183    187    Ljava/lang/RuntimeException;
        //  187    202    205    209    Ljava/lang/RuntimeException;
        //  209    216    219    223    Ljava/lang/RuntimeException;
        //  230    249    252    256    Ljava/lang/RuntimeException;
        //  245    261    264    268    Ljava/lang/RuntimeException;
        //  275    294    297    301    Ljava/lang/RuntimeException;
        //  290    306    309    313    Ljava/lang/RuntimeException;
        //  320    338    341    345    Ljava/lang/RuntimeException;
        //  334    348    351    355    Ljava/lang/RuntimeException;
        //  362    381    384    388    Ljava/lang/RuntimeException;
        //  377    392    395    399    Ljava/lang/RuntimeException;
        //  406    425    428    432    Ljava/lang/RuntimeException;
        //  421    436    439    443    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0122:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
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
    
    @Vulcan_sl
    public BoundingBox Vulcan_R(@Vulcan_sl final Vector vector, long n, final double d) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x78B25ABF62FEL;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x70A86547D41DL, vector, "Direction is null!" });
        return this.Vulcan_Y(new Object[] { vector.getX(), vector.getY(), l, vector.getZ(), d });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_Y(@Vulcan_sl final BlockFace blockFace, long n, final double n2) {
        final long n3;
        n = (n3 = (BoundingBox.a ^ n));
        final long n4 = n3 ^ 0x55F7E284D2ABL;
        final long l = n3 ^ 0x524E0027C58BL;
        try {
            Vulcan__W.Vulcan_O(new Object[] { l, blockFace, "Block face is null!" });
            if (blockFace == BlockFace.SELF) {
                return this;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return this.Vulcan_R(blockFace.getDirection(), n4, n2);
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_C(final Object[] array) {
        return this.Vulcan_Y(new Object[] { (double)array[0], (double)array[1], BoundingBox.a ^ (long)array[2] ^ 0xEC4A6C8E7D6L, (double)array[3], 1.0 });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_k(@Vulcan_sl final Vector vector, long n) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x1223B0087606L;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x1A398FF0C0E5L, vector, "Expansion is null!" });
        return this.Vulcan_Y(new Object[] { vector.getX(), vector.getY(), l, vector.getZ(), 1.0 });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_E(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final long longValue = (long)array[2];
        final double doubleValue3 = (double)array[3];
        final long n = BoundingBox.a ^ longValue;
        final double min = Math.min(this.minX, doubleValue);
        final double min2 = Math.min(this.minY, doubleValue2);
        final String[] vulcan_l = RayTraceResult.Vulcan_l();
        final double min3 = Math.min(this.minZ, doubleValue3);
        final double max = Math.max(this.maxX, doubleValue);
        final double max2 = Math.max(this.maxY, doubleValue2);
        final String[] array2 = vulcan_l;
        final double max3 = Math.max(this.maxZ, doubleValue3);
        Label_0302: {
            double n7 = 0.0;
            Label_0288: {
                double n6 = 0.0;
                Label_0266: {
                    Label_0252: {
                        double n5 = 0.0;
                        Label_0230: {
                            Label_0216: {
                                int n4 = 0;
                                Label_0194: {
                                    String[] array3 = null;
                                    Label_0180: {
                                        int n3 = 0;
                                        Label_0158: {
                                            Label_0144: {
                                                int n2;
                                                try {
                                                    n2 = (n3 = (n4 = (int)(n5 = (n6 = (n7 = dcmpl(min, this.minX))))));
                                                    if (array2 != null) {
                                                        break Label_0158;
                                                    }
                                                    if (n2 == 0) {
                                                        break Label_0144;
                                                    }
                                                    return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
                                                }
                                                catch (final RuntimeException ex) {
                                                    throw a(ex);
                                                }
                                                try {
                                                    if (n2 != 0) {
                                                        return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
                                                    }
                                                    n4 = (n3 = (int)(n5 = (n6 = (n7 = dcmpl(min2, this.minY)))));
                                                }
                                                catch (final RuntimeException ex2) {
                                                    throw a(ex2);
                                                }
                                            }
                                            try {
                                                final String[] array5;
                                                final String[] array4;
                                                array3 = (array4 = (array5 = array2));
                                                if (n < 0L) {
                                                    break Label_0194;
                                                }
                                                if (array3 != null) {
                                                    break Label_0194;
                                                }
                                                if (n3 == 0) {
                                                    break Label_0180;
                                                }
                                                return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
                                            }
                                            catch (final RuntimeException ex3) {
                                                throw a(ex3);
                                            }
                                        }
                                        try {
                                            if (n3 != 0) {
                                                return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
                                            }
                                            n5 = (n4 = (int)(n6 = (n7 = dcmpl(min3, this.minZ))));
                                        }
                                        catch (final RuntimeException ex4) {
                                            throw a(ex4);
                                        }
                                    }
                                    try {
                                        final String[] array4;
                                        final String[] array5 = array4 = array2;
                                        if (n < 0L) {
                                            break Label_0230;
                                        }
                                        if (array3 != null) {
                                            break Label_0230;
                                        }
                                        if (n4 == 0) {
                                            break Label_0216;
                                        }
                                        return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
                                    }
                                    catch (final RuntimeException ex5) {
                                        throw a(ex5);
                                    }
                                }
                                try {
                                    if (n4 != 0) {
                                        return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
                                    }
                                    n6 = (n5 = (n7 = dcmpl(max, this.maxX)));
                                }
                                catch (final RuntimeException ex6) {
                                    throw a(ex6);
                                }
                            }
                            try {
                                final String[] array4;
                                final String[] array5 = array4 = array2;
                                if (n < 0L) {
                                    break Label_0266;
                                }
                                if (array4 != null) {
                                    break Label_0266;
                                }
                                if (n5 == 0) {
                                    break Label_0252;
                                }
                                return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
                            }
                            catch (final RuntimeException ex7) {
                                throw a(ex7);
                            }
                        }
                        try {
                            if (n5 != 0) {
                                return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
                            }
                            n7 = (n6 = dcmpl(max2, this.maxY));
                        }
                        catch (final RuntimeException ex8) {
                            throw a(ex8);
                        }
                    }
                    try {
                        if (n < 0L) {
                            break Label_0302;
                        }
                        final String[] array5 = array2;
                        if (array5 != null) {
                            break Label_0302;
                        }
                        if (n6 == 0) {
                            break Label_0288;
                        }
                        return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
                    }
                    catch (final RuntimeException ex9) {
                        throw a(ex9);
                    }
                }
                try {
                    if (n6 != 0) {
                        return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
                    }
                    n7 = dcmpl(max3, this.maxZ);
                }
                catch (final RuntimeException ex10) {
                    throw a(ex10);
                }
            }
            try {
                if (n7 == 0) {
                    return this;
                }
            }
            catch (final RuntimeException ex11) {
                throw a(ex11);
            }
        }
        return this.Vulcan_B(new Object[] { min, min2, min3, max, max2, max3 });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_K(long n, @Vulcan_sl final Vector vector) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x7DD9AB3274FBL;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x2673BCC8D3FL, vector, "Position is null!" });
        return this.Vulcan_E(new Object[] { vector.getX(), vector.getY(), l, vector.getZ() });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_Q(@Vulcan_sl final Location location, long n) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x6D2D947C5A3CL;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x12930482A3F8L, location, "Position is null!" });
        return this.Vulcan_E(new Object[] { location.getX(), location.getY(), l, location.getZ() });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan__(@Vulcan_sl final BoundingBox boundingBox, long n) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long n3 = n2 ^ 0x422912FFFBBEL;
        final long l = n2 ^ 0x11AAB8400324L;
        final String[] vulcan_l = RayTraceResult.Vulcan_l();
        Vulcan__W.Vulcan_O(new Object[] { l, boundingBox, "Other bounding box is null!" });
        final String[] array = vulcan_l;
        Label_0086: {
            try {
                final BoundingBox boundingBox2 = this;
                if (array != null) {
                    return this.Vulcan_B(new Object[] { Math.min(boundingBox2.minX, boundingBox.minX), Math.min(this.minY, boundingBox.minY), Math.min(this.minZ, boundingBox.minZ), Math.max(this.maxX, boundingBox.maxX), Math.max(this.maxY, boundingBox.maxY), Math.max(this.maxZ, boundingBox.maxZ) });
                }
                final long n4 = n3;
                final BoundingBox boundingBox3 = boundingBox;
                final boolean b = this.Vulcan_R(n4, boundingBox3);
                if (b) {
                    return this;
                }
                break Label_0086;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final long n4 = n3;
                final BoundingBox boundingBox3 = boundingBox;
                final boolean b = this.Vulcan_R(n4, boundingBox3);
                if (b) {
                    return this;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final BoundingBox boundingBox2 = this;
        return this.Vulcan_B(new Object[] { Math.min(boundingBox2.minX, boundingBox.minX), Math.min(this.minY, boundingBox.minY), Math.min(this.minZ, boundingBox.minZ), Math.max(this.maxX, boundingBox.maxX), Math.max(this.maxY, boundingBox.maxY), Math.max(this.maxZ, boundingBox.maxZ) });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_B(long n, @Vulcan_sl final BoundingBox boundingBox) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long n3 = n2 ^ 0x4E22B5080B8CL;
        final long l = n2 ^ 0x9D8C8E38A79L;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x2A1859632170L, boundingBox, "Other bounding box is null!" });
        Vulcan__W.Vulcan_e(new Object[] { this.Vulcan_q(boundingBox, n3), "The bounding boxes do not overlap!", l });
        return this.Vulcan_B(new Object[] { Math.max(this.minX, boundingBox.minX), Math.max(this.minY, boundingBox.minY), Math.max(this.minZ, boundingBox.minZ), Math.min(this.maxX, boundingBox.maxX), Math.min(this.maxY, boundingBox.maxY), Math.min(this.maxZ, boundingBox.maxZ) });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_T(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final long longValue = (long)array[2];
        final double doubleValue3 = (double)array[3];
        final long n = BoundingBox.a ^ longValue;
        final String[] vulcan_l = RayTraceResult.Vulcan_l();
        Label_0120: {
            double n4 = 0.0;
            Label_0109: {
                double n3 = 0.0;
                Label_0087: {
                    Label_0076: {
                        double n2;
                        try {
                            n2 = (n3 = (n4 = dcmpl(doubleValue, 0.0)));
                            if (vulcan_l != null) {
                                break Label_0087;
                            }
                            if (n2 == 0) {
                                break Label_0076;
                            }
                            return this.Vulcan_B(new Object[] { this.minX + doubleValue, this.minY + doubleValue2, this.minZ + doubleValue3, this.maxX + doubleValue, this.maxY + doubleValue2, this.maxZ + doubleValue3 });
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (n2 != 0) {
                                return this.Vulcan_B(new Object[] { this.minX + doubleValue, this.minY + doubleValue2, this.minZ + doubleValue3, this.maxX + doubleValue, this.maxY + doubleValue2, this.maxZ + doubleValue3 });
                            }
                            n4 = (n3 = dcmpl(doubleValue2, 0.0));
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        if (n < 0L || vulcan_l != null) {
                            break Label_0120;
                        }
                        if (n3 == 0) {
                            break Label_0109;
                        }
                        return this.Vulcan_B(new Object[] { this.minX + doubleValue, this.minY + doubleValue2, this.minZ + doubleValue3, this.maxX + doubleValue, this.maxY + doubleValue2, this.maxZ + doubleValue3 });
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    if (n3 != 0) {
                        return this.Vulcan_B(new Object[] { this.minX + doubleValue, this.minY + doubleValue2, this.minZ + doubleValue3, this.maxX + doubleValue, this.maxY + doubleValue2, this.maxZ + doubleValue3 });
                    }
                    n4 = dcmpl(doubleValue3, 0.0);
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            try {
                if (n4 == 0) {
                    return this;
                }
            }
            catch (final RuntimeException ex5) {
                throw a(ex5);
            }
        }
        return this.Vulcan_B(new Object[] { this.minX + doubleValue, this.minY + doubleValue2, this.minZ + doubleValue3, this.maxX + doubleValue, this.maxY + doubleValue2, this.maxZ + doubleValue3 });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_P(final char c, final int n, @Vulcan_sl final Vector vector, final char c2) {
        final long n2 = ((long)c << 48 | (long)n << 32 >>> 16 | (long)c2 << 48 >>> 48) ^ BoundingBox.a;
        final long l = n2 ^ 0x5439B400EA0EL;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x5D5235434B98L, vector, "Shift is null!" });
        return this.Vulcan_T(new Object[] { vector.getX(), vector.getY(), l, vector.getZ() });
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan_a(@Vulcan_sl final Location location, long n) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x1F8B787AD28BL;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x16E0F939731DL, location, "Shift is null!" });
        return this.Vulcan_T(new Object[] { location.getX(), location.getY(), l, location.getZ() });
    }
    
    private boolean Vulcan_Y(final Object[] array) {
        final double doubleValue = (double)array[0];
        final long longValue = (long)array[1];
        final double doubleValue2 = (double)array[2];
        final double doubleValue3 = (double)array[3];
        final double doubleValue4 = (double)array[4];
        final double doubleValue5 = (double)array[5];
        final double doubleValue6 = (double)array[6];
        final long n = BoundingBox.a ^ longValue;
        final String[] vulcan_l = RayTraceResult.Vulcan_l();
        Label_0271: {
            double n8 = 0.0;
            double n7 = 0.0;
            Label_0257: {
                double n6 = 0.0;
                Label_0235: {
                    Label_0221: {
                        int n5 = 0;
                        Label_0199: {
                            Label_0185: {
                                int n4 = 0;
                                Label_0163: {
                                    String[] array2 = null;
                                    Label_0149: {
                                        int n3 = 0;
                                        Label_0127: {
                                            Label_0114: {
                                                int n2;
                                                try {
                                                    n2 = (n3 = (n4 = (n5 = (int)(n6 = (n7 = (n8 = dcmpg(this.minX, doubleValue4)))))));
                                                    if (vulcan_l != null) {
                                                        break Label_0127;
                                                    }
                                                    if (n2 < 0) {
                                                        break Label_0114;
                                                    }
                                                    return false;
                                                }
                                                catch (final RuntimeException ex) {
                                                    throw a(ex);
                                                }
                                                try {
                                                    if (n2 >= 0) {
                                                        return false;
                                                    }
                                                    n4 = (n3 = (n5 = (int)(n6 = (n7 = (n8 = dcmpl(this.maxX, doubleValue))))));
                                                }
                                                catch (final RuntimeException ex2) {
                                                    throw a(ex2);
                                                }
                                            }
                                            try {
                                                final String[] array5;
                                                final String[] array4;
                                                final String[] array3;
                                                array2 = (array3 = (array4 = (array5 = vulcan_l)));
                                                if (n <= 0L) {
                                                    break Label_0163;
                                                }
                                                if (array2 != null) {
                                                    break Label_0163;
                                                }
                                                if (n3 > 0) {
                                                    break Label_0149;
                                                }
                                                return false;
                                            }
                                            catch (final RuntimeException ex3) {
                                                throw a(ex3);
                                            }
                                        }
                                        try {
                                            if (n3 <= 0) {
                                                return false;
                                            }
                                            n5 = (n4 = (int)(n6 = (n7 = (n8 = dcmpg(this.minY, doubleValue5)))));
                                        }
                                        catch (final RuntimeException ex4) {
                                            throw a(ex4);
                                        }
                                    }
                                    try {
                                        final String[] array5;
                                        final String[] array3;
                                        final String[] array4 = array3 = (array5 = vulcan_l);
                                        if (n < 0L) {
                                            break Label_0199;
                                        }
                                        if (array2 != null) {
                                            break Label_0199;
                                        }
                                        if (n4 < 0) {
                                            break Label_0185;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex5) {
                                        throw a(ex5);
                                    }
                                }
                                try {
                                    if (n4 >= 0) {
                                        return false;
                                    }
                                    n6 = (n5 = (int)(n7 = (n8 = dcmpl(this.maxY, doubleValue2))));
                                }
                                catch (final RuntimeException ex6) {
                                    throw a(ex6);
                                }
                            }
                            try {
                                final String[] array5;
                                final String[] array3;
                                final String[] array4 = array3 = (array5 = vulcan_l);
                                if (n < 0L) {
                                    break Label_0235;
                                }
                                if (array3 != null) {
                                    break Label_0235;
                                }
                                if (n5 > 0) {
                                    break Label_0221;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex7) {
                                throw a(ex7);
                            }
                        }
                        try {
                            if (n5 <= 0) {
                                return false;
                            }
                            n7 = (n6 = (n8 = dcmpg(this.minZ, doubleValue6)));
                        }
                        catch (final RuntimeException ex8) {
                            throw a(ex8);
                        }
                    }
                    try {
                        final String[] array4;
                        final String[] array5 = array4 = vulcan_l;
                        if (n < 0L) {
                            break Label_0271;
                        }
                        if (array4 != null) {
                            break Label_0271;
                        }
                        if (n6 < 0) {
                            break Label_0257;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex9) {
                        throw a(ex9);
                    }
                }
                try {
                    if (n6 >= 0) {
                        return false;
                    }
                    n8 = (n7 = dcmpl(this.maxZ, doubleValue3));
                }
                catch (final RuntimeException ex10) {
                    throw a(ex10);
                }
            }
            try {
                final String[] array5 = vulcan_l;
                if (array5 != null) {
                    return n8 != 0.0;
                }
                if (n7 <= 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex11) {
                throw a(ex11);
            }
        }
        double n8 = true ? 1 : 0;
        return n8 != 0.0;
        n8 = (false ? 1 : 0);
        return n8 != 0.0;
    }
    
    public boolean Vulcan_q(@Vulcan_sl final BoundingBox boundingBox, long n) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x1C134861D07EL;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x132B6B8FE9C1L, boundingBox, "Other bounding box is null!" });
        return this.Vulcan_Y(new Object[] { boundingBox.minX, l, boundingBox.minY, boundingBox.minZ, boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ });
    }
    
    public boolean Vulcan_N(@Vulcan_sl final Vector vector, long n, @Vulcan_sl final Vector vector2) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x61535D4773DDL;
        final long n3 = n2 ^ 0x6E6B7EA94A62L;
        Vulcan__W.Vulcan_O(new Object[] { n3, vector, "Min is null!" });
        Vulcan__W.Vulcan_O(new Object[] { n3, vector2, "Max is null!" });
        final double x = vector.getX();
        final double y = vector.getY();
        final double z = vector.getZ();
        final double x2 = vector2.getX();
        final double y2 = vector2.getY();
        final double z2 = vector2.getZ();
        return this.Vulcan_Y(new Object[] { Math.min(x, x2), l, Math.min(y, y2), Math.min(z, z2), Math.max(x, x2), Math.max(y, y2), Math.max(z, z2) });
    }
    
    public boolean Vulcan_X(final Object[] array) {
        final long longValue = (long)array[0];
        final double doubleValue = (double)array[1];
        final double doubleValue2 = (double)array[2];
        final double doubleValue3 = (double)array[3];
        final long n = BoundingBox.a ^ longValue;
        final String[] vulcan_l = RayTraceResult.Vulcan_l();
        Label_0232: {
            double n8 = 0.0;
            double n7 = 0.0;
            Label_0218: {
                double n6 = 0.0;
                Label_0197: {
                    Label_0183: {
                        int n5 = 0;
                        Label_0162: {
                            Label_0148: {
                                int n4 = 0;
                                Label_0127: {
                                    String[] array2 = null;
                                    Label_0113: {
                                        int n3 = 0;
                                        Label_0092: {
                                            Label_0078: {
                                                int n2;
                                                try {
                                                    n2 = (n3 = (n4 = (n5 = (int)(n6 = (n7 = (n8 = dcmpl(doubleValue, this.minX)))))));
                                                    if (vulcan_l != null) {
                                                        break Label_0092;
                                                    }
                                                    if (n2 >= 0) {
                                                        break Label_0078;
                                                    }
                                                    return false;
                                                }
                                                catch (final RuntimeException ex) {
                                                    throw a(ex);
                                                }
                                                try {
                                                    if (n2 < 0) {
                                                        return false;
                                                    }
                                                    n4 = (n3 = (n5 = (int)(n6 = (n7 = (n8 = dcmpg(doubleValue, this.maxX))))));
                                                }
                                                catch (final RuntimeException ex2) {
                                                    throw a(ex2);
                                                }
                                            }
                                            try {
                                                final String[] array5;
                                                final String[] array4;
                                                final String[] array3;
                                                array2 = (array3 = (array4 = (array5 = vulcan_l)));
                                                if (n < 0L) {
                                                    break Label_0127;
                                                }
                                                if (array2 != null) {
                                                    break Label_0127;
                                                }
                                                if (n3 < 0) {
                                                    break Label_0113;
                                                }
                                                return false;
                                            }
                                            catch (final RuntimeException ex3) {
                                                throw a(ex3);
                                            }
                                        }
                                        try {
                                            if (n3 >= 0) {
                                                return false;
                                            }
                                            n5 = (n4 = (int)(n6 = (n7 = (n8 = dcmpl(doubleValue2, this.minY)))));
                                        }
                                        catch (final RuntimeException ex4) {
                                            throw a(ex4);
                                        }
                                    }
                                    try {
                                        final String[] array5;
                                        final String[] array3;
                                        final String[] array4 = array3 = (array5 = vulcan_l);
                                        if (n <= 0L) {
                                            break Label_0162;
                                        }
                                        if (array2 != null) {
                                            break Label_0162;
                                        }
                                        if (n4 >= 0) {
                                            break Label_0148;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex5) {
                                        throw a(ex5);
                                    }
                                }
                                try {
                                    if (n4 < 0) {
                                        return false;
                                    }
                                    n6 = (n5 = (int)(n7 = (n8 = dcmpg(doubleValue2, this.maxY))));
                                }
                                catch (final RuntimeException ex6) {
                                    throw a(ex6);
                                }
                            }
                            try {
                                final String[] array5;
                                final String[] array3;
                                final String[] array4 = array3 = (array5 = vulcan_l);
                                if (n < 0L) {
                                    break Label_0197;
                                }
                                if (array3 != null) {
                                    break Label_0197;
                                }
                                if (n5 < 0) {
                                    break Label_0183;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex7) {
                                throw a(ex7);
                            }
                        }
                        try {
                            if (n5 >= 0) {
                                return false;
                            }
                            n7 = (n6 = (n8 = dcmpl(doubleValue3, this.minZ)));
                        }
                        catch (final RuntimeException ex8) {
                            throw a(ex8);
                        }
                    }
                    try {
                        final String[] array4;
                        final String[] array5 = array4 = vulcan_l;
                        if (n < 0L) {
                            break Label_0232;
                        }
                        if (array4 != null) {
                            break Label_0232;
                        }
                        if (n6 >= 0) {
                            break Label_0218;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex9) {
                        throw a(ex9);
                    }
                }
                try {
                    if (n6 < 0) {
                        return false;
                    }
                    n8 = (n7 = dcmpg(doubleValue3, this.maxZ));
                }
                catch (final RuntimeException ex10) {
                    throw a(ex10);
                }
            }
            try {
                final String[] array5 = vulcan_l;
                if (array5 != null) {
                    return n8 != 0.0;
                }
                if (n7 >= 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex11) {
                throw a(ex11);
            }
        }
        double n8 = true ? 1 : 0;
        return n8 != 0.0;
        n8 = (false ? 1 : 0);
        return n8 != 0.0;
    }
    
    public boolean Vulcan_Y(long n, @Vulcan_sl final Vector vector) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x27FF463525ECL;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x7BA1E1FFC119L, vector, "Position is null!" });
        return this.Vulcan_X(new Object[] { l, vector.getX(), vector.getY(), vector.getZ() });
    }
    
    private boolean Vulcan_K(final Object[] array) {
        final double doubleValue = (double)array[0];
        final double doubleValue2 = (double)array[1];
        final double doubleValue3 = (double)array[2];
        final long longValue = (long)array[3];
        final double doubleValue4 = (double)array[4];
        final double doubleValue5 = (double)array[5];
        final double doubleValue6 = (double)array[6];
        final long n = BoundingBox.a ^ longValue;
        final String[] vulcan_l = RayTraceResult.Vulcan_l();
        Label_0271: {
            double n8 = 0.0;
            double n7 = 0.0;
            Label_0257: {
                double n6 = 0.0;
                Label_0235: {
                    Label_0221: {
                        int n5 = 0;
                        Label_0199: {
                            Label_0185: {
                                int n4 = 0;
                                Label_0163: {
                                    String[] array2 = null;
                                    Label_0149: {
                                        int n3 = 0;
                                        Label_0127: {
                                            Label_0113: {
                                                int n2;
                                                try {
                                                    n2 = (n3 = (n4 = (n5 = (int)(n6 = (n7 = (n8 = dcmpg(this.minX, doubleValue)))))));
                                                    if (vulcan_l != null) {
                                                        break Label_0127;
                                                    }
                                                    if (n2 <= 0) {
                                                        break Label_0113;
                                                    }
                                                    return false;
                                                }
                                                catch (final RuntimeException ex) {
                                                    throw a(ex);
                                                }
                                                try {
                                                    if (n2 > 0) {
                                                        return false;
                                                    }
                                                    n4 = (n3 = (n5 = (int)(n6 = (n7 = (n8 = dcmpl(this.maxX, doubleValue4))))));
                                                }
                                                catch (final RuntimeException ex2) {
                                                    throw a(ex2);
                                                }
                                            }
                                            try {
                                                final String[] array5;
                                                final String[] array4;
                                                final String[] array3;
                                                array2 = (array3 = (array4 = (array5 = vulcan_l)));
                                                if (n < 0L) {
                                                    break Label_0163;
                                                }
                                                if (array2 != null) {
                                                    break Label_0163;
                                                }
                                                if (n3 >= 0) {
                                                    break Label_0149;
                                                }
                                                return false;
                                            }
                                            catch (final RuntimeException ex3) {
                                                throw a(ex3);
                                            }
                                        }
                                        try {
                                            if (n3 < 0) {
                                                return false;
                                            }
                                            n5 = (n4 = (int)(n6 = (n7 = (n8 = dcmpg(this.minY, doubleValue2)))));
                                        }
                                        catch (final RuntimeException ex4) {
                                            throw a(ex4);
                                        }
                                    }
                                    try {
                                        final String[] array5;
                                        final String[] array3;
                                        final String[] array4 = array3 = (array5 = vulcan_l);
                                        if (n <= 0L) {
                                            break Label_0199;
                                        }
                                        if (array2 != null) {
                                            break Label_0199;
                                        }
                                        if (n4 <= 0) {
                                            break Label_0185;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex5) {
                                        throw a(ex5);
                                    }
                                }
                                try {
                                    if (n4 > 0) {
                                        return false;
                                    }
                                    n6 = (n5 = (int)(n7 = (n8 = dcmpl(this.maxY, doubleValue5))));
                                }
                                catch (final RuntimeException ex6) {
                                    throw a(ex6);
                                }
                            }
                            try {
                                final String[] array5;
                                final String[] array3;
                                final String[] array4 = array3 = (array5 = vulcan_l);
                                if (n < 0L) {
                                    break Label_0235;
                                }
                                if (array3 != null) {
                                    break Label_0235;
                                }
                                if (n5 >= 0) {
                                    break Label_0221;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex7) {
                                throw a(ex7);
                            }
                        }
                        try {
                            if (n5 < 0) {
                                return false;
                            }
                            n7 = (n6 = (n8 = dcmpg(this.minZ, doubleValue3)));
                        }
                        catch (final RuntimeException ex8) {
                            throw a(ex8);
                        }
                    }
                    try {
                        final String[] array4;
                        final String[] array5 = array4 = vulcan_l;
                        if (n <= 0L) {
                            break Label_0271;
                        }
                        if (array4 != null) {
                            break Label_0271;
                        }
                        if (n6 <= 0) {
                            break Label_0257;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex9) {
                        throw a(ex9);
                    }
                }
                try {
                    if (n6 > 0) {
                        return false;
                    }
                    n8 = (n7 = dcmpl(this.maxZ, doubleValue6));
                }
                catch (final RuntimeException ex10) {
                    throw a(ex10);
                }
            }
            try {
                final String[] array5 = vulcan_l;
                if (array5 != null) {
                    return n8 != 0.0;
                }
                if (n7 < 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex11) {
                throw a(ex11);
            }
        }
        double n8 = true ? 1 : 0;
        return n8 != 0.0;
        n8 = (false ? 1 : 0);
        return n8 != 0.0;
    }
    
    public boolean Vulcan_R(long n, @Vulcan_sl final BoundingBox boundingBox) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x72ED67D65ACDL;
        Vulcan__W.Vulcan_O(new Object[] { n2 ^ 0x24922D5B3BA7L, boundingBox, "Other bounding box is null!" });
        return this.Vulcan_K(new Object[] { boundingBox.minX, boundingBox.minY, boundingBox.minZ, l, boundingBox.maxX, boundingBox.maxY, boundingBox.maxZ });
    }
    
    public boolean Vulcan_K(@Vulcan_sl final Vector vector, long n, @Vulcan_sl final Vector vector2) {
        final long n2;
        n = (n2 = (BoundingBox.a ^ n));
        final long l = n2 ^ 0x400E6974D688L;
        final long n3 = n2 ^ 0x167123F9B7E2L;
        Vulcan__W.Vulcan_O(new Object[] { n3, vector, "Min is null!" });
        Vulcan__W.Vulcan_O(new Object[] { n3, vector2, "Max is null!" });
        final double x = vector.getX();
        final double y = vector.getY();
        final double z = vector.getZ();
        final double x2 = vector2.getX();
        final double y2 = vector2.getY();
        final double z2 = vector2.getZ();
        return this.Vulcan_K(new Object[] { Math.min(x, x2), Math.min(y, y2), Math.min(z, z2), l, Math.max(x, x2), Math.max(y, y2), Math.max(z, z2) });
    }
    
    @Vulcan_Qh
    public RayTraceResult Vulcan_x(@Vulcan_sl final Vector p0, final long p1, @Vulcan_sl final Vector p2, final double p3) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: lload_2        
        //     4: lxor           
        //     5: lstore_2       
        //     6: lload_2        
        //     7: dup2           
        //     8: ldc2_w          105050839303866
        //    11: lxor           
        //    12: lstore          7
        //    14: dup2           
        //    15: ldc2_w          136664189332915
        //    18: lxor           
        //    19: lstore          9
        //    21: pop2           
        //    22: lload           9
        //    24: aload_1        
        //    25: ldc_w           "Start is null!"
        //    28: iconst_3       
        //    29: anewarray       Ljava/lang/Object;
        //    32: dup_x1         
        //    33: swap           
        //    34: iconst_2       
        //    35: swap           
        //    36: aastore        
        //    37: dup_x1         
        //    38: swap           
        //    39: iconst_1       
        //    40: swap           
        //    41: aastore        
        //    42: dup_x2         
        //    43: dup_x2         
        //    44: pop            
        //    45: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    48: iconst_0       
        //    49: swap           
        //    50: aastore        
        //    51: invokestatic    ac/vulcan/anticheat/Vulcan__W.Vulcan_O:([Ljava/lang/Object;)V
        //    54: aload_1        
        //    55: invokevirtual   org/bukkit/util/Vector.checkFinite:()V
        //    58: lload           9
        //    60: aload           4
        //    62: ldc_w           "Direction is null!"
        //    65: iconst_3       
        //    66: anewarray       Ljava/lang/Object;
        //    69: dup_x1         
        //    70: swap           
        //    71: iconst_2       
        //    72: swap           
        //    73: aastore        
        //    74: dup_x1         
        //    75: swap           
        //    76: iconst_1       
        //    77: swap           
        //    78: aastore        
        //    79: dup_x2         
        //    80: dup_x2         
        //    81: pop            
        //    82: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    85: iconst_0       
        //    86: swap           
        //    87: aastore        
        //    88: invokestatic    ac/vulcan/anticheat/Vulcan__W.Vulcan_O:([Ljava/lang/Object;)V
        //    91: invokestatic    io/github/repooper/packetevents/utils/boundingbox/RayTraceResult.Vulcan_l:()[Ljava/lang/String;
        //    94: aload           4
        //    96: invokevirtual   org/bukkit/util/Vector.checkFinite:()V
        //    99: astore          11
        //   101: aload           4
        //   103: invokevirtual   org/bukkit/util/Vector.lengthSquared:()D
        //   106: dconst_0       
        //   107: dcmpl          
        //   108: aload           11
        //   110: ifnonnull       124
        //   113: ifle            127
        //   116: goto            123
        //   119: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   122: athrow         
        //   123: iconst_1       
        //   124: goto            128
        //   127: iconst_0       
        //   128: lload_2        
        //   129: lconst_0       
        //   130: lcmp           
        //   131: iflt            177
        //   134: ldc_w           "Direction's magnitude is 0!"
        //   137: lload           7
        //   139: iconst_3       
        //   140: anewarray       Ljava/lang/Object;
        //   143: dup_x2         
        //   144: dup_x2         
        //   145: pop            
        //   146: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   149: iconst_2       
        //   150: swap           
        //   151: aastore        
        //   152: dup_x1         
        //   153: swap           
        //   154: iconst_1       
        //   155: swap           
        //   156: aastore        
        //   157: dup_x1         
        //   158: swap           
        //   159: invokestatic    java/lang/Boolean.valueOf:(Z)Ljava/lang/Boolean;
        //   162: iconst_0       
        //   163: swap           
        //   164: aastore        
        //   165: invokestatic    ac/vulcan/anticheat/Vulcan__W.Vulcan_e:([Ljava/lang/Object;)V
        //   168: dload           5
        //   170: aload           11
        //   172: ifnonnull       197
        //   175: dconst_0       
        //   176: dcmpg          
        //   177: ifge            193
        //   180: goto            187
        //   183: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   186: athrow         
        //   187: aconst_null    
        //   188: areturn        
        //   189: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   192: athrow         
        //   193: aload_1        
        //   194: invokevirtual   org/bukkit/util/Vector.getX:()D
        //   197: dstore          12
        //   199: aload_1        
        //   200: invokevirtual   org/bukkit/util/Vector.getY:()D
        //   203: dstore          14
        //   205: aload_1        
        //   206: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   209: dstore          16
        //   211: aload           4
        //   213: invokevirtual   org/bukkit/util/Vector.clone:()Lorg/bukkit/util/Vector;
        //   216: astore          18
        //   218: aload           18
        //   220: invokevirtual   org/bukkit/util/Vector.getX:()D
        //   223: ldc2_w          -0.0
        //   226: dcmpl          
        //   227: aload           11
        //   229: lload_2        
        //   230: lconst_0       
        //   231: lcmp           
        //   232: iflt            279
        //   235: ifnonnull       271
        //   238: ifne            262
        //   241: goto            248
        //   244: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   247: athrow         
        //   248: aload           18
        //   250: dconst_0       
        //   251: invokevirtual   org/bukkit/util/Vector.setX:(D)Lorg/bukkit/util/Vector;
        //   254: pop            
        //   255: goto            262
        //   258: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   261: athrow         
        //   262: aload           18
        //   264: invokevirtual   org/bukkit/util/Vector.getY:()D
        //   267: ldc2_w          -0.0
        //   270: dcmpl          
        //   271: lload_2        
        //   272: lconst_0       
        //   273: lcmp           
        //   274: iflt            327
        //   277: aload           11
        //   279: ifnonnull       327
        //   282: ifne            306
        //   285: goto            292
        //   288: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   291: athrow         
        //   292: aload           18
        //   294: dconst_0       
        //   295: invokevirtual   org/bukkit/util/Vector.setY:(D)Lorg/bukkit/util/Vector;
        //   298: pop            
        //   299: goto            306
        //   302: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   305: athrow         
        //   306: aload           18
        //   308: aload           11
        //   310: ifnonnull       349
        //   313: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   316: ldc2_w          -0.0
        //   319: dcmpl          
        //   320: goto            327
        //   323: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   326: athrow         
        //   327: ifne            344
        //   330: aload           18
        //   332: dconst_0       
        //   333: invokevirtual   org/bukkit/util/Vector.setZ:(D)Lorg/bukkit/util/Vector;
        //   336: pop            
        //   337: goto            344
        //   340: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   343: athrow         
        //   344: aload           18
        //   346: invokevirtual   org/bukkit/util/Vector.normalize:()Lorg/bukkit/util/Vector;
        //   349: astore          19
        //   351: aload           19
        //   353: invokevirtual   org/bukkit/util/Vector.getX:()D
        //   356: dstore          20
        //   358: aload           19
        //   360: invokevirtual   org/bukkit/util/Vector.getY:()D
        //   363: dstore          22
        //   365: aload           19
        //   367: invokevirtual   org/bukkit/util/Vector.getZ:()D
        //   370: dstore          24
        //   372: dconst_1       
        //   373: dload           20
        //   375: ddiv           
        //   376: dstore          26
        //   378: dconst_1       
        //   379: dload           22
        //   381: ddiv           
        //   382: dstore          28
        //   384: dconst_1       
        //   385: dload           24
        //   387: ddiv           
        //   388: dstore          30
        //   390: dload           20
        //   392: lload_2        
        //   393: lconst_0       
        //   394: lcmp           
        //   395: ifle            477
        //   398: dconst_0       
        //   399: aload           11
        //   401: ifnonnull       476
        //   404: dcmpl          
        //   405: iflt            460
        //   408: goto            415
        //   411: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   414: athrow         
        //   415: aload_0        
        //   416: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.minX:D
        //   419: dload           12
        //   421: dsub           
        //   422: dload           26
        //   424: dmul           
        //   425: dstore          32
        //   427: aload_0        
        //   428: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.maxX:D
        //   431: dload           12
        //   433: dsub           
        //   434: dload           26
        //   436: dmul           
        //   437: dstore          34
        //   439: getstatic       org/bukkit/block/BlockFace.WEST:Lorg/bukkit/block/BlockFace;
        //   442: astore          36
        //   444: getstatic       org/bukkit/block/BlockFace.EAST:Lorg/bukkit/block/BlockFace;
        //   447: astore          37
        //   449: lload_2        
        //   450: lconst_0       
        //   451: lcmp           
        //   452: ifle            501
        //   455: aload           11
        //   457: ifnull          501
        //   460: aload_0        
        //   461: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.maxX:D
        //   464: dload           12
        //   466: dsub           
        //   467: dload           26
        //   469: goto            476
        //   472: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   475: athrow         
        //   476: dmul           
        //   477: dstore          32
        //   479: aload_0        
        //   480: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.minX:D
        //   483: dload           12
        //   485: dsub           
        //   486: dload           26
        //   488: dmul           
        //   489: dstore          34
        //   491: getstatic       org/bukkit/block/BlockFace.EAST:Lorg/bukkit/block/BlockFace;
        //   494: astore          36
        //   496: getstatic       org/bukkit/block/BlockFace.WEST:Lorg/bukkit/block/BlockFace;
        //   499: astore          37
        //   501: dload           22
        //   503: lload_2        
        //   504: lconst_0       
        //   505: lcmp           
        //   506: iflt            588
        //   509: dconst_0       
        //   510: aload           11
        //   512: ifnonnull       587
        //   515: dcmpl          
        //   516: iflt            571
        //   519: goto            526
        //   522: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   525: athrow         
        //   526: aload_0        
        //   527: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.minY:D
        //   530: dload           14
        //   532: dsub           
        //   533: dload           28
        //   535: dmul           
        //   536: dstore          38
        //   538: aload_0        
        //   539: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.maxY:D
        //   542: dload           14
        //   544: dsub           
        //   545: dload           28
        //   547: dmul           
        //   548: dstore          40
        //   550: getstatic       org/bukkit/block/BlockFace.DOWN:Lorg/bukkit/block/BlockFace;
        //   553: astore          42
        //   555: getstatic       org/bukkit/block/BlockFace.UP:Lorg/bukkit/block/BlockFace;
        //   558: astore          43
        //   560: lload_2        
        //   561: lconst_0       
        //   562: lcmp           
        //   563: ifle            612
        //   566: aload           11
        //   568: ifnull          612
        //   571: aload_0        
        //   572: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.maxY:D
        //   575: dload           14
        //   577: dsub           
        //   578: dload           28
        //   580: goto            587
        //   583: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   586: athrow         
        //   587: dmul           
        //   588: dstore          38
        //   590: aload_0        
        //   591: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.minY:D
        //   594: dload           14
        //   596: dsub           
        //   597: dload           28
        //   599: dmul           
        //   600: dstore          40
        //   602: getstatic       org/bukkit/block/BlockFace.UP:Lorg/bukkit/block/BlockFace;
        //   605: astore          42
        //   607: getstatic       org/bukkit/block/BlockFace.DOWN:Lorg/bukkit/block/BlockFace;
        //   610: astore          43
        //   612: dload           32
        //   614: dload           40
        //   616: dcmpl          
        //   617: aload           11
        //   619: lload_2        
        //   620: lconst_0       
        //   621: lcmp           
        //   622: ifle            652
        //   625: ifnonnull       650
        //   628: ifgt            1122
        //   631: goto            638
        //   634: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   637: athrow         
        //   638: dload           34
        //   640: dload           38
        //   642: dcmpg          
        //   643: goto            650
        //   646: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   649: athrow         
        //   650: aload           11
        //   652: lload_2        
        //   653: lconst_0       
        //   654: lcmp           
        //   655: iflt            685
        //   658: ifnonnull       683
        //   661: iflt            1122
        //   664: goto            671
        //   667: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   670: athrow         
        //   671: dload           38
        //   673: dload           32
        //   675: dcmpl          
        //   676: goto            683
        //   679: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   682: athrow         
        //   683: aload           11
        //   685: lload_2        
        //   686: lconst_0       
        //   687: lcmp           
        //   688: iflt            719
        //   691: ifnonnull       717
        //   694: ifle            712
        //   697: goto            704
        //   700: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   703: athrow         
        //   704: dload           38
        //   706: dstore          32
        //   708: aload           42
        //   710: astore          36
        //   712: dload           40
        //   714: dload           34
        //   716: dcmpg          
        //   717: aload           11
        //   719: ifnonnull       762
        //   722: ifge            740
        //   725: goto            732
        //   728: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   731: athrow         
        //   732: dload           40
        //   734: dstore          34
        //   736: aload           43
        //   738: astore          37
        //   740: dload           24
        //   742: lload_2        
        //   743: lconst_0       
        //   744: lcmp           
        //   745: iflt            827
        //   748: dconst_0       
        //   749: aload           11
        //   751: ifnonnull       826
        //   754: dcmpl          
        //   755: goto            762
        //   758: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   761: athrow         
        //   762: iflt            810
        //   765: aload_0        
        //   766: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.minZ:D
        //   769: dload           16
        //   771: dsub           
        //   772: dload           30
        //   774: dmul           
        //   775: dstore          44
        //   777: aload_0        
        //   778: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.maxZ:D
        //   781: dload           16
        //   783: dsub           
        //   784: dload           30
        //   786: dmul           
        //   787: dstore          46
        //   789: getstatic       org/bukkit/block/BlockFace.NORTH:Lorg/bukkit/block/BlockFace;
        //   792: astore          48
        //   794: getstatic       org/bukkit/block/BlockFace.SOUTH:Lorg/bukkit/block/BlockFace;
        //   797: astore          49
        //   799: lload_2        
        //   800: lconst_0       
        //   801: lcmp           
        //   802: iflt            851
        //   805: aload           11
        //   807: ifnull          851
        //   810: aload_0        
        //   811: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.maxZ:D
        //   814: dload           16
        //   816: dsub           
        //   817: dload           30
        //   819: goto            826
        //   822: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   825: athrow         
        //   826: dmul           
        //   827: dstore          44
        //   829: aload_0        
        //   830: getfield        io/github/repooper/packetevents/utils/boundingbox/BoundingBox.minZ:D
        //   833: dload           16
        //   835: dsub           
        //   836: dload           30
        //   838: dmul           
        //   839: dstore          46
        //   841: getstatic       org/bukkit/block/BlockFace.SOUTH:Lorg/bukkit/block/BlockFace;
        //   844: astore          48
        //   846: getstatic       org/bukkit/block/BlockFace.NORTH:Lorg/bukkit/block/BlockFace;
        //   849: astore          49
        //   851: dload           32
        //   853: dload           46
        //   855: dcmpl          
        //   856: aload           11
        //   858: lload_2        
        //   859: lconst_0       
        //   860: lcmp           
        //   861: ifle            891
        //   864: ifnonnull       889
        //   867: ifgt            1120
        //   870: goto            877
        //   873: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   876: athrow         
        //   877: dload           34
        //   879: dload           44
        //   881: dcmpg          
        //   882: goto            889
        //   885: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   888: athrow         
        //   889: aload           11
        //   891: lload_2        
        //   892: lconst_0       
        //   893: lcmp           
        //   894: ifle            924
        //   897: ifnonnull       922
        //   900: iflt            1120
        //   903: goto            910
        //   906: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   909: athrow         
        //   910: dload           44
        //   912: dload           32
        //   914: dcmpl          
        //   915: goto            922
        //   918: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   921: athrow         
        //   922: aload           11
        //   924: lload_2        
        //   925: lconst_0       
        //   926: lcmp           
        //   927: ifle            958
        //   930: ifnonnull       956
        //   933: ifle            951
        //   936: goto            943
        //   939: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   942: athrow         
        //   943: dload           44
        //   945: dstore          32
        //   947: aload           48
        //   949: astore          36
        //   951: dload           46
        //   953: dload           34
        //   955: dcmpg          
        //   956: aload           11
        //   958: lload_2        
        //   959: lconst_0       
        //   960: lcmp           
        //   961: iflt            991
        //   964: ifnonnull       989
        //   967: ifge            985
        //   970: goto            977
        //   973: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   976: athrow         
        //   977: dload           46
        //   979: dstore          34
        //   981: aload           49
        //   983: astore          37
        //   985: dload           34
        //   987: dconst_0       
        //   988: dcmpg          
        //   989: aload           11
        //   991: lload_2        
        //   992: lconst_0       
        //   993: lcmp           
        //   994: ifle            1023
        //   997: ifnonnull       1021
        //  1000: ifge            1016
        //  1003: goto            1010
        //  1006: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1009: athrow         
        //  1010: aconst_null    
        //  1011: areturn        
        //  1012: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1015: athrow         
        //  1016: dload           32
        //  1018: dload           5
        //  1020: dcmpl          
        //  1021: aload           11
        //  1023: ifnonnull       1058
        //  1026: ifle            1042
        //  1029: goto            1036
        //  1032: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1035: athrow         
        //  1036: aconst_null    
        //  1037: areturn        
        //  1038: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1041: athrow         
        //  1042: dload           32
        //  1044: aload           11
        //  1046: ifnonnull       1089
        //  1049: dconst_0       
        //  1050: dcmpg          
        //  1051: goto            1058
        //  1054: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1057: athrow         
        //  1058: ifge            1080
        //  1061: dload           34
        //  1063: lload_2        
        //  1064: lconst_0       
        //  1065: lcmp           
        //  1066: iflt            1082
        //  1069: dstore          50
        //  1071: aload           37
        //  1073: astore          52
        //  1075: aload           11
        //  1077: ifnull          1095
        //  1080: dload           32
        //  1082: goto            1089
        //  1085: invokestatic    io/github/repooper/packetevents/utils/boundingbox/BoundingBox.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //  1088: athrow         
        //  1089: dstore          50
        //  1091: aload           36
        //  1093: astore          52
        //  1095: aload           19
        //  1097: dload           50
        //  1099: invokevirtual   org/bukkit/util/Vector.multiply:(D)Lorg/bukkit/util/Vector;
        //  1102: aload_1        
        //  1103: invokevirtual   org/bukkit/util/Vector.add:(Lorg/bukkit/util/Vector;)Lorg/bukkit/util/Vector;
        //  1106: astore          53
        //  1108: new             Lio/github/repooper/packetevents/utils/boundingbox/RayTraceResult;
        //  1111: dup            
        //  1112: aload           53
        //  1114: aload           52
        //  1116: invokespecial   io/github/repooper/packetevents/utils/boundingbox/RayTraceResult.<init>:(Lorg/bukkit/util/Vector;Lorg/bukkit/block/BlockFace;)V
        //  1119: areturn        
        //  1120: aconst_null    
        //  1121: areturn        
        //  1122: aconst_null    
        //  1123: areturn        
        //    RuntimeInvisibleTypeAnnotations: 00 03 14 00 01 96 00 00 16 00 00 00 18 00 00 16 01 00 00 18 00 00
        //    StackMapTable: 00 68 FF 00 77 00 08 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 00 01 07 00 5F 03 40 01 02 40 01 70 01 45 07 00 5F 03 41 07 00 5F 03 43 03 FF 00 2E 00 0C 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 00 01 07 00 5F 03 49 07 00 5F 03 48 01 FF 00 07 00 0C 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 00 02 01 07 00 8A 48 07 00 5F 03 49 07 00 5F 03 50 07 00 5F 43 01 4C 07 00 5F 03 44 07 00 2E FF 00 3D 00 13 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 00 01 07 00 5F 03 2C 4B 07 00 5F FF 00 03 00 13 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 00 02 03 03 40 03 FF 00 17 00 17 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 00 00 54 07 00 5F 03 2C 4B 07 00 5F FF 00 03 00 17 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 00 02 03 03 40 03 FF 00 17 00 1B 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 00 55 07 00 5F 03 47 07 00 5F 43 01 FF 00 01 00 1B 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 02 01 07 00 8A 4E 07 00 5F 03 47 07 00 5F 43 01 FF 00 01 00 1B 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 02 01 07 00 8A 4E 07 00 5F 03 07 44 01 FF 00 01 00 1B 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 02 01 07 00 8A 48 07 00 5F 03 07 51 07 00 5F 43 01 2F 4B 07 00 5F FF 00 03 00 1B 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 02 03 03 40 03 FF 00 17 00 1F 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 00 55 07 00 5F 03 47 07 00 5F 43 01 FF 00 01 00 1F 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 02 01 07 00 8A 4E 07 00 5F 03 47 07 00 5F 43 01 FF 00 01 00 1F 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 02 01 07 00 8A 4E 07 00 5F 03 07 44 01 FF 00 01 00 1F 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 02 01 07 00 8A 4E 07 00 5F 03 07 43 01 FF 00 01 00 1F 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 02 01 07 00 8A 4E 07 00 5F 03 41 07 00 5F 03 44 01 FF 00 01 00 1F 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 02 01 07 00 8A 48 07 00 5F 03 41 07 00 5F 03 4B 07 00 5F 43 01 15 41 03 42 07 00 5F 43 03 FD 00 05 03 07 01 29 F9 00 18 FF 00 01 00 1B 07 00 02 07 00 2E 04 07 00 2E 03 04 04 07 00 8A 03 03 03 07 00 2E 07 00 2E 03 03 03 03 03 03 03 03 07 01 29 07 01 29 03 03 07 01 29 07 01 29 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  101    116    119    123    Ljava/lang/RuntimeException;
        //  128    180    183    187    Ljava/lang/RuntimeException;
        //  175    189    189    193    Ljava/lang/RuntimeException;
        //  218    241    244    248    Ljava/lang/RuntimeException;
        //  238    255    258    262    Ljava/lang/RuntimeException;
        //  271    285    288    292    Ljava/lang/RuntimeException;
        //  282    299    302    306    Ljava/lang/RuntimeException;
        //  306    320    323    327    Ljava/lang/RuntimeException;
        //  327    337    340    344    Ljava/lang/RuntimeException;
        //  390    408    411    415    Ljava/lang/RuntimeException;
        //  449    469    472    476    Ljava/lang/RuntimeException;
        //  501    519    522    526    Ljava/lang/RuntimeException;
        //  560    580    583    587    Ljava/lang/RuntimeException;
        //  612    631    634    638    Ljava/lang/RuntimeException;
        //  628    643    646    650    Ljava/lang/RuntimeException;
        //  650    664    667    671    Ljava/lang/RuntimeException;
        //  661    676    679    683    Ljava/lang/RuntimeException;
        //  683    697    700    704    Ljava/lang/RuntimeException;
        //  717    725    728    732    Ljava/lang/RuntimeException;
        //  740    755    758    762    Ljava/lang/RuntimeException;
        //  799    819    822    826    Ljava/lang/RuntimeException;
        //  851    870    873    877    Ljava/lang/RuntimeException;
        //  867    882    885    889    Ljava/lang/RuntimeException;
        //  889    903    906    910    Ljava/lang/RuntimeException;
        //  900    915    918    922    Ljava/lang/RuntimeException;
        //  922    936    939    943    Ljava/lang/RuntimeException;
        //  956    970    973    977    Ljava/lang/RuntimeException;
        //  989    1003   1006   1010   Ljava/lang/RuntimeException;
        //  1000   1012   1012   1016   Ljava/lang/RuntimeException;
        //  1021   1029   1032   1036   Ljava/lang/RuntimeException;
        //  1026   1038   1038   1042   Ljava/lang/RuntimeException;
        //  1042   1051   1054   1058   Ljava/lang/RuntimeException;
        //  1075   1082   1085   1089   Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0177:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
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
    
    @Override
    public int hashCode() {
        final long n = BoundingBox.a ^ 0x6A7B831D22D7L;
        final long doubleToLongBits = Double.doubleToLongBits(this.maxX);
        final int n2 = 31 + (int)(doubleToLongBits ^ doubleToLongBits >>> 32);
        final String[] vulcan_l = RayTraceResult.Vulcan_l();
        final long doubleToLongBits2 = Double.doubleToLongBits(this.maxY);
        final int n3 = 31 * n2 + (int)(doubleToLongBits2 ^ doubleToLongBits2 >>> 32);
        final long doubleToLongBits3 = Double.doubleToLongBits(this.maxZ);
        final String[] array = vulcan_l;
        final int n4 = 31 * n3 + (int)(doubleToLongBits3 ^ doubleToLongBits3 >>> 32);
        final long doubleToLongBits4 = Double.doubleToLongBits(this.minX);
        final int n5 = 31 * n4 + (int)(doubleToLongBits4 ^ doubleToLongBits4 >>> 32);
        final long doubleToLongBits5 = Double.doubleToLongBits(this.minY);
        final int n6 = 31 * n5 + (int)(doubleToLongBits5 ^ doubleToLongBits5 >>> 32);
        final long doubleToLongBits6 = Double.doubleToLongBits(this.minZ);
        final int n7 = 31 * n6 + (int)(doubleToLongBits6 ^ doubleToLongBits6 >>> 32);
        if (array != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
        return n7;
    }
    
    @Override
    public boolean equals(final Object o) {
        final long n = BoundingBox.a ^ 0x1F4978959024L;
        final String[] vulcan_l = RayTraceResult.Vulcan_l();
        Object o2 = null;
        Label_0062: {
            Label_0061: {
                Object o3 = null;
                Label_0037: {
                    Label_0036: {
                        try {
                            o2 = this;
                            o3 = this;
                            if (vulcan_l != null) {
                                break Label_0037;
                            }
                            final Object o4 = o;
                            if (this == o4) {
                                return true;
                            }
                            break Label_0036;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            final Object o4 = o;
                            if (this == o4) {
                                return true;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    o2 = o;
                    o3 = o;
                    try {
                        if (vulcan_l != null) {
                            break Label_0062;
                        }
                        final boolean b = o3 instanceof BoundingBox;
                        if (!b) {
                            return false;
                        }
                        break Label_0061;
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                try {
                    final boolean b = o3 instanceof BoundingBox;
                    if (!b) {
                        return false;
                    }
                }
                catch (final RuntimeException ex4) {
                    throw a(ex4);
                }
            }
            o2 = o;
        }
        final BoundingBox boundingBox = (BoundingBox)o2;
        Label_0268: {
            Label_0252: {
                long n6 = 0L;
                Label_0231: {
                    Label_0215: {
                        int n5 = 0;
                        Label_0194: {
                            Label_0178: {
                                int n4 = 0;
                                Label_0157: {
                                    Label_0141: {
                                        int n3 = 0;
                                        Label_0120: {
                                            Label_0104: {
                                                int n2;
                                                try {
                                                    final long n8;
                                                    final long n7;
                                                    n2 = (n3 = (n4 = (n5 = (int)(n6 = (n7 = (n8 = lcmp(Double.doubleToLongBits(this.maxX), Double.doubleToLongBits(boundingBox.maxX))))))));
                                                    if (vulcan_l != null) {
                                                        break Label_0120;
                                                    }
                                                    if (n2 != 0) {
                                                        return false;
                                                    }
                                                    break Label_0104;
                                                }
                                                catch (final RuntimeException ex5) {
                                                    throw a(ex5);
                                                }
                                                try {
                                                    if (n2 != 0) {
                                                        return false;
                                                    }
                                                }
                                                catch (final RuntimeException ex6) {
                                                    throw a(ex6);
                                                }
                                            }
                                            long n8;
                                            long n7;
                                            n4 = (n3 = (n5 = (int)(n6 = (n7 = (n8 = lcmp(Double.doubleToLongBits(this.maxY), Double.doubleToLongBits(boundingBox.maxY)))))));
                                            try {
                                                if (vulcan_l != null) {
                                                    break Label_0157;
                                                }
                                                if (n3 != 0) {
                                                    return false;
                                                }
                                                break Label_0141;
                                            }
                                            catch (final RuntimeException ex7) {
                                                throw a(ex7);
                                            }
                                        }
                                        try {
                                            if (n3 != 0) {
                                                return false;
                                            }
                                        }
                                        catch (final RuntimeException ex8) {
                                            throw a(ex8);
                                        }
                                    }
                                    long n8;
                                    long n7;
                                    n5 = (n4 = (int)(n6 = (n7 = (n8 = lcmp(Double.doubleToLongBits(this.maxZ), Double.doubleToLongBits(boundingBox.maxZ))))));
                                    try {
                                        if (vulcan_l != null) {
                                            break Label_0194;
                                        }
                                        if (n4 != 0) {
                                            return false;
                                        }
                                        break Label_0178;
                                    }
                                    catch (final RuntimeException ex9) {
                                        throw a(ex9);
                                    }
                                }
                                try {
                                    if (n4 != 0) {
                                        return false;
                                    }
                                }
                                catch (final RuntimeException ex10) {
                                    throw a(ex10);
                                }
                            }
                            long n8;
                            long n7;
                            n6 = (n5 = (int)(n7 = (n8 = lcmp(Double.doubleToLongBits(this.minX), Double.doubleToLongBits(boundingBox.minX)))));
                            try {
                                if (vulcan_l != null) {
                                    break Label_0231;
                                }
                                if (n5 != 0) {
                                    return false;
                                }
                                break Label_0215;
                            }
                            catch (final RuntimeException ex11) {
                                throw a(ex11);
                            }
                        }
                        try {
                            if (n5 != 0) {
                                return false;
                            }
                        }
                        catch (final RuntimeException ex12) {
                            throw a(ex12);
                        }
                    }
                    long n8;
                    long n7 = n6 = (n8 = lcmp(Double.doubleToLongBits(this.minY), Double.doubleToLongBits(boundingBox.minY)));
                    try {
                        if (vulcan_l != null) {
                            break Label_0268;
                        }
                        if (n6 != 0) {
                            return false;
                        }
                        break Label_0252;
                    }
                    catch (final RuntimeException ex13) {
                        throw a(ex13);
                    }
                }
                try {
                    if (n6 != 0) {
                        return false;
                    }
                }
                catch (final RuntimeException ex14) {
                    throw a(ex14);
                }
            }
            long n7;
            long n8 = n7 = lcmp(Double.doubleToLongBits(this.minZ), Double.doubleToLongBits(boundingBox.minZ));
            try {
                if (vulcan_l != null) {
                    return n8 != 0L;
                }
                if (n7 != 0) {
                    return false;
                }
            }
            catch (final RuntimeException ex15) {
                throw a(ex15);
            }
        }
        long n8 = true ? 1 : 0;
        return n8 != 0L;
        n8 = (false ? 1 : 0);
        return n8 != 0L;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("BoundingBox [minX=");
        sb.append(this.minX);
        sb.append(", minY=");
        sb.append(this.minY);
        sb.append(", minZ=");
        sb.append(this.minZ);
        sb.append(", maxX=");
        sb.append(this.maxX);
        sb.append(", maxY=");
        sb.append(this.maxY);
        sb.append(", maxZ=");
        sb.append(this.maxZ);
        sb.append("]");
        return sb.toString();
    }
    
    @Vulcan_sl
    public BoundingBox Vulcan__(final Object[] array) {
        try {
            return (BoundingBox)super.clone();
        }
        catch (final CloneNotSupportedException cause) {
            throw new Error(cause);
        }
    }
    
    @Vulcan_sl
    public Map serialize() {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("minX", this.minX);
        linkedHashMap.put("minY", this.minY);
        linkedHashMap.put("minZ", this.minZ);
        linkedHashMap.put("maxX", this.maxX);
        linkedHashMap.put("maxY", this.maxY);
        linkedHashMap.put("maxZ", this.maxZ);
        return linkedHashMap;
    }
    
    @Vulcan_sl
    public static BoundingBox Vulcan_i(long n, @Vulcan_sl final Map map) {
        n ^= BoundingBox.a;
        double doubleValue = 0.0;
        double doubleValue2 = 0.0;
        double doubleValue3 = 0.0;
        double doubleValue4 = 0.0;
        final String[] vulcan_l = RayTraceResult.Vulcan_l();
        double doubleValue5 = 0.0;
        final String[] array = vulcan_l;
        double doubleValue6 = 0.0;
        Object value = null;
        Label_0297: {
            Object o = null;
            String s = null;
            Label_0278: {
                boolean b5 = false;
                Label_0252: {
                    Label_0215: {
                        Label_0206: {
                            Label_0169: {
                                Label_0160: {
                                    Label_0123: {
                                        String[] array2 = null;
                                        Label_0114: {
                                            Label_0077: {
                                                Label_0068: {
                                                    try {
                                                        final boolean containsKey;
                                                        final boolean b4;
                                                        final boolean b3;
                                                        final boolean b2;
                                                        final boolean b = b2 = (b3 = (b4 = (containsKey = (b5 = map.containsKey("minX")))));
                                                        if (array != null) {
                                                            break Label_0077;
                                                        }
                                                        if (!b) {
                                                            break Label_0068;
                                                        }
                                                    }
                                                    catch (final RuntimeException ex) {
                                                        throw a(ex);
                                                    }
                                                    doubleValue = map.get("minX").doubleValue();
                                                }
                                                boolean containsKey;
                                                boolean b4;
                                                boolean b2;
                                                boolean b3 = b2 = (b4 = (containsKey = (b5 = map.containsKey("minY"))));
                                                try {
                                                    final String[] array4;
                                                    final String[] array3;
                                                    array2 = (array3 = (array4 = array));
                                                    if (n <= 0L) {
                                                        break Label_0123;
                                                    }
                                                    if (array2 != null) {
                                                        break Label_0123;
                                                    }
                                                    if (!b2) {
                                                        break Label_0114;
                                                    }
                                                }
                                                catch (final RuntimeException ex2) {
                                                    throw a(ex2);
                                                }
                                            }
                                            doubleValue2 = map.get("minY").doubleValue();
                                        }
                                        boolean containsKey;
                                        boolean b3;
                                        boolean b4 = b3 = (containsKey = (b5 = map.containsKey("minZ")));
                                        try {
                                            final String[] array3;
                                            final String[] array4 = array3 = array;
                                            if (n <= 0L) {
                                                break Label_0169;
                                            }
                                            if (array2 != null) {
                                                break Label_0169;
                                            }
                                            if (!b3) {
                                                break Label_0160;
                                            }
                                        }
                                        catch (final RuntimeException ex3) {
                                            throw a(ex3);
                                        }
                                    }
                                    doubleValue3 = map.get("minZ").doubleValue();
                                }
                                boolean b4;
                                boolean containsKey = b4 = (b5 = map.containsKey("maxX"));
                                try {
                                    final String[] array3;
                                    final String[] array4 = array3 = array;
                                    if (n < 0L) {
                                        break Label_0215;
                                    }
                                    if (array3 != null) {
                                        break Label_0215;
                                    }
                                    if (!b4) {
                                        break Label_0206;
                                    }
                                }
                                catch (final RuntimeException ex4) {
                                    throw a(ex4);
                                }
                            }
                            doubleValue4 = map.get("maxX").doubleValue();
                        }
                        boolean containsKey;
                        b5 = (containsKey = map.containsKey("maxY"));
                        try {
                            if (n < 0L) {
                                break Label_0278;
                            }
                            final String[] array4 = array;
                            if (array4 != null) {
                                break Label_0278;
                            }
                            if (!containsKey) {
                                break Label_0252;
                            }
                        }
                        catch (final RuntimeException ex5) {
                            throw a(ex5);
                        }
                    }
                    doubleValue5 = map.get("maxY").doubleValue();
                    try {
                        value = map;
                        o = map;
                        if (n <= 0L) {
                            break Label_0297;
                        }
                        s = "maxZ";
                        if (array != null) {
                            break Label_0278;
                        }
                        b5 = map.containsKey(s);
                    }
                    catch (final RuntimeException ex6) {
                        throw a(ex6);
                    }
                }
                try {
                    if (!b5) {
                        return new BoundingBox(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6);
                    }
                    o = map;
                }
                catch (final RuntimeException ex7) {
                    throw a(ex7);
                }
            }
            value = ((Map<K, Number>)o).get(s);
        }
        doubleValue6 = ((Number)value).doubleValue();
        return new BoundingBox(doubleValue, doubleValue2, doubleValue3, doubleValue4, doubleValue5, doubleValue6);
    }
    
    @Vulcan_sl
    public Object clone() {
        return this.Vulcan__(new Object[0]);
    }
    
    static {
        a = Vulcan_a.a(-6183971999703438274L, -9128566200313551809L, MethodHandles.lookup().lookupClass()).a(255239880793973L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
