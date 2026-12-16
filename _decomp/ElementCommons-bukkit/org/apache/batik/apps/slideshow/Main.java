// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.slideshow;

import org.w3c.dom.Element;
import org.w3c.dom.Document;
import org.apache.batik.gvt.GraphicsNode;
import java.awt.Shape;
import java.awt.Rectangle;
import org.apache.batik.bridge.ViewBox;
import org.w3c.dom.svg.SVGDocument;
import org.apache.batik.bridge.GVTBuilder;
import java.util.ArrayList;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import java.awt.image.BufferedImageOp;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.Cursor;
import java.awt.Point;
import java.awt.Component;
import javax.swing.JWindow;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.awt.Toolkit;
import org.apache.batik.bridge.UserAgentAdapter;
import java.awt.Color;
import java.awt.Dimension;
import java.io.File;
import java.awt.image.BufferedImage;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.bridge.DocumentLoader;
import org.apache.batik.bridge.UserAgent;
import org.apache.batik.gvt.renderer.StaticRenderer;
import javax.swing.JComponent;

public class Main extends JComponent
{
    StaticRenderer renderer;
    UserAgent userAgent;
    DocumentLoader loader;
    BridgeContext ctx;
    BufferedImage image;
    BufferedImage display;
    File[] files;
    static int duration;
    static int frameDelay;
    volatile boolean done;
    volatile Thread transitionThread;
    long startLastTransition;
    volatile boolean paused;
    
