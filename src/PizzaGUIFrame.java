import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PizzaGUIFrame extends JFrame {

    // Crust radio buttons
    private JRadioButton thinCrust, regularCrust, deepDishCrust;
    private ButtonGroup crustGroup;

    // Size combo box
    private JComboBox<String> sizeCombo;

    // Toppings checkboxes
    private JCheckBox pepperoni, mushrooms, onions, peppers, olives, bacon;

    // Output area
    private JTextArea receiptArea;

    // Buttons
    private JButton orderBtn, clearBtn, quitBtn;

    public PizzaGUIFrame() {
        setTitle("Pizza Order Form");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(700, 600);
        setLayout(new BorderLayout());

        // Top area: crust + size + toppings side by side
        JPanel topPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        topPanel.add(buildCrustPanel());
        topPanel.add(buildSizePanel());
        topPanel.add(buildToppingsPanel());

        add(topPanel, BorderLayout.NORTH);
        add(buildReceiptPanel(), BorderLayout.CENTER);
        add(buildButtonPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }
    private JPanel buildCrustPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1));
        panel.setBorder(BorderFactory.createTitledBorder("Crust Type"));

        thinCrust = new JRadioButton("Thin");
        regularCrust = new JRadioButton("Regular");
        deepDishCrust = new JRadioButton("Deep-dish");

        crustGroup = new ButtonGroup();
        crustGroup.add(thinCrust);
        crustGroup.add(regularCrust);
        crustGroup.add(deepDishCrust);

        panel.add(thinCrust);
        panel.add(regularCrust);
        panel.add(deepDishCrust);
        return panel;
    }

    private JPanel buildSizePanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("Size"));

        String[] sizes = {"Small - $8.00", "Medium - $12.00", "Large - $16.00", "Super - $20.00"};
        sizeCombo = new JComboBox<>(sizes);
        panel.add(sizeCombo);
        return panel;
    }
    private JPanel buildToppingsPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 1));
        panel.setBorder(BorderFactory.createTitledBorder("Toppings ($1.00 each)"));

        pepperoni = new JCheckBox("Pepperoni");
        mushrooms = new JCheckBox("Mushrooms");
        onions    = new JCheckBox("Onions");
        peppers   = new JCheckBox("Peppers");
        olives    = new JCheckBox("Olives");
        bacon     = new JCheckBox("Bacon");

        panel.add(pepperoni); panel.add(mushrooms); panel.add(onions);
        panel.add(peppers);   panel.add(olives);    panel.add(bacon);
        return panel;
    }
    private JPanel buildReceiptPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Your Order"));

        receiptArea = new JTextArea(10, 40);
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panel.add(new JScrollPane(receiptArea), BorderLayout.CENTER);
        return panel;
    }
    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel();
        orderBtn = new JButton("Order");
        clearBtn = new JButton("Clear");
        quitBtn  = new JButton("Quit");

        orderBtn.addActionListener(e -> buildOrder());
        clearBtn.addActionListener(e -> clearForm());
        quitBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to quit?", "Quit", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) System.exit(0);
        });

        panel.add(orderBtn); panel.add(clearBtn); panel.add(quitBtn);
        return panel;
    }
    private void buildOrder() {
        // Validate crust
        if (!thinCrust.isSelected() && !regularCrust.isSelected() && !deepDishCrust.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please select a crust type.");
            return;
        }

        // Validate at least one topping
        JCheckBox[] toppings = {pepperoni, mushrooms, onions, peppers, olives, bacon};
        boolean hasToppings = false;
        for (JCheckBox t : toppings) if (t.isSelected()) { hasToppings = true; break; }
        if (!hasToppings) {
            JOptionPane.showMessageDialog(this, "Please select at least one topping.");
            return;
        }

        String crust = thinCrust.isSelected() ? "Thin" : regularCrust.isSelected() ? "Regular" : "Deep-dish";
        double[] prices = {8.00, 12.00, 16.00, 20.00};
        String[] sizeNames = {"Small", "Medium", "Large", "Super"};
        int sizeIndex = sizeCombo.getSelectedIndex();
        double subTotal = prices[sizeIndex];

        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append(String.format("%-30s $%.2f%n", crust + " crust, " + sizeNames[sizeIndex], prices[sizeIndex]));

        for (JCheckBox t : toppings) {
            if (t.isSelected()) {
                sb.append(String.format("%-30s $%.2f%n", t.getText(), 1.00));
                subTotal += 1.00;
            }
        }

        double tax   = subTotal * 0.07;
        double total = subTotal + tax;

        sb.append("-----------------------------------------\n");
        sb.append(String.format("%-30s $%.2f%n", "Sub-total:", subTotal));
        sb.append(String.format("%-30s $%.2f%n", "Tax (7%):", tax));
        sb.append("-----------------------------------------\n");
        sb.append(String.format("%-30s $%.2f%n", "Total:", total));
        sb.append("=========================================\n");

        receiptArea.setText(sb.toString());
    }
    private void clearForm() {
        crustGroup.clearSelection();
        sizeCombo.setSelectedIndex(0);
        for (JCheckBox t : new JCheckBox[]{pepperoni, mushrooms, onions, peppers, olives, bacon})
            t.setSelected(false);
        receiptArea.setText("");
    }
}