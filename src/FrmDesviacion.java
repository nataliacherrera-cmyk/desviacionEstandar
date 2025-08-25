import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

public class FrmDesviacion extends JFrame {
    //Variables globales o variables de clase
    double[] datos=new double[1000];
    int totalDatos=0;
    JTextField txtDato;
    JList listValues;

    //Metodo constructor
    public FrmDesviacion() {
        setTitle("Estadísticas");
        setSize(500,320);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null); //anular diseño predeterminado

        JLabel lblDato=new JLabel("Dato:");      //Etiqueta de texto
        lblDato.setBounds(30,10,100,25);
        getContentPane().add(lblDato);

        txtDato=new JTextField(); //Caja de texto
        txtDato.setBounds(100,10,100,25);
        getContentPane().add(txtDato);

        listValues=new JList();                //Caja de Lista
        listValues.setBounds(350,10,100,200);
        getContentPane().add(listValues);

        JButton btnAgregar=new JButton("Agregar");   //Botón de comando
        btnAgregar.setBounds(230,80,100,25);
        getContentPane().add(btnAgregar);

       btnAgregar.addActionListener(new ActionListener() {
        
        @Override
        public void actionPerformed(ActionEvent e){
            agregarDato();
        }
       });

        JButton btnQuitar=new JButton("Quitar");
        btnQuitar.setBounds(230,130,100,25);
        getContentPane().add(btnQuitar);

        btnQuitar.addActionListener(new ActionListener() {
        
        @Override
        public void actionPerformed(ActionEvent e){
            quitarDato();
        }
       });

        JButton btnDesviacion=new JButton("Desviación");
        btnDesviacion.setBounds(230,230,100,25);
        getContentPane().add(btnDesviacion);


        JTextField txtDesviacion=new JTextField(); //Caja de texto
        txtDesviacion.setBounds(350,230,100,25);
        getContentPane().add(txtDesviacion);

        btnDesviacion.addActionListener(new ActionListener() {
            
        @Override
        public void actionPerformed(ActionEvent e){
            txtDesviacion.setText(String.valueOf(desviacion()));
        }
        });

    }
    private void agregarDato() {
        try{
            if(totalDatos<datos.length){
                double dato=Double.parseDouble(txtDato.getText());
                totalDatos++;
                datos[totalDatos-1]=dato;
                mostrar();  
            }
            else {
                JOptionPane.showMessageDialog(null, "No se pueden agregar más datos");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,"Error en el dato digitado:\n"+ex);
        }
       
    }
    public void mostrar() {
        //Crear objeto para listar los datos
        DefaultListModel dlm=new DefaultListModel();
        //Recorrer la lista de valores
        for(int i=0; i<totalDatos;i++){
            //Agregar elemento a la lista
            dlm.addElement(datos[i]);
        }
        listValues.setModel(dlm);
    }

    private void quitarDato() {
        if(totalDatos>0 && listValues.getSelectedIndex()>=0) {
            //Recorrer desde la posición seleccionada hasta la ultima
            for(int i=listValues.getSelectedIndex();i<totalDatos-1;i++){
                 datos[i]=datos[i+1];
            }
            totalDatos--;
            mostrar();
        }
        else {
            JOptionPane.showMessageDialog(null, "No hay dato seleccionado");
        }
    }
    //Subprograma para calcular sumatoria
    double sumatoria(){
        double s=0;
        for(int i=0;i<totalDatos;i++){
            s=s+datos[i];
        }
        return s;
    }
    //Subprograma para calcular promedio
    double promedio(){
        double p=0;
        if(totalDatos>0){
            p=sumatoria()/totalDatos;
        }
        return p;
    }
    //Calcular desviación
    double desviacion(){
        double d=0;
        if(totalDatos>1){
            double p=promedio();
            double s=0;
            for (int i=0;i<totalDatos;i++){
                s=s+Math.abs(datos[i]-p);
            }
            d=Math.round((s/(totalDatos-1))*100.0)/100.0;
        }
        return d;
    }

}