    public Main(final File[] files, Dimension size) {
        this.done = false;
        this.transitionThread = null;
        this.startLastTransition = 0L;
        this.paused = false;
        this.setBackground(Color.black);
        this.files = files;
        final UserAgentAdapter ua = new UserAgentAdapter();
        this.renderer = new StaticRenderer();
        this.userAgent = ua;
        this.loader = new DocumentLoader(this.userAgent);
        ua.setBridgeContext(this.ctx = new BridgeContext(this.userAgent, this.loader));
        if (size == null) {
            size = Toolkit.getDefaultToolkit().getScreenSize();
        }
        this.setPreferredSize(size);
        this.setDoubleBuffered(false);
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(final MouseEvent me) {
                if (Main.this.done) {
                    System.exit(0);
                }
                else {
                    Main.this.togglePause();
                }
            }
        });
        final Dimension dimension = size;
        dimension.width += 2;
        final Dimension dimension2 = size;
        dimension2.height += 2;
        this.display = new BufferedImage(size.width, size.height, 4);
        final Thread t = new RenderThread();
        t.start();
        final JWindow w = new JWindow();
        w.setBackground(Color.black);
        w.getContentPane().setBackground(Color.black);
        w.getContentPane().add(this);
        w.pack();
        w.setLocation(new Point(-1, -1));
        w.setVisible(true);
    }
    
    public void setTransition(final BufferedImage newImg) {
        synchronized (this) {
            while (this.transitionThread != null) {
                try {
                    this.wait();
                }
                catch (final InterruptedException ie) {}
            }
            (this.transitionThread = new TransitionThread(newImg)).start();
        }
    }
    
    public void togglePause() {
        synchronized (this) {
            this.paused = !this.paused;
            Cursor c;
            if (this.paused) {
                c = new Cursor(3);
            }
            else {
                c = new Cursor(0);
                if (this.transitionThread != null) {
                    synchronized (this.transitionThread) {
                        this.transitionThread.notifyAll();
                    }
                }
            }
            this.setCursor(c);
        }
    }
    
    @Override
    public void paint(final Graphics g) {
        final Graphics2D g2d = (Graphics2D)g;
        if (this.display == null) {
            return;
        }
        g2d.drawImage(this.display, null, 0, 0);
    }
    
    public static void readFileList(final String file, final List fileVec) {
        BufferedReader br;
        try {
            br = new BufferedReader(new FileReader(file));
        }
        catch (final FileNotFoundException fnfe) {
            System.err.println("Unable to open file-list: " + file);
            return;
        }
        try {
            final URL flURL = new File(file).toURI().toURL();
            String line;
            while ((line = br.readLine()) != null) {
                String str = line;
                final int idx = str.indexOf(35);
                if (idx != -1) {
                    str = str.substring(0, idx);
                }
                str = str.trim();
                if (str.length() == 0) {
                    continue;
                }
                try {
                    final URL imgURL = new URL(flURL, str);
                    fileVec.add(imgURL.getFile());
                }
                catch (final MalformedURLException mue) {
                    System.err.println("Can't make sense of line:\n  " + line);
                }
            }
        }
        catch (final IOException ioe) {
            System.err.println("Error while reading file-list: " + file);
        }
        finally {
            try {
                br.close();
            }
            catch (final IOException ex) {}
        }
    }
    
    public static void main(final String[] args) {
        final List fileVec = new ArrayList();
        Dimension d = null;
        if (args.length == 0) {
            showUsage();
            return;
        }
        for (int i = 0; i < args.length; ++i) {
            if (args[i].equals("-h") || args[i].equals("-help") || args[i].equals("--help")) {
                showUsage();
                return;
            }
            if (args[i].equals("--")) {
                ++i;
                while (i < args.length) {
                    fileVec.add(args[i++]);
                }
                break;
            }
            if (args[i].equals("-fl") || args[i].equals("--file-list")) {
                if (i + 1 == args.length) {
                    System.err.println("Must provide name of file list file after " + args[i]);
                    break;
                }
                readFileList(args[i + 1], fileVec);
                ++i;
            }
            else if (args[i].equals("-ft") || args[i].equals("--frame-time")) {
                if (i + 1 == args.length) {
                    System.err.println("Must provide time in millis after " + args[i]);
                    break;
                }
                try {
                    Main.frameDelay = Integer.decode(args[i + 1]);
                    ++i;
                }
                catch (final NumberFormatException nfe) {
                    System.err.println("Can't parse frame time: " + args[i + 1]);
                }
            }
            else if (args[i].equals("-tt") || args[i].equals("--transition-time")) {
                if (i + 1 == args.length) {
                    System.err.println("Must provide time in millis after " + args[i]);
                    break;
                }
                try {
                    Main.duration = Integer.decode(args[i + 1]);
                    ++i;
                }
                catch (final NumberFormatException nfe) {
                    System.err.println("Can't parse transition time: " + args[i + 1]);
                }
            }
            else if (args[i].equals("-ws") || args[i].equals("--window-size")) {
                if (i + 1 == args.length) {
                    System.err.println("Must provide window size [w,h] after " + args[i]);
                    break;
                }
                try {
                    final int idx = args[i + 1].indexOf(44);
                    int w;
                    int h;
                    if (idx == -1) {
                        h = (w = Integer.decode(args[i + 1]));
                    }
                    else {
                        final String wStr = args[i + 1].substring(0, idx);
                        final String hStr = args[i + 1].substring(idx + 1);
                        w = Integer.decode(wStr);
                        h = Integer.decode(hStr);
                    }
                    d = new Dimension(w, h);
                    ++i;
                }
                catch (final NumberFormatException nfe) {
                    System.err.println("Can't parse window size: " + args[i + 1]);
                }
            }
            else {
                fileVec.add(args[i]);
            }
        }
        final File[] files = new File[fileVec.size()];
        for (int j = 0; j < fileVec.size(); ++j) {
            try {
                files[j] = new File(fileVec.get(j));
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
        new Main(files, d);
    }
    
    public static void showUsage() {
        System.out.println("Options:\n                                 -- : Remaining args are file names\n                         -fl <file>\n                 --file-list <file> : file contains list of images to\n                                      show one per line\n             -ws <width>[,<height>]\n    -window-size <width>[,<height>] : Set the size of slideshow window\n                                      defaults to full screen\n                          -ft <int>\n                 --frame-time <int> : Amount of time in millisecs to\n                                      show each frame.\n                                      Includes transition time.\n                          -tt <int>\n            --transition-time <int> : Amount of time in millisecs to\n                                      transition between frames.\n                             <file> : SVG file to display");
    }
    
    static {
        Main.duration = 3000;
        Main.frameDelay = Main.duration + 7000;
    }
    
    class RenderThread extends Thread
    {
        RenderThread() {
            super("RenderThread");
            this.setDaemon(true);
        }
        
        @Override
        public void run() {
            Main.this.renderer.setDoubleBuffered(true);
            for (final File file : Main.this.files) {
                GraphicsNode gvtRoot = null;
                final GVTBuilder builder = new GVTBuilder();
                try {
                    final String fileName = file.toURI().toURL().toString();
                    System.out.println("Reading: " + fileName);
                    final Document svgDoc = Main.this.loader.loadDocument(fileName);
                    System.out.println("Building: " + fileName);
                    gvtRoot = builder.build(Main.this.ctx, svgDoc);
                    System.out.println("Rendering: " + fileName);
                    Main.this.renderer.setTree(gvtRoot);
                    final Element elt = ((SVGDocument)svgDoc).getRootElement();
                    Main.this.renderer.setTransform(ViewBox.getViewTransform(null, elt, (float)Main.this.display.getWidth(), (float)Main.this.display.getHeight(), Main.this.ctx));
                    Main.this.renderer.updateOffScreen(Main.this.display.getWidth(), Main.this.display.getHeight());
                    final Rectangle r = new Rectangle(0, 0, Main.this.display.getWidth(), Main.this.display.getHeight());
                    Main.this.renderer.repaint(r);
                    System.out.println("Painting: " + fileName);
                    Main.this.image = Main.this.renderer.getOffScreen();
                    Main.this.setTransition(Main.this.image);
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
            }
            if (Main.this.transitionThread != null) {
                try {
                    Main.this.transitionThread.join();
                }
                catch (final InterruptedException ex2) {}
                Main.this.done = true;
                Main.this.setCursor(new Cursor(3));
            }
        }
    }
    
    class TransitionThread extends Thread
    {
        BufferedImage src;
        int blockw;
        int blockh;
        
        public TransitionThread(final BufferedImage bi) {
            super("TransitionThread");
            this.blockw = 75;
            this.blockh = 75;
            this.setDaemon(true);
            this.src = bi;
        }
        
        @Override
        public void run() {
            final int xblocks = (Main.this.display.getWidth() + this.blockw - 1) / this.blockw;
            final int yblocks = (Main.this.display.getHeight() + this.blockh - 1) / this.blockh;
            final int nblocks = xblocks * yblocks;
            final int tblock = Main.duration / nblocks;
            final Point[] rects = new Point[nblocks];
            for (int y = 0; y < yblocks; ++y) {
                for (int x = 0; x < xblocks; ++x) {
                    rects[y * xblocks + x] = new Point(x, y);
                }
            }
            final Graphics2D g2d = Main.this.display.createGraphics();
            g2d.setColor(Color.black);
            for (long currTrans = System.currentTimeMillis(); currTrans - Main.this.startLastTransition < Main.frameDelay; currTrans = System.currentTimeMillis()) {
                try {
                    long stime = Main.frameDelay - (currTrans - Main.this.startLastTransition);
                    if (stime > 500L) {
                        System.gc();
                        currTrans = System.currentTimeMillis();
                        stime = Main.frameDelay - (currTrans - Main.this.startLastTransition);
                    }
                    if (stime > 0L) {
                        Thread.sleep(stime);
                    }
                }
                catch (final InterruptedException ex) {}
            }
            synchronized (this) {
                while (Main.this.paused) {
                    try {
                        this.wait();
                    }
                    catch (final InterruptedException ie) {}
                }
            }
            final Main this$0 = Main.this;
            final long currentTimeMillis = System.currentTimeMillis();
            this$0.startLastTransition = currentTimeMillis;
            long last = currentTimeMillis;
            for (int i = 0; i < rects.length; ++i) {
                final int idx = (int)(Math.random() * (rects.length - i));
                final Point pt = rects[idx];
                System.arraycopy(rects, idx + 1, rects, idx + 1 - 1, rects.length - i - idx - 1);
                final int x2 = pt.x * this.blockw;
                final int y2 = pt.y * this.blockh;
                int w = this.blockw;
                int h = this.blockh;
                if (x2 + w > this.src.getWidth()) {
                    w = this.src.getWidth() - x2;
                }
                if (y2 + h > this.src.getHeight()) {
                    h = this.src.getHeight() - y2;
                }
                synchronized (Main.this.display) {
                    g2d.fillRect(x2, y2, w, h);
                    final BufferedImage sub = this.src.getSubimage(x2, y2, w, h);
                    g2d.drawImage(sub, null, x2, y2);
                }
                Main.this.repaint(x2, y2, w, h);
                final long current = System.currentTimeMillis();
                try {
                    final long dt = current - last;
                    if (dt < tblock) {
                        Thread.sleep(tblock - dt);
                    }
                }
                catch (final InterruptedException ex2) {}
                last = current;
            }
            synchronized (Main.this) {
                Main.this.transitionThread = null;
                Main.this.notifyAll();
            }
        }
    }
}
