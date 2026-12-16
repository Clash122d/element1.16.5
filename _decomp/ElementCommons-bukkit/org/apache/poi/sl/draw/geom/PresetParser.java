// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.sl.draw.geom;

import org.apache.poi.util.POILogFactory;
import java.util.function.BiConsumer;
import org.apache.poi.sl.usermodel.PaintStyle;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import java.util.HashMap;
import java.util.Map;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.Internal;

@Internal
class PresetParser
{
    private static final POILogger LOG;
    private Mode mode;
    private final Map<String, CustomGeometry> geom;
    private CustomGeometry customGeometry;
    private boolean useAdjustValue;
    private Path path;
    
    PresetParser(final Mode mode) {
        this.geom = new HashMap<String, CustomGeometry>();
        this.mode = mode;
        if (mode == Mode.SHAPE) {
            this.customGeometry = new CustomGeometry();
            this.geom.put("custom", this.customGeometry);
        }
    }
    
    void parse(final XMLStreamReader sr) throws XMLStreamException {
        while (sr.hasNext()) {
            switch (sr.next()) {
                case 1: {
                    this.mode.handler.update(this, sr);
                    continue;
                }
                case 2: {
                    this.endContext();
                    continue;
                }
                case 8: {
                    return;
                }
                default: {
                    continue;
                }
            }
        }
    }
    
    Map<String, CustomGeometry> getGeom() {
        return this.geom;
    }
    
    private void updateFile(final XMLStreamReader sr) {
        final String name = sr.getLocalName();
        assert "presetShapeDefinitons".equals(name);
        this.mode = Mode.SHAPE_LST;
    }
    
    private void updateShapeList(final XMLStreamReader sr) {
        final String name = sr.getLocalName();
        this.customGeometry = new CustomGeometry();
        if (this.geom.containsKey(name)) {
            PresetParser.LOG.log(5, "Duplicate definition of " + name);
        }
        this.geom.put(name, this.customGeometry);
        this.mode = Mode.SHAPE;
    }
    
    private void updateShape(final XMLStreamReader sr) throws XMLStreamException {
        final String localName;
        final String name = localName = sr.getLocalName();
        switch (localName) {
            case "avLst": {
                this.useAdjustValue = true;
                this.mode = Mode.GUIDE_LST;
                break;
            }
            case "gdLst": {
                this.useAdjustValue = false;
                this.mode = Mode.GUIDE_LST;
                break;
            }
            case "ahLst": {
                this.mode = Mode.AH_LST;
                break;
            }
            case "cxnLst": {
                this.mode = Mode.CXN_LST;
                break;
            }
            case "rect": {
                this.addRectangle(sr);
                break;
            }
            case "pathLst": {
                this.mode = Mode.PATH_LST;
                break;
            }
        }
    }
    
