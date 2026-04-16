package nezet;

import javax.swing.*;
import java.awt.*;

public class Komponensek extends JFrame {

    private JButton btnFelvesz, btnMozgat;
    private JTextField txtSzoveg;
    private JComboBox<String> cmbElemek;
    private JList<String> lstElemek;
    private DefaultListModel<String> dlm;


    public Komponensek()  {
        setTitle("Komponensek");
        setSize(400,240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        /* komponensek létrehozása: */
        ini();
        /* CSAK a komponensek létrehozása után: */
//        add(cmbElemek, BorderLayout.NORTH);
//        add(btnFelvesz, BorderLayout.EAST);
//        add(btnMozgat, BorderLayout.WEST);
//        add(txtSzoveg, BorderLayout.CENTER);
        JPanel pnlFent = new JPanel(new FlowLayout());
        pnlFent.add(new JLabel("új elem: "));
        pnlFent.add(txtSzoveg);
        pnlFent.add(btnFelvesz);
        add(pnlFent, BorderLayout.NORTH);

        JPanel pnlBal = new JPanel(new FlowLayout());
        pnlBal.add(cmbElemek);
        cmbElemek.setSelectedIndex(-1);
        add(pnlBal, BorderLayout.WEST);
        add(btnMozgat, BorderLayout.EAST);
        add(new JScrollPane(lstElemek), BorderLayout.CENTER);

        btnFelvesz.addActionListener(e -> onFelvesz());
        btnMozgat.addActionListener(e -> onMozgat());
    }



    private void ini() {
        btnFelvesz = new JButton("Felvesz");
        btnMozgat = new JButton("Mozgat");
        txtSzoveg = new JTextField(15);
        cmbElemek = new JComboBox<>(new String[]{"elem 1", "elem 2", "elem 3"});

        dlm = new DefaultListModel<>();
        lstElemek = new JList<>(dlm);
    }

    private void onFelvesz(){
        String s = txtSzoveg.getText();
        if(!s.isEmpty()){
            cmbElemek.addItem(s);
            txtSzoveg.setText("");
        }else{
            JOptionPane.showMessageDialog(this, "üres a szövegmező!");
        }
    }

    private void onMozgat() {
        String s = (String)cmbElemek.getSelectedItem();
        if(cmbElemek.getSelectedIndex()> -1){
            dlm.addElement(s);
            cmbElemek.removeItem(s);
        }else{
            JOptionPane.showMessageDialog(this, "nincs kiválasztva elem!");
        }
    }
}
