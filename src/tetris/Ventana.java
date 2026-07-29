package tetris;

import javax.swing.JFrame;

public class Ventana extends JFrame{
    
    public Ventana(){  
        init();
        componer();
    }
    
    // Metodos
    private void init(){
        // Argumentos relativos a la propia ventana
        setTitle("Tetris-CBM");
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    private void componer(){
        // Argumentos relativos a los componentes que hacen el tetris
    }

}