    private void updateGuideList(final XMLStreamReader sr) throws XMLStreamException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface javax/xml/stream/XMLStreamReader.getLocalName:()Ljava/lang/String;
        //     6: astore_2        /* name */
        //     7: getstatic       org/apache/poi/sl/draw/geom/PresetParser.$assertionsDisabled:Z
        //    10: ifne            30
        //    13: ldc             "gd"
        //    15: aload_2         /* name */
        //    16: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    19: ifne            30
        //    22: new             Ljava/lang/AssertionError;
        //    25: dup            
        //    26: invokespecial   java/lang/AssertionError.<init>:()V
        //    29: athrow         
        //    30: aload_0         /* this */
        //    31: getfield        org/apache/poi/sl/draw/geom/PresetParser.useAdjustValue:Z
        //    34: ifeq            62
        //    37: aload_0         /* this */
        //    38: getfield        org/apache/poi/sl/draw/geom/PresetParser.customGeometry:Lorg/apache/poi/sl/draw/geom/CustomGeometry;
        //    41: new             Lorg/apache/poi/sl/draw/geom/AdjustValue;
        //    44: dup            
        //    45: invokespecial   org/apache/poi/sl/draw/geom/AdjustValue.<init>:()V
        //    48: dup            
        //    49: astore_3        /* gd */
        //    50: checkcast       Lorg/apache/poi/sl/draw/geom/AdjustValue;
        //    53: checkcast       Lorg/apache/poi/sl/draw/geom/AdjustValue;
        //    56: invokevirtual   org/apache/poi/sl/draw/geom/CustomGeometry.addAdjustGuide:(Lorg/apache/poi/sl/draw/geom/AdjustValue;)V
        //    59: goto            78
        //    62: aload_0         /* this */
        //    63: getfield        org/apache/poi/sl/draw/geom/PresetParser.customGeometry:Lorg/apache/poi/sl/draw/geom/CustomGeometry;
        //    66: new             Lorg/apache/poi/sl/draw/geom/Guide;
        //    69: dup            
        //    70: invokespecial   org/apache/poi/sl/draw/geom/Guide.<init>:()V
        //    73: dup            
        //    74: astore_3        /* gd */
        //    75: invokevirtual   org/apache/poi/sl/draw/geom/CustomGeometry.addGeomGuide:(Lorg/apache/poi/sl/draw/geom/Guide;)V
        //    78: aload_0         /* this */
        //    79: aload_1         /* sr */
        //    80: aload_3         /* gd */
        //    81: invokedynamic   BootstrapMethod #0, accept:(Lorg/apache/poi/sl/draw/geom/Guide;)Ljava/util/function/BiConsumer;
        //    86: invokespecial   org/apache/poi/sl/draw/geom/PresetParser.parseAttributes:(Ljavax/xml/stream/XMLStreamReader;Ljava/util/function/BiConsumer;)V
        //    89: aload_1         /* sr */
        //    90: invokestatic    org/apache/poi/sl/draw/geom/PresetParser.nextTag:(Ljavax/xml/stream/XMLStreamReader;)I
        //    93: istore          tag
        //    95: getstatic       org/apache/poi/sl/draw/geom/PresetParser.$assertionsDisabled:Z
        //    98: ifne            115
        //   101: iload           tag
        //   103: iconst_2       
        //   104: if_icmpeq       115
        //   107: new             Ljava/lang/AssertionError;
        //   110: dup            
        //   111: invokespecial   java/lang/AssertionError.<init>:()V
        //   114: athrow         
        //   115: return         
        //    Exceptions:
        //  throws javax.xml.stream.XMLStreamException
        //    StackMapTable: 00 04 FC 00 1E 07 00 6D 1F FC 00 0F 07 00 BE FC 00 24 01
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
    
    private void updateAhList(final XMLStreamReader sr) throws XMLStreamException {
        final String localName;
        final String name2 = localName = sr.getLocalName();
        switch (localName) {
            case "ahXY": {
                this.addXY(sr);
                break;
            }
            case "ahPolar": {
                this.addPolar(sr);
                break;
            }
        }
    }
    
    private void addXY(final XMLStreamReader sr) throws XMLStreamException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   org/apache/poi/sl/draw/geom/XYAdjustHandle.<init>:()V
        //     7: astore_2        /* ahXY */
        //     8: aload_0         /* this */
        //     9: getfield        org/apache/poi/sl/draw/geom/PresetParser.customGeometry:Lorg/apache/poi/sl/draw/geom/CustomGeometry;
        //    12: aload_2         /* ahXY */
        //    13: invokevirtual   org/apache/poi/sl/draw/geom/CustomGeometry.addAdjustHandle:(Lorg/apache/poi/sl/draw/geom/AdjustHandle;)V
        //    16: aload_0         /* this */
        //    17: aload_1         /* sr */
        //    18: aload_2         /* ahXY */
        //    19: invokedynamic   BootstrapMethod #1, accept:(Lorg/apache/poi/sl/draw/geom/XYAdjustHandle;)Ljava/util/function/BiConsumer;
        //    24: invokespecial   org/apache/poi/sl/draw/geom/PresetParser.parseAttributes:(Ljavax/xml/stream/XMLStreamReader;Ljava/util/function/BiConsumer;)V
        //    27: aload_2         /* ahXY */
        //    28: aload_0         /* this */
        //    29: aload_1         /* sr */
        //    30: invokespecial   org/apache/poi/sl/draw/geom/PresetParser.parsePosPoint:(Ljavax/xml/stream/XMLStreamReader;)Lorg/apache/poi/sl/draw/geom/AdjustPoint;
        //    33: invokevirtual   org/apache/poi/sl/draw/geom/XYAdjustHandle.setPos:(Lorg/apache/poi/sl/draw/geom/AdjustPoint;)V
        //    36: return         
        //    Exceptions:
        //  throws javax.xml.stream.XMLStreamException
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
    
