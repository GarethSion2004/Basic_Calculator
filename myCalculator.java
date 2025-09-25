import java.awt.*;
import java.awt.event.*;

class MyCalculator extends WindowAdapter implements ActionListener {
  Frame f;
  Label l1;
  Button b1, b2, b3, b4, b5, b6, b7, b8, b9, b0;
  Button bAdd, bSub, bMult, bDiv, bMod, bCalc, bClr, bPts, bNeg, bBack;
  double xd;
  double num1, num2, check;

  MyCalculator() {
    f = new Frame("My Calculator");
    l1 = new Label();
    l1.setBackground(Color.LIGHT_GRAY);
    l1.setBounds(50, 50, 260, 50);

    b1 = new Button("1");
    b1.setBounds(50, 340, 50, 50);
    b2 = new Button("2");
    b2.setBounds(120, 340, 50, 50);
    b3 = new Button("3");
    b3.setBounds(190, 340, 50, 50);
    b4 = new Button("4");
    b4.setBounds(50, 270, 50, 50);
    b5 = new Button("5");
    b5.setBounds(120, 270, 50, 50);
    b6 = new Button("6");
    b6.setBounds(190, 270, 50, 50);
    b7 = new Button("7");
    b7.setBounds(50, 200, 50, 50);
    b8 = new Button("8");
    b8.setBounds(120, 200, 50, 50);
    b9 = new Button("9");
    b9.setBounds(190, 200, 50, 50);
    b0 = new Button("0");
    b0.setBounds(120, 410, 50, 50);
    bNeg = new Button("+/-");
    bNeg.setBounds(50, 410, 50, 50);
    bPts = new Button(".");
    bPts.setBounds(190, 410, 50, 50);
    bBack = new Button("back");
    bBack.setBounds(120, 130, 50, 50);

    bAdd = new Button("+");
    bAdd.setBounds(260, 340, 50, 50);
    bSub = new Button("-");
    bSub.setBounds(260, 270, 50, 50);
    bMult = new Button("*");
    bMult.setBounds(260, 200, 50, 50);
    bDiv = new Button("/");
    bDiv.setBounds(260, 130, 50, 50);
    bMod = new Button("%");
    bMod.setBounds(190, 130, 50, 50);
    bCalc = new Button("=");
    bCalc
        .setBounds(245, 410, 65, 50);
    bClr = new Button("CE");
    bClr.setBounds(50, 130, 65, 50);

    b1.addActionListener(this);
    b2.addActionListener(this);
    b3.addActionListener(this);
    b4.addActionListener(this);
    b5.addActionListener(this);
    b6.addActionListener(this);
    b7.addActionListener(this);
    b8.addActionListener(this);
    b9.addActionListener(this);
    b0.addActionListener(this);

    bPts.addActionListener(this);
    bNeg.addActionListener(this);
    bBack.addActionListener(this);

    bAdd.addActionListener(this);
    bSub.addActionListener(this);
    bMult.addActionListener(this);
    bDiv.addActionListener(this);
    bMod.addActionListener(this);
    bCalc.addActionListener(this);
    bClr.addActionListener(this);

    f.addWindowListener(this);
    // ADDING TO fRAME
    f.add(l1);
    f.add(b1);
    f.add(b2);
    f.add(b3);
    f.add(b4);
    f.add(b5);
    f.add(b6);
    f.add(b7);
    f.add(b8);
    f.add(b9);
    f.add(b0);

    f.add(bAdd);
    f.add(bSub);
    f.add(bMod);
    f.add(bMult);
    f.add(bDiv);
    f.add(bMod);
    f.add(bCalc);

    f.add(bClr);
    f.add(bPts);
    f.add(bNeg);
    f.add(bBack);

    f.setSize(360, 500);
    f.setLayout(null);
    f.setVisible(true);
  }

  public void actionPerformed(ActionEvent e) {
    String z, zt;
  }

  public static void main(String[] args) {
    new MyCalculator();
  }

}
