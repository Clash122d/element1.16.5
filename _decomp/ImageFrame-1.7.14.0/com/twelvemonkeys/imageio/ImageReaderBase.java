// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio;

import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;
import javax.swing.JViewport;
import javax.swing.JColorChooser;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.TexturePaint;
import java.awt.GraphicsEnvironment;
import java.awt.image.IndexColorModel;
import javax.swing.AbstractButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JMenuItem;
import javax.swing.JMenu;
import javax.swing.ButtonGroup;
import javax.swing.JPopupMenu;
import java.awt.datatransfer.UnsupportedFlavorException;
import com.twelvemonkeys.image.ImageUtil;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import javax.swing.JComponent;
import javax.swing.TransferHandler;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.awt.Cursor;
import javax.swing.Icon;
import com.twelvemonkeys.image.BufferedImageIcon;
import java.awt.Color;
import java.awt.Paint;
import java.lang.reflect.InvocationTargetException;
import java.awt.Container;
import javax.swing.border.Border;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import java.awt.LayoutManager;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.event.WindowListener;
import javax.swing.KeyStroke;
import java.awt.Toolkit;
import javax.swing.Action;
import java.awt.Window;
import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JFrame;
import javax.imageio.ImageIO;
import java.io.File;
import javax.imageio.IIOParam;
import java.awt.Image;
import com.twelvemonkeys.imageio.util.IIOUtil;
import java.awt.Rectangle;
import javax.imageio.IIOException;
import java.util.Arrays;
import java.awt.image.BufferedImage;
import javax.imageio.ImageTypeSpecifier;
import java.util.Iterator;
import javax.imageio.ImageReadParam;
import java.io.IOException;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;
import java.awt.Point;
import javax.imageio.ImageReader;

public abstract class ImageReaderBase extends ImageReader
{
    private static final Point ORIGIN;
    protected ImageInputStream imageInput;
    
    protected ImageReaderBase(final ImageReaderSpi originatingProvider) {
        super(originatingProvider);
    }
    
    @Override
    public void setInput(final Object input, final boolean seekForwardOnly, final boolean ignoreMetadata) {
        this.resetMembers();
        super.setInput(input, seekForwardOnly, ignoreMetadata);
        if (input instanceof ImageInputStream) {
            this.imageInput = (ImageInputStream)input;
        }
        else {
            this.imageInput = null;
        }
    }
    
    @Override
    public void dispose() {
        this.resetMembers();
        super.dispose();
    }
    
    @Override
    public void reset() {
        this.resetMembers();
        super.reset();
    }
    
    protected abstract void resetMembers();
    
    @Override
    public IIOMetadata getImageMetadata(final int n) throws IOException {
        return null;
    }
    
    @Override
    public IIOMetadata getStreamMetadata() throws IOException {
        return null;
    }
    
    @Override
    public int getNumImages(final boolean b) throws IOException {
        this.assertInput();
        return 1;
    }
    
    protected void checkBounds(final int i) throws IOException {
        this.assertInput();
        if (i < this.getMinIndex()) {
            throw new IndexOutOfBoundsException("index < minIndex");
        }
        final int numImages = this.getNumImages(false);
        if (numImages != -1 && i >= numImages) {
            throw new IndexOutOfBoundsException("index >= numImages (" + i + " >= " + numImages + ")");
        }
    }
    
    protected void assertInput() {
        if (this.getInput() == null) {
            throw new IllegalStateException("getInput() == null");
        }
    }
    