    private void addPolar(final XMLStreamReader sr) throws XMLStreamException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   org/apache/poi/sl/draw/geom/PolarAdjustHandle.<init>:()V
        //     7: astore_2        /* ahPolar */
        //     8: aload_0         /* this */
        //     9: getfield        org/apache/poi/sl/draw/geom/PresetParser.customGeometry:Lorg/apache/poi/sl/draw/geom/CustomGeometry;
        //    12: aload_2         /* ahPolar */
        //    13: invokevirtual   org/apache/poi/sl/draw/geom/CustomGeometry.addAdjustHandle:(Lorg/apache/poi/sl/draw/geom/AdjustHandle;)V
        //    16: aload_0         /* this */
        //    17: aload_1         /* sr */
        //    18: aload_2         /* ahPolar */
        //    19: invokedynamic   BootstrapMethod #2, accept:(Lorg/apache/poi/sl/draw/geom/PolarAdjustHandle;)Ljava/util/function/BiConsumer;
        //    24: invokespecial   org/apache/poi/sl/draw/geom/PresetParser.parseAttributes:(Ljavax/xml/stream/XMLStreamReader;Ljava/util/function/BiConsumer;)V
        //    27: aload_2         /* ahPolar */
        //    28: aload_0         /* this */
        //    29: aload_1         /* sr */
        //    30: invokespecial   org/apache/poi/sl/draw/geom/PresetParser.parsePosPoint:(Ljavax/xml/stream/XMLStreamReader;)Lorg/apache/poi/sl/draw/geom/AdjustPoint;
        //    33: invokevirtual   org/apache/poi/sl/draw/geom/PolarAdjustHandle.setPos:(Lorg/apache/poi/sl/draw/geom/AdjustPoint;)V
        //    36: return         
        //    Exceptions:
        //  throws javax.xml.stream.XMLStreamException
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
    
    private void updateCxnList(final XMLStreamReader sr) throws XMLStreamException {
        final String name2 = sr.getLocalName();
        assert "cxn".equals(name2);
        final ConnectionSite cxn = new ConnectionSite();
        this.customGeometry.addConnectionSite(cxn);
        this.parseAttributes(sr, (key, val) -> {
            if ("ang".equals(key)) {
                cxn.setAng(val);
            }
            return;
        });
        cxn.setPos(this.parsePosPoint(sr));
    }
    
