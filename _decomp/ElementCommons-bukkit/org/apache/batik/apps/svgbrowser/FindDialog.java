// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import java.util.Locale;
import org.apache.batik.util.gui.resource.MissingListenerException;
import javax.swing.Action;
import java.awt.Dimension;
import java.awt.geom.Rectangle2D;
import java.awt.Shape;
import org.apache.batik.bridge.Mark;
import java.text.AttributedCharacterIterator;
import java.awt.geom.AffineTransform;
import org.apache.batik.bridge.TextNode;
import java.awt.FlowLayout;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import java.awt.Insets;
import org.apache.batik.util.gui.ExtendedGridBagConstraints;
import javax.swing.border.Border;
import java.awt.GridBagLayout;
import java.awt.Component;
import javax.swing.BorderFactory;
import java.awt.LayoutManager;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.util.HashMap;
import java.awt.Frame;
import java.util.Map;
import javax.swing.JRadioButton;
import org.apache.batik.swing.JSVGCanvas;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.JTextField;
import org.apache.batik.gvt.GVTTreeWalker;
import org.apache.batik.gvt.GraphicsNode;
import org.apache.batik.util.gui.resource.ButtonFactory;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import org.apache.batik.util.gui.resource.ActionMap;
import javax.swing.JDialog;

public class FindDialog extends JDialog implements ActionMap
{
    protected static final String RESOURCES = "org.apache.batik.apps.svgbrowser.resources.FindDialog";
    public static final String FIND_ACTION = "FindButtonAction";
    public static final String CLEAR_ACTION = "ClearButtonAction";
    public static final String CLOSE_ACTION = "CloseButtonAction";
    protected static ResourceBundle bundle;
    protected static ResourceManager resources;
    protected ButtonFactory buttonFactory;
    protected GraphicsNode gvtRoot;
    protected GVTTreeWalker walker;
    protected int currentIndex;
    protected JTextField search;
    protected JButton findButton;
    protected JButton clearButton;
    protected JButton closeButton;
    protected JCheckBox caseSensitive;
    protected JSVGCanvas svgCanvas;
    protected JRadioButton highlightButton;
    protected JRadioButton highlightCenterButton;
    protected JRadioButton highlightCenterZoomButton;
    protected Map listeners;
    
    public FindDialog(final JSVGCanvas svgCanvas) {
        this(null, svgCanvas);
    }
    
    public FindDialog(final Frame owner, final JSVGCanvas svgCanvas) {
        super(owner, FindDialog.resources.getString("Dialog.title"));
        this.listeners = new HashMap(10);
        this.svgCanvas = svgCanvas;
        this.buttonFactory = new ButtonFactory(FindDialog.bundle, this);
        this.listeners.put("FindButtonAction", new FindButtonAction());
        this.listeners.put("ClearButtonAction", new ClearButtonAction());
        this.listeners.put("CloseButtonAction", new CloseButtonAction());
        final JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        p.add(this.createFindPanel(), "Center");
        p.add(this.createShowResultPanel(), "South");
        this.getContentPane().add(p, "Center");
        this.getContentPane().add(this.createButtonsPanel(), "South");
    }
    
