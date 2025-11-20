    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;

    /**
     * Loan calculator program
     * Takes input for Interest Rate, Years of a loan, and loan amount
     * Calculates Monthly and Total Payment
     */
    public class LoanCalc extends JFrame {
        private JPanel contentPane;

        private JTextField annualInterestRate;
        private JTextField numberYears;
        private JTextField loanAmount;
        private JLabel monthlyPayment;
        private JLabel totalPayment;
        private JButton button;

        private JLabel annualInterestRateLabel;
        private JLabel numberYearsLabel;
        private JLabel loanAmountLabel;
        private JLabel monthlyPaymentLabel;
        private JLabel totalPaymentLabel;

        /**
         * Base class constructor
         */
        public LoanCalc() {
            initializeComponents();
            layoutComponents();
        }

        /**
         * @return the root panel for the GUI
         */
        public JPanel getContentPane() {
            return contentPane;
        } // end getContentPane()

        /**
         * Initializes the components of the GUI
         * Utilizes the generic class GenNum to utilize the calculation methods for
         * monthly and total payments: .getMonthlyPayment & .getTotalPayment
         */
        private void initializeComponents() {
            annualInterestRateLabel = new JLabel("Annual Interest Rate:");
            numberYearsLabel = new JLabel("Number of Years:");
            loanAmountLabel = new JLabel("Loan Amount:");
            monthlyPaymentLabel = new JLabel("Monthly Payment:");
            totalPaymentLabel = new JLabel("Total Payment:");
            monthlyPayment = new JLabel("");
            totalPayment = new JLabel("");
            button = new JButton("Calculate");

            annualInterestRate = new JTextField();
            annualInterestRate.setColumns(15);
            annualInterestRate.setHorizontalAlignment(JTextField.RIGHT);

            numberYears = new JTextField();
            numberYears.setColumns(15);
            numberYears.setHorizontalAlignment(JTextField.RIGHT);

            loanAmount = new JTextField();
            loanAmount.setColumns(15);
            loanAmount.setHorizontalAlignment(JTextField.RIGHT);

            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e){
                    double annualInterestRateValue = Double.parseDouble(annualInterestRate.getText().replace("%", ""));
                    double numberYearsValue = Double.parseDouble(numberYears.getText());
                    double loanAmountValue = Double.parseDouble(loanAmount.getText());

                    GenNum<Double,Double, Double> gen = new GenNum<>(annualInterestRateValue, numberYearsValue, loanAmountValue);

                    monthlyPayment.setText(String.format("$%.2f", gen.getMonthlyPayment()));
                    totalPayment.setText(String.format("$%.2f", gen.getTotalPayment()));
                }

            });

            contentPane = new JPanel();
        } // end initializeComponents()

        /**
         * This method organizes the layout of the GUI
         * Uses GridBagLayout for spacing, orientation and anchors
         */
        private void layoutComponents() {
            contentPane.setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();

            gbc.insets = new Insets(2, 10, 2, 10);


            //  Row 0
            gbc.gridx = 0; gbc.gridy = 0;
            gbc.weightx = 0.1;
            gbc.weighty = 0.1;
            contentPane.add(Box.createVerticalStrut(5), gbc);

            // Row 1
            gbc.gridx = 1; gbc.gridy = 1;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 0.0;
            gbc.fill = GridBagConstraints.NONE;
            contentPane.add(annualInterestRateLabel, gbc);

            gbc.gridx = 3; gbc.gridy = 1;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.weightx = 1.0;
            contentPane.add(annualInterestRate, gbc);

            // Row 2
            gbc.gridx = 1; gbc.gridy = 2;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 0.0;
            contentPane.add(numberYearsLabel, gbc);

            gbc.gridx = 3; gbc.gridy = 2;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.weightx = 1.0;
            contentPane.add(numberYears, gbc);

            // Row 3
            gbc.gridx = 1; gbc.gridy = 3;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 0.0;
            contentPane.add(loanAmountLabel, gbc);

            gbc.gridx = 3; gbc.gridy = 3;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.weightx = 1.0;
            contentPane.add(loanAmount, gbc);

            // Row 4
            gbc.gridx = 1; gbc.gridy = 4;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 0.0;
            contentPane.add(monthlyPaymentLabel, gbc);

            gbc.gridx = 3; gbc.gridy = 4;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 1.0;
            contentPane.add(monthlyPayment, gbc);

            // Row 5

            gbc.gridx = 1; gbc.gridy = 5;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 0.0;
            contentPane.add(totalPaymentLabel, gbc);

            gbc.gridx = 3; gbc.gridy = 5;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 1.0;
            contentPane.add(totalPayment, gbc);

            // Row 6
            gbc.gridx = 3; gbc.gridy = 6;
            gbc.anchor = GridBagConstraints.EAST;
            gbc.weightx = 1.0;
            contentPane.add(button, gbc);

            // Row 7
            gbc.gridx = 0; gbc.gridy = 7;
            gbc.weighty = 1.0;
            contentPane.add(Box.createVerticalStrut(5), gbc);

        } // end layoutComponents()

        /**
         * main method to launch the GUI
         * Look and Feel set to System to have the design change on what OS is running the
         * application
         */
        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {
                try{
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
                JFrame frame = new JFrame("Loan Calculator");
                LoanCalc ui = new LoanCalc();

                frame.setContentPane(ui.getContentPane());
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                frame.pack();
                frame.setVisible(true);
            });
        } // end main()

        /**
         * Generics class that extends Number to perform the calculations for monthly and total payment
         * Currently set to have Double be the focus for the program, but can be changed for more precise or more
         * of an approximation of the values returned
         * @param <T> to hold the value for Interest Rate
         * @param <U> to hold the value of the amount of years of a loan
         * @param <X> to hold the value of the amount of the loan
         */
        protected class GenNum<T extends Number, U extends Number, X extends Number> extends JPanel {
            private final T interestRate;
            private final U monthLength;
            private final X loanAmount;

            GenNum(T interestRate, U yearLength, X loanAmount) {
                this.interestRate = interestRate;
                this.monthLength = yearLength;
                this.loanAmount = loanAmount;
            }

            // Calculates the payments(monthly)
            public double getMonthlyPayment() {
                double i = (interestRate.doubleValue() / 100) / 12;
                double n = monthLength.doubleValue() * 12;
                double A = loanAmount.doubleValue();

                return (i * A) / (1-(Math.pow((1+i), -n)));
            } // end getMonthlyPayment
            // Calculates the payment(total)
            public double getTotalPayment() {
                return (monthLength.doubleValue() * 12) * getMonthlyPayment();
            } //end getTotalPayment()
        } // end class GenNum
    } // end class LoanCalc