    private void updatePathLst(final XMLStreamReader sr) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface javax/xml/stream/XMLStreamReader.getLocalName:()Ljava/lang/String;
        //     6: astore_2        /* name */
        //     7: getstatic       org/apache/poi/sl/draw/geom/PresetParser.$assertionsDisabled:Z
        //    10: ifne            31
        //    13: ldc_w           "path"
        //    16: aload_2         /* name */
        //    17: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    20: ifne            31
        //    23: new             Ljava/lang/AssertionError;
        //    26: dup            
        //    27: invokespecial   java/lang/AssertionError.<init>:()V
        //    30: athrow         
        //    31: aload_0         /* this */
        //    32: new             Lorg/apache/poi/sl/draw/geom/Path;
        //    35: dup            
        //    36: invokespecial   org/apache/poi/sl/draw/geom/Path.<init>:()V
        //    39: putfield        org/apache/poi/sl/draw/geom/PresetParser.path:Lorg/apache/poi/sl/draw/geom/Path;
        //    42: aload_0         /* this */
        //    43: getfield        org/apache/poi/sl/draw/geom/PresetParser.customGeometry:Lorg/apache/poi/sl/draw/geom/CustomGeometry;
        //    46: aload_0         /* this */
        //    47: getfield        org/apache/poi/sl/draw/geom/PresetParser.path:Lorg/apache/poi/sl/draw/geom/Path;
        //    50: invokevirtual   org/apache/poi/sl/draw/geom/CustomGeometry.addPath:(Lorg/apache/poi/sl/draw/geom/Path;)V
        //    53: aload_0         /* this */
        //    54: aload_1         /* sr */
        //    55: aload_0         /* this */
        //    56: invokedynamic   BootstrapMethod #4, accept:(Lorg/apache/poi/sl/draw/geom/PresetParser;)Ljava/util/function/BiConsumer;
        //    61: invokespecial   org/apache/poi/sl/draw/geom/PresetParser.parseAttributes:(Ljavax/xml/stream/XMLStreamReader;Ljava/util/function/BiConsumer;)V
        //    64: aload_0         /* this */
        //    65: getstatic       org/apache/poi/sl/draw/geom/PresetParser$Mode.PATH:Lorg/apache/poi/sl/draw/geom/PresetParser$Mode;
        //    68: putfield        org/apache/poi/sl/draw/geom/PresetParser.mode:Lorg/apache/poi/sl/draw/geom/PresetParser$Mode;
        //    71: return         
        //    StackMapTable: 00 01 FC 00 1F 07 00 6D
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
    
    private static PaintStyle.PaintModifier mapFill(final String fill) {
        switch (fill) {
            default: {
                return PaintStyle.PaintModifier.NONE;
            }
            case "norm": {
                return PaintStyle.PaintModifier.NORM;
            }
            case "lighten": {
                return PaintStyle.PaintModifier.LIGHTEN;
            }
            case "lightenLess": {
                return PaintStyle.PaintModifier.LIGHTEN_LESS;
            }
            case "darken": {
                return PaintStyle.PaintModifier.DARKEN;
            }
            case "darkenLess": {
                return PaintStyle.PaintModifier.DARKEN_LESS;
            }
        }
    }
    
    private void updatePath(final XMLStreamReader sr) throws XMLStreamException {
        final String localName;
        final String name3 = localName = sr.getLocalName();
        switch (localName) {
            case "close": {
                this.closePath(sr);
                break;
            }
            case "moveTo": {
                this.moveTo(sr);
                break;
            }
            case "lnTo": {
                this.lineTo(sr);
                break;
            }
            case "arcTo": {
                this.arcTo(sr);
                break;
            }
            case "quadBezTo": {
                this.quadBezTo(sr);
                break;
            }
            case "cubicBezTo": {
                this.cubicBezTo(sr);
                break;
            }
        }
    }
    
    private void closePath(final XMLStreamReader sr) throws XMLStreamException {
        this.path.addCommand(new ClosePathCommand());
        final int tag2 = nextTag(sr);
        assert tag2 == 2;
    }
    
    private void moveTo(final XMLStreamReader sr) throws XMLStreamException {
        final MoveToCommand cmd = new MoveToCommand();
        this.path.addCommand(cmd);
        final AdjustPoint pt = this.parsePtPoint(sr, true);
        assert pt != null;
        cmd.setPt(pt);
    }
    
    private void lineTo(final XMLStreamReader sr) throws XMLStreamException {
        final LineToCommand cmd = new LineToCommand();
        this.path.addCommand(cmd);
        final AdjustPoint pt = this.parsePtPoint(sr, true);
        assert pt != null;
        cmd.setPt(pt);
    }
    
