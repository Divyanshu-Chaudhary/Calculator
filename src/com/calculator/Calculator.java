package com.calculator;


import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Calculator implements ActionListener{
	
	
	double num1 = 0, num2 = 0, result = 0;
	int calculation;
	
	
	JFrame jf = new JFrame("Calculator");
	JLabel label = new JLabel();
	JTextField tf = new JTextField();
	JRadioButton onRadioButton = new JRadioButton("on");
	JRadioButton offRadioButton = new JRadioButton("off");
	JButton buttonZero = new JButton("0");
	JButton buttonOne = new JButton("1");
	JButton buttonTwo = new JButton("2");
	JButton buttonThree = new JButton("3");
	JButton buttonFour = new JButton("4");
	JButton buttonFive = new JButton("5");
	JButton buttonSix = new JButton("6");
	JButton buttonSeven = new JButton("7");
	JButton buttonEight = new JButton("8");
	JButton buttonNine = new JButton("9");
	JButton buttonDot = new JButton(".");
	JButton buttonClear = new JButton("C");
	JButton buttonDelete = new JButton("DEL");
	JButton buttonEqual = new JButton("=");
	JButton buttonMul = new JButton("X");
	JButton buttonDiv = new JButton("/");
	JButton buttonAdd = new JButton("+");
	JButton buttonSub = new JButton("-");
	JButton buttonSquare = new JButton("x\u00B2");
	JButton buttonReciprocal = new JButton("1/x");
	JButton buttonSqrt = new JButton("\u221A"); 
	
	
	Calculator(){
		
		prepareGUI();
		addComponents();
		addActionEvent();
		
	}
	
	public void prepareGUI() {
		jf.setSize(305, 510);
		jf.getContentPane().setLayout(null);
		jf.getContentPane().setBackground(Color.black);
		jf.setLocationRelativeTo(null);
		jf.setVisible(true);
		jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // as it still runs in the background
	}
	
	public void addComponents() {
		
		label.setBounds(250, 0, 50, 50);
		label.setForeground(Color.white);
		jf.add(label);
		
		Font f = new Font("Arial", Font.BOLD,20);
		
		tf.setBounds(10, 40, 270, 40);
		tf.setFont(new Font("Arial", Font.BOLD, 20));
		tf.setEditable(false);
		tf.setHorizontalAlignment(SwingConstants.RIGHT);
		jf.add(tf);
		
		onRadioButton.setBounds(10, 95, 60, 40);
		onRadioButton.setSelected(true);
		onRadioButton.setFont(new Font("Arial", Font.BOLD, 14));
		onRadioButton.setBackground(Color.black);
		onRadioButton.setForeground(Color.white);
		onRadioButton.setFocusable(false);
		jf.add(onRadioButton);
		
		offRadioButton.setBounds(10, 120, 60, 40);
		offRadioButton.setSelected(false);
		offRadioButton.setFont(new Font("Arial", Font.BOLD, 14));
		offRadioButton.setBackground(Color.black);
		offRadioButton.setForeground(Color.white);
		offRadioButton.setFocusable(false);
		jf.add(offRadioButton);
		
		ButtonGroup  buttonGrp = new ButtonGroup();
		buttonGrp.add(onRadioButton);
		buttonGrp.add(offRadioButton);
		
		buttonSeven.setBounds(10, 230, 60, 40);
		buttonSeven.setFont(f);
		buttonSeven.setFocusable(false);
		jf.add(buttonSeven);
		
		buttonEight.setBounds(80, 230, 60, 40);
		buttonEight.setFont(f);
		buttonEight.setFocusable(false);
		jf.add(buttonEight);
		
		buttonNine.setBounds(150, 230, 60, 40);
		buttonNine.setFont(f);
		buttonNine.setFocusable(false);
		jf.add(buttonNine);
		
		buttonFour.setBounds(10, 290, 60, 40);
		buttonFour.setFont(f);
		buttonFour.setFocusable(false);
		jf.add(buttonFour);
		
		buttonFive.setBounds(80, 290, 60, 40);
		buttonFive.setFont(f);
		buttonFive.setFocusable(false);
		jf.add(buttonFive);
		
		buttonSix.setBounds(150, 290, 60, 40);
		buttonSix.setFont(f);
		buttonSix.setFocusable(false);
		jf.add(buttonSix);
		
		buttonOne.setBounds(10, 350, 60, 40);
		buttonOne.setFont(f);
		buttonOne.setFocusable(false);
		jf.add(buttonOne);
		
		buttonTwo.setBounds(80, 350, 60, 40);
		buttonTwo.setFont(f);
		buttonTwo.setFocusable(false);
		jf.add(buttonTwo);
		
		buttonThree.setBounds(150, 350, 60, 40);
		buttonThree.setFont(f);
		buttonThree.setFocusable(false);
		jf.add(buttonThree);
		
		buttonDot.setBounds(150, 410, 60, 40);
		buttonDot.setFont(f);
		buttonDot.setFocusable(false);
		jf.add(buttonDot);
		
		buttonZero.setBounds(10, 410, 130, 40);
		buttonZero.setFont(f);
		buttonZero.setFocusable(false);
		jf.add(buttonZero);
		
		buttonEqual.setBounds(220, 350, 60, 100);
		buttonEqual.setFont(f);
		buttonEqual.setBackground(new Color(239, 188, 2));
		buttonEqual.setFocusable(false);
		jf.add(buttonEqual);
		
		buttonDiv.setBounds(220, 110, 60, 40);
		buttonDiv.setFont(f);
		buttonDiv.setBackground(new Color(239, 188, 2));
		buttonDiv.setFocusable(false);
		jf.add(buttonDiv);
		
		buttonSqrt.setBounds(10, 170, 60, 40);
		buttonSqrt.setFont(f);
		buttonSqrt.setBackground(new Color(239, 188, 2));
		buttonSqrt.setFocusable(false);
		jf.add(buttonSqrt);
		
		buttonMul.setBounds(220, 230, 60, 40);
		buttonMul.setFont(f);
		buttonMul.setBackground(new Color(239, 188, 2));
		buttonMul.setFocusable(false);
		jf.add(buttonMul);
		
		buttonSub.setBounds(220, 170, 60, 40);
		buttonSub.setFont(f);
		buttonSub.setBackground(new Color(239, 188, 2));
		buttonSub.setFocusable(false);
		jf.add(buttonSub);
		
		buttonAdd.setBounds(220, 290, 60, 40);
		buttonAdd.setFont(f);
		buttonAdd.setBackground(new Color(239, 188, 2));
		buttonAdd.setFocusable(false);
		jf.add(buttonAdd);
		
		buttonSquare.setBounds(80, 170, 60, 40);
		buttonSquare.setFont(f);
		buttonSquare.setBackground(new Color(239, 188, 2));
		buttonSquare.setFocusable(false);
		jf.add(buttonSquare);
		
		buttonReciprocal.setBounds(150, 170, 60, 40);
		buttonReciprocal.setFont(new Font("Arial", Font.BOLD, 12));
		buttonReciprocal.setBackground(new Color(239, 188, 2));
		buttonReciprocal.setFocusable(false);
		jf.add(buttonReciprocal);
		
		buttonDelete.setBounds(150, 110, 60, 40);
		buttonDelete.setFont(new Font("Arial", Font.BOLD, 12));
		buttonDelete.setBackground(Color.red);
		buttonDelete.setForeground(Color.white);
		buttonDelete.setFocusable(false);
		jf.add(buttonDelete);
		
		buttonClear.setBounds(80, 110, 60, 40);
		buttonClear.setFont(new Font("Arial", Font.BOLD, 12));
		buttonClear.setBackground(Color.red);
		buttonClear.setForeground(Color.white);
		buttonClear.setFocusable(false);
		jf.add(buttonClear);
		
	}
	
	public void addActionEvent() {
		
		onRadioButton.addActionListener(this);
		offRadioButton.addActionListener(this);
		buttonClear.addActionListener(this);
		buttonDelete.addActionListener(this);
		buttonDot.addActionListener(this);
		buttonEqual.addActionListener(this);
		buttonDiv.addActionListener(this);
		buttonMul.addActionListener(this);
		buttonSub.addActionListener(this);
		buttonAdd.addActionListener(this);
		buttonReciprocal.addActionListener(this);
		buttonSquare.addActionListener(this);
		buttonSqrt.addActionListener(this);
		buttonZero.addActionListener(this);
		buttonOne.addActionListener(this);
		buttonTwo.addActionListener(this);
		buttonThree.addActionListener(this);
		buttonFour.addActionListener(this);
		buttonFive.addActionListener(this);
		buttonSix.addActionListener(this);
		buttonSeven.addActionListener(this);
		buttonEight.addActionListener(this);
		buttonNine.addActionListener(this);
		
	}
	
	public static void main(String [] args) {
		
		new Calculator();
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		Object source = e.getSource();
		if(source == onRadioButton) {	
			enable();	
		}else if(source == offRadioButton) {
			disable();
		}else if(source == buttonClear) {
			label.setText("");
			tf.setText("");
		}else if(source == buttonDelete) {
			int l = tf.getText().length();
			int number = l-1;
			if(l>0) {
				StringBuilder back = new StringBuilder(tf.getText());
				back.deleteCharAt(number);
				tf.setText(back.toString());
			}if(tf.getText().endsWith("")) {
				label.setText("");
			}
		}else if(source == buttonZero) {
			if(tf.getText().equals("0")) {
				return;
			}else {
				tf.setText(tf.getText()+ "0");
			}
		}else if(source == buttonOne) {
			tf.setText(tf.getText()+ "1");
		}else if(source == buttonTwo) {
			tf.setText(tf.getText()+ "2");
		}else if(source == buttonThree) {
			tf.setText(tf.getText()+ "3");
		}else if(source == buttonFour) {
			tf.setText(tf.getText()+ "4");
		}else if(source == buttonFive) {
			tf.setText(tf.getText()+ "5");
		}else if(source == buttonSix) {
			tf.setText(tf.getText()+ "6");
		}else if(source == buttonSeven) {
			tf.setText(tf.getText()+ "7");
		}else if(source == buttonEight) {
			tf.setText(tf.getText()+ "8");
		}else if(source == buttonNine) {
			tf.setText(tf.getText()+ "9");
		}else if(source == buttonDot) {
			if(tf.getText().contains(".")) {
				return;
			}else {
				tf.setText(tf.getText()+ ".");
			}
		}else if(source == buttonAdd) {
			String str = tf.getText();
			num1 = Double.parseDouble(tf.getText());
			calculation=1;
			tf.setText("");
			label.setText(str + "+"); 
		}
		else if(source == buttonSub) {
			String str = tf.getText();
			num1 = Double.parseDouble(tf.getText());
			calculation=2;
			tf.setText("");
			label.setText(str + "-"); 
		}
		else if(source == buttonMul) {
			String str = tf.getText();
			num1 = Double.parseDouble(tf.getText());
			calculation=3;
			tf.setText("");
			label.setText(str + "X"); 
		}
		else if(source == buttonDiv) {
			String str = tf.getText();
			num1 = Double.parseDouble(tf.getText());
			calculation=4;
			tf.setText("");
			label.setText(str + "/"); 
		}else if(source == buttonSquare) {
			num1 = Double.parseDouble(tf.getText());
			double sq = Math.pow(num1, 2);
			String st = Double.toString(sq);
			if(st.endsWith(".0")) {
				tf.setText(st.replace(".0", ""));
			}else {
				tf.setText(st);
			}
		}
		else if(source == buttonSqrt) {
			num1 = Double.parseDouble(tf.getText());
			double sqrt = Math.sqrt(num1);
			tf.setText(Double.toString(sqrt));
		}else if(source == buttonReciprocal) {
			num1 = Double.parseDouble(tf.getText());
			double rp = 1/num1;
			String st = Double.toString(rp);
			if(st.endsWith(".0")) {
				tf.setText(st.replace(".0", ""));
			}else {
				tf.setText(st);
			}
		}else if(source == buttonEqual) {
			num2 = Double.parseDouble(tf.getText());
			switch(calculation) {
			case 1:
				result = num1 + num2;
				break;
			case 2:
				result = num1 - num2;
				break;
			case 3:
				result = num1*num2;
				break;
			case 4 :
				result = num1/num2;
				break;
			}if(Double.toString(result).endsWith(".0")) {
				tf.setText(Double.toString(result).replace(".0", ""));
			}else {
				tf.setText(Double.toString(result));
			}
			label.setText("");
			num1 = result;
		}
		
	}
	
	public void enable() {
		
		onRadioButton.setEnabled(false);
		offRadioButton.setEnabled(true);
		tf.setEnabled(true);
		label.setEnabled(true);
		buttonClear.setEnabled(true);
		buttonDelete.setEnabled(true);
		buttonDot.setEnabled(true);
		buttonEqual.setEnabled(true);
		buttonDiv.setEnabled(true);
		buttonMul.setEnabled(true);
		buttonSub.setEnabled(true);
		buttonAdd.setEnabled(true);
		buttonSquare.setEnabled(true);
		buttonSqrt.setEnabled(true);
		buttonReciprocal.setEnabled(true);
		buttonZero.setEnabled(true);
		buttonOne.setEnabled(true);
		buttonTwo.setEnabled(true);
		buttonThree.setEnabled(true);
		buttonFour.setEnabled(true);
		buttonFive.setEnabled(true);
		buttonSix.setEnabled(true);
		buttonSeven.setEnabled(true);
		buttonEight.setEnabled(true);
		buttonNine.setEnabled(true);

	}
	
public void disable() {
		
		onRadioButton.setEnabled(true);
		offRadioButton.setEnabled(false);
		tf.setEnabled(false);
		label.setEnabled(false);
		label.setText("");
		tf.setText("");
		buttonClear.setEnabled(false);
		buttonDelete.setEnabled(false);
		buttonDot.setEnabled(false);
		buttonEqual.setEnabled(false);
		buttonDiv.setEnabled(false);
		buttonMul.setEnabled(false);
		buttonSub.setEnabled(false);
		buttonAdd.setEnabled(false);
		buttonSquare.setEnabled(false);
		buttonSqrt.setEnabled(false);
		buttonReciprocal.setEnabled(false);
		buttonZero.setEnabled(false);
		buttonOne.setEnabled(false);
		buttonTwo.setEnabled(false);
		buttonThree.setEnabled(false);
		buttonFour.setEnabled(false);
		buttonFive.setEnabled(false);
		buttonSix.setEnabled(false);
		buttonSeven.setEnabled(false);
		buttonEight.setEnabled(false);
		buttonNine.setEnabled(false);

	}

}