    public static BufferedImage getDestination(final ImageReadParam param, final Iterator<ImageTypeSpecifier> iterator, final int srcWidth, final int srcHeight) throws IIOException {
        if (iterator == null || !iterator.hasNext()) {
            throw new IllegalArgumentException("imageTypes null or empty!");
        }
        ImageTypeSpecifier destinationType = null;
        if (param != null) {
            final BufferedImage destination = param.getDestination();
            if (destination != null) {
                boolean b = false;
                while (iterator.hasNext()) {
                    final ImageTypeSpecifier imageTypeSpecifier = iterator.next();
                    final int bufferedImageType = imageTypeSpecifier.getBufferedImageType();
                    if (bufferedImageType != 0 && bufferedImageType == destination.getType()) {
                        b = true;
                        break;
                    }
                    if (imageTypeSpecifier.getSampleModel().getTransferType() == destination.getSampleModel().getTransferType() && Arrays.equals(imageTypeSpecifier.getSampleModel().getSampleSize(), destination.getSampleModel().getSampleSize()) && imageTypeSpecifier.getNumBands() <= destination.getSampleModel().getNumBands()) {
                        b = true;
                        break;
                    }
                }
                if (!b) {
                    throw new IIOException(String.format("Destination image from ImageReadParam does not match legal imageTypes from reader: %s", destination));
                }
                return destination;
            }
            else {
                destinationType = param.getDestinationType();
            }
        }
        if (destinationType == null) {
            destinationType = iterator.next();
        }
        else {
            boolean b2 = false;
            while (iterator.hasNext()) {
                if (iterator.next().equals(destinationType)) {
                    b2 = true;
                    break;
                }
            }
            if (!b2) {
                throw new IIOException(String.format("Destination type from ImageReadParam does not match legal imageTypes from reader: %s", destinationType));
            }
        }
        final Rectangle srcRegion = new Rectangle(0, 0, 0, 0);
        final Rectangle destRegion = new Rectangle(0, 0, 0, 0);
        ImageReader.computeRegions(param, srcWidth, srcHeight, null, srcRegion, destRegion);
        final int width = destRegion.x + destRegion.width;
        final int height = destRegion.y + destRegion.height;
        final long l = width * (long)height;
        if (l > 2147483647L) {
            throw new IIOException(String.format("destination width * height > Integer.MAX_VALUE: %d", l));
        }
        final long i = l * destinationType.getSampleModel().getNumDataElements();
        if (i > 2147483647L) {
            throw new IIOException(String.format("destination width * height * samplesPerPixel > Integer.MAX_VALUE: %d", i));
        }
        return destinationType.createBufferedImage(width, height);
    }
    
    protected static BufferedImage fakeAOI(final BufferedImage bufferedImage, final ImageReadParam param) {
        return IIOUtil.fakeAOI(bufferedImage, ImageReader.getSourceRegion(param, bufferedImage.getWidth(), bufferedImage.getHeight()));
    }
    
    protected static Image fakeSubsampling(final Image image, final ImageReadParam imageReadParam) {
        return IIOUtil.fakeSubsampling(image, imageReadParam);
    }
    
    protected static boolean hasExplicitDestination(final ImageReadParam imageReadParam) {
        return imageReadParam != null && (imageReadParam.getDestination() != null || imageReadParam.getDestinationType() != null || !ImageReaderBase.ORIGIN.equals(imageReadParam.getDestinationOffset()));
    }
    
    public static void main(final String[] array) throws IOException {
        final BufferedImage read = ImageIO.read(new File(array[0]));
        if (read == null) {
            System.err.println("Supported formats: " + Arrays.toString(IIOUtil.getNormalizedReaderFormatNames()));
            System.exit(1);
        }
        showIt(read, array[0]);
    }
    