    private void arcTo(final XMLStreamReader sr) throws XMLStreamException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   org/apache/poi/sl/draw/geom/ArcToCommand.<init>:()V
        //     7: astore_2        /* cmd */
        //     8: aload_0         /* this */
        //     9: getfield        org/apache/poi/sl/draw/geom/PresetParser.path:Lorg/apache/poi/sl/draw/geom/Path;
        //    12: aload_2         /* cmd */
        //    13: invokevirtual   org/apache/poi/sl/draw/geom/Path.addCommand:(Lorg/apache/poi/sl/draw/geom/PathCommand;)V
        //    16: aload_0         /* this */
        //    17: aload_1         /* sr */
        //    18: aload_2         /* cmd */
        //    19: invokedynamic   BootstrapMethod #5, accept:(Lorg/apache/poi/sl/draw/geom/ArcToCommand;)Ljava/util/function/BiConsumer;
        //    24: invokespecial   org/apache/poi/sl/draw/geom/PresetParser.parseAttributes:(Ljavax/xml/stream/XMLStreamReader;Ljava/util/function/BiConsumer;)V
        //    27: aload_1         /* sr */
        //    28: invokestatic    org/apache/poi/sl/draw/geom/PresetParser.nextTag:(Ljavax/xml/stream/XMLStreamReader;)I
        //    31: istore_3        /* tag */
        //    32: getstatic       org/apache/poi/sl/draw/geom/PresetParser.$assertionsDisabled:Z
        //    35: ifne            51
        //    38: iload_3         /* tag */
        //    39: iconst_2       
        //    40: if_icmpeq       51
        //    43: new             Ljava/lang/AssertionError;
        //    46: dup            
        //    47: invokespecial   java/lang/AssertionError.<init>:()V
        //    50: athrow         
        //    51: return         
        //    Exceptions:
        //  throws javax.xml.stream.XMLStreamException
        //    StackMapTable: 00 01 FD 00 33 07 01 96 01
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
    
    private void quadBezTo(final XMLStreamReader sr) throws XMLStreamException {
        final QuadToCommand cmd2 = new QuadToCommand();
        this.path.addCommand(cmd2);
        final AdjustPoint pt1 = this.parsePtPoint(sr, false);
        final AdjustPoint pt2 = this.parsePtPoint(sr, true);
        assert pt1 != null && pt2 != null;
        cmd2.setPt1(pt1);
        cmd2.setPt2(pt2);
    }
    
    private void cubicBezTo(final XMLStreamReader sr) throws XMLStreamException {
        final CurveToCommand cmd2 = new CurveToCommand();
        this.path.addCommand(cmd2);
        final AdjustPoint pt1 = this.parsePtPoint(sr, false);
        final AdjustPoint pt2 = this.parsePtPoint(sr, false);
        final AdjustPoint pt3 = this.parsePtPoint(sr, true);
        assert pt1 != null && pt2 != null && pt3 != null;
        cmd2.setPt1(pt1);
        cmd2.setPt2(pt2);
        cmd2.setPt3(pt3);
    }
    
    private void addRectangle(final XMLStreamReader sr) throws XMLStreamException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: anewarray       Ljava/lang/String;
        //     4: astore_2        /* ltrb */
        //     5: aload_0         /* this */
        //     6: aload_1         /* sr */
        //     7: aload_2         /* ltrb */
        //     8: invokedynamic   BootstrapMethod #6, accept:([Ljava/lang/String;)Ljava/util/function/BiConsumer;
        //    13: invokespecial   org/apache/poi/sl/draw/geom/PresetParser.parseAttributes:(Ljavax/xml/stream/XMLStreamReader;Ljava/util/function/BiConsumer;)V
        //    16: aload_0         /* this */
        //    17: getfield        org/apache/poi/sl/draw/geom/PresetParser.customGeometry:Lorg/apache/poi/sl/draw/geom/CustomGeometry;
        //    20: aload_2         /* ltrb */
        //    21: iconst_0       
        //    22: aaload         
        //    23: aload_2         /* ltrb */
        //    24: iconst_1       
        //    25: aaload         
        //    26: aload_2         /* ltrb */
        //    27: iconst_2       
        //    28: aaload         
        //    29: aload_2         /* ltrb */
        //    30: iconst_3       
        //    31: aaload         
        //    32: invokevirtual   org/apache/poi/sl/draw/geom/CustomGeometry.setTextBounds:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //    35: aload_1         /* sr */
        //    36: invokestatic    org/apache/poi/sl/draw/geom/PresetParser.nextTag:(Ljavax/xml/stream/XMLStreamReader;)I
        //    39: istore_3        /* tag */
        //    40: getstatic       org/apache/poi/sl/draw/geom/PresetParser.$assertionsDisabled:Z
        //    43: ifne            59
        //    46: iload_3         /* tag */
        //    47: iconst_2       
        //    48: if_icmpeq       59
        //    51: new             Ljava/lang/AssertionError;
        //    54: dup            
        //    55: invokespecial   java/lang/AssertionError.<init>:()V
        //    58: athrow         
        //    59: return         
        //    Exceptions:
        //  throws javax.xml.stream.XMLStreamException
        //    StackMapTable: 00 01 FD 00 3B 07 01 C4 01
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
    
