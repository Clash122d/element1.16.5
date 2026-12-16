// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard.io.schematic;

import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockState;
import java.awt.Graphics2D;
import com.sk89q.worldedit.regions.Region;
import java.awt.image.RenderedImage;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import java.awt.Color;
import java.awt.image.BufferedImage;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.io.IOException;
import com.fastasyncworldedit.core.Fawe;
import javax.imageio.ImageIO;
import java.io.OutputStream;
import com.fastasyncworldedit.core.util.TextureUtil;
import javax.imageio.stream.ImageOutputStream;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardWriter;

public class PNGWriter implements ClipboardWriter
{
    private final ImageOutputStream out;
    private final TextureUtil tu;
    
    public PNGWriter(final OutputStream out) throws IOException {
        this.out = ImageIO.createImageOutputStream(out);
        this.tu = Fawe.instance().getCachedTextureUtil(false, 0, 100);
    }
    
    @Override
    public void write(final Clipboard clipboard) throws IOException {
        clipboard.flush();
        final Region region = clipboard.getRegion();
        final int width = region.getWidth();
        final int height = region.getHeight();
        final int length = region.getLength();
        final int imageSize = 1080;
        final BufferedImage img = new BufferedImage(imageSize, imageSize, 2);
        final Graphics2D g2 = img.createGraphics();
        final double d = Math.min(imageSize / (double)length, imageSize / (double)width) / 3.0;
        final double d_2 = d / 2.0;
        final double cx = imageSize / 2.0;
        final int[] poly1X = new int[4];
        final int[] poly1Y = new int[4];
        final int[] poly2X = new int[4];
        final int[] poly2Y = new int[4];
        final int[] poly3X = new int[4];
        final int[] poly3Y = new int[4];
        final double[] dpxj = new double[length];
        final double[] dpxi = new double[Math.max(256, width)];
        final double[] dpyj = new double[length];
        final double[] dpyi = new double[Math.max(256, width)];
        for (int j = 0; j < dpxj.length; ++j) {
            dpxj[j] = cx + j * d;
            dpyj[j] = imageSize / 2 + d + j * d_2;
        }
        for (int i = 0; i < Math.max(256, dpxi.length); ++i) {
            dpxi[i] = i * d;
            dpyi[i] = i * d_2;
        }
        g2.setColor(new Color(0, 0, 0));
        g2.drawRect(0, 0, imageSize - 1, imageSize - 1);
        final boolean fill = length * 4 < imageSize && width * 4 < imageSize;
        final MutableBlockVector3 mutable = new MutableBlockVector3(0, 0, 0);
        final MutableBlockVector3 mutableTop = new MutableBlockVector3(0, 0, 0);
        final MutableBlockVector3 mutableRight = new MutableBlockVector3(0, 0, 0);
        final MutableBlockVector3 mutableLeft = new MutableBlockVector3(0, 0, 0);
        final BlockVector3 min = clipboard.getMinimumPoint();
        final int y0 = min.getBlockY();
        final int z0 = min.getBlockZ();
        int x2;
        for (int x0 = x2 = min.getBlockX(); x2 < x0 + width; ++x2) {
            mutable.mutX(x2);
            mutableTop.mutX(x2);
            mutableRight.mutX(x2);
            mutableLeft.mutX(x2 + 1);
            final int xx = x2 - x0;
            final double cpx1 = -dpxi[xx];
            final double cpy1 = dpyi[xx];
            for (int z2 = z0; z2 < z0 + length; ++z2) {
                mutable.mutZ(z2);
                mutableTop.mutZ(z2);
                mutableRight.mutZ(z2 + 1);
                mutableLeft.mutZ(z2);
                final int zz = z2 - z0;
                final double cpx2 = cpx1 + dpxj[zz];
                final double cpy2 = cpy1 + dpyj[zz];
                for (int y2 = y0; y2 < y0 + height; ++y2) {
                    mutable.mutY(y2);
                    final BlockState block = clipboard.getBlock(mutable);
                    if (block.getBlockType().getMaterial().isSolid()) {
                        if (!block.getBlockType().getMaterial().isTranslucent()) {
                            mutableTop.mutY(y2 + 1);
                            mutableRight.mutY(y2);
                            mutableLeft.mutY(y2);
                            if (clipboard.getBlock(mutableTop).getBlockType().getMaterial().isAir() || clipboard.getBlock(mutableRight).getBlockType().getMaterial().isAir() || clipboard.getBlock(mutableLeft).getBlockType().getMaterial().isAir()) {
                                final double cpy3 = cpy2 - dpxi[y2 - y0];
                                poly1X[0] = (int)cpx2;
                                poly1Y[0] = (int)cpy3;
                                poly1X[1] = (int)(cpx2 - d);
                                poly1Y[1] = (int)(cpy3 - d_2);
                                poly1X[2] = (int)cpx2;
                                poly1Y[2] = (int)(cpy3 - d);
                                poly1X[3] = (int)(cpx2 + d);
                                poly1Y[3] = (int)(cpy3 - d_2);
                                poly2X[0] = (int)cpx2;
                                poly2Y[0] = (int)cpy3;
                                poly2X[1] = (int)(cpx2 + d);
                                poly2Y[1] = (int)(cpy3 - d_2);
                                poly2X[2] = (int)(cpx2 + d);
                                poly2Y[2] = (int)(cpy3 + d_2 + dpxi[0]);
                                poly2X[3] = (int)cpx2;
                                poly2Y[3] = (int)(cpy3 + dpxi[1]);
                                poly3X[0] = (int)cpx2;
                                poly3Y[0] = (int)cpy3;
                                poly3X[1] = (int)(cpx2 - d);
                                poly3Y[1] = (int)(cpy3 - d_2);
                                poly3X[2] = (int)(cpx2 - d);
                                poly3Y[2] = (int)(cpy3 + d_2 + dpxi[0]);
                                poly3X[3] = (int)cpx2;
                                poly3Y[3] = (int)(cpy3 + dpxi[1]);
                                final BlockType type = block.getBlockType();
                                final BiomeType biome;
                                int color;
                                if (type == BlockTypes.GRASS_BLOCK && (biome = clipboard.getBiome(mutable)) != null) {
                                    color = this.tu.getColor(biome);
                                }
                                else {
                                    color = this.tu.getColor(type);
                                }
                                final Color colorTop = new Color(color);
                                g2.setColor(colorTop);
                                if (fill) {
                                    g2.fillPolygon(poly1X, poly1Y, 4);
                                    g2.setColor(colorTop);
                                    g2.fillPolygon(poly2X, poly2Y, 4);
                                    g2.setColor(colorTop);
                                    g2.fillPolygon(poly3X, poly3Y, 4);
                                }
                                else {
                                    g2.drawPolygon(poly1X, poly1Y, 4);
                                    g2.setColor(colorTop);
                                    g2.drawPolygon(poly2X, poly2Y, 4);
                                    g2.setColor(colorTop);
                                    g2.drawPolygon(poly3X, poly3Y, 4);
                                }
                            }
                        }
                    }
                }
            }
        }
        ImageIO.write(img, "png", this.out);
    }
    
    @Override
    public void close() throws IOException {
        this.out.close();
    }
}
