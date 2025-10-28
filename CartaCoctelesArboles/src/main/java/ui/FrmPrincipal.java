/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

import adt.ArbolAVLBusqueda;
import adt.ArbolBinarioBusqueda;
import adt.ArbolMViasBusqueda;
import adt.Coctel;
import adt.IArbolBusqueda;
import excepciones.ExcepcionDatoNoExiste;
import excepciones.ExcepcionDatoYaExiste;
import excepciones.ExcepcionOrdenInvalido;
import java.awt.Image;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Nicolas Jr
 */
public class FrmPrincipal extends javax.swing.JFrame {
    public static IArbolBusqueda<Coctel> arbolBusqueda;
    public static Coctel CoctelSeleccionado = new Coctel();
    public static int Tipo;
    /**
     * Creates new form Principal
     */
    private ImageIcon imagen;
    private Icon icono;
    
    public FrmPrincipal() throws ExcepcionDatoYaExiste {
        initComponents();
        this.setLocationRelativeTo(this);
        this.pintarImagen(jLabel5, "src/main/resources/imagenes/logoBar.png");
        this.pintarImagen(jLabel6, "src/main/resources/imagenes/bartender.png");
    }
    
    public void cargarDatos() throws ExcepcionDatoYaExiste {
        arbolBusqueda.insertar(new Coctel(
                "Daiquiri",  
                "- 1 + ½ Oz de Ron dorado \n" +
                "- ½ Oz de Jugo de Limón \n" +
                "- Coca Cola", 
                "Directa", 
                "Rodaja de Limón", 
                "Vaso Collins", 
                "En un vaso largo, echar bastante hielo, el ron, el jugo de limón y \n"
                        + "completamos con Coca Cola, de Garnish le podemos poner una rodaja \n"
                        + "de limón. Otra opción es hacer los mismo pero, con 1/6 de Limón, \n "
                        + "exprimirlo y dejarlo como Garnish. ", 
                "src/main/resources/imagenes/daiquiri.jpg"));
        arbolBusqueda.insertar(new Coctel(
                "Chuflay",
                "- 1+ ½ Oz de Singani  \n" +
                "- ½ Oz de Zumo de limón \n" +
                "- Ginger Ale o Sprite ",
                "Directa",
                "Rodaja de Limón",
                "Vaso Collins",
                "En un vaso largo echar el hielo, el singani, el zumo de limón, \n"
                        + "remover con la cuchara y completar con Ginger Ale, de Garnish una \n"
                        + "rodaja de limón.",
                "src/main/resources/imagenes/chuflay.jpg"));
        arbolBusqueda.insertar(new Coctel(
                "Mojito Cubano ",
                "- 1+ ½ Oz de Ron Blanco \n" +
                "- 8 hojas de menta o yerba buena  \n" +
                "- 8 cubos de limón \n" +
                "- ¾ Oz de Almibar o 2 a 3 Cucharaditas \n "
                    + "de Azúcar \n" +
                "- Agua con Gas O Sprite",
                "Macerado",
                "Yerba Buena",
                "Vaso Collins",
                "En un vaso echar las hojas de menta o yerba buena, el limón, el \n"
                        + "almibar o azúcar, machacarlo con cuidado para extraer sus sabores \n"
                        + "y el jugo del limón, echar el Ron, completar con el agua con gas \n"
                        + "y de Garnish unas hojas de Menta o yerba buena.",
                "src/main/resources/imagenes/mojitoCubano.jpg"));
        arbolBusqueda.insertar(new Coctel(
                "Pink Lady",
                "- 1+ ½ Oz de Gin \n" +
                "- ½ Oz de Granadina \n" +
                "- ½ Oz de Zumo de limón \n" +
                "- 1 Oz de Crema de Leche o Leche evaporada",
                "Shakeado",
                "Cereza o Fresa",
                "Copa Martini",
                "Echar hielo en una copa Martini, aplicar velo de novia, en la \n"
                        + "coctelera echar el Gin, la Granadina, el Zumo de limón y la Leche \n"
                        + "evaporada, agregar hielo, shakear y aplicar un doble colado en la \n"
                        + "copa Martini sin hielo, de Garnish una cereza.",
                "src/main/resources/imagenes/pinkLady.jpg"));
        arbolBusqueda.insertar(new Coctel(
                "Caipirinha",
                "- 1 Lima fresca cortada en cuartos \n" +
                "- 2 cucharaditas de azúcar \n" +
                "- 1+ ½ Oz de Cachaça \n" +
                "- Hielo triturado",
                "Macerado y directo",
                "Rodaja de lima",
                "Vaso Old Fashioned",
                "Colocar los trozos de lima en el vaso, espolvorear el azúcar y \n"
                        + "machacar suavemente para extraer el jugo. Agregar hielo triturado \n"
                        + "hasta el borde, verter la cachaça y mezclar con cuchara. Decorar \n"
                        + "con una rodaja de lima.",
                "src/main/resources/imagenes/caipirinha.png"));
        arbolBusqueda.insertar(new Coctel(
                "Cosmopolitan",
                "- 1+ ½ Oz de Vodka  \n" +
                "- ½ Oz de Triple Sec o Cointreau \n" +
                "- 1 Oz de Jugo de Arándano \n" +
                "- ½ Oz de Zumo de Limón",
                "Shekeado",
                "Piel de limón",
                "Copa Martini",
                "En la copa aplicar la técnica de velo de novia, en la coctelera, echar el \n"
                        + "vodka el Triple Sec o Cointreau, el Jugo de arándano, y el Zumo \n"
                        + "de limón, echar el hielo de la copa y shakear, aplicar un doble \n"
                        + "colado a la copa y de Garnish una piel de limón. ",
                "src/main/resources/imagenes/cosmopolitan.jpg"));
        arbolBusqueda.insertar(new Coctel(
                "Blue Lady",
                "- 1+ ½ Oz de Gin \n" +
                "- ½ Oz de Blue curacao  \n" +
                "- ½ Oz de Zumo de limón \n" +
                "- ½ Oz de almibar simple \n" +
                "- 1 Oz de Crema de Leche o Leche evaporada",
                "Shakeado",
                "Cereza o Fresa",
                "Copa Martini",
                "Echar hielo en una copa Martini, aplicar velo de novia, en la coctelera echar \n"
                        + "el Gin, el blue curacao, el almibar, el Zumo de limón y la leche evaporada,\n"
                        + "agregar hielo, shakear y aplicar un doble colado en la copa Martini sin \n"
                        + "hielo, de Garnish una cereza. ",
                "src/main/resources/imagenes/blueLady.jpg"));
        arbolBusqueda.insertar(new Coctel(
                "Caipiroska",
                "- 1 Lima fresca cortada en cuartos\n" +
                "- 2 cucharaditas de azúcar\n" +
                "- 1+ ½ Oz de Vodka\n" +
                "- Hielo triturado",
                "Macerado y directo",
                "Rodaja de limón",
                "Vaso Old Fashioned",
                "Colocar los trozos de lima en el vaso, espolvorear el azúcar y machacar \n"
                        + "suavemente para extraer el jugo. Agregar hielo triturado hasta el borde, \n"
                        + "verter el vodka y mezclar con cuchara. Decorar con una rodaja de lima.",
                "src/main/resources/imagenes/caipiroska.jpg"));
        arbolBusqueda.insertar(new Coctel(
                "Cuba Libre",
                "- 1+ ½ Oz de Ron dorado \n" +
                "- ½ Oz de Jugo de Limón \n" +
                "- Coca Cola",
                "Directa",
                "Rodaja de limón",
                "Vaso Collins",
                "En un vaso largo, echar bastante hielo, el ron, el jugo de limón y \n"
                        + "completamos con Coca Cola, de Garnish le podemos poner una rodaja de \n"
                        + "limón. Otra opción es hacer los mismo pero, con 1/6 de Limón, \n"
                        + "exprimirlo y dejarlo como Garnish.",
                "src/main/resources/imagenes/cubaLibre.jpg"));
        arbolBusqueda.insertar(new Coctel(
                "Sex On The Beach",
                "- 1+ ½ Oz de Vodka \n" +
                "- ½ de Licor de Durazno \n" +
                "- 2 Oz de Jugo de Naranja \n" +
                "- 1 Oz de Jugo de Arándanos o Granadina",
                "Directa",
                "Media Rodaja De Naranja",
                "Copa Huracán",
                "Echar hielo al copa huracán, echar el Vodka, el licor de durazno, el \n"
                        + "jugo de naranja, y completar cuidadosamente con la Granadina o Jugo \n"
                        + "de Arándano, de Garnish una rodaja de naranja y una cereza.",
                "src/main/resources/imagenes/sexOnTheBeach.jpg"));   
        arbolBusqueda.insertar(new Coctel(
                "Laguna Azul",
                "- 1+ ½ Oz de vodka \n" +
                "- 1 Oz de blue curacao \n" +
                "- ½ Oz de zumo de limón \n" +
                "- ½ Oz de almibar simple \n" +
                "- Sprite",
                "Directa",
                "Rodaja De Limón",
                "Copa Huracán",
                "En una copa huracán echar el hielo, el vodka, el blue curacao, el \n"
                        + "zumo de limón, almibar y completar con sprite, batir ligeramente \n"
                        + "con la cuchara, de Garnish una rodaja de limón o naranja.",
                "src/main/resources/imagenes/lagunaAzul.jpg"));          
        arbolBusqueda.insertar(new Coctel(
                "Aperol Spritz",
                "- 2 Oz de Aperol \n" +
                "- 3 Oz de Champagne  \n" +
                "- 1 Oz de Agua con gas",
                "Directa",
                "Rodaja De Naranja",
                "Copa Huracán",
                "En una copa agregar bastante hielo y revolver (enfriar la copa),\n"
                        + " colar el agua, echar el aperol,  el champagne y el agua, realizar\n"
                        + " un movimiento con la cuchara e introducir el Garnish de naranja.",
                "src/main/resources/imagenes/aperolSpritz.jpg"));   
        arbolBusqueda.insertar(new Coctel(
                "Dry Martini",  
                "- 2 Oz de Gin \n"+ 
                "- 1 Oz de Vermut Dry", 
                "Refrescado",
                "2 o 3 Aceitunas",
                "Copa Martini",
                "En la copa, agregar hielo, aplicar la técnica de \n"
                    +"velo de novia, en un vaso mezclador hacer lo mismo y \n"
                    +"colar su agua, echar el Gin y el Vermut, aplicar la técnica \n" 
                    +"de refrescado y colar eso en la copa sin hielo, e introducir \n"
                    +"las acitunas.",
                "src/main/resources/imagenes/dryMartini.jpg"));
        arbolBusqueda.insertar(new Coctel(
                "Dirty Martini",  
                "- 2 Oz de Gin \n"+ 
                "- 1 Oz de Vermut Dry \n"+ 
                "- ¾ Oz de líquido del jugo de las aceitunas ",
                "Refrescado",
                "2 o 3 Aceitunas",
                "Copa Martini",
                "En la copa, agregar hielo, aplicar la técnica de velo \n" +
                    "de novia, en un vaso mezclador hacer lo mismo y colar su \n" +
                    "agua, echar el Gin, el Vermut y el Jugo de las aceitunas, \n" +
                    "aplicar la técnica de refrescado y colar eso en la copa sin \n" +
                    "hielo, de Garnish 2 o 3 aceitunas. ",
                "src/main/resources/imagenes/dirtyMartini.jpg"));
        arbolBusqueda.insertar(new Coctel(
                "Destornillador",  
                "- 1+ ½ Oz de Vodka \n" +
                "- Jugo de Naranja ",
                "Directa",
                "Media rodaja de Naranja",
                "Copa Martini",
                "Echar bastante hielo al vaso corto, echar el vodka, y completar \n" +
                    "con jugo de Naranja, batir ligeramente con la cuchara, de \n" +
                    "Garnish media rodaja de naranja. ",
                "src/main/resources/imagenes/destornillador.jpg"));     
        arbolBusqueda.insertar(new Coctel(
                "Gin Tonic",  
                "- 1+ ½ Oz de Gin \n" +
                "- Agua tónica",
                "Directa",
                "2 Rodajas de Limón",
                "Vaso Collins",
                "En un vaso largo, echar el hielo, el Gin, completar con agua \n" +
                    "tónica, mover ligeramente con la cuchara y agregar 2 \n" +
                    "rodajas de limón Tahití.",
                "src/main/resources/imagenes/ginTonic.jpg"));    
        arbolBusqueda.insertar(new Coctel(
                "Gin and Gin",  
                "- 1+ ½ Oz de Gin \n" +
                    "- Ginger Ale",
                "Directa",
                "2 Rodajas de Limón",
                "Vaso Collins",
                "En un vaso largo, echar el hielo, el Gin, completar con ginger \n" +
                    "ale, mover ligeramente con la cuchara y agregar 2 \n" +
                    "rodajas de limón Tahití.",
                "src/main/resources/imagenes/ginAndGin.jpg"));    
    }
    