    private void endContext() {
        switch (this.mode) {
            case FILE:
            case SHAPE_LST: {
                this.mode = Mode.FILE;
                break;
            }
            case SHAPE: {
                this.mode = Mode.SHAPE_LST;
                break;
            }
            case CXN_LST:
            case AH_LST:
            case GUIDE_LST:
            case PATH_LST: {
                this.useAdjustValue = false;
                this.path = null;
                this.mode = Mode.SHAPE;
                break;
            }
            case PATH: {
                this.path = null;
                this.mode = Mode.PATH_LST;
                break;
            }
        }
    }
    
    private AdjustPoint parsePosPoint(final XMLStreamReader sr) throws XMLStreamException {
        return this.parseAdjPoint(sr, true, "pos");
    }
    
    private AdjustPoint parsePtPoint(final XMLStreamReader sr, final boolean closeOuter) throws XMLStreamException {
        return this.parseAdjPoint(sr, closeOuter, "pt");
    }
    
    private AdjustPoint parseAdjPoint(final XMLStreamReader sr, final boolean closeOuter, final String name) throws XMLStreamException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    org/apache/poi/sl/draw/geom/PresetParser.nextTag:(Ljavax/xml/stream/XMLStreamReader;)I
        //     4: istore          tag
        //     6: iload           tag
        //     8: iconst_2       
        //     9: if_icmpne       14
        //    12: aconst_null    
        //    13: areturn        
        //    14: getstatic       org/apache/poi/sl/draw/geom/PresetParser.$assertionsDisabled:Z
        //    17: ifne            41
        //    20: aload_3         /* name */
        //    21: aload_1         /* sr */
        //    22: invokeinterface javax/xml/stream/XMLStreamReader.getLocalName:()Ljava/lang/String;
        //    27: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    30: ifne            41
        //    33: new             Ljava/lang/AssertionError;
        //    36: dup            
        //    37: invokespecial   java/lang/AssertionError.<init>:()V
        //    40: athrow         
        //    41: new             Lorg/apache/poi/sl/draw/geom/AdjustPoint;
        //    44: dup            
        //    45: invokespecial   org/apache/poi/sl/draw/geom/AdjustPoint.<init>:()V
        //    48: astore          pos
        //    50: aload_0         /* this */
        //    51: aload_1         /* sr */
        //    52: aload           pos
        //    54: invokedynamic   BootstrapMethod #7, accept:(Lorg/apache/poi/sl/draw/geom/AdjustPoint;)Ljava/util/function/BiConsumer;
        //    59: invokespecial   org/apache/poi/sl/draw/geom/PresetParser.parseAttributes:(Ljavax/xml/stream/XMLStreamReader;Ljava/util/function/BiConsumer;)V
        //    62: aload_1         /* sr */
        //    63: invokestatic    org/apache/poi/sl/draw/geom/PresetParser.nextTag:(Ljavax/xml/stream/XMLStreamReader;)I
        //    66: istore          tag
        //    68: getstatic       org/apache/poi/sl/draw/geom/PresetParser.$assertionsDisabled:Z
        //    71: ifne            88
        //    74: iload           tag
        //    76: iconst_2       
        //    77: if_icmpeq       88
        //    80: new             Ljava/lang/AssertionError;
        //    83: dup            
        //    84: invokespecial   java/lang/AssertionError.<init>:()V
        //    87: athrow         
        //    88: iload_2         /* closeOuter */
        //    89: ifeq            118
        //    92: aload_1         /* sr */
        //    93: invokestatic    org/apache/poi/sl/draw/geom/PresetParser.nextTag:(Ljavax/xml/stream/XMLStreamReader;)I
        //    96: istore          tag
        //    98: getstatic       org/apache/poi/sl/draw/geom/PresetParser.$assertionsDisabled:Z
        //   101: ifne            118
        //   104: iload           tag
        //   106: iconst_2       
        //   107: if_icmpeq       118
        //   110: new             Ljava/lang/AssertionError;
        //   113: dup            
        //   114: invokespecial   java/lang/AssertionError.<init>:()V
        //   117: athrow         
        //   118: aload           pos
        //   120: areturn        
        //    Exceptions:
        //  throws javax.xml.stream.XMLStreamException
        //    StackMapTable: 00 04 FC 00 0E 01 1A FC 00 2E 07 01 88 1D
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
    