    protected static void showIt(final BufferedImage bufferedImage, final String s) {
        try {
            SwingUtilities.invokeAndWait(new Runnable() {
                @Override
                public void run() {
                    final JFrame frame = new JFrame(s);
                    frame.getRootPane().getActionMap().put("window-close", new AbstractAction() {
                        @Override
                        public void actionPerformed(final ActionEvent actionEvent) {
                            final Window windowAncestor = SwingUtilities.getWindowAncestor((Component)actionEvent.getSource());
                            windowAncestor.setVisible(false);
                            windowAncestor.dispose();
                        }
                    });
                    frame.getRootPane().getInputMap().put(KeyStroke.getKeyStroke(87, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()), "window-close");
                    frame.addWindowListener(new ExitIfNoWindowPresentHandler());
                    frame.setDefaultCloseOperation(2);
                    frame.setLocationByPlatform(true);
                    final JPanel contentPane = new JPanel(new BorderLayout());
                    final JScrollPane comp = new JScrollPane((bufferedImage != null) ? new ImageLabel(bufferedImage) : new JLabel("(no image data)", 0));
                    comp.setBorder(null);
                    contentPane.add(comp);
                    frame.setContentPane(contentPane);
                    frame.pack();
                    frame.setVisible(true);
                }
            });
        }
        catch (final InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
        catch (final InvocationTargetException cause) {
            if (cause.getCause() instanceof RuntimeException) {
                throw (RuntimeException)cause.getCause();
            }
            throw new RuntimeException(cause);
        }
    }
    
    static {
        ORIGIN = new Point(0, 0);
    }
    
    private static class ImageLabel extends JLabel
    {
        static final String ZOOM_IN = "zoom-in";
        static final String ZOOM_OUT = "zoom-out";
        static final String ZOOM_ACTUAL = "zoom-actual";
        static final String ZOOM_FIT = "zoom-fit";
        private BufferedImage image;
        Paint backgroundPaint;
        final Paint checkeredBG;
        final Color defaultBG;
        
        public ImageLabel(final BufferedImage image) {
            super(new BufferedImageIcon(image));
            this.setOpaque(false);
            this.setCursor(Cursor.getPredefinedCursor(1));
            this.image = image;
            this.checkeredBG = createTexture();
            this.defaultBG = getDefaultBackground(image);
            this.backgroundPaint = ((this.defaultBG != null) ? this.defaultBG : this.checkeredBG);
            this.setupActions();
            this.setComponentPopupMenu(this.createPopupMenu());
            this.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(final MouseEvent mouseEvent) {
                    if (mouseEvent.isPopupTrigger()) {
                        ImageLabel.this.getComponentPopupMenu().show(ImageLabel.this, mouseEvent.getX(), mouseEvent.getY());
                    }
                }
            });
            this.setTransferHandler(new TransferHandler() {
                @Override
                public int getSourceActions(final JComponent component) {
                    return 1;
                }
                
                @Override
                protected Transferable createTransferable(final JComponent component) {
                    return new ImageTransferable(ImageLabel.this.image);
                }
                
                @Override
                public boolean importData(final JComponent component, final Transferable transferable) {
                    if (this.canImport(component, transferable.getTransferDataFlavors())) {
                        try {
                            ImageLabel.this.image = ImageUtil.toBuffered((Image)transferable.getTransferData(DataFlavor.imageFlavor));
                            ImageLabel.this.setIcon(new BufferedImageIcon(ImageLabel.this.image));
                            return true;
                        }
                        catch (final UnsupportedFlavorException | IOException ex) {}
                    }
                    return false;
                }
                
                @Override
                public boolean canImport(final JComponent component, final DataFlavor[] array) {
                    for (int length = array.length, i = 0; i < length; ++i) {
                        if (array[i].equals(DataFlavor.imageFlavor)) {
                            return true;
                        }
                    }
                    return false;
                }
            });
        }
        
