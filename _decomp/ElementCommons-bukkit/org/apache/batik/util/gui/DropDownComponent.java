// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui;

import java.util.EventListener;
import java.util.EventObject;
import java.util.Locale;
import javax.swing.SwingUtilities;
import java.awt.Point;
import javax.swing.border.Border;
import java.awt.GridLayout;
import javax.swing.event.EventListenerList;
import javax.swing.JScrollPane;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import javax.swing.JPopupMenu;
import javax.swing.UIManager;
import javax.swing.BorderFactory;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import javax.swing.JComponent;
import java.awt.event.MouseListener;
import java.awt.Dimension;
import java.awt.Component;
import java.awt.LayoutManager;
import java.awt.BorderLayout;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JPanel;

public class DropDownComponent extends JPanel
{
    private JButton mainButton;
    private JButton dropDownButton;
    private Icon enabledDownArrow;
    private Icon disabledDownArrow;
    private ScrollablePopupMenu popupMenu;
    private boolean isDropDownEnabled;
    
    public DropDownComponent(final JButton mainButton) {
        super(new BorderLayout());
        this.popupMenu = this.getPopupMenu();
        this.add(this.mainButton = mainButton, "West");
        this.mainButton.setMaximumSize(new Dimension(24, 24));
        this.mainButton.setPreferredSize(new Dimension(24, 24));
        this.enabledDownArrow = new SmallDownArrow();
        this.disabledDownArrow = new SmallDisabledDownArrow();
        (this.dropDownButton = new JButton(this.disabledDownArrow)).setBorderPainted(false);
        this.dropDownButton.setDisabledIcon(this.disabledDownArrow);
        this.dropDownButton.addMouseListener(new DropDownListener());
        this.dropDownButton.setMaximumSize(new Dimension(18, 24));
        this.dropDownButton.setMinimumSize(new Dimension(18, 10));
        this.dropDownButton.setPreferredSize(new Dimension(18, 10));
        this.dropDownButton.setFocusPainted(false);
        this.add(this.dropDownButton, "East");
        this.setEnabled(false);
    }
    
    public ScrollablePopupMenu getPopupMenu() {
        if (this.popupMenu == null) {
            (this.popupMenu = new ScrollablePopupMenu(this)).setEnabled(false);
            this.popupMenu.addPropertyChangeListener("enabled", new PropertyChangeListener() {
                @Override
                public void propertyChange(final PropertyChangeEvent evt) {
                    DropDownComponent.this.setEnabled((boolean)evt.getNewValue());
                }
            });
            this.popupMenu.addListener(new ScrollablePopupMenuAdapter() {
                @Override
                public void itemsWereAdded(final ScrollablePopupMenuEvent ev) {
                    DropDownComponent.this.updateMainButtonTooltip(ev.getDetails());
                }
                
                @Override
                public void itemsWereRemoved(final ScrollablePopupMenuEvent ev) {
                    DropDownComponent.this.updateMainButtonTooltip(ev.getDetails());
                }
            });
        }
        return this.popupMenu;
    }
    
    @Override
    public void setEnabled(final boolean enable) {
        this.isDropDownEnabled = enable;
        this.mainButton.setEnabled(enable);
        this.dropDownButton.setEnabled(enable);
        this.dropDownButton.setIcon(enable ? this.enabledDownArrow : this.disabledDownArrow);
    }
    
    @Override
    public boolean isEnabled() {
        return this.isDropDownEnabled;
    }
    
    public void updateMainButtonTooltip(final String newTooltip) {
        this.mainButton.setToolTipText(newTooltip);
    }
    
    private class DropDownListener extends MouseAdapter
    {
        @Override
        public void mousePressed(final MouseEvent e) {
            if (DropDownComponent.this.popupMenu.isShowing() && DropDownComponent.this.isDropDownEnabled) {
                DropDownComponent.this.popupMenu.setVisible(false);
            }
            else if (DropDownComponent.this.isDropDownEnabled) {
                DropDownComponent.this.popupMenu.showMenu((Component)e.getSource(), DropDownComponent.this);
            }
        }
        
        @Override
        public void mouseEntered(final MouseEvent ev) {
            DropDownComponent.this.dropDownButton.setBorderPainted(true);
        }
        
        @Override
        public void mouseExited(final MouseEvent ev) {
            DropDownComponent.this.dropDownButton.setBorderPainted(false);
        }
    }
    
