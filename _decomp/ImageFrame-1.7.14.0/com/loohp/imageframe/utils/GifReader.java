// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import java.util.Collection;
import java.util.Collections;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import java.awt.Graphics2D;
import org.w3c.dom.NodeList;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.stream.ImageInputStream;
import java.util.Hashtable;
import java.awt.image.WritableRaster;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Color;
import javax.imageio.metadata.IIOMetadataNode;
import java.util.LinkedList;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import java.awt.image.BufferedImage;
import com.loohp.imageframe.libs.com.madgag.gif.fmsware.GifDecoder;
import java.io.IOException;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import com.loohp.imageframe.objectholders.Scheduler;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import com.loohp.imageframe.ImageFrame;
import java.util.concurrent.CompletableFuture;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.concurrent.Future;
import java.io.InputStream;

public class GifReader
{
    public static Future<List<ImageFrame>> readGif(final InputStream stream) throws IOException {
        final ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            final byte[] data = new byte[4096];
            int nRead;
            while ((nRead = stream.read(data, 0, data.length)) != -1) {
                buffer.write(data, 0, nRead);
            }
        }
        finally {
            stream.close();
        }
        final byte[] targetArray = buffer.toByteArray();
        final CompletableFuture<List<ImageFrame>> future = new CompletableFuture<List<ImageFrame>>();
        Scheduler.runTaskAsynchronously((Plugin)com.loohp.imageframe.ImageFrame.plugin, () -> {
            final List<ThrowingSupplier<List<ImageFrame>>> tries = new ArrayList<ThrowingSupplier<List<ImageFrame>>>(3);
            tries.add(() -> readGifMethodMadgag(new ByteArrayInputStream(targetArray)));
            tries.add(() -> readGifMethodJavaX(new ByteArrayInputStream(targetArray)));
            tries.add(() -> readGifMethodFallback(new ByteArrayInputStream(targetArray)));
            Throwable firstThrowable = null;
            tries.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final ThrowingSupplier<List<ImageFrame>> task = iterator.next();
                try {
                    future.complete(task.get());
                    return;
                }
                catch (final Throwable e) {
                    if (firstThrowable == null) {
                        firstThrowable = e;
                    }
                    else {
                        continue;
                    }
                    continue;
                }
                break;
            }
            future.completeExceptionally(firstThrowable);
            return;
        });
        return future;
    }
    
    private static List<ImageFrame> readGifMethodMadgag(final InputStream stream) throws IOException {
        final GifDecoder reader = new GifDecoder();
        if (reader.read(stream) == 0) {
            final List<ImageFrame> frames = new ArrayList<ImageFrame>(reader.getFrameCount());
            for (int i = 0; i < reader.getFrameCount(); ++i) {
                final BufferedImage image = reader.getFrame(i);
                final int delay = reader.getDelay(i);
                frames.add(new ImageFrame(image, delay, ""));
            }
            return frames;
        }
        throw new IOException("Unable to read Gif");
    }
    
    private static List<ImageFrame> readGifMethodJavaX(final InputStream input) throws IOException {
        final ImageReader reader = ImageIO.getImageReadersByFormatName("gif").next();
        final ImageInputStream stream = ImageIO.createImageInputStream(input);
        reader.setInput(stream);
        final List<ImageFrame> frames = new LinkedList<ImageFrame>();
        int width = -1;
        int height = -1;
        final IIOMetadata metadata = reader.getStreamMetadata();
        if (metadata != null) {
            final IIOMetadataNode globalRoot = (IIOMetadataNode)metadata.getAsTree(metadata.getNativeMetadataFormatName());
            final NodeList globalScreenDescriptor = globalRoot.getElementsByTagName("LogicalScreenDescriptor");
            if (globalScreenDescriptor != null && globalScreenDescriptor.getLength() > 0) {
                final IIOMetadataNode screenDescriptor = (IIOMetadataNode)globalScreenDescriptor.item(0);
                if (screenDescriptor != null) {
                    width = Integer.parseInt(screenDescriptor.getAttribute("logicalScreenWidth"));
                    height = Integer.parseInt(screenDescriptor.getAttribute("logicalScreenHeight"));
                }
            }
        }
        BufferedImage master = null;
        Graphics2D masterGraphics = null;
        int frameIndex = 0;
        while (true) {
            BufferedImage image;
            try {
                image = reader.read(frameIndex);
            }
            catch (final IndexOutOfBoundsException io) {
                break;
            }
            if (width == -1 || height == -1) {
                width = image.getWidth();
                height = image.getHeight();
            }
            final IIOMetadataNode root = (IIOMetadataNode)reader.getImageMetadata(frameIndex).getAsTree("javax_imageio_gif_image_1.0");
            final IIOMetadataNode gce = (IIOMetadataNode)root.getElementsByTagName("GraphicControlExtension").item(0);
            final int delay = Integer.parseInt(gce.getAttribute("delayTime")) * 10;
            final String disposal = gce.getAttribute("disposalMethod");
            int x = 0;
            int y = 0;
            if (master == null) {
                master = new BufferedImage(width, height, 2);
                masterGraphics = master.createGraphics();
                masterGraphics.setBackground(new Color(0, 0, 0, 0));
            }
            else {
                final NodeList children = root.getChildNodes();
                for (int nodeIndex = 0; nodeIndex < children.getLength(); ++nodeIndex) {
                    final Node nodeItem = children.item(nodeIndex);
                    if (nodeItem.getNodeName().equals("ImageDescriptor")) {
                        final NamedNodeMap map = nodeItem.getAttributes();
                        x = Integer.parseInt(map.getNamedItem("imageLeftPosition").getNodeValue());
                        y = Integer.parseInt(map.getNamedItem("imageTopPosition").getNodeValue());
                    }
                }
            }
            masterGraphics.drawImage(image, x, y, null);
            final BufferedImage copy = new BufferedImage(master.getColorModel(), master.copyData(null), master.isAlphaPremultiplied(), null);
            frames.add(new ImageFrame(copy, delay, disposal));
            if (disposal.equals("restoreToPrevious")) {
                BufferedImage from = null;
                for (int i = frameIndex - 1; i >= 0; --i) {
                    if (!frames.get(i).getDisposal().equals("restoreToPrevious") || frameIndex == 0) {
                        from = frames.get(i).getImage();
                        break;
                    }
                }
                master = new BufferedImage(from.getColorModel(), from.copyData(null), from.isAlphaPremultiplied(), null);
                masterGraphics = master.createGraphics();
                masterGraphics.setBackground(new Color(0, 0, 0, 0));
            }
            else if (disposal.equals("restoreToBackgroundColor")) {
                masterGraphics.clearRect(x, y, image.getWidth(), image.getHeight());
            }
            ++frameIndex;
        }
        reader.dispose();
        return frames;
    }
    
    private static List<ImageFrame> readGifMethodFallback(final InputStream input) throws IOException {
        return Collections.singletonList(new ImageFrame(ImageIO.read(input)));
    }
    
    public static int getFrameAt(final Collection<ImageFrame> frames, final int ms) {
        int current = 0;
        int i = 0;
        for (final ImageFrame frame : frames) {
            current += frame.getDelay();
            if (current >= ms) {
                return i;
            }
            ++i;
        }
        return -1;
    }
    
    public static class ImageFrame
    {
        private final int delay;
        private final BufferedImage image;
        private final String disposal;
        
        public ImageFrame(final BufferedImage image, final int delay, final String disposal) {
            this.image = image;
            this.delay = delay;
            this.disposal = disposal;
        }
        
        public ImageFrame(final BufferedImage image, final int delay) {
            this(image, delay, "");
        }
        
        public ImageFrame(final BufferedImage image) {
            this(image, 0, "");
        }
        
        public BufferedImage getImage() {
            return this.image;
        }
        
        public int getDelay() {
            return this.delay;
        }
        
        public String getDisposal() {
            return this.disposal;
        }
    }
    
    @FunctionalInterface
    public interface ThrowingSupplier<R>
    {
        R get() throws Throwable;
    }
}