        private void setupActions() {
            this.bindAction(new ZoomAction("Zoom in", 2.0), "zoom-in", KeyStroke.getKeyStroke('+'), KeyStroke.getKeyStroke(521, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()), KeyStroke.getKeyStroke(107, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
            this.bindAction(new ZoomAction("Zoom out", 0.5), "zoom-out", KeyStroke.getKeyStroke('-'), KeyStroke.getKeyStroke(45, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()), KeyStroke.getKeyStroke(109, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
            this.bindAction(new ZoomAction("Zoom actual"), "zoom-actual", KeyStroke.getKeyStroke('0'), KeyStroke.getKeyStroke(48, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
            this.bindAction(new ZoomToFitAction("Zoom fit"), "zoom-fit", KeyStroke.getKeyStroke('9'), KeyStroke.getKeyStroke(57, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
            this.bindAction(TransferHandler.getCopyAction(), (String)TransferHandler.getCopyAction().getValue("Name"), KeyStroke.getKeyStroke(67, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
            this.bindAction(TransferHandler.getPasteAction(), (String)TransferHandler.getPasteAction().getValue("Name"), KeyStroke.getKeyStroke(86, Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()));
        }
        
        private void bindAction(final Action action, final String s, final KeyStroke... array) {
            for (int length = array.length, i = 0; i < length; ++i) {
                this.getInputMap(2).put(array[i], s);
            }
            this.getActionMap().put(s, action);
        }
        
        private JPopupMenu createPopupMenu() {
            final JPopupMenu popupMenu = new JPopupMenu();
            popupMenu.add(this.getActionMap().get("zoom-fit"));
            popupMenu.add(this.getActionMap().get("zoom-actual"));
            popupMenu.add(this.getActionMap().get("zoom-in"));
            popupMenu.add(this.getActionMap().get("zoom-out"));
            popupMenu.addSeparator();
            final ButtonGroup buttonGroup = new ButtonGroup();
            final JMenu menuItem = new JMenu("Background");
            popupMenu.add(menuItem);
            final ChangeBackgroundAction changeBackgroundAction = new ChangeBackgroundAction("Checkered", this.checkeredBG);
            changeBackgroundAction.putValue("SwingSelectedKey", this.backgroundPaint == this.checkeredBG);
            this.addCheckBoxItem(changeBackgroundAction, menuItem, buttonGroup);
            menuItem.addSeparator();
            this.addCheckBoxItem(new ChangeBackgroundAction("White", Color.WHITE), menuItem, buttonGroup);
            this.addCheckBoxItem(new ChangeBackgroundAction("Light", Color.LIGHT_GRAY), menuItem, buttonGroup);
            this.addCheckBoxItem(new ChangeBackgroundAction("Gray", Color.GRAY), menuItem, buttonGroup);
            this.addCheckBoxItem(new ChangeBackgroundAction("Dark", Color.DARK_GRAY), menuItem, buttonGroup);
            this.addCheckBoxItem(new ChangeBackgroundAction("Black", Color.BLACK), menuItem, buttonGroup);
            menuItem.addSeparator();
            final ChooseBackgroundAction chooseBackgroundAction = new ChooseBackgroundAction("Choose...", (this.defaultBG != null) ? this.defaultBG : new Color(16737792));
            chooseBackgroundAction.putValue("SwingSelectedKey", this.backgroundPaint == this.defaultBG);
            this.addCheckBoxItem(chooseBackgroundAction, menuItem, buttonGroup);
            return popupMenu;
        }
        
        private void addCheckBoxItem(final Action a, final JMenu menu, final ButtonGroup buttonGroup) {
            final JCheckBoxMenuItem checkBoxMenuItem = new JCheckBoxMenuItem(a);
            buttonGroup.add(checkBoxMenuItem);
            menu.add(checkBoxMenuItem);
        }
        
        private static Color getDefaultBackground(final BufferedImage bufferedImage) {
            if (bufferedImage.getColorModel() instanceof IndexColorModel) {
                final IndexColorModel indexColorModel = (IndexColorModel)bufferedImage.getColorModel();
                final int transparentPixel = indexColorModel.getTransparentPixel();
                if (transparentPixel >= 0) {
                    return new Color(indexColorModel.getRGB(transparentPixel), false);
                }
            }
            return null;
        }
        
        private static Paint createTexture() {
            final BufferedImage compatibleImage = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDefaultConfiguration().createCompatibleImage(20, 20);
            final Graphics2D graphics = compatibleImage.createGraphics();
            try {
                graphics.setColor(Color.LIGHT_GRAY);
                graphics.fillRect(0, 0, compatibleImage.getWidth(), compatibleImage.getHeight());
                graphics.setColor(Color.GRAY);
                graphics.fillRect(0, 0, compatibleImage.getWidth() / 2, compatibleImage.getHeight() / 2);
                graphics.fillRect(compatibleImage.getWidth() / 2, compatibleImage.getHeight() / 2, compatibleImage.getWidth() / 2, compatibleImage.getHeight() / 2);
            }
            finally {
                graphics.dispose();
            }
            return new TexturePaint(compatibleImage, new Rectangle(compatibleImage.getWidth(), compatibleImage.getHeight()));
        }
        
        @Override
        protected void paintComponent(final Graphics g) {
            final Graphics2D graphics2D = (Graphics2D)g;
            graphics2D.setPaint(this.backgroundPaint);
            graphics2D.fillRect(0, 0, this.getWidth(), this.getHeight());
            super.paintComponent(g);
        }
        
        private class ChangeBackgroundAction extends AbstractAction
        {
            protected Paint paint;
            
            public ChangeBackgroundAction(final String name, final Paint paint) {
                super(name);
                this.paint = paint;
            }
            
            @Override
            public void actionPerformed(final ActionEvent actionEvent) {
                ImageLabel.this.backgroundPaint = this.paint;
                ImageLabel.this.repaint();
            }
        }
        
        private class ChooseBackgroundAction extends ChangeBackgroundAction
        {
            public ChooseBackgroundAction(final String s, final Color color) {
                super(s, color);
                this.putValue("SmallIcon", new Icon() {
                    @Override
                    public void paintIcon(final Component component, final Graphics graphics, final int n, final int n2) {
                        final Graphics create = graphics.create();
                        create.setColor((Color)ChooseBackgroundAction.this.paint);
                        create.fillRect(n, n2, 16, 16);
                        create.dispose();
                    }
                    
                    @Override
                    public int getIconWidth() {
                        return 16;
                    }
                    
                    @Override
                    public int getIconHeight() {
                        return 16;
                    }
                });
            }
            
            @Override
            public void actionPerformed(final ActionEvent actionEvent) {
                final Color showDialog = JColorChooser.showDialog(ImageLabel.this, "Choose background", (Color)this.paint);
                if (showDialog != null) {
                    this.paint = showDialog;
                    super.actionPerformed(actionEvent);
                }
            }
        }
        
        private class ZoomAction extends AbstractAction
        {
            private final double zoomFactor;
            
            public ZoomAction(final String name, final double zoomFactor) {
                super(name);
                this.zoomFactor = zoomFactor;
            }
            
            public ZoomAction(final ImageLabel imageLabel, final String s) {
                this(imageLabel, s, 0.0);
            }
            
            @Override
            public void actionPerformed(final ActionEvent actionEvent) {
                if (this.zoomFactor <= 0.0) {
                    ImageLabel.this.setIcon(new BufferedImageIcon(ImageLabel.this.image));
                }
                else {
                    final Icon icon = ImageLabel.this.getIcon();
                    final int max = Math.max(Math.min((int)(icon.getIconWidth() * this.zoomFactor), ImageLabel.this.image.getWidth() * 16), ImageLabel.this.image.getWidth() / 16);
                    final int max2 = Math.max(Math.min((int)(icon.getIconHeight() * this.zoomFactor), ImageLabel.this.image.getHeight() * 16), ImageLabel.this.image.getHeight() / 16);
                    ImageLabel.this.setIcon(new BufferedImageIcon(ImageLabel.this.image, Math.max(max, 2), Math.max(max2, 2), max > ImageLabel.this.image.getWidth() || max2 > ImageLabel.this.image.getHeight()));
                }
            }
        }
        
        private class ZoomToFitAction extends ZoomAction
        {
            public ZoomToFitAction(final String s) {
                super(s, -1.0);
            }
            
            @Override
            public void actionPerformed(final ActionEvent actionEvent) {
                JComponent component = (JComponent)actionEvent.getSource();
                if (component instanceof JMenuItem) {
                    component = (JComponent)((JPopupMenu)SwingUtilities.getAncestorOfClass(JPopupMenu.class, component)).getInvoker();
                }
                final Container ancestorOfClass = SwingUtilities.getAncestorOfClass(JViewport.class, component);
                final double min = Math.min(ancestorOfClass.getWidth() / (double)ImageLabel.this.image.getWidth(), ancestorOfClass.getHeight() / (double)ImageLabel.this.image.getHeight());
                ImageLabel.this.setIcon(new BufferedImageIcon(ImageLabel.this.image, Math.max(Math.min((int)(ImageLabel.this.image.getWidth() * min), ImageLabel.this.image.getWidth() * 16), ImageLabel.this.image.getWidth() / 16), Math.max(Math.min((int)(ImageLabel.this.image.getHeight() * min), ImageLabel.this.image.getHeight() * 16), ImageLabel.this.image.getHeight() / 16), min > 1.0));
            }
        }
        
        private static class ImageTransferable implements Transferable
        {
            private final BufferedImage image;
            
            public ImageTransferable(final BufferedImage image) {
                this.image = image;
            }
            
            @Override
            public DataFlavor[] getTransferDataFlavors() {
                return new DataFlavor[] { DataFlavor.imageFlavor };
            }
            
            @Override
            public boolean isDataFlavorSupported(final DataFlavor that) {
                return DataFlavor.imageFlavor.equals(that);
            }
            
            @Override
            public Object getTransferData(final DataFlavor flavor) throws UnsupportedFlavorException {
                if (this.isDataFlavorSupported(flavor)) {
                    return this.image;
                }
                throw new UnsupportedFlavorException(flavor);
            }
        }
    }
    
    private static class ExitIfNoWindowPresentHandler extends WindowAdapter
    {
        @Override
        public void windowClosed(final WindowEvent windowEvent) {
            final Window[] windows = Window.getWindows();
            if (windows == null || windows.length == 0) {
                System.exit(0);
            }
        }
    }
}
