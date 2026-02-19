package menu13_11;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.logging.Level;
import java.util.logging.Logger;


import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.desktop.SystemEventListener;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import atividade02_11.Principal;
import atividade02_11.Retorno;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.KeyStroke;
import java.awt.event.KeyEvent;
import java.awt.event.InputEvent;
import java.awt.Font;

public class Menu extends JFrame {

	private JPanel contentPane;
	

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Menu frame = new Menu();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	public Menu() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 641, 421);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnEsportes = new JMenu("Esportes");
		menuBar.add(mnEsportes);
		
		JMenu mnFutebol = new JMenu("Futebol");
		mnEsportes.add(mnFutebol);
		
		JMenuItem mntmBrasileiro = new JMenuItem("Campeonato Brasileiro");
		mntmBrasileiro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrir1();
			}
		});
		mntmBrasileiro.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		mntmBrasileiro.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.ALT_MASK));
		mnFutebol.add(mntmBrasileiro);
		
		JMenuItem mntmEspanhol = new JMenuItem("Campeonato Espanhol");
		mntmEspanhol.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrir2();
			}
		});
		mntmEspanhol.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E, InputEvent.ALT_MASK));
		mnFutebol.add(mntmEspanhol);
		
		JMenuItem mntmSelecao = new JMenuItem("Sele\u00E7\u00E3o Brasileira");
		mntmSelecao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrir3();
			}
		});
		mntmSelecao.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_G, InputEvent.ALT_MASK));
		mnFutebol.add(mntmSelecao);
		
		JMenu mnVolei = new JMenu("Vol\u00EAi");
		mnEsportes.add(mnVolei);
		
		JMenuItem mntmVoleiB = new JMenuItem("Sele\u00E7\u00E3o Brasileira");
		mntmVoleiB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrir4();
			}
		});
		mnVolei.add(mntmVoleiB);
		
		JMenuItem mntmEua = new JMenuItem("Sele\u00E7\u00E3o Feminina");
		mntmEua.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrir5();
			}
		});
		mnVolei.add(mntmEua);
		
		JMenu mnBasquete = new JMenu("Basquete");
		mnEsportes.add(mnBasquete);
		
		JMenuItem mntmNBA = new JMenuItem("NBA");
		mntmNBA.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrir6();
			}
		});
		mnBasquete.add(mntmNBA);
		
		JMenuItem mntmNBB = new JMenuItem("NBB");
		mntmNBB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrir7();
			}
		});
		mnBasquete.add(mntmNBB);
		
		JMenu mnCinema = new JMenu("Cinema");
		menuBar.add(mnCinema);
		
		JMenu mnNacional = new JMenu("Nacional");
		mnCinema.add(mnNacional);
		
		JMenuItem mntmAuto = new JMenuItem("O Auto da Compadecida");
		mntmAuto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrir8();
			}
		});
		mnNacional.add(mntmAuto);
		
		JMenu mnInternacional = new JMenu("Internacional");
		mnCinema.add(mnInternacional);
		
		JMenuItem mntmUltimato = new JMenuItem("Logan");
		mntmUltimato.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				abrir9();
			}
		});
		mnInternacional.add(mntmUltimato);
		
		JMenu mnSair = new JMenu("Sair");
		menuBar.add(mnSair);
		
		JMenuItem mntmEncerrar = new JMenuItem("Encerrar o Progama");
		mntmEncerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sair();
			}
		});
		mnSair.add(mntmEncerrar);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);
	}
	
	public void sair() {
		System.exit(0);
	}
	
	
	public void abrir1() {
		Brasileirao frame2 = new Brasileirao();
	    frame2.setLocationRelativeTo(null);
	    this.dispose();
	 	frame2.setVisible(true);
	}
	
	public void abrir2() {
		Espanhol frame2 = new Espanhol();
	    frame2.setLocationRelativeTo(null);
	    this.dispose();
	 	frame2.setVisible(true);
	}
	
	public void abrir3() {
		SelecaoBra frame2 = new SelecaoBra();
	    frame2.setLocationRelativeTo(null);
	    this.dispose();
	 	frame2.setVisible(true);
	}
	
	public void abrir4() {
		VoleiMas frame2 = new VoleiMas();
	    frame2.setLocationRelativeTo(null);
	    this.dispose();
	 	frame2.setVisible(true);
	}
	
	public void abrir5() {
		VoleiFem frame2 = new VoleiFem();
	    frame2.setLocationRelativeTo(null);
	    this.dispose();
	 	frame2.setVisible(true);
	}
	
	public void abrir6() {
		NBA frame2 = new NBA();
	    frame2.setLocationRelativeTo(null);
	    this.dispose();
	 	frame2.setVisible(true);
	}
	
	public void abrir7() {
		NBB frame2 = new NBB();
	    frame2.setLocationRelativeTo(null);
	    this.dispose();
	 	frame2.setVisible(true);
	}
	
	public void abrir8() {
		Auto frame2 = new Auto();
	    frame2.setLocationRelativeTo(null);
	    this.dispose();
	 	frame2.setVisible(true);
	}
	
	public void abrir9() {
		Logan frame2 = new Logan();
	    frame2.setLocationRelativeTo(null);
	    this.dispose();
	 	frame2.setVisible(true);
	}
	
}
