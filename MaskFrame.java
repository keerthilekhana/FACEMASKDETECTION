import javax.swing.*;
import java.awt.event.*;

public class MaskFrame extends JFrame
        implements ActionListener {

    JLabel titleLabel;
    JLabel resultLabel;

    JCheckBox maskCheckBox;

    JButton detectButton;

    public MaskFrame() {

        setTitle("Face Mask Detection System");
        setSize(450, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        titleLabel = new JLabel("FACE MASK DETECTION");
        titleLabel.setBounds(140, 30, 200, 30);
        add(titleLabel);

        maskCheckBox =
                new JCheckBox("Person Wearing Mask");

        maskCheckBox.setBounds(130, 90, 200, 30);
        add(maskCheckBox);

        detectButton =
                new JButton("Detect");

        detectButton.setBounds(160, 140, 100, 35);
        detectButton.addActionListener(this);
        add(detectButton);

        resultLabel = new JLabel("");

        resultLabel.setBounds(130, 200, 250, 30);
        add(resultLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        boolean wearingMask =
                maskCheckBox.isSelected();

        String result =
                MaskDetector.detectMask(wearingMask);

        resultLabel.setText(result);
    }

    public static void main(String[] args) {

        new MaskFrame();
    }
}