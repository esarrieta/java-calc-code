    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;

    /**
     * The SumCalc class is a GUI application that takes 2 number inputs from a user
     * Then calculates their sum to then display to the user
     */
    public class SumCalc extends JFrame {
        /**
         * Variable declaration for components
         */
        private JPanel contentPane;
        private JButton calculateButton;
        private JTextField inputNumOne;
        private JTextField inputNumTwo;
        private JLabel firstValueText;
        private JLabel secondValueText;
        private JLabel sumText;
        private JLabel CalculatedSum;

        /**
         * Basic Constructor for the SumCalc class
         */
        public SumCalc() {
            initializeComponents();
            layoutComponents();
        }

        /**
         * getContentPane() returns the Root Container and sets the preferred size of the GUI
         */
        public JPanel getContentPane() {
            contentPane.setPreferredSize(new Dimension(400, 200));
            return contentPane;
        } // end getContentPane()

        /**
         * The method initializeComponents creates the components for the GUI
         */

        private void initializeComponents() {
            calculateButton = new JButton("Calculate");

            inputNumOne = new JTextField();
            inputNumOne.setColumns(15);

            inputNumTwo = new JTextField();
            inputNumTwo.setColumns(15);

            firstValueText = new JLabel("First Value");
            secondValueText = new JLabel("Second Value");
            sumText = new JLabel("Sum is:");
            CalculatedSum = new JLabel("");

            calculateButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e){
                    double firstValue = Double.parseDouble(inputNumOne.getText());
                    double secondValue = Double.parseDouble(inputNumTwo.getText());

                    GenNum<Double,Double> gen = new GenNum<>(firstValue,secondValue);

                    CalculatedSum.setText(String.format("%.2f",gen.addValues()));
                }
            });

            contentPane = new JPanel();
        } // end initializeComponents

        /**
         * The method layoutComponents formats the UI for the application
         * Creates Padding, Anchors components, and handles spaces between components and extra space
         */
        private void layoutComponents() {
            contentPane.setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();

            gbc.insets = new Insets(5, 5, 5, 5);

            // Row 0: Top Padding + Side Padding
            gbc.gridx = 0; gbc.gridy = 0;
            gbc.weighty = 0.1;
            gbc.weightx = 0.1;
            contentPane.add(Box.createVerticalStrut(20), gbc);
            contentPane.add(Box.createHorizontalStrut(20), gbc);


            // Row 1: First Value Input
            gbc.gridx = 1; gbc.gridy = 1;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 0.0;
            gbc.fill = GridBagConstraints.NONE;
            contentPane.add(firstValueText, gbc);

            // Input Field (Anchor: WEST)
            gbc.gridx = 3; gbc.gridy = 1;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.weightx = 1.0;
            contentPane.add(inputNumOne, gbc);

            // Row 2: Second Value Input

            // Label (Anchor: EAST)
            gbc.gridx = 1; gbc.gridy = 2;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 0.0;
            contentPane.add(secondValueText, gbc);

            // Input Field (Anchor: WEST)
            gbc.gridx = 3; gbc.gridy = 2;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.weightx = 1.0;
            contentPane.add(inputNumTwo, gbc);

            // Row 3: Sum Output

            // Sum Label (Anchor: EAST)
            gbc.gridx = 1; gbc.gridy = 3;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 0.0;
            contentPane.add(sumText, gbc);

            // Calculated Sum Value (Anchor: WEST)
            gbc.gridx = 3; gbc.gridy = 3;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.weightx = 1.0;
            contentPane.add(CalculatedSum, gbc);

            // Row 4: Calculate Button

            // Button (Anchor: WEST)
            gbc.gridx = 3; gbc.gridy = 4;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.weightx = 1.0;
            contentPane.add(calculateButton, gbc);

            // Row 5: Bottom Spacer + Side Padding
            gbc.gridx = 0; gbc.gridy = 5;
            gbc.weighty = 1.0;
            contentPane.add(Box.createVerticalGlue(), gbc);

            gbc.gridx = 4; gbc.gridy = 0;
            gbc.weightx = 1.0;
            contentPane.add(Box.createHorizontalStrut(10), gbc);

        } // end layoutComponents()

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {
                JFrame frame = new JFrame("Calculator");
                SumCalc ui = new SumCalc();

                frame.setContentPane(ui.getContentPane());
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                frame.pack();
                frame.setVisible(true);
            });
        } // end main()
    } // end SumCalc

    /**
     * Generic class for the sum calculation for the SumCalc class
     * @param <T>
     * @param <U>
     */
    class GenNum<T extends Number, U extends Number> extends JPanel {
        private final T valueOne;
        private final U valueTwo;

        public GenNum(T one, U two) {
            this.valueOne = one;
            this.valueTwo = two;
        }
        /*
         * Adds the values by converting them to double and returning as a double
         */
        public double addValues() {
            return valueOne.doubleValue() + valueTwo.doubleValue();
        } // end addValues()
    } // end GenNum