// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp.vp8;

import com.twelvemonkeys.imageio.color.YCbCrConverter;
import java.awt.image.BufferedImage;
import javax.imageio.ImageReader;
import java.awt.Rectangle;
import javax.imageio.IIOException;
import javax.imageio.ImageReadParam;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.event.IIOReadProgressListener;

public final class VP8Frame
{
    private static final int BLOCK_TYPES = 4;
    private static final int COEF_BANDS = 8;
    private static final int MAX_ENTROPY_TOKENS = 12;
    private static final int MAX_MODE_LF_DELTAS = 4;
    private static final int MAX_REF_LF_DELTAS = 4;
    private static final int PREV_COEF_CONTEXTS = 3;
    private IIOReadProgressListener listener;
    private final int[][][][] coefProbs;
    private int filterLevel;
    private final ImageInputStream frame;
    private final boolean debug;
    private int frameType;
    private int height;
    private int macroBlockCols;
    private int macroBlockNoCoeffSkip;
    private int macroBlockRows;
    private MacroBlock[][] macroBlocks;
    private int macroBlockSegementAbsoluteDelta;
    private int[] macroBlockSegmentTreeProbs;
    private final int[] modeLoopFilterDeltas;
    private int modeRefLoopFilterDeltaEnabled;
    private int modeRefLoopFilterDeltaUpdate;
    private int multiTokenPartition;
    private long offset;
    private final int[] refLoopFilterDeltas;
    private int refreshEntropyProbs;
    private int refreshLastFrame;
    private int segmentationIsEnabled;
    private SegmentQuants segmentQuants;
    private int sharpnessLevel;
    private boolean simpleFilter;
    private BoolDecoder tokenBoolDecoder;
    private final List<BoolDecoder> tokenBoolDecoders;
    private int updateMacroBlockSegmentationMap;
    private int updateMacroBlockSegmentatonData;
    private int width;
    private final byte[] yuv;
    private final byte[] rgb;
    
    public VP8Frame(final ImageInputStream frame, final boolean debug) throws IOException {
        this.listener = null;
        this.modeLoopFilterDeltas = new int[4];
        this.multiTokenPartition = 0;
        this.refLoopFilterDeltas = new int[4];
        this.yuv = new byte[3];
        this.rgb = new byte[4];
        this.frame = frame;
        this.debug = debug;
        this.offset = this.frame.getStreamPosition();
        this.coefProbs = Globals.getDefaultCoefProbs();
        this.tokenBoolDecoders = new ArrayList<BoolDecoder>();
    }
    
    public void setProgressListener(final IIOReadProgressListener listener) {
        this.listener = listener;
    }
    
    private void createMacroBlocks() {
        this.macroBlocks = new MacroBlock[this.macroBlockRows + 2][this.macroBlockCols + 2];
        for (int i = 0; i < this.macroBlockRows + 2; ++i) {
            for (int j = 0; j < this.macroBlockCols + 2; ++j) {
                this.macroBlocks[i][j] = new MacroBlock(j, i, this.debug);
            }
        }
    }
    