    private static class SmallDownArrow implements Icon
    {
        protected Color arrowColor;
        
        private SmallDownArrow() {
            this.arrowColor = Color.black;
        }
        
        @Override
        public void paintIcon(final Component c, final Graphics g, final int x, final int y) {
            g.setColor(this.arrowColor);
            g.drawLine(x, y, x + 4, y);
            g.drawLine(x + 1, y + 1, x + 3, y + 1);
            g.drawLine(x + 2, y + 2, x + 2, y + 2);
        }
        
        @Override
        public int getIconWidth() {
            return 6;
        }
        
        @Override
        public int getIconHeight() {
            return 4;
        }
    }
    
    private static class SmallDisabledDownArrow extends SmallDownArrow
    {
        public SmallDisabledDownArrow() {
            this.arrowColor = new Color(140, 140, 140);
        }
        
        @Override
        public void paintIcon(final Component c, final Graphics g, final int x, final int y) {
            super.paintIcon(c, g, x, y);
            g.setColor(Color.white);
            g.drawLine(x + 3, y + 2, x + 4, y + 1);
            g.drawLine(x + 3, y + 3, x + 5, y + 1);
        }
    }
    
    public static class DefaultScrollablePopupMenuItem extends JButton implements ScrollablePopupMenuItem
    {
        public static final Color MENU_HIGHLIGHT_BG_COLOR;
        public static final Color MENU_HIGHLIGHT_FG_COLOR;
        public static final Color MENUITEM_BG_COLOR;
        public static final Color MENUITEM_FG_COLOR;
        private ScrollablePopupMenu parent;
        
        public DefaultScrollablePopupMenuItem(final ScrollablePopupMenu parent, final String text) {
            super(text);
            this.parent = parent;
            this.init();
        }
        
        private void init() {
            this.setUI(BasicButtonUI.createUI(this));
            this.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 20));
            this.setMenuItemDefaultColors();
            this.setAlignmentX(0.0f);
            this.setSelected(false);
            this.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(final MouseEvent e) {
                    if (DefaultScrollablePopupMenuItem.this.isEnabled()) {
                        DefaultScrollablePopupMenuItem.this.setSelected(true);
                        DefaultScrollablePopupMenuItem.this.parent.selectionChanged(DefaultScrollablePopupMenuItem.this, true);
                    }
                }
                
                @Override
                public void mouseExited(final MouseEvent e) {
                    if (DefaultScrollablePopupMenuItem.this.isEnabled()) {
                        DefaultScrollablePopupMenuItem.this.setSelected(false);
                        DefaultScrollablePopupMenuItem.this.parent.selectionChanged(DefaultScrollablePopupMenuItem.this, false);
                    }
                }
                
