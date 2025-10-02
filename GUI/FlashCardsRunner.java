import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;
public class FlashCardsRunner {
    public static JPanel jp = new JPanel();
    JFrame jf = new JFrame("Flash cards.");
    JTextField textField;
    JButton jButton;

    public static void main(String[] args) {
        FlashCardsRunner fcr = new FlashCardsRunner();
        fcr.go();
    }

    private  void go() {

        setupPanel();
        setupFrame();

    }

    private void setupFrame() {
        bindEscape(jf);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setSize(400,200);
        jf.getContentPane().add(BorderLayout.CENTER, jp);
        jf.setVisible(true);
    }

    private void bindEscape(JFrame jf) {
        // Bind Escape key
        JRootPane rootPane = jf.getRootPane();
        rootPane.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("ESCAPE"), "closeWindow");
        rootPane.getActionMap().put("closeWindow", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jf.dispose();  // close window
            }
        });
    }

    public  void setupPanel() {
        jp.setVisible(true);
        textField = new JTextField(20);
        jButton = new JButton("Add flashcard");
        jButton.addActionListener(e->sendMessage());
        JLabel jLabelFinnish = new JLabel("Ostaa");
        JLabel jLabelEnglish = new JLabel("Buy");
        jp.add(jLabelEnglish);
        jp.add(jLabelFinnish);
        jp.add(textField);
        jp.add(jButton);
    }
    public void sendMessage(){
        System.out.println("Sosal?");
    }

}