    public boolean decode(final WritableRaster writableRaster, final ImageReadParam imageReadParam) throws IOException {
        this.segmentQuants = new SegmentQuants();
        final int unsignedByte = this.frame.readUnsignedByte();
        this.frameType = this.getBitAsInt(unsignedByte, 0);
        if (this.frameType != 0) {
            return false;
        }
        final int n = (this.getBitAsInt(unsignedByte, 1) << 1) + (this.getBitAsInt(unsignedByte, 2) << 1) + this.getBitAsInt(unsignedByte, 3);
        final int n2 = this.getBitAsInt(unsignedByte, 5) + (this.getBitAsInt(unsignedByte, 6) << 1) + (this.getBitAsInt(unsignedByte, 7) << 2) + (this.frame.readUnsignedByte() << 3) + (this.frame.readUnsignedByte() << 11);
        this.frame.readUnsignedByte();
        this.frame.readUnsignedByte();
        this.frame.readUnsignedByte();
        this.width = (this.frame.readUnsignedByte() + (this.frame.readUnsignedByte() << 8) & 0x3FFF);
        this.height = (this.frame.readUnsignedByte() + (this.frame.readUnsignedByte() << 8) & 0x3FFF);
        int width = this.width;
        int height = this.height;
        if ((width & 0xF) != 0x0) {
            width += 16 - (width & 0xF);
        }
        if ((height & 0xF) != 0x0) {
            height += 16 - (height & 0xF);
        }
        this.macroBlockRows = height >> 4;
        this.macroBlockCols = width >> 4;
        this.createMacroBlocks();
        this.offset = this.frame.getStreamPosition();
        final BoolDecoder boolDecoder = new BoolDecoder(this.frame, this.offset);
        if (this.frameType == 0) {
            boolDecoder.readBit();
            boolDecoder.readBit();
        }
        this.segmentationIsEnabled = boolDecoder.readBit();
        if (this.segmentationIsEnabled > 0) {
            this.updateMacroBlockSegmentationMap = boolDecoder.readBit();
            this.updateMacroBlockSegmentatonData = boolDecoder.readBit();
            if (this.updateMacroBlockSegmentatonData > 0) {
                this.macroBlockSegementAbsoluteDelta = boolDecoder.readBit();
                for (int i = 0; i < 4; ++i) {
                    int literal = 0;
                    if (boolDecoder.readBit() > 0) {
                        literal = boolDecoder.readLiteral(Globals.vp8MacroBlockFeatureDataBits[0]);
                        if (boolDecoder.readBit() > 0) {
                            literal = -literal;
                        }
                    }
                    this.segmentQuants.getSegQuants()[i].setQindex(literal);
                }
                for (int j = 0; j < 4; ++j) {
                    int literal2 = 0;
                    if (boolDecoder.readBit() > 0) {
                        literal2 = boolDecoder.readLiteral(Globals.vp8MacroBlockFeatureDataBits[1]);
                        if (boolDecoder.readBit() > 0) {
                            literal2 = -literal2;
                        }
                    }
                    this.segmentQuants.getSegQuants()[j].setFilterStrength(literal2);
                }
                if (this.updateMacroBlockSegmentationMap > 0) {
                    this.macroBlockSegmentTreeProbs = new int[3];
                    for (int k = 0; k < 3; ++k) {
                        this.macroBlockSegmentTreeProbs[k] = ((boolDecoder.readBit() > 0) ? boolDecoder.readLiteral(8) : 255);
                    }
                }
            }
        }
        this.simpleFilter = (boolDecoder.readBit() != 0);
        this.filterLevel = boolDecoder.readLiteral(6);
        this.sharpnessLevel = boolDecoder.readLiteral(3);
        this.modeRefLoopFilterDeltaEnabled = boolDecoder.readBit();
        if (this.modeRefLoopFilterDeltaEnabled > 0) {
            this.modeRefLoopFilterDeltaUpdate = boolDecoder.readBit();
            if (this.modeRefLoopFilterDeltaUpdate > 0) {
                for (int l = 0; l < 4; ++l) {
                    if (boolDecoder.readBit() > 0) {
                        this.refLoopFilterDeltas[l] = boolDecoder.readLiteral(6);
                        if (boolDecoder.readBit() > 0) {
                            this.refLoopFilterDeltas[l] *= -1;
                        }
                    }
                }
                for (int n3 = 0; n3 < 4; ++n3) {
                    if (boolDecoder.readBit() > 0) {
                        this.modeLoopFilterDeltas[n3] = boolDecoder.readLiteral(6);
                        if (boolDecoder.readBit() > 0) {
                            this.modeLoopFilterDeltas[n3] *= -1;
                        }
                    }
                }
            }
        }
        this.setupTokenDecoder(boolDecoder, n2, this.offset);
        boolDecoder.seek();
        this.segmentQuants.parse(boolDecoder, this.segmentationIsEnabled == 1, this.macroBlockSegementAbsoluteDelta == 1);
        if (this.frameType != 0) {
            throw new IllegalArgumentException("Bad input: Not an Intra frame");
        }
        this.refreshEntropyProbs = boolDecoder.readBit();
        if (this.refreshEntropyProbs > 0) {}
        this.refreshLastFrame = 0;
        if (this.frameType == 0) {
            this.refreshLastFrame = 1;
        }
        else {
            this.refreshLastFrame = boolDecoder.readBit();
        }
        for (int n4 = 0; n4 < 4; ++n4) {
            for (int n5 = 0; n5 < 8; ++n5) {
                for (int n6 = 0; n6 < 3; ++n6) {
                    for (int n7 = 0; n7 < 11; ++n7) {
                        if (boolDecoder.readBool(Globals.vp8CoefUpdateProbs[n4][n5][n6][n7]) > 0) {
                            this.coefProbs[n4][n5][n6][n7] = boolDecoder.readLiteral(8);
                        }
                    }
                }
            }
        }
        this.macroBlockNoCoeffSkip = boolDecoder.readBit();
        if (this.frameType == 0) {
            this.readModes(boolDecoder);
            int n8 = 0;
            final int n9 = 1 << this.multiTokenPartition;
            final Rectangle rectangle = (imageReadParam != null && imageReadParam.getSourceRegion() != null) ? imageReadParam.getSourceRegion() : writableRaster.getBounds();
            final int n10 = (imageReadParam != null) ? imageReadParam.getSourceXSubsampling() : 1;
            final int n11 = (imageReadParam != null) ? imageReadParam.getSourceYSubsampling() : 1;
            for (int n12 = 0; n12 < this.macroBlockRows; ++n12) {
                if (n9 > 1) {
                    (this.tokenBoolDecoder = this.tokenBoolDecoders.get(n8)).seek();
                    if (++n8 == n9) {
                        n8 = 0;
                    }
                }
                this.decodeMacroBlockRow(n12, writableRaster, rectangle, n10, n11);
                this.fireProgressUpdate(n12);
            }
            return true;
        }
        throw new IIOException("Bad input: Not an Intra frame");
    }
    
    private void decodeMacroBlockRow(final int n, final WritableRaster writableRaster, final Rectangle rectangle, final int n2, final int n3) throws IOException {
        final boolean b = this.filterLevel != 0;
        MacroBlock macroBlock = null;
        final MacroBlock[] array = this.macroBlocks[n];
        final MacroBlock[] array2 = this.macroBlocks[n + 1];
        for (int i = 0; i < this.macroBlockCols; ++i) {
            final MacroBlock macroBlock2 = array2[i + 1];
            macroBlock2.decodeMacroBlock(this);
            macroBlock2.dequantMacroBlock(this);
            if (b) {
                LoopFilter.loopFilterBlock(macroBlock2, macroBlock, (n > 0) ? array[i + 1] : null, this.frameType, this.simpleFilter, this.sharpnessLevel);
            }
            this.copyBlock(macroBlock2, writableRaster, rectangle, n2, n3);
            macroBlock = macroBlock2;
        }
    }
    
    private void fireProgressUpdate(final int n) {
        if (this.listener != null) {
            this.listener.imageProgress(null, 100.0f * ((n + 1) / (float)this.getMacroBlockRows()));
        }
    }
    
    public SubBlock getAboveRightSubBlock(final SubBlock subBlock, final SubBlock.Plane plane) {
        final MacroBlock macroBlock = subBlock.getMacroBlock();
        final int subblockX = macroBlock.getSubblockX(subBlock);
        final int subblockY = macroBlock.getSubblockY(subBlock);
        if (plane != SubBlock.Plane.Y1) {
            throw new IllegalArgumentException("bad input: getAboveRightSubBlock()");
        }
        if (subblockY == 0 && subblockX < 3) {
            return this.getMacroBlock(macroBlock.getX(), macroBlock.getY() - 1).getSubBlock(plane, subblockX + 1, 3);
        }
        if (subblockY == 0 && subblockX == 3) {
            final MacroBlock macroBlock2 = this.getMacroBlock(macroBlock.getX() + 1, macroBlock.getY() - 1);
            SubBlock subBlock2 = macroBlock2.getSubBlock(plane, 0, 3);
            if (macroBlock2.getX() == this.getMacroBlockCols()) {
                final int[][] dest = new int[4][4];
                for (int i = 0; i < 4; ++i) {
                    for (int j = 0; j < 4; ++j) {
                        if (macroBlock2.getY() < 0) {
                            dest[j][i] = 127;
                        }
                        else {
                            dest[j][i] = this.getMacroBlock(macroBlock.getX(), macroBlock.getY() - 1).getSubBlock(SubBlock.Plane.Y1, 3, 3).getDest()[3][3];
                        }
                    }
                }
                subBlock2 = new SubBlock(macroBlock2, null, null, SubBlock.Plane.Y1);
                subBlock2.setDest(dest);
            }
            return subBlock2;
        }
        if (subblockY > 0 && subblockX < 3) {
            return macroBlock.getSubBlock(plane, subblockX + 1, subblockY - 1);
        }
        return this.getAboveRightSubBlock(macroBlock.getSubBlock(subBlock.getPlane(), 3, 0), plane);
    }
    