    public void mostrarDatos(){
        Coctel aux= new Coctel();
        aux.setNombre(jTextField1.getText());
        List<Coctel> listaDeCocteles = arbolBusqueda.sucesoresInOrdenOrdenado(aux);
        String[] columnas = {"Nombre"};
        String[][] datos = new String[listaDeCocteles.size()][1];
        for (int i=0; i<listaDeCocteles.size(); i++) {
            datos[i][0] = listaDeCocteles.get(i).getNombre();
        }
        DefaultTableModel modelo = new DefaultTableModel(datos, columnas);
        jTable1.setModel(modelo);        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton7 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jButton6 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        jButton7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton7.setText("ELIMINAR");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jLabel4.setText("jLabel4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 0, 0));

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Buscar:");

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField1KeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton1.setText("MOSTRAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jPanel4.setBackground(new java.awt.Color(102, 0, 51));

        jButton6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jButton6.setText("ELIMINAR");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jButton8.setText("MODIFICAR");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jButton5.setText("INSERTAR");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jLabel5.setAutoscrolls(true);
        jLabel5.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                jLabel5ComponentResized(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31))
        );

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null}
            },
            new String [] {
                "RESULTADOS DE BUSQUEDA"
            }
        ));
        jTable1.setAlignmentY(1.0F);
        jTable1.setRowHeight(30);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jTable1MouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel3.setBackground(new java.awt.Color(204, 0, 0));

        jButton2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton2.setText("ÁRBOL BINARIO DE BUSQUEDA");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton3.setText("ÁRBOL AVL DE BUSQUEDA");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton4.setText("ÁRBOL M-VÍAS DE BUSQUEDA");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("<html><div style='text-align:center;'>SELECCIONE UN TIPO<br>DE ÁRBOL DE BÚSQUEDA</div></html>");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 25, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(21, 21, 21))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton4)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(28, 28, 28)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(30, 30, 30)
                        .addComponent(jButton1))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel2)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(14, 14, 14)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("CARTA DE COCTELES");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(145, 145, 145))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        arbolBusqueda = new ArbolAVLBusqueda<>();
        try {
            cargarDatos();
            mostrarDatos();
        } catch (ExcepcionDatoYaExiste ex) {
            Logger.getLogger(FrmPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        arbolBusqueda = new ArbolBinarioBusqueda<>();
        try {
            cargarDatos();
            mostrarDatos();
        } catch (ExcepcionDatoYaExiste ex) {
            Logger.getLogger(FrmPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        String input = JOptionPane.showInputDialog(null, "Seleccione el orden del árbol:", "Configuración de Árbol", JOptionPane.QUESTION_MESSAGE);
        try {
            arbolBusqueda = new ArbolMViasBusqueda<>(Integer.parseInt(input));
            try {
                cargarDatos();
                mostrarDatos();
            } catch (ExcepcionDatoYaExiste ex) {
                Logger.getLogger(FrmPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ExcepcionOrdenInvalido ex) {
            Logger.getLogger(FrmPrincipal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        this.Tipo=0;
        new FrmInsertarOModificar(this, null).setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        if (CoctelSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un cóctel primero.", "Atención",JOptionPane.WARNING_MESSAGE);
            return;
        }
        Object[] opciones = {"Eliminar", "Cancelar"};
        int opt = JOptionPane.showOptionDialog(this,"¿Seguro que deseas eliminar el cóctel \"" + CoctelSeleccionado.getNombre() + "\"?","Confirmar eliminación",JOptionPane.DEFAULT_OPTION,JOptionPane.WARNING_MESSAGE,null,opciones,opciones[1]);
        if (opt == 0) {
            try {
                arbolBusqueda.eliminar(CoctelSeleccionado);
                JOptionPane.showMessageDialog(this, "Se eliminó correctamente.", "OK",JOptionPane.INFORMATION_MESSAGE);
                mostrarDatos();
                CoctelSeleccionado = null;
            } catch (ExcepcionDatoNoExiste ex) {
                Logger.getLogger(FrmPrincipal.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this, "No se pudo eliminar (no existe).","Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        Tipo = 1;
        if (CoctelSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un cóctel primero.", "Atención",JOptionPane.WARNING_MESSAGE);
            return;
        }else{
            new FrmInsertarOModificar(this, this.CoctelSeleccionado).setVisible(true);
        }
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (CoctelSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un cóctel primero.", "Atención",JOptionPane.WARNING_MESSAGE);
            return;
        }else{
            new FrmCoctel(this, this.CoctelSeleccionado).setVisible(true);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jTextField1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyPressed
        
    }//GEN-LAST:event_jTextField1KeyPressed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        mostrarDatos();
    }//GEN-LAST:event_jTextField1KeyReleased

    private void jTable1MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseReleased
        int filaSeleccionada = jTable1.getSelectedRow();
        Object nombre = jTable1.getValueAt(filaSeleccionada, 0);
        Coctel nuevoCoctelSelecionado = new Coctel();
        nuevoCoctelSelecionado.setNombre((String) nombre);
        CoctelSeleccionado = arbolBusqueda.buscar(nuevoCoctelSelecionado);
    }//GEN-LAST:event_jTable1MouseReleased

    private void jLabel5ComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jLabel5ComponentResized
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel5ComponentResized

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrmPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    new FrmPrincipal().setVisible(true);
                } catch (ExcepcionDatoYaExiste ex) {
                    Logger.getLogger(FrmPrincipal.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
    public  void pintarImagen(JLabel lbl, String ruta) {
        this.imagen = new ImageIcon(ruta);
        this.icono = new ImageIcon(
            this.imagen.getImage().getScaledInstance(
                lbl.getWidth(),
                lbl.getHeight(),
                Image.SCALE_DEFAULT
            )
        );
        lbl.setIcon(this.icono);
        this.repaint();
    }
}
