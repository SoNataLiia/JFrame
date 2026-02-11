package Venta;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridBagLayout;
import javax.swing.JTextField;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.RenderingHints;

import net.miginfocom.swing.MigLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JTextPane;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.SystemColor;
import javax.swing.border.EtchedBorder;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import java.awt.Color;
import javax.swing.border.MatteBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.TitledBorder;
import javax.swing.JMenu;
import javax.swing.JLabel;
import com.jgoodies.forms.factories.DefaultComponentFactory;
import java.awt.Toolkit;
import javax.swing.ImageIcon;
import org.eclipse.wb.swing.FocusTraversalOnArray;
import java.awt.Component;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.UIManager;

public class Venta extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	/**
	 * @wbp.nonvisual location=537,-1
	 */
	private final JLabel label = DefaultComponentFactory.getInstance().createLabel("New JGoodies label");
	
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Venta frame = new Venta();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Venta() {
		setBackground(SystemColor.controlShadow);
		setForeground(SystemColor.controlShadow);
		setBounds(100, 100, 620, 320);
		contentPane = new JPanel();
		contentPane.setForeground(SystemColor.controlShadow);
		contentPane.setBackground(new Color(188, 189, 197));
		contentPane.setBorder(new MatteBorder(5, 5, 5, 5, (Color) new Color(255, 255, 255)));
		
		setContentPane(contentPane);
		
		
		textField = new JTextField();
		textField.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		textField.setColumns(10);
		
		

		JButton btnNewButton = new MetalButton("Buscar");
		btnNewButton.setContentAreaFilled(true); // no hechar en fondo
		btnNewButton.setOpaque(false);            // clic
		btnNewButton.setFocusPainted(true);      
		btnNewButton.setBorderPainted(true);      // borde

		btnNewButton.setBorder(new RoundedBorder(15));
		btnNewButton.setBackground(new Color(219, 221, 227));
		btnNewButton.setToolTipText("");
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		
		JTextPane txtpnCliente = new JTextPane();
		txtpnCliente.setBackground(new Color(188, 189, 197));
		txtpnCliente.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtpnCliente.setText("Cliente:");
		
		JTextPane txtpnVentas = new JTextPane();
		txtpnVentas.setBackground(new Color(188, 189, 197));
		txtpnVentas.setFont(new Font("Tahoma", Font.BOLD, 32));
		txtpnVentas.setText("Ventas");
		GroupLayout gl_contentPane = new GroupLayout(contentPane);
		gl_contentPane.setHorizontalGroup(
			gl_contentPane.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(84)
							.addComponent(txtpnCliente, GroupLayout.PREFERRED_SIZE, 64, GroupLayout.PREFERRED_SIZE)
							.addGap(18)
							.addComponent(textField, GroupLayout.PREFERRED_SIZE, 228, GroupLayout.PREFERRED_SIZE)
							.addGap(6)
							.addComponent(btnNewButton, GroupLayout.PREFERRED_SIZE, 106, GroupLayout.PREFERRED_SIZE))
						.addGroup(gl_contentPane.createSequentialGroup()
							.addGap(235)
							.addComponent(txtpnVentas, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
					.addContainerGap(103, Short.MAX_VALUE))
		);
		gl_contentPane.setVerticalGroup(
			gl_contentPane.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_contentPane.createSequentialGroup()
					.addGap(92)
					.addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING)
						.addComponent(txtpnCliente, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
						.addGroup(gl_contentPane.createSequentialGroup()
							.addComponent(txtpnVentas, GroupLayout.PREFERRED_SIZE, 52, GroupLayout.PREFERRED_SIZE)
							.addGap(36)
							.addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
								.addComponent(btnNewButton, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
								.addComponent(textField, Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE))))
					.addGap(151))
		);
		contentPane.setLayout(gl_contentPane);
		setFocusTraversalPolicy(new FocusTraversalOnArray(new Component[]{contentPane, textField, btnNewButton, txtpnCliente, txtpnVentas, label}));
	}
	class RoundedBorder implements Border {
	    private int radius;

	    RoundedBorder(int radius) {
	        this.radius = radius;
	    }

	    public Insets getBorderInsets(Component c) {
	    	return new Insets(2, 2, 2, 2);
	    }

	    public boolean isBorderOpaque() {
	        return false;
	    }

	    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
	    	 Graphics2D g2 = (Graphics2D) g;
	         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	         g2.setColor(new Color(143, 145, 150));
	         g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
	    }
	    
	}
	class MetalButton extends JButton {
	    private int radius = 15;

	    public MetalButton(String text) {
	        super(text);
	        setFont(new Font("Tahoma", Font.PLAIN, 18));
	        setFocusPainted(false);
	        setContentAreaFilled(false);
	        setOpaque(false);
	        setBorder(new LineBorder(new Color(143, 145, 150), 1, true)); // серый бордер
	        setForeground(new Color(40, 40, 40)); // тёмно-серый текст
	    }

	    @Override
	    protected void paintComponent(Graphics g) {
	        Graphics2D g2 = (Graphics2D) g.create();
	        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

	        int w = getWidth();
	        int h = getHeight();

	        //metalico
	        GradientPaint gradient = new GradientPaint(
	            0, 0, new Color(245, 246, 250),   // ariba clarito
	            0, h, new Color(210, 212, 217)    // bajo un poco oscuro
	        );
	        g2.setPaint(gradient);
	        g2.fillRoundRect(0, 0, w - 1, h - 1, radius, radius);

	       // dentro brillar
	        GradientPaint highlight = new GradientPaint(
	            0, 0, new Color(255, 255, 255, 180),
	            0, h / 2, new Color(255, 255, 255, 0)
	        );
	        g2.setPaint(highlight);
	        g2.fillRoundRect(1, 1, w - 3, h / 2, radius - 2, radius - 2);

	        // sombra
	        g2.setColor(new Color(120, 120, 120, 60));
	        g2.drawLine(2, h - 2, w - 3, h - 2);

	        //borde
	        g2.setColor(new Color(143, 145, 150));
	        g2.drawRoundRect(0, 0, w - 1, h - 1, radius, radius);

	        g2.dispose();
	        super.paintComponent(g);
	    }
	}
}
