// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.image;

import java.net.URISyntaxException;
import com.fastasyncworldedit.core.configuration.Caption;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.Fawe;
import java.net.URL;
import java.io.FileInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.IOException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.util.MainUtil;
import java.net.URI;
import com.sk89q.worldedit.extension.input.InputParseException;
import javax.annotation.Nullable;
import com.fastasyncworldedit.core.extension.platform.binding.ProvideBindings;
import com.fastasyncworldedit.core.util.MathMan;
import java.awt.image.DataBufferInt;
import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

public class ImageUtil
{
    public static BufferedImage getScaledInstance(final BufferedImage image, final int targetWidth, final int targetHeight, final Object hint, final boolean higherQuality) {
        if (image.getHeight() == targetHeight && image.getWidth() == targetWidth) {
            return image;
        }
        final int type = (image.getTransparency() == 1) ? 1 : 2;
        BufferedImage scaledImage = image;
        int width;
        int height;
        if (higherQuality) {
            width = scaledImage.getWidth();
            height = scaledImage.getHeight();
        }
        else {
            width = targetWidth;
            height = targetHeight;
        }
        do {
            if (higherQuality && width > targetWidth) {
                width /= 2;
            }
            if (width < targetWidth) {
                width = targetWidth;
            }
            if (higherQuality && height > targetHeight) {
                height /= 2;
            }
            if (height < targetHeight) {
                height = targetHeight;
            }
            final BufferedImage tmp = new BufferedImage(width, height, type);
            final Graphics2D g2 = tmp.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, hint);
            g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_SPEED);
            g2.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_SPEED);
            g2.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_SPEED);
            g2.drawImage(scaledImage, 0, 0, width, height, null);
            g2.dispose();
            scaledImage = tmp;
        } while (width != targetWidth || height != targetHeight);
        return scaledImage;
    }
    
    public static void fadeAlpha(final BufferedImage image) {
        final int[] raw = ((DataBufferInt)image.getRaster().getDataBuffer()).getData();
        final int width = image.getWidth();
        final int height = image.getHeight();
        final int centerX = width / 2;
        final int centerZ = height / 2;
        final float invRadiusX = 1.0f / centerX;
        final float invRadiusZ = 1.0f / centerZ;
        final float[] sqrX = new float[width];
        final float[] sqrZ = new float[height];
        for (int x = 0; x < width; ++x) {
            final float distance = Math.abs(x - centerX) * invRadiusX;
            sqrX[x] = distance * distance;
        }
        for (int z = 0; z < height; ++z) {
            final float distance = Math.abs(z - centerZ) * invRadiusZ;
            sqrZ[z] = distance * distance;
        }
        int z = 0;
        int index = 0;
        while (z < height) {
            final float dz2 = sqrZ[z];
            for (int x2 = 0; x2 < width; ++x2, ++index) {
                final int color = raw[index];
                int alpha = color >> 24 & 0xFF;
                if (alpha != 0) {
                    final float dx2 = sqrX[x2];
                    final float distSqr = dz2 + dx2;
                    if (distSqr > 1.0f) {
                        raw[index] = 0;
                    }
                    else {
                        alpha *= (int)(1.0f - distSqr);
                        raw[index] = (color & 0xFFFFFF) + (alpha << 24);
                    }
                }
            }
            ++z;
        }
    }
    
    public static void scaleAlpha(final BufferedImage image, final double alphaScale) {
        final int[] raw = ((DataBufferInt)image.getRaster().getDataBuffer()).getData();
        final int defined = MathMan.clamp((int)(255.0 * alphaScale), 0, 255) << 24;
        for (int i = 0; i < raw.length; ++i) {
            final int color = raw[i];
            int alpha = color >> 24 & 0xFF;
            switch (alpha) {
                case 0: {
                    break;
                }
                case 255: {
                    raw[i] = (color & 0xFFFFFF) + defined;
                    break;
                }
                default: {
                    alpha = MathMan.clamp((int)(alpha * alphaScale), 0, 255);
                    raw[i] = (color & 0xFFFFFF) + (alpha << 24);
                    break;
                }
            }
        }
    }
    
    public static int getColor(final BufferedImage image) {
        final int width = image.getWidth();
        final int height = image.getHeight();
        long totalRed = 0L;
        long totalGreen = 0L;
        long totalBlue = 0L;
        long totalAlpha = 0L;
        for (int x = 0; x < width; ++x) {
            for (int y = 0; y < height; ++y) {
                final int color = image.getRGB(x, y);
                totalRed += (color >> 16 & 0xFF);
                totalGreen += (color >> 8 & 0xFF);
                totalBlue += (color >> 0 & 0xFF);
                totalAlpha += (color >> 24 & 0xFF);
            }
        }
        final int a = width * height;
        final int red = (int)(totalRed / a);
        final int green = (int)(totalGreen / a);
        final int blue = (int)(totalBlue / a);
        final int alpha = (int)(totalAlpha / a);
        return (alpha << 24) + (red << 16) + (green << 8) + (blue << 0);
    }
    
    public static BufferedImage load(@Nullable final ProvideBindings.ImageUri uri) throws InputParseException {
        return (uri == null) ? null : uri.load();
    }
    
    public static BufferedImage load(final URI uri) throws InputParseException {
        try {
            return MainUtil.readImage(getInputStream(uri));
        }
        catch (final IOException e) {
            throw new InputParseException(TextComponent.of(e.getMessage()));
        }
    }
    
    public static InputStream getInputStream(final URI uri) throws InputParseException {
        try {
            final String uriStr = uri.toString();
            if (uriStr.startsWith("file:/")) {
                final File file = new File(uri.getPath());
                return new FileInputStream(file);
            }
            return new URL(uriStr).openStream();
        }
        catch (final IOException e) {
            throw new InputParseException(TextComponent.of(e.getMessage()));
        }
    }
    
    public static BufferedImage getImage(String arg) throws InputParseException {
        try {
            if (arg.startsWith("http")) {
                if (arg.contains("imgur.com") && !arg.contains("i.imgur.com")) {
                    arg = "https://i.imgur.com/" + arg.split("imgur.com/")[1] + ".png";
                }
                final URL url = new URL(arg);
                final BufferedImage img = MainUtil.readImage(url);
                if (img == null) {
                    throw new IOException("Failed to read " + url + ", please try again later");
                }
                return img;
            }
            else {
                if (arg.startsWith("file:/")) {
                    arg = arg.replaceFirst("file:/+", "");
                    final File file = MainUtil.getFile(MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.HEIGHTMAP), arg);
                    return MainUtil.readImage(file);
                }
                throw new InputParseException(Caption.of("fawe.error.invalid-image", TextComponent.of(arg)));
            }
        }
        catch (final IOException e) {
            throw new InputParseException(TextComponent.of(e.getMessage()));
        }
    }
    
    public static URI getImageURI(String arg) throws InputParseException {
        try {
            if (arg.startsWith("http")) {
                if (arg.contains("imgur.com") && !arg.contains("i.imgur.com")) {
                    arg = "https://i.imgur.com/" + arg.split("imgur.com/")[1] + ".png";
                }
                return new URL(arg).toURI();
            }
            if (!arg.startsWith("file:/")) {
                throw new InputParseException(Caption.of("fawe.error.invalid-image", TextComponent.of(arg)));
            }
            arg = arg.replaceFirst("file:/+", "");
            final File file = MainUtil.getFile(MainUtil.getFile(Fawe.platform().getDirectory(), Settings.settings().PATHS.HEIGHTMAP), arg);
            if (!file.exists()) {
                throw new InputParseException(Caption.of("fawe.error.file-not-found", TextComponent.of(String.valueOf(file))));
            }
            if (file.isDirectory()) {
                throw new InputParseException(Caption.of("fawe.error.file-is-invalid-directory", TextComponent.of(String.valueOf(file))));
            }
            return file.toURI();
        }
        catch (final IOException | URISyntaxException e) {
            throw new InputParseException(TextComponent.of(e.getMessage()));
        }
    }
}