    private void parseAttributes(final XMLStreamReader sr, final BiConsumer<String, String> c) {
        for (int i = 0; i < sr.getAttributeCount(); ++i) {
            c.accept(sr.getAttributeLocalName(i), sr.getAttributeValue(i));
        }
    }
    
    private static int nextTag(final XMLStreamReader sr) throws XMLStreamException {
        int tag5;
        do {
            tag5 = sr.next();
        } while (tag5 != 1 && tag5 != 2 && tag5 != 8);
        return tag5;
    }
    
    private static String collapseString(final String text) {
        if (text == null) {
            return null;
        }
        int len;
        int s;
        for (len = text.length(), s = 0; s < len && !isWhiteSpace(text.charAt(s)); ++s) {}
        if (s == len) {
            return text;
        }
        final StringBuilder result = new StringBuilder(len);
        if (s != 0) {
            for (int i = 0; i < s; ++i) {
                result.append(text.charAt(i));
            }
            result.append(' ');
        }
        boolean inStripMode = true;
        for (int j = s + 1; j < len; ++j) {
            final char ch = text.charAt(j);
            final boolean b = isWhiteSpace(ch);
            if (!inStripMode || !b) {
                inStripMode = b;
                result.append(inStripMode ? ' ' : ch);
            }
        }
        len = result.length();
        if (len > 0 && result.charAt() == ' ') {
            result.setLength();
        }
        return result.toString();
    }
    
    private static boolean isWhiteSpace(final char ch) {
        return ch == '\t' || ch == '\n' || ch == '\r' || ch == ' ';
    }
    
    static {
        LOG = POILogFactory.getLogger(PresetParser.class);
    }
    
    enum Mode
    {
        FILE((rec$, x$0) -> rec$.updateFile(x$0)), 
        SHAPE_LST((rec$, x$0) -> rec$.updateShapeList(x$0)), 
        SHAPE((rec$, x$0) -> rec$.updateShape(x$0)), 
        GUIDE_LST((rec$, x$0) -> rec$.updateGuideList(x$0)), 
        AH_LST((rec$, x$0) -> rec$.updateAhList(x$0)), 
        CXN_LST((rec$, x$0) -> rec$.updateCxnList(x$0)), 
        PATH_LST((rec$, x$0) -> rec$.updatePathLst(x$0)), 
        PATH((rec$, x$0) -> rec$.updatePath(x$0));
        
        final Handler handler;
        
        private Mode(final Handler handler) {
            this.handler = handler;
        }
        
        interface Handler
        {
            void update(final PresetParser p0, final XMLStreamReader p1) throws XMLStreamException;
        }
    }
}
