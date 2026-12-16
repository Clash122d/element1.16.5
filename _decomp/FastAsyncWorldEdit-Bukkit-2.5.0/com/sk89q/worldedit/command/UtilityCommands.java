// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import javax.imageio.ImageIO;
import com.fastasyncworldedit.core.util.image.ImageUtil;
import java.awt.RenderingHints;
import com.fastasyncworldedit.core.util.StringMan;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormats;
import com.fastasyncworldedit.core.util.task.DelegateConsumer;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.configuration.Settings;
import java.util.Collections;
import java.util.function.Consumer;
import java.util.LinkedList;
import com.sk89q.worldedit.util.io.file.FilenameResolutionException;
import com.fastasyncworldedit.core.util.MainUtil;
import com.fastasyncworldedit.core.function.QuadFunction;
import com.google.common.base.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.AbstractMap;
import java.net.URI;
import java.util.Map;
import java.util.UUID;
import java.io.File;
import com.sk89q.worldedit.command.util.PrintCommandHelp;
import org.enginehub.piston.annotation.param.ArgFlag;
import com.sk89q.worldedit.command.util.WorldEditAsyncCommandBuilder;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.component.SubtleFormat;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import java.text.NumberFormat;
import java.text.DecimalFormat;
import java.util.Locale;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.IncompleteRegionException;
import java.util.Iterator;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.function.visitor.EntityVisitor;
import java.util.ArrayList;
import com.sk89q.worldedit.function.EntityFunction;
import java.util.function.Supplier;
import com.sk89q.worldedit.command.util.EntityRemover;
import java.util.Objects;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.command.util.CreatureButcher;
import com.sk89q.worldedit.LocalConfiguration;
import com.sk89q.worldedit.function.mask.BlockTypeMask;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.regions.FlatRegion;
import com.sk89q.worldedit.regions.CylinderRegion;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.internal.annotation.VertHeight;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.function.mask.ExistingBlockMask;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.MaskTraverser;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.world.block.BlockTypes;
import org.enginehub.piston.annotation.param.Switch;
import com.sk89q.worldedit.command.util.Logging;
import com.sk89q.worldedit.internal.expression.EvaluationException;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.internal.annotation.Direction;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.entity.Player;
import java.io.IOException;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.command.util.CommandPermissions;
import org.enginehub.piston.annotation.Command;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class UtilityCommands
{
    private final WorldEdit we;
    
    public UtilityCommands(final WorldEdit we) {
        this.we = we;
    }
    
    @Command(name = "/macro", desc = "Generate or run a macro")
    @CommandPermissions({ "worldedit.macro" })
    public void macro(final Actor actor) {
        actor.print(TextComponent.of("This command is currently not implemented."));
    }
    
    @Command(name = "/heightmapinterface", aliases = { "/hmi", "hmi" }, desc = "Generate the heightmap interface: https://github.com/IntellectualSites/HeightMap")
    @CommandPermissions({ "fawe.admin" })
    public void heightmapInterface(final Actor actor, @Arg(name = "min", desc = "int", def = { "100" }) final int min, @Arg(name = "max", desc = "int", def = { "200" }) final int max) throws IOException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "Please wait while we generate the minified heightmaps."
        //     3: invokestatic    com/sk89q/worldedit/util/formatting/text/TextComponent.of:(Ljava/lang/String;)Lcom/sk89q/worldedit/util/formatting/text/TextComponent;
        //     6: invokeinterface com/sk89q/worldedit/extension/platform/Actor.print:(Lcom/sk89q/worldedit/util/formatting/text/Component;)V
        //    11: invokestatic    com/fastasyncworldedit/core/Fawe.platform:()Lcom/fastasyncworldedit/core/IFawe;
        //    14: invokeinterface com/fastasyncworldedit/core/IFawe.getDirectory:()Ljava/io/File;
        //    19: invokestatic    com/fastasyncworldedit/core/configuration/Settings.settings:()Lcom/fastasyncworldedit/core/configuration/Settings;
        //    22: getfield        com/fastasyncworldedit/core/configuration/Settings.PATHS:Lcom/fastasyncworldedit/core/configuration/Settings$PATHS;
        //    25: getfield        com/fastasyncworldedit/core/configuration/Settings$PATHS.HEIGHTMAP:Ljava/lang/String;
        //    28: invokestatic    com/fastasyncworldedit/core/util/MainUtil.getFile:(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;
        //    31: astore          srcFolder
        //    33: new             Ljava/io/File;
        //    36: dup            
        //    37: invokestatic    com/fastasyncworldedit/core/Fawe.platform:()Lcom/fastasyncworldedit/core/IFawe;
        //    40: invokeinterface com/fastasyncworldedit/core/IFawe.getDirectory:()Ljava/io/File;
        //    45: getstatic       java/io/File.separator:Ljava/lang/String;
        //    48: invokedynamic   BootstrapMethod #0, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //    53: invokespecial   java/io/File.<init>:(Ljava/io/File;Ljava/lang/String;)V
        //    56: astore          webSrc
        //    58: new             Ljava/io/File;
        //    61: dup            
        //    62: aload           webSrc
        //    64: getstatic       java/io/File.separator:Ljava/lang/String;
        //    67: invokedynamic   BootstrapMethod #1, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //    72: invokespecial   java/io/File.<init>:(Ljava/io/File;Ljava/lang/String;)V
        //    75: astore          minImages
        //    77: new             Ljava/io/File;
        //    80: dup            
        //    81: aload           webSrc
        //    83: getstatic       java/io/File.separator:Ljava/lang/String;
        //    86: invokedynamic   BootstrapMethod #2, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //    91: invokespecial   java/io/File.<init>:(Ljava/io/File;Ljava/lang/String;)V
        //    94: astore          maxImages
        //    96: aload           srcFolder
        //    98: invokevirtual   java/io/File.getAbsolutePath:()Ljava/lang/String;
        //   101: invokevirtual   java/lang/String.length:()I
        //   104: istore          sub
        //   106: new             Ljava/util/ArrayList;
        //   109: dup            
        //   110: invokespecial   java/util/ArrayList.<init>:()V
        //   113: astore          images
        //   115: aload           srcFolder
        //   117: iload           sub
        //   119: iload_2         /* min */
        //   120: iload_3         /* max */
        //   121: aload_1         /* actor */
        //   122: aload           minImages
        //   124: aload           maxImages
        //   126: aload           images
        //   128: invokedynamic   BootstrapMethod #3, accept:(IIILcom/sk89q/worldedit/extension/platform/Actor;Ljava/io/File;Ljava/io/File;Ljava/util/List;)Ljava/util/function/Consumer;
        //   133: invokestatic    com/fastasyncworldedit/core/util/MainUtil.iterateFiles:(Ljava/io/File;Ljava/util/function/Consumer;)V
        //   136: new             Ljava/lang/StringBuilder;
        //   139: dup            
        //   140: invokespecial   java/lang/StringBuilder.<init>:()V
        //   143: astore          config
        //   145: aload           config
        //   147: ldc             "var images = [\n"
        //   149: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   152: pop            
        //   153: aload           images
        //   155: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   160: astore          11
        //   162: aload           11
        //   164: invokeinterface java/util/Iterator.hasNext:()Z
        //   169: ifeq            208
        //   172: aload           11
        //   174: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   179: checkcast       Ljava/lang/String;
        //   182: astore          image
        //   184: aload           config
        //   186: aload           image
        //   188: getstatic       java/io/File.separator:Ljava/lang/String;
        //   191: ldc             "/"
        //   193: invokevirtual   java/lang/String.replace:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
        //   196: invokedynamic   BootstrapMethod #4, makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
        //   201: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   204: pop            
        //   205: goto            162
        //   208: aload           config
        //   210: ldc             "];\n"
        //   212: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   215: pop            
        //   216: aload           config
        //   218: ldc             "// The low res images (they should all be the same size)\n"
        //   220: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   223: pop            
        //   224: aload           config
        //   226: ldc             "var src_min = \"images/min/\";\n"
        //   228: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   231: pop            
        //   232: aload           config
        //   234: ldc             "// The max resolution images (Use the same if there are no higher resolution ones available)\n"
        //   236: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   239: pop            
        //   240: aload           config
        //   242: ldc             "var src_max = \"images/max/\";\n"
        //   244: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   247: pop            
        //   248: aload           config
        //   250: ldc             "// The local source for the image (used in commands)\n"
        //   252: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   255: pop            
        //   256: aload           config
        //   258: ldc             "var src_local = \"file://\";\n"
        //   260: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   263: pop            
        //   264: new             Ljava/io/File;
        //   267: dup            
        //   268: aload           webSrc
        //   270: ldc             "config.js"
        //   272: invokespecial   java/io/File.<init>:(Ljava/io/File;Ljava/lang/String;)V
        //   275: astore          configFile
        //   277: aload_1         /* actor */
        //   278: ldc_w           "Writing %s"
        //   281: iconst_1       
        //   282: anewarray       Ljava/lang/Object;
        //   285: dup            
        //   286: iconst_0       
        //   287: aload           configFile
        //   289: aastore        
        //   290: invokestatic    java/lang/String.format:(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
        //   293: invokestatic    com/sk89q/worldedit/util/formatting/text/TextComponent.of:(Ljava/lang/String;)Lcom/sk89q/worldedit/util/formatting/text/TextComponent;
        //   296: invokeinterface com/sk89q/worldedit/extension/platform/Actor.print:(Lcom/sk89q/worldedit/util/formatting/text/Component;)V
        //   301: aload           configFile
        //   303: invokevirtual   java/io/File.toPath:()Ljava/nio/file/Path;
        //   306: aload           config
        //   308: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   311: invokevirtual   java/lang/String.getBytes:()[B
        //   314: iconst_0       
        //   315: anewarray       Ljava/nio/file/OpenOption;
        //   318: invokestatic    java/nio/file/Files.write:(Ljava/nio/file/Path;[B[Ljava/nio/file/OpenOption;)Ljava/nio/file/Path;
        //   321: pop            
        //   322: aload_1         /* actor */
        //   323: ldc_w           "Done! See: `FastAsyncWorldEdit/web/heightmap`"
        //   326: invokestatic    com/sk89q/worldedit/util/formatting/text/TextComponent.of:(Ljava/lang/String;)Lcom/sk89q/worldedit/util/formatting/text/TextComponent;
        //   329: invokeinterface com/sk89q/worldedit/extension/platform/Actor.print:(Lcom/sk89q/worldedit/util/formatting/text/Component;)V
        //   334: return         
        //    Exceptions:
        //  throws java.io.IOException
        //    MethodParameters:
        //  Name   Flags  
        //  -----  -----
        //  actor  
        //  min    
        //  max    
        //    StackMapTable: 00 02 FF 00 A2 00 0C 07 00 02 07 00 58 01 01 07 00 8F 07 00 8F 07 00 8F 07 00 8F 01 07 00 D7 07 00 CE 07 00 DD 00 00 FA 00 2D
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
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
    
    @Command(name = "/cancel", aliases = { "fcancel" }, desc = "Cancel your current command")
    @CommandPermissions(value = { "fawe.cancel" }, queued = false)
    public void cancel(final Player player) {
        final int cancelled = player.cancel(false);
        player.print(Caption.of("fawe.cancel.count", cancelled));
    }
    
    @Command(name = "/fill", desc = "Fill a hole")
    @CommandPermissions({ "worldedit.fill" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int fill(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The blocks to fill with") final Pattern pattern, @Arg(desc = "The radius to fill in") final Expression radiusExp, @Arg(desc = "The depth to fill", def = { "1" }) int depth, @Direction @Arg(desc = "The direction to move", def = { "down" }) final BlockVector3 direction) throws WorldEditException, EvaluationException {
        double radius = radiusExp.evaluate(new double[0]);
        radius = Math.max(1.0, radius);
        this.we.checkMaxRadius(radius);
        depth = Math.max(1, depth);
        final BlockVector3 pos = session.getPlacementPosition(actor);
        final int affected = editSession.fillDirection(pos, pattern, radius, depth, direction);
        actor.print(Caption.of("worldedit.fill.created", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/fillr", desc = "Fill a hole recursively")
    @CommandPermissions({ "worldedit.fill.recursive" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int fillr(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The blocks to fill with") final Pattern pattern, @Arg(desc = "The radius to fill in") final Expression radiusExp, @Arg(desc = "The depth to fill", def = { "" }) Integer depth) throws WorldEditException {
        double radius = radiusExp.evaluate(new double[0]);
        radius = Math.max(1.0, radius);
        this.we.checkMaxRadius(radius);
        depth = ((depth == null) ? Integer.MAX_VALUE : Math.max(1, depth));
        this.we.checkMaxRadius(radius);
        final BlockVector3 pos = session.getPlacementPosition(actor);
        final int affected = editSession.fillXZ(pos, pattern, radius, (int)depth, true);
        actor.print(Caption.of("worldedit.fillr.created", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "/drain", desc = "Drain a pool")
    @CommandPermissions({ "worldedit.drain" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int drain(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The radius to drain") final Expression radiusExp, @Switch(name = 'w', desc = "Also un-waterlog blocks") final boolean waterlogged, @Switch(name = 'p', desc = "Also remove water plants") final boolean plants) throws WorldEditException {
        double radius = radiusExp.evaluate(new double[0]);
        radius = Math.max(0.0, radius);
        this.we.checkMaxRadius(radius);
        final int affected = editSession.drainArea(session.getPlacementPosition(actor), radius, waterlogged, plants);
        actor.print(Caption.of("worldedit.drain.drained", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "fixlava", aliases = { "/fixlava" }, desc = "Fix lava to be stationary")
    @CommandPermissions({ "worldedit.fixlava" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int fixLava(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The radius to fix in") double radius) throws WorldEditException {
        radius = Math.max(0.0, radius);
        this.we.checkMaxRadius(radius);
        final int affected = editSession.fixLiquid(session.getPlacementPosition(actor), radius, BlockTypes.LAVA);
        actor.print(Caption.of("worldedit.fixlava.fixed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "fixwater", aliases = { "/fixwater" }, desc = "Fix water to be stationary")
    @CommandPermissions({ "worldedit.fixwater" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int fixWater(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The radius to fix in") double radius) throws WorldEditException {
        radius = Math.max(0.0, radius);
        this.we.checkMaxRadius(radius);
        final int affected = editSession.fixLiquid(session.getPlacementPosition(actor), radius, BlockTypes.WATER);
        actor.print(Caption.of("worldedit.fixwater.fixed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "removeabove", aliases = { "/removeabove" }, desc = "Remove blocks above your head.")
    @CommandPermissions({ "worldedit.removeabove" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int removeAbove(final Actor actor, final World world, final LocalSession session, final EditSession editSession, @Arg(desc = "The apothem of the square to remove from", def = { "1" }) int size, @Arg(desc = "The maximum height above you to remove from", def = { "" }) Integer height) throws WorldEditException {
        size = Math.max(1, size);
        this.we.checkMaxRadius(size);
        height = ((height != null) ? Math.min(world.getMaxY() - world.getMinY() + 1, height + 1) : (world.getMaxY() - world.getMinY() + 1));
        final int affected = editSession.removeAbove(session.getPlacementPosition(actor), size, height);
        actor.print(Caption.of("worldedit.removeabove.removed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "removebelow", aliases = { "/removebelow" }, desc = "Remove blocks below you.")
    @CommandPermissions({ "worldedit.removebelow" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int removeBelow(final Actor actor, final World world, final LocalSession session, final EditSession editSession, @Arg(desc = "The apothem of the square to remove from", def = { "1" }) int size, @Arg(desc = "The maximum height below you to remove from", def = { "" }) Integer height) throws WorldEditException {
        size = Math.max(1, size);
        this.we.checkMaxRadius(size);
        height = ((height != null) ? Math.min(world.getMaxY() - world.getMinY() + 1, height + 1) : (world.getMaxY() - world.getMinY() + 1));
        final int affected = editSession.removeBelow(session.getPlacementPosition(actor), size, height);
        actor.print(Caption.of("worldedit.removebelow.removed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "removenear", aliases = { "/removenear" }, desc = "Remove blocks near you.")
    @CommandPermissions({ "worldedit.removenear" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int removeNear(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The mask of blocks to remove") final Mask mask, @Arg(desc = "The radius of the square to remove from", def = { "50" }) int radius) throws WorldEditException {
        new MaskTraverser(mask).setNewExtent(editSession);
        radius = Math.max(1, radius);
        this.we.checkMaxRadius(radius);
        final int affected = editSession.removeNear(session.getPlacementPosition(actor), mask, radius);
        actor.print(Caption.of("worldedit.removenear.removed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "replacenear", aliases = { "/replacenear" }, desc = "Replace nearby blocks")
    @CommandPermissions({ "worldedit.replacenear" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int replaceNear(final Actor actor, final World world, final LocalSession session, final EditSession editSession, @Arg(desc = "The radius of the square to remove in") int radius, @Arg(desc = "The mask matching blocks to remove", def = { "" }) Mask from, @Arg(desc = "The pattern of blocks to replace with") final Pattern to) throws WorldEditException {
        new MaskTraverser(from).setNewExtent(editSession);
        radius = Math.max(1, radius);
        this.we.checkMaxRadius(radius);
        final BlockVector3 base = session.getPlacementPosition(actor);
        final BlockVector3 min2 = base.subtract(radius, radius, radius);
        final BlockVector3 max2 = base.add(radius, radius, radius);
        final Region region = new CuboidRegion(world, min2, max2);
        if (from == null) {
            from = new ExistingBlockMask(editSession);
        }
        final int affected = editSession.replaceBlocks(region, from, to);
        actor.print(Caption.of("worldedit.replacenear.replaced", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "snow", aliases = { "/snow" }, desc = "Simulates snow")
    @CommandPermissions({ "worldedit.snow" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int snow(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The radius of the cylinder to snow in", def = { "10" }) double size, @VertHeight @Arg(desc = "The height of the cylinder to snow in", def = { "default-vertical-height" }) int height, @Switch(name = 's', desc = "Stack snow layers") final boolean stack) throws WorldEditException {
        size = Math.max(1.0, size);
        height = Math.max(1, height);
        this.we.checkMaxRadius(size);
        final BlockVector3 position = session.getPlacementPosition(actor);
        final CylinderRegion region = new CylinderRegion(position, Vector2.at(size, size), position.getBlockY() - height, position.getBlockY() + height);
        final int affected = editSession.simulateSnow(region, stack);
        actor.print(Caption.of("worldedit.snow.created", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "thaw", aliases = { "/thaw" }, desc = "Thaws the area")
    @CommandPermissions({ "worldedit.thaw" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int thaw(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The radius of the cylinder to thaw in", def = { "10" }) double size, @VertHeight @Arg(desc = "The height of the cylinder to thaw in", def = { "default-vertical-height" }) int height) throws WorldEditException {
        size = Math.max(1.0, size);
        height = Math.max(1, height);
        this.we.checkMaxRadius(size);
        final int affected = editSession.thaw(session.getPlacementPosition(actor), size, height);
        actor.print(Caption.of("worldedit.thaw.removed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "green", aliases = { "/green" }, desc = "Converts dirt to grass blocks in the area")
    @CommandPermissions({ "worldedit.green" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int green(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The radius of the cylinder to convert in", def = { "10" }) double size, @VertHeight @Arg(desc = "The height of the cylinder to convert in", def = { "default-vertical-height" }) int height, @Switch(name = 'f', desc = "Also convert coarse dirt") final boolean convertCoarse) throws WorldEditException {
        size = Math.max(1.0, size);
        height = Math.max(1, height);
        this.we.checkMaxRadius(size);
        final boolean onlyNormalDirt = !convertCoarse;
        final int affected = editSession.green(session.getPlacementPosition(actor), size, height, onlyNormalDirt);
        actor.print(Caption.of("worldedit.green.changed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "extinguish", aliases = { "/ex", "/ext", "/extinguish", "ex", "ext" }, desc = "Extinguish nearby fire")
    @CommandPermissions({ "worldedit.extinguish" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int extinguish(final Actor actor, final LocalSession session, final EditSession editSession, @Arg(desc = "The radius of the square to remove in", def = { "" }) final Integer radius) throws WorldEditException {
        final LocalConfiguration config2 = this.we.getConfiguration();
        final int defaultRadius = (config2.maxRadius != -1) ? Math.min(40, config2.maxRadius) : 40;
        final int size = (radius != null) ? Math.max(1, radius) : defaultRadius;
        this.we.checkMaxRadius(size);
        final Mask mask = new BlockTypeMask(editSession, new BlockType[] { BlockTypes.FIRE });
        final int affected = editSession.removeNear(session.getPlacementPosition(actor), mask, size);
        actor.print(Caption.of("worldedit.extinguish.removed", TextComponent.of(affected)));
        return affected;
    }
    
    @Command(name = "butcher", aliases = { "/butcher" }, desc = "Kill all or nearby mobs")
    @CommandPermissions({ "worldedit.butcher" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int butcher(final Actor actor, @Arg(desc = "Radius to kill mobs in", def = { "" }) Integer radius, @Switch(name = 'p', desc = "Also kill pets") final boolean killPets, @Switch(name = 'n', desc = "Also kill NPCs") final boolean killNpcs, @Switch(name = 'g', desc = "Also kill golems") final boolean killGolems, @Switch(name = 'a', desc = "Also kill animals") final boolean killAnimals, @Switch(name = 'b', desc = "Also kill ambient mobs") final boolean killAmbient, @Switch(name = 't', desc = "Also kill mobs with name tags") final boolean killWithName, @Switch(name = 'f', desc = "Also kill all friendly mobs (Applies the flags `-abgnpt`)") final boolean killFriendly, @Switch(name = 'r', desc = "Also destroy armor stands") final boolean killArmorStands, @Switch(name = 'w', desc = "Also kill water mobs") final boolean killWater) throws WorldEditException {
        final LocalConfiguration config2 = this.we.getConfiguration();
        if (radius == null) {
            radius = config2.butcherDefaultRadius;
        }
        else {
            if (radius < -1) {
                actor.print(Caption.of("worldedit.butcher.explain-all", new Object[0]));
                return 0;
            }
            if (radius == -1 && config2.butcherMaxRadius != -1) {
                radius = config2.butcherMaxRadius;
            }
        }
        if (config2.butcherMaxRadius != -1) {
            radius = Math.min(radius, config2.butcherMaxRadius);
        }
        final CreatureButcher flags = new CreatureButcher(actor);
        flags.or(191, killFriendly);
        flags.or(1, killPets, "worldedit.butcher.pets");
        flags.or(2, killNpcs, "worldedit.butcher.npcs");
        flags.or(8, killGolems, "worldedit.butcher.golems");
        flags.or(4, killAnimals, "worldedit.butcher.animals");
        flags.or(16, killAmbient, "worldedit.butcher.ambient");
        flags.or(32, killWithName, "worldedit.butcher.tagged");
        flags.or(64, killArmorStands, "worldedit.butcher.armorstands");
        flags.or(128, killWater, "worldedit.butcher.water");
        final int finalRadius = radius;
        final int killed = TaskManager.taskManager().sync(() -> {
            finalRadius;
            Objects.requireNonNull(flags);
            final Integer radius2;
            return this.killMatchingEntities(radius2, actor, flags::createFunction);
        });
        actor.print(Caption.of("worldedit.butcher.killed", TextComponent.of(killed), TextComponent.of(radius)));
        return killed;
    }
    
    @Command(name = "remove", aliases = { "rem", "rement", "/remove", "/rem", "/rement" }, desc = "Remove all entities of a type")
    @CommandPermissions({ "worldedit.remove" })
    @Logging(Logging.LogMode.PLACEMENT)
    public int remove(final Actor actor, @Arg(desc = "The type of entity to remove") final EntityRemover remover, @Arg(desc = "The radius of the cuboid to remove from") final int radius) throws WorldEditException {
        if (radius < -1) {
            actor.print(Caption.of("worldedit.remove.explain-all", new Object[0]));
            return 0;
        }
        final int removed = TaskManager.taskManager().sync(() -> {
            radius;
            Objects.requireNonNull(remover);
            final Integer radius2;
            return this.killMatchingEntities(radius2, actor, remover::createFunction);
        });
        actor.print(Caption.of("worldedit.remove.removed", TextComponent.of(removed)));
        return removed;
    }
    
    private int killMatchingEntities(final Integer radius, final Actor actor, final Supplier<EntityFunction> func) throws IncompleteRegionException, MaxChangedBlocksException {
        final List<EntityVisitor> visitors = new ArrayList<EntityVisitor>();
        final LocalSession session = this.we.getSessionManager().get(actor);
        final BlockVector3 center = session.getPlacementPosition(actor);
        final EditSession editSession = session.createEditSession(actor);
        List<? extends Entity> entities;
        if (radius >= 0) {
            final CylinderRegion region = CylinderRegion.createRadius(editSession, center, radius);
            entities = editSession.getEntities(region);
        }
        else {
            entities = editSession.getEntities();
        }
        visitors.add(new EntityVisitor(entities.iterator(), func.get()));
        int killed = 0;
        for (final EntityVisitor visitor : visitors) {
            Operations.completeLegacy(visitor);
            killed += visitor.getAffected();
        }
        session.remember(editSession);
        editSession.close();
        return killed;
    }
    
    private DecimalFormat formatForLocale(final Locale locale) {
        final DecimalFormat format = (DecimalFormat)NumberFormat.getInstance(locale);
        format.applyPattern("#,##0.#####");
        return format;
    }
    
    @Command(name = "/calculate", aliases = { "/calc", "/eval", "/evaluate", "/solve" }, desc = "Evaluate a mathematical expression")
    @CommandPermissions({ "worldedit.calc" })
    public void calc(final Actor actor, @Arg(desc = "Expression to evaluate", variable = true) final List<String> input) {
        Expression expression;
        try {
            expression = Expression.compile(String.join(" ", input), new String[0]);
        }
        catch (final ExpressionException e) {
            actor.print(Caption.of("worldedit.calc.invalid.with-error", TextComponent.of(String.join(" ", input)), TextComponent.of(e.getMessage())));
            return;
        }
        WorldEditAsyncCommandBuilder.createAndSendMessage(actor, () -> {
            final double result = expression.evaluate(new double[0], WorldEdit.getInstance().getSessionManager().get(actor).getTimeout());
            final String formatted = Double.isNaN(result) ? "NaN" : this.formatForLocale(actor.getLocale()).format(result);
            return SubtleFormat.wrap(input + " = ").append(TextComponent.of(formatted, TextColor.LIGHT_PURPLE));
        }, (Component)null);
    }
    
    @Command(name = "/help", desc = "Displays help for WorldEdit commands")
    @CommandPermissions({ "worldedit.help" })
    public void help(final Actor actor, @Switch(name = 's', desc = "List sub-commands of the given command, if applicable") final boolean listSubCommands, @ArgFlag(name = 'p', desc = "The page to retrieve", def = { "1" }) final int page, @Arg(desc = "The command to retrieve help for", def = { "" }, variable = true) final List<String> command) throws WorldEditException {
        PrintCommandHelp.help(command, page, listSubCommands, this.we.getPlatformManager().getPlatformCommandManager().getCommandManager(), actor, "//help");
    }
    
    @Command(name = "/confirm", desc = "Confirm a command")
    @CommandPermissions(value = { "fawe.confirm" }, queued = false)
    public void confirm(final Actor actor) throws WorldEditException {
        if (!actor.confirm()) {
            actor.print(Caption.of("fawe.worldedit.utility.nothing.confirmed", new Object[0]));
        }
    }
    
    public static List<Map.Entry<URI, String>> filesToEntry(final File root, final List<File> files, final UUID uuid) {
        return files.stream().map(input -> {
            final URI uri = input.toURI();
            final String path = getPath(root, input, uuid);
            return new AbstractMap.SimpleEntry(uri, path);
        }).collect((Collector<? super Object, ?, List<Map.Entry<URI, String>>>)Collectors.toList());
    }
    
    public static List<Component> entryToComponent(final File root, final List<Map.Entry<URI, String>> entries, final Function<URI, Boolean> isLoaded, final QuadFunction<String, String, URIType, Boolean, Component> adapter) {
        return entries.stream().map(input -> {
            final URI uri = input.getKey();
            final String path = input.getValue();
            final boolean url = false;
            final boolean loaded = (boolean)isLoaded.apply((Object)uri);
            URIType type = URIType.FILE;
            String name = path;
            final String uriStr = uri.toString();
            if (uriStr.startsWith("file:/")) {
                final File file = new File(uri.getPath());
                name = file.getName();
                if (file.isDirectory()) {
                    type = URIType.DIRECTORY;
                }
                else if (name.indexOf(46) != -1) {
                    name = name.substring(0, name.lastIndexOf(46));
                }
                try {
                    if (!MainUtil.isInSubDirectory(root, file) && !WorldEdit.getInstance().getConfiguration().allowSymlinks) {
                        throw new FilenameResolutionException(name, Caption.of("worldedit.error.file-resolution.outside-root", new Object[0]));
                    }
                }
                catch (final IOException ex) {}
            }
            else if (uriStr.startsWith("http://") || uriStr.startsWith("https://")) {
                type = URIType.URL;
            }
            else {
                type = URIType.OTHER;
            }
            return (Component)adapter.apply(name, path, type, loaded);
        }).collect((Collector<? super Object, ?, List<Component>>)Collectors.toList());
    }
    
    public static List<File> getFiles(final File dir, final Actor actor, final List<String> args, final String formatName, final boolean playerFolder, final boolean oldFirst, final boolean newFirst) {
        final LinkedList obj;
        final List<File> fileList = obj = new LinkedList();
        Objects.requireNonNull(obj);
        getFiles(dir, actor, args, formatName, playerFolder, (Consumer<File>)obj::add);
        if (fileList.isEmpty()) {
            actor.print(Caption.of("fawe.worldedit.schematic.schematic.none", new Object[0]));
            return Collections.emptyList();
        }
        final int sortType = oldFirst ? -1 : (newFirst ? 1 : 0);
        fileList.sort((f1, f2) -> {
            final boolean dir2 = f1.isDirectory();
            final boolean dir3 = f2.isDirectory();
            if (dir2 != dir3) {
                return dir2 ? -1 : 1;
            }
            else {
                int res;
                if (sortType == 0) {
                    final int p2 = f1.getParent().compareTo(f2.getParent());
                    if (p2 == 0) {
                        res = f1.getName().compareTo(f2.getName());
                    }
                    else {
                        res = p2;
                    }
                }
                else {
                    res = Long.compare(f1.lastModified(), f2.lastModified());
                    if (sortType == 1) {
                        res = -res;
                    }
                }
                return res;
            }
        });
        return fileList;
    }
    
    public static void getFiles(final File dir, final Actor actor, final List<String> args, final String formatName, final boolean playerFolder, Consumer<File> forEachFile) {
        final Consumer<File> rootFunction = forEachFile;
        final int len = args.size();
        final List<String> filters = new ArrayList<String>();
        String dirFilter = File.separator;
        boolean listMine = false;
        boolean listGlobal = !Settings.settings().PATHS.PER_PLAYER_SCHEMATICS;
        if (len > 0) {
            for (String arg : args) {
                final String lowerCase = arg.toLowerCase(Locale.ROOT);
                switch (lowerCase) {
                    case "me":
                    case "mine":
                    case "local":
                    case "private": {
                        listMine = true;
                        continue;
                    }
                    case "public":
                    case "global": {
                        listGlobal = true;
                        continue;
                    }
                    case "all": {
                        listMine = true;
                        listGlobal = true;
                        continue;
                    }
                    default: {
                        if (arg.endsWith("/") || arg.endsWith(File.separator)) {
                            arg = arg.replace("/", File.separator);
                            String newDirFilter = dirFilter + arg;
                            final boolean exists = new File(dir, newDirFilter).exists() || (playerFolder && MainUtil.resolveRelative(new File(dir, actor.getUniqueId() + newDirFilter)).exists());
                            if (!exists) {
                                arg = arg.substring(0, arg.length() - File.separator.length());
                                if (arg.length() > 3 && arg.length() <= 16) {
                                    final UUID fromName = Fawe.platform().getUUID(arg);
                                    if (fromName != null) {
                                        newDirFilter = dirFilter + fromName + File.separator;
                                        listGlobal = true;
                                    }
                                }
                            }
                            dirFilter = newDirFilter;
                            continue;
                        }
                        filters.add(arg);
                        continue;
                    }
                }
            }
        }
        if (!listMine && !listGlobal) {
            listMine = true;
        }
        final List<File> toFilter = new ArrayList<File>();
        if (!filters.isEmpty()) {
            forEachFile = new DelegateConsumer<File>(forEachFile) {
                @Override
                public void accept(final File file) {
                    toFilter.add(file);
                }
            };
        }
        if (formatName != null) {
            final ClipboardFormat cf = ClipboardFormats.findByAlias(formatName);
            forEachFile = new DelegateConsumer<File>(forEachFile) {
                @Override
                public void accept(final File file) {
                    if (cf.isFormat(file)) {
                        super.accept(file);
                    }
                }
            };
        }
        else {
            forEachFile = new DelegateConsumer<File>(forEachFile) {
                @Override
                public void accept(final File file) {
                    if (!file.toString().endsWith(".cached")) {
                        super.accept(file);
                    }
                }
            };
        }
        if (playerFolder) {
            if (listMine) {
                final File playerDir = MainUtil.resolveRelative(new File(dir, actor.getUniqueId() + dirFilter));
                if (!actor.hasPermission("worldedit.schematic.list.other") && StringMan.containsUuid(dirFilter)) {
                    return;
                }
                if (playerDir.exists()) {
                    if (!actor.hasPermission("worldedit.schematic.list.other")) {
                        forEachFile = new DelegateConsumer<File>(forEachFile) {
                            @Override
                            public void accept(final File f) {
                                try {
                                    if (f.isDirectory() && !UUID.fromString(f.getName()).equals(actor.getUniqueId())) {
                                        return;
                                    }
                                }
                                catch (final IllegalArgumentException ex) {}
                                super.accept(f);
                            }
                        };
                    }
                    allFiles(playerDir.listFiles(), false, forEachFile);
                }
            }
            if (listGlobal) {
                final File rel = MainUtil.resolveRelative(new File(dir, dirFilter));
                forEachFile = new DelegateConsumer<File>(forEachFile) {
                    @Override
                    public void accept(final File f) {
                        try {
                            if (f.isDirectory()) {
                                UUID.fromString(f.getName());
                                return;
                            }
                        }
                        catch (final IllegalArgumentException ex) {}
                        super.accept(f);
                    }
                };
                if (rel.exists()) {
                    allFiles(rel.listFiles(), false, forEachFile);
                }
            }
        }
        else {
            final File rel = MainUtil.resolveRelative(new File(dir, dirFilter));
            if (rel.exists()) {
                allFiles(rel.listFiles(), false, forEachFile);
            }
        }
        if (!filters.isEmpty() && !toFilter.isEmpty()) {
            final List<File> result = filter(toFilter, filters);
            for (final File file : result) {
                rootFunction.accept(file);
            }
        }
    }
    
    private static List<File> filter(List<File> fileList, final List<String> filters) {
        final String[] normalizedNames = new String[fileList.size()];
        for (int i = 0; i < fileList.size(); ++i) {
            String normalized = fileList.get(i).getName().toLowerCase(Locale.ROOT);
            if (normalized.startsWith("../")) {
                normalized = normalized.substring(3);
            }
            normalizedNames[i] = normalized.replace("/", File.separator);
        }
        for (final String filter : filters) {
            if (fileList.isEmpty()) {
                return fileList;
            }
            String lowerFilter = filter.toLowerCase(Locale.ROOT).replace("/", File.separator);
            final List<File> newList = new ArrayList<File>();
            for (int j = 0; j < normalizedNames.length; ++j) {
                if (normalizedNames[j].startsWith(lowerFilter)) {
                    newList.add(fileList.get(j));
                }
            }
            if (newList.isEmpty()) {
                for (int j = 0; j < normalizedNames.length; ++j) {
                    if (normalizedNames[j].contains(lowerFilter)) {
                        newList.add(fileList.get(j));
                    }
                }
                if (newList.isEmpty()) {
                    final String checkName = filter.replace("\\", "/").split("/")[0];
                    if (checkName.length() > 3 && checkName.length() <= 16) {
                        final UUID fromName = Fawe.platform().getUUID(checkName);
                        if (fromName != null) {
                            lowerFilter = filter.replaceFirst(checkName, fromName.toString()).toLowerCase(Locale.ROOT);
                            for (int k = 0; k < normalizedNames.length; ++k) {
                                if (normalizedNames[k].startsWith(lowerFilter)) {
                                    newList.add(fileList.get(k));
                                }
                            }
                        }
                    }
                }
            }
            fileList = newList;
        }
        return fileList;
    }
    
    public static void allFiles(final File[] files, final boolean recursive, final Consumer<File> task) {
        if (files == null || files.length == 0) {
            return;
        }
        for (final File f : files) {
            if (f.isDirectory()) {
                if (recursive) {
                    allFiles(f.listFiles(), recursive, task);
                }
                else {
                    task.accept(f);
                }
            }
            else {
                task.accept(f);
            }
        }
    }
    
    public static String getPath(final File root, final File file, final UUID uuid) {
        File dir;
        if (uuid != null) {
            dir = new File(root, uuid.toString());
        }
        else {
            dir = root;
        }
        final ClipboardFormat format = ClipboardFormats.findByFile(file);
        URI relative = dir.toURI().relativize(file.toURI());
        final StringBuilder name = new StringBuilder();
        if (relative.isAbsolute()) {
            relative = root.toURI().relativize(file.toURI());
            name.append(".." + File.separator);
        }
        name.append(relative.getPath());
        return name.toString();
    }
    
    public enum URIType
    {
        URL, 
        FILE, 
        DIRECTORY, 
        OTHER;
    }
}
