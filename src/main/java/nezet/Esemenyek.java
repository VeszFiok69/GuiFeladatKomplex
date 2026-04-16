package nezet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Esemenyek extends JFrame {

    private JLabel lbl;
    private JTextField txt;
    private JButton btn;

    public Esemenyek() {
        formBeallitasok();
        komponensekBeallitasa();
    }

    private void formBeallitasok() {
        setTitle("események");
        setSize(400,240);

        //kilépés X-re:
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                super.windowClosing(e);
                kilepes();
            }
        });

        setLocationRelativeTo(null);

        // több komponenshez, de amúgy is legyen:
        //setLayout(new FlowLayout()); //egymás mellé
        setLayout(new GridLayout(1,0,5,5)); //rácsra 1 sorba
        setLayout(new GridLayout(0,1,5,5)); //rácsra 1 oszlopba
    }

    private void komponensekBeallitasa() {
        lbl = new JLabel("írj ide valamit: ");
        add(lbl);

        txt = new JTextField(15);
        add(txt);

        btn = new JButton("klikk");
        add(btn);
        btn.addActionListener(e -> onKlikk());
    }

    private void onKlikk() {
        String s = txt.getText();
        JOptionPane.showMessageDialog(this, "beírt szöveg: " + s);
    }

    private void kilepes() {
        String m = "Biztos kilépsz?";
        String c = "KILÉPÉS";
        int t = JOptionPane.YES_NO_OPTION;
        int v = JOptionPane.showConfirmDialog(Esemenyek.this,m,c,t);
        if(v == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }


}