    public SubBlock getAboveSubBlock(final SubBlock subBlock, final SubBlock.Plane plane) {
        SubBlock subBlock2 = subBlock.getAbove();
        if (subBlock2 == null) {
            final MacroBlock macroBlock = subBlock.getMacroBlock();
            final int subblockX = macroBlock.getSubblockX(subBlock);
            MacroBlock macroBlock2;
            for (macroBlock2 = this.getMacroBlock(macroBlock.getX(), macroBlock.getY() - 1); plane == SubBlock.Plane.Y2 && macroBlock2.getYMode() == 4; macroBlock2 = this.getMacroBlock(macroBlock2.getX(), macroBlock2.getY() - 1)) {}
            subBlock2 = macroBlock2.getBottomSubBlock(subblockX, subBlock.getPlane());
        }
        return subBlock2;
    }
    
    private int getBitAsInt(final int n, final int n2) {
        if ((n & 1 << n2) != 0x0) {
            return 1;
        }
        return 0;
    }
    
    int[][][][] getCoefProbs() {
        return this.coefProbs;
    }
    
    public BufferedImage getDebugImageDiff() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = 127 + this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.Y1, i % 16 / 4, j % 16 / 4).getDiff()[i % 4][j % 4];
                final int n2 = 127 + this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.U, i / 2 % 8 / 4, j / 2 % 8 / 4).getDiff()[i / 2 % 4][j / 2 % 4];
                final int n3 = 127 + this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.V, i / 2 % 8 / 4, j / 2 % 8 / 4).getDiff()[i / 2 % 4][j / 2 % 4];
                iArray[0] = (int)(1.164 * (n - 16) + 1.596 * (n3 - 128));
                iArray[1] = (int)(1.164 * (n - 16) - 0.813 * (n3 - 128) - 0.391 * (n2 - 128));
                iArray[2] = (int)(1.164 * (n - 16) + 2.018 * (n2 - 128));
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public BufferedImage getDebugImagePredict() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.Y1, i % 16 / 4, j % 16 / 4).getPredict()[i % 4][j % 4];
                final int n2 = this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.U, i / 2 % 8 / 4, j / 2 % 8 / 4).getPredict()[i / 2 % 4][j / 2 % 4];
                final int n3 = this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.V, i / 2 % 8 / 4, j / 2 % 8 / 4).getPredict()[i / 2 % 4][j / 2 % 4];
                iArray[0] = (int)(1.164 * (n - 16) + 1.596 * (n3 - 128));
                iArray[1] = (int)(1.164 * (n - 16) - 0.813 * (n3 - 128) - 0.391 * (n2 - 128));
                iArray[2] = (int)(1.164 * (n - 16) + 2.018 * (n2 - 128));
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public BufferedImage getDebugImageUBuffer() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.U, i / 2 % 8 / 4, j / 2 % 8 / 4).getDest()[i / 2 % 4][j / 2 % 4];
                iArray[0] = n;
                iArray[2] = (iArray[1] = n);
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public BufferedImage getDebugImageUDiffBuffer() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = 127 + this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.U, i / 2 % 8 / 4, j / 2 % 8 / 4).getDiff()[i / 2 % 4][j / 2 % 4];
                iArray[0] = n;
                iArray[2] = (iArray[1] = n);
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public BufferedImage getDebugImageUPredBuffer() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.U, i / 2 % 8 / 4, j / 2 % 8 / 4).getPredict()[i / 2 % 4][j / 2 % 4];
                iArray[0] = n;
                iArray[2] = (iArray[1] = n);
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public BufferedImage getDebugImageVBuffer() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.V, i / 2 % 8 / 4, j / 2 % 8 / 4).getDest()[i / 2 % 4][j / 2 % 4];
                iArray[0] = n;
                iArray[2] = (iArray[1] = n);
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public BufferedImage getDebugImageVDiffBuffer() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = 127 + this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.V, i / 2 % 8 / 4, j / 2 % 8 / 4).getDiff()[i / 2 % 4][j / 2 % 4];
                iArray[0] = n;
                iArray[2] = (iArray[1] = n);
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public BufferedImage getDebugImageVPredBuffer() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.V, i / 2 % 8 / 4, j / 2 % 8 / 4).getPredict()[i / 2 % 4][j / 2 % 4];
                iArray[0] = n;
                iArray[2] = (iArray[1] = n);
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public BufferedImage getDebugImageYBuffer() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.Y1, i % 16 / 4, j % 16 / 4).getDest()[i % 4][j % 4];
                iArray[0] = n;
                iArray[2] = (iArray[1] = n);
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public BufferedImage getDebugImageYDiffBuffer() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = 127 + this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.Y1, i % 16 / 4, j % 16 / 4).getDiff()[i % 4][j % 4];
                iArray[0] = n;
                iArray[2] = (iArray[1] = n);
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public BufferedImage getDebugImageYPredBuffer() {
        final BufferedImage bufferedImage = new BufferedImage(this.getWidth(), this.getHeight(), 1);
        final WritableRaster writableTile = bufferedImage.getWritableTile(0, 0);
        for (int i = 0; i < this.getWidth(); ++i) {
            for (int j = 0; j < this.getHeight(); ++j) {
                final int[] iArray = new int[3];
                final int n = this.getMacroBlock(i / 16, j / 16).getSubBlock(SubBlock.Plane.Y1, i % 16 / 4, j % 16 / 4).getPredict()[i % 4][j % 4];
                iArray[0] = n;
                iArray[2] = (iArray[1] = n);
                for (int k = 0; k < 3; ++k) {
                    if (iArray[k] < 0) {
                        iArray[k] = 0;
                    }
                    if (iArray[k] > 255) {
                        iArray[k] = 255;
                    }
                }
                writableTile.setPixel(i, j, iArray);
            }
        }
        return bufferedImage;
    }
    
    public int getFrameType() {
        return this.frameType;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public SubBlock getLeftSubBlock(final SubBlock subBlock, final SubBlock.Plane plane) {
        SubBlock subBlock2 = subBlock.getLeft();
        if (subBlock2 == null) {
            final MacroBlock macroBlock = subBlock.getMacroBlock();
            final int subblockY = macroBlock.getSubblockY(subBlock);
            MacroBlock macroBlock2;
            for (macroBlock2 = this.getMacroBlock(macroBlock.getX() - 1, macroBlock.getY()); plane == SubBlock.Plane.Y2 && macroBlock2.getYMode() == 4; macroBlock2 = this.getMacroBlock(macroBlock2.getX() - 1, macroBlock2.getY())) {}
            subBlock2 = macroBlock2.getRightSubBlock(subblockY, subBlock.getPlane());
        }
        return subBlock2;
    }
    
    public MacroBlock getMacroBlock(final int n, final int n2) {
        return this.macroBlocks[n2 + 1][n + 1];
    }
    
    public int getMacroBlockCols() {
        return this.macroBlockCols;
    }
    
    public String getMacroBlockDebugString(final int n, final int n2, final int n3, final int n4) {
        String s = "";
        if (n < this.macroBlockCols && n2 < this.getMacroBlockRows()) {
            final MacroBlock macroBlock = this.getMacroBlock(n, n2);
            s += macroBlock.getDebugString();
            if (n3 < 4 && n4 < 4) {
                s = s + "\n SubBlock " + n3 + ", " + n4 + "\n  " + macroBlock.getSubBlock(SubBlock.Plane.Y1, n3, n4).getDebugString() + "\n SubBlock " + n3 + ", " + n4 + "\n  " + macroBlock.getSubBlock(SubBlock.Plane.Y2, n3, n4).getDebugString() + "\n SubBlock " + n3 / 2 + ", " + n4 / 2 + "\n  " + macroBlock.getSubBlock(SubBlock.Plane.U, n3 / 2, n4 / 2).getDebugString() + "\n SubBlock " + n3 / 2 + ", " + n4 / 2 + "\n  " + macroBlock.getSubBlock(SubBlock.Plane.V, n3 / 2, n4 / 2).getDebugString();
            }
        }
        return s;
    }
    
    public int getMacroBlockRows() {
        return this.macroBlockRows;
    }
    
    public int getQIndex() {
        return this.segmentQuants.getqIndex();
    }
    
    public SegmentQuants getSegmentQuants() {
        return this.segmentQuants;
    }
    
    public int getSharpnessLevel() {
        return this.sharpnessLevel;
    }
    
    public BoolDecoder getTokenBoolDecoder() throws IOException {
        this.tokenBoolDecoder.seek();
        return this.tokenBoolDecoder;
    }
    
    private void readModes(final BoolDecoder boolDecoder) throws IOException {
        int n = -1;
        int literal = 0;
        if (this.macroBlockNoCoeffSkip > 0) {
            literal = boolDecoder.readLiteral(8);
        }
        while (++n < this.macroBlockRows) {
            int n2 = -1;
            while (++n2 < this.macroBlockCols) {
                final MacroBlock macroBlock = this.getMacroBlock(n2, n);
                if (this.segmentationIsEnabled > 0 && this.updateMacroBlockSegmentationMap > 0) {
                    macroBlock.setSegmentId(boolDecoder.readTree(Globals.macroBlockSegmentTree, this.macroBlockSegmentTreeProbs, 0));
                }
                if (this.modeRefLoopFilterDeltaEnabled > 0) {
                    final int a = this.filterLevel + this.refLoopFilterDeltas[0];
                    macroBlock.setFilterLevel((a < 0) ? 0 : Math.min(a, 63));
                }
                else {
                    macroBlock.setFilterLevel(this.segmentQuants.getSegQuants()[macroBlock.getSegmentId()].getFilterStrength());
                }
                macroBlock.setSkipCoeff((this.macroBlockNoCoeffSkip > 0) ? boolDecoder.readBool(literal) : 0);
                final int yMode = this.readYMode(boolDecoder);
                macroBlock.setYMode(yMode);
                if (yMode == 4) {
                    for (int i = 0; i < 4; ++i) {
                        for (int j = 0; j < 4; ++j) {
                            final SubBlock ySubBlock = macroBlock.getYSubBlock(j, i);
                            ySubBlock.setMode(this.readSubBlockMode(boolDecoder, this.getAboveSubBlock(ySubBlock, SubBlock.Plane.Y1).getMode(), this.getLeftSubBlock(ySubBlock, SubBlock.Plane.Y1).getMode()));
                        }
                    }
                    if (this.modeRefLoopFilterDeltaEnabled > 0) {
                        final int a2 = macroBlock.getFilterLevel() + this.modeLoopFilterDeltas[0];
                        macroBlock.setFilterLevel((a2 < 0) ? 0 : Math.min(a2, 63));
                    }
                }
                else {
                    int mode = 0;
                    switch (yMode) {
                        case 1: {
                            mode = 2;
                            break;
                        }
                        case 2: {
                            mode = 3;
                            break;
                        }
                        case 3: {
                            mode = 1;
                            break;
                        }
                        default: {
                            mode = 0;
                            break;
                        }
                    }
                    for (int k = 0; k < 4; ++k) {
                        for (int l = 0; l < 4; ++l) {
                            macroBlock.getYSubBlock(k, l).setMode(mode);
                        }
                    }
                }
                macroBlock.setUvMode(this.readUvMode(boolDecoder));
            }
        }
    }
    
    private int readPartitionSize(final long n) throws IOException {
        this.frame.seek(n);
        return this.frame.readUnsignedByte() + (this.frame.readUnsignedByte() << 8) + (this.frame.readUnsignedByte() << 16);
    }
    
    private int readSubBlockMode(final BoolDecoder boolDecoder, final int n, final int n2) throws IOException {
        return boolDecoder.readTree(Globals.vp8SubBlockModeTree, Globals.vp8KeyFrameSubBlockModeProb[n][n2], 0);
    }
    
    private int readUvMode(final BoolDecoder boolDecoder) throws IOException {
        return boolDecoder.readTree(Globals.vp8UVModeTree, Globals.vp8KeyFrameUVModeProb, 0);
    }
    
    private int readYMode(final BoolDecoder boolDecoder) throws IOException {
        return boolDecoder.readTree(Globals.vp8KeyFrameYModeTree, Globals.vp8KeyFrameYModeProb, 0);
    }
    
    private void setupTokenDecoder(final BoolDecoder boolDecoder, final int n, final long n2) throws IOException {
        long n4;
        final long n3 = n4 = n2 + n;
        this.multiTokenPartition = boolDecoder.readLiteral(2);
        final int n5 = 1 << this.multiTokenPartition;
        if (n5 > 1) {
            n4 += 3L * (n5 - 1);
        }
        for (int i = 0; i < n5; ++i) {
            long n6;
            if (i < n5 - 1) {
                n6 = this.readPartitionSize(n3 + i * 3L);
                boolDecoder.seek();
            }
            else {
                n6 = this.frame.length() - n4;
            }
            this.tokenBoolDecoders.add(new BoolDecoder(this.frame, n4));
            n4 += n6;
        }
        this.tokenBoolDecoder = this.tokenBoolDecoders.get(0);
    }
    
    private void copyBlock(final MacroBlock macroBlock, final WritableRaster writableRaster, final Rectangle rectangle, final int n, final int n2) {
        final int n3 = macroBlock.getY() * 16 - rectangle.y;
        final int min = Math.min(16, writableRaster.getHeight() * n2 - n3);
        final int n4 = macroBlock.getX() * 16 - rectangle.x;
        final int min2 = Math.min(16, writableRaster.getWidth() * n - n4);
        for (int i = 0; i < min; i += n2) {
            final int y = (n3 + i) / n2;
            if (y >= 0) {
                for (int j = 0; j < min2; j += n) {
                    final int x = (n4 + j) / n;
                    if (x >= 0) {
                        this.yuv[0] = (byte)macroBlock.getSubBlock(SubBlock.Plane.Y1, j / 4, i / 4).getDest()[j % 4][i % 4];
                        this.yuv[1] = (byte)macroBlock.getSubBlock(SubBlock.Plane.U, j / 2 / 4, i / 2 / 4).getDest()[j / 2 % 4][i / 2 % 4];
                        this.yuv[2] = (byte)macroBlock.getSubBlock(SubBlock.Plane.V, j / 2 / 4, i / 2 / 4).getDest()[j / 2 % 4][i / 2 % 4];
                        YCbCrConverter.convertRec601YCbCr2RGB(this.yuv, this.rgb, 0);
                        writableRaster.setDataElements(x, y, this.rgb);
                    }
                }
            }
        }
    }
}