                @Override
                public void mouseClicked(final MouseEvent e) {
                    DefaultScrollablePopupMenuItem.this.parent.processItemClicked();
                }
            });
        }
        
        private void setMenuItemDefaultColors() {
            this.setBackground(DefaultScrollablePopupMenuItem.MENUITEM_BG_COLOR);
            this.setForeground(DefaultScrollablePopupMenuItem.MENUITEM_FG_COLOR);
        }
        
        @Override
        public void setSelected(final boolean selected) {
            super.setSelected(selected);
            if (selected) {
                this.setBackground(DefaultScrollablePopupMenuItem.MENU_HIGHLIGHT_BG_COLOR);
                this.setForeground(DefaultScrollablePopupMenuItem.MENU_HIGHLIGHT_FG_COLOR);
            }
            else {
                this.setMenuItemDefaultColors();
            }
        }
        
        @Override
        public String getText() {
            return super.getText();
        }
        
        @Override
        public void setText(final String text) {
            super.setText(text);
        }
        
        @Override
        public void setEnabled(final boolean b) {
            super.setEnabled(b);
        }
        
        static {
            MENU_HIGHLIGHT_BG_COLOR = UIManager.getColor("MenuItem.selectionBackground");
            MENU_HIGHLIGHT_FG_COLOR = UIManager.getColor("MenuItem.selectionForeground");
            MENUITEM_BG_COLOR = UIManager.getColor("MenuItem.background");
            MENUITEM_FG_COLOR = UIManager.getColor("MenuItem.foreground");
        }
    }
    
    public static class ScrollablePopupMenu extends JPopupMenu
    {
        private static final String RESOURCES = "org.apache.batik.util.gui.resources.ScrollablePopupMenuMessages";
        private static ResourceBundle bundle;
        private static ResourceManager resources;
        private JPanel menuPanel;
        private JScrollPane scrollPane;
        private int preferredHeight;
        private ScrollablePopupMenuModel model;
        private JComponent ownerComponent;
        private ScrollablePopupMenuItem footer;
        private EventListenerList eventListeners;
        
        public ScrollablePopupMenu(final JComponent owner) {
            this.menuPanel = new JPanel();
            this.preferredHeight = ScrollablePopupMenu.resources.getInteger("PreferredHeight");
            this.eventListeners = new EventListenerList();
            this.setLayout(new BorderLayout());
            this.menuPanel.setLayout(new GridLayout(0, 1));
            this.ownerComponent = owner;
            this.init();
        }
        
        private void init() {
            super.removeAll();
            (this.scrollPane = new JScrollPane()).setViewportView(this.menuPanel);
            this.scrollPane.setBorder(null);
            final int minWidth = ScrollablePopupMenu.resources.getInteger("ScrollPane.minWidth");
            final int minHeight = ScrollablePopupMenu.resources.getInteger("ScrollPane.minHeight");
            final int maxWidth = ScrollablePopupMenu.resources.getInteger("ScrollPane.maxWidth");
            final int maxHeight = ScrollablePopupMenu.resources.getInteger("ScrollPane.maxHeight");
            this.scrollPane.setMinimumSize(new Dimension(minWidth, minHeight));
            this.scrollPane.setMaximumSize(new Dimension(maxWidth, maxHeight));
            this.scrollPane.setHorizontalScrollBarPolicy(31);
            this.add(this.scrollPane, "Center");
            this.addFooter(new DefaultScrollablePopupMenuItem(this, ""));
        }
        
        public void showMenu(final Component invoker, final Component refComponent) {
            this.model.processBeforeShowed();
            final Point abs = new Point(0, refComponent.getHeight());
            SwingUtilities.convertPointToScreen(abs, refComponent);
            this.setLocation(abs);
            this.setInvoker(invoker);
            this.setVisible(true);
            this.revalidate();
            this.repaint();
            this.model.processAfterShowed();
        }
        
        public void add(final ScrollablePopupMenuItem menuItem, final int index, final int oldSize, final int newSize) {
            this.menuPanel.add((Component)menuItem, index);
            if (oldSize == 0) {
                this.setEnabled(true);
            }
        }
        
        public void remove(final ScrollablePopupMenuItem menuItem, final int oldSize, final int newSize) {
            this.menuPanel.remove((Component)menuItem);
            if (newSize == 0) {
                this.setEnabled(false);
            }
        }
        
        private int getPreferredWidth() {
            final Component[] components = this.menuPanel.getComponents();
            int maxWidth = 0;
            for (final Component component : components) {
                final int currentWidth = component.getPreferredSize().width;
                if (maxWidth < currentWidth) {
                    maxWidth = currentWidth;
                }
            }
            final int footerWidth = ((Component)this.footer).getPreferredSize().width;
            if (footerWidth > maxWidth) {
                maxWidth = footerWidth;
            }
            final int widthOffset = 30;
            return maxWidth + widthOffset;
        }
        
        private int getPreferredHeight() {
            if (this.scrollPane.getPreferredSize().height < this.preferredHeight) {
                final int heightOffset = 10;
                return this.scrollPane.getPreferredSize().height + ((Component)this.footer).getPreferredSize().height + heightOffset;
            }
            return this.preferredHeight + ((Component)this.footer).getPreferredSize().height;
        }
        
        @Override
        public Dimension getPreferredSize() {
            return new Dimension(this.getPreferredWidth(), this.getPreferredHeight());
        }
        
        public void selectionChanged(final ScrollablePopupMenuItem targetItem, final boolean wasSelected) {
            final Component[] comps = this.menuPanel.getComponents();
            final int n = comps.length;
            if (!wasSelected) {
                for (int i = n - 1; i >= 0; --i) {
                    final ScrollablePopupMenuItem item = (ScrollablePopupMenuItem)comps[i];
                    item.setSelected(wasSelected);
                }
            }
            else {
                for (final Component comp : comps) {
                    final ScrollablePopupMenuItem item2 = (ScrollablePopupMenuItem)comp;
                    if (item2 == targetItem) {
                        break;
                    }
                    item2.setSelected(true);
                }
            }
            this.footer.setText(this.model.getFooterText() + this.getSelectedItemsCount());
            this.repaint();
        }
        
        public void setModel(final ScrollablePopupMenuModel model) {
            this.model = model;
            this.footer.setText(model.getFooterText());
        }
        
        public ScrollablePopupMenuModel getModel() {
            return this.model;
        }
        
        public int getSelectedItemsCount() {
            int selectionCount = 0;
            final Component[] components2;
            final Component[] components = components2 = this.menuPanel.getComponents();
            for (final Component component : components2) {
                final ScrollablePopupMenuItem item = (ScrollablePopupMenuItem)component;
                if (item.isSelected()) {
                    ++selectionCount;
                }
            }
            return selectionCount;
        }
        
        public void processItemClicked() {
            this.footer.setText(this.model.getFooterText() + 0);
            this.setVisible(false);
            this.model.processItemClicked();
        }
        
        public JComponent getOwner() {
            return this.ownerComponent;
        }
        
        private void addFooter(final ScrollablePopupMenuItem footer) {
            (this.footer = footer).setEnabled(false);
            this.add((Component)this.footer, "South");
        }
        
        public ScrollablePopupMenuItem getFooter() {
            return this.footer;
        }
        
        public void addListener(final ScrollablePopupMenuListener listener) {
            this.eventListeners.add(ScrollablePopupMenuListener.class, listener);
        }
        
        public void fireItemsWereAdded(final ScrollablePopupMenuEvent event) {
            final Object[] listeners = this.eventListeners.getListenerList();
            for (int length = listeners.length, i = 0; i < length; i += 2) {
                if (listeners[i] == ScrollablePopupMenuListener.class) {
                    ((ScrollablePopupMenuListener)listeners[i + 1]).itemsWereAdded(event);
                }
            }
        }
        
        public void fireItemsWereRemoved(final ScrollablePopupMenuEvent event) {
            final Object[] listeners = this.eventListeners.getListenerList();
            for (int length = listeners.length, i = 0; i < length; i += 2) {
                if (listeners[i] == ScrollablePopupMenuListener.class) {
                    ((ScrollablePopupMenuListener)listeners[i + 1]).itemsWereRemoved(event);
                }
            }
        }
        
        static {
            ScrollablePopupMenu.bundle = ResourceBundle.getBundle("org.apache.batik.util.gui.resources.ScrollablePopupMenuMessages", Locale.getDefault());
            ScrollablePopupMenu.resources = new ResourceManager(ScrollablePopupMenu.bundle);
        }
    }
    
    public static class ScrollablePopupMenuEvent extends EventObject
    {
        public static final int ITEMS_ADDED = 1;
        public static final int ITEMS_REMOVED = 2;
        private int type;
        private int itemNumber;
        private String details;
        
        public ScrollablePopupMenuEvent(final Object source, final int type, final int itemNumber, final String details) {
            super(source);
            this.initEvent(type, itemNumber, details);
        }
        
        public void initEvent(final int type, final int itemNumber, final String details) {
            this.type = type;
            this.itemNumber = itemNumber;
            this.details = details;
        }
        
        public String getDetails() {
            return this.details;
        }
        
        public int getItemNumber() {
            return this.itemNumber;
        }
        
        public int getType() {
            return this.type;
        }
    }
    
    public static class ScrollablePopupMenuAdapter implements ScrollablePopupMenuListener
    {
        @Override
        public void itemsWereAdded(final ScrollablePopupMenuEvent ev) {
        }
        
        @Override
        public void itemsWereRemoved(final ScrollablePopupMenuEvent ev) {
        }
    }
    
    public interface ScrollablePopupMenuListener extends EventListener
    {
        void itemsWereAdded(final ScrollablePopupMenuEvent p0);
        
        void itemsWereRemoved(final ScrollablePopupMenuEvent p0);
    }
    
    public interface ScrollablePopupMenuModel
    {
        String getFooterText();
        
        void processItemClicked();
        
        void processBeforeShowed();
        
        void processAfterShowed();
    }
    
    public interface ScrollablePopupMenuItem
    {
        void setSelected(final boolean p0);
        
        boolean isSelected();
        
        String getText();
        
        void setText(final String p0);
        
        void setEnabled(final boolean p0);
    }
}