    protected JPanel createFindPanel() {
        final JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), FindDialog.resources.getString("Panel.title")));
        final ExtendedGridBagConstraints gbc = new ExtendedGridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2);
        gbc.anchor = 13;
        gbc.fill = 0;
        gbc.setWeight(0.0, 0.0);
        gbc.setGridBounds(0, 0, 1, 1);
        panel.add(new JLabel(FindDialog.resources.getString("FindLabel.text")), gbc);
        gbc.fill = 2;
        gbc.setWeight(1.0, 0.0);
        gbc.setGridBounds(1, 0, 2, 1);
        panel.add(this.search = new JTextField(20), gbc);
        gbc.fill = 0;
        gbc.anchor = 17;
        gbc.setWeight(0.0, 0.0);
        gbc.setGridBounds(1, 1, 1, 1);
        panel.add(this.caseSensitive = this.buttonFactory.createJCheckBox("CaseSensitiveCheckBox"), gbc);
        return panel;
    }
    
    protected JPanel createShowResultPanel() {
        final JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), FindDialog.resources.getString("ShowResultPanel.title")));
        final ExtendedGridBagConstraints gbc = new ExtendedGridBagConstraints();
        gbc.insets = new Insets(2, 2, 2, 2);
        gbc.anchor = 17;
        gbc.fill = 0;
        gbc.setWeight(0.0, 0.0);
        final ButtonGroup grp = new ButtonGroup();
        (this.highlightButton = this.buttonFactory.createJRadioButton("Highlight")).setSelected(true);
        grp.add(this.highlightButton);
        gbc.setGridBounds(0, 0, 1, 1);
        panel.add(this.highlightButton, gbc);
        grp.add(this.highlightCenterButton = this.buttonFactory.createJRadioButton("HighlightAndCenter"));
        gbc.setGridBounds(0, 1, 1, 1);
        panel.add(this.highlightCenterButton, gbc);
        grp.add(this.highlightCenterZoomButton = this.buttonFactory.createJRadioButton("HighlightCenterAndZoom"));
        gbc.setGridBounds(0, 2, 1, 1);
        panel.add(this.highlightCenterZoomButton, gbc);
        return panel;
    }
    
    protected JPanel createButtonsPanel() {
        final JPanel panel = new JPanel(new FlowLayout(2));
        panel.add(this.findButton = this.buttonFactory.createJButton("FindButton"));
        panel.add(this.clearButton = this.buttonFactory.createJButton("ClearButton"));
        panel.add(this.closeButton = this.buttonFactory.createJButton("CloseButton"));
        return panel;
    }
    
    public void setGraphicsNode(final GraphicsNode gvtRoot) {
        this.gvtRoot = gvtRoot;
        if (gvtRoot != null) {
            this.walker = new GVTTreeWalker(gvtRoot);
        }
        else {
            this.walker = null;
        }
    }
    
    protected GraphicsNode getNext(final String text) {
        if (this.walker == null && this.gvtRoot != null) {
            this.walker = new GVTTreeWalker(this.gvtRoot);
        }
        GraphicsNode gn = this.walker.getCurrentGraphicsNode();
        final int index = this.match(gn, text, this.currentIndex + text.length());
        if (index >= 0) {
            this.currentIndex = index;
        }
        else {
            this.currentIndex = 0;
            for (gn = this.walker.nextGraphicsNode(); gn != null && (this.currentIndex = this.match(gn, text, this.currentIndex)) < 0; gn = this.walker.nextGraphicsNode()) {
                this.currentIndex = 0;
            }
        }
        return gn;
    }
    
    protected int match(final GraphicsNode node, String text, final int index) {
        if (!(node instanceof TextNode) || !node.isVisible() || text == null || text.length() == 0) {
            return -1;
        }
        String s = ((TextNode)node).getText();
        if (!this.caseSensitive.isSelected()) {
            s = s.toLowerCase();
            text = text.toLowerCase();
        }
        return s.indexOf(text, index);
    }
    
    protected void showSelectedGraphicsNode() {
        final GraphicsNode gn = this.walker.getCurrentGraphicsNode();
        if (!(gn instanceof TextNode)) {
            return;
        }
        final TextNode textNode = (TextNode)gn;
        String text = textNode.getText();
        String pattern = this.search.getText();
        if (!this.caseSensitive.isSelected()) {
            text = text.toLowerCase();
            pattern = pattern.toLowerCase();
        }
        final int end = text.indexOf(pattern, this.currentIndex);
        final AttributedCharacterIterator aci = textNode.getAttributedCharacterIterator();
        aci.first();
        for (int i = 0; i < end; ++i) {
            aci.next();
        }
        final Mark startMark = textNode.getMarkerForChar(aci.getIndex(), true);
        for (int j = 0; j < pattern.length() - 1; ++j) {
            aci.next();
        }
        final Mark endMark = textNode.getMarkerForChar(aci.getIndex(), false);
        this.svgCanvas.select(startMark, endMark);
        if (this.highlightButton.isSelected()) {
            return;
        }
        final Shape s = textNode.getHighlightShape();
        AffineTransform at;
        if (this.highlightCenterZoomButton.isSelected()) {
            at = this.svgCanvas.getInitialTransform();
        }
        else {
            at = this.svgCanvas.getRenderingTransform();
        }
        final Rectangle2D gnb = at.createTransformedShape(s).getBounds();
        final Dimension canvasSize = this.svgCanvas.getSize();
        final AffineTransform Tx = AffineTransform.getTranslateInstance(-gnb.getX() - gnb.getWidth() / 2.0, -gnb.getY() - gnb.getHeight() / 2.0);
        if (this.highlightCenterZoomButton.isSelected()) {
            final double sx = canvasSize.width / gnb.getWidth();
            final double sy = canvasSize.height / gnb.getHeight();
            final double scale = Math.min(sx, sy) / 8.0;
            if (scale > 1.0) {
                Tx.preConcatenate(AffineTransform.getScaleInstance(scale, scale));
            }
        }
        Tx.preConcatenate(AffineTransform.getTranslateInstance(canvasSize.width / 2, canvasSize.height / 2));
        final AffineTransform newRT = new AffineTransform(at);
        newRT.preConcatenate(Tx);
        this.svgCanvas.setRenderingTransform(newRT);
    }
    
    @Override
    public Action getAction(final String key) throws MissingListenerException {
        return this.listeners.get(key);
    }
    
    static {
        FindDialog.bundle = ResourceBundle.getBundle("org.apache.batik.apps.svgbrowser.resources.FindDialog", Locale.getDefault());
        FindDialog.resources = new ResourceManager(FindDialog.bundle);
    }
    
    protected class FindButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final String text = FindDialog.this.search.getText();
            if (text == null || text.length() == 0) {
                return;
            }
            final GraphicsNode gn = FindDialog.this.getNext(text);
            if (gn != null) {
                FindDialog.this.showSelectedGraphicsNode();
            }
            else {
                FindDialog.this.walker = null;
                JOptionPane.showMessageDialog(FindDialog.this, FindDialog.resources.getString("End.text"), FindDialog.resources.getString("End.title"), 1);
            }
        }
    }
    
    protected class ClearButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            FindDialog.this.search.setText(null);
            FindDialog.this.walker = null;
        }
    }
    
    protected class CloseButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            FindDialog.this.dispose();
        }
    }
}
