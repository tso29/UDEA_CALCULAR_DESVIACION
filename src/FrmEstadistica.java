import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FrmEstadistica extends JFrame {

    // Variables globales
    private JList<Double> lstDatos;
    private JTextField txtDato;
    private JTextField txtDesviacion;
    int totalDatos = 0;
    double[] datos = new double[1000];

    // metodo constructor
    public FrmEstadistica() {
        setTitle("Estadistica");
        setSize(500, 300);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblDato = new JLabel("Dato"); 
        lblDato.setBounds(50, 30, 100, 25);
        getContentPane().add(lblDato);

        txtDato = new JTextField();
        txtDato.setBounds(100, 30, 100, 25);
        getContentPane().add(txtDato);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(100, 80, 100, 25);
        getContentPane().add(btnAgregar);

        // Evento boton agregar
        btnAgregar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                btnAgregarActionPerformed(e);
            }
        });

        JButton btnQuitar = new JButton("Quitar");
        btnQuitar.setBounds(120, 110, 80, 25);
        getContentPane().add(btnQuitar);

        // Evento boton Quitar
        btnQuitar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                btnQuitarActionPerformed(e);
            }
        });

        JButton btnDesviacion = new JButton("Desviacion");
        btnDesviacion.setBounds(130, 200, 100, 25);
        getContentPane().add(btnDesviacion);

        // Evento boton Desviacion
        btnDesviacion.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                btnDesviacionActionPerformed(e);
            }
        });

        DefaultListModel<Double> dlm = new DefaultListModel<>();
        lstDatos = new JList<>(dlm);
        lstDatos.setBounds(250, 30, 150, 150);
        getContentPane().add(lstDatos);

        txtDesviacion = new JTextField();
        txtDesviacion.setBounds(250, 200, 150, 25);
        getContentPane().add(txtDesviacion);
    }

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {

        try {
            //Verificar que se puedan agregar más datos
            if (totalDatos < datos.length) {
                //Obtener el dato a agregar
                double dato = Double.parseDouble(txtDato.getText());
                //incrementar el total de datos agregados
                totalDatos++;
                //Agregar el dato al final
                datos[totalDatos - 1] = dato;
                //Actualizar los datos mostrados
                mostrar();
            } else {
                JOptionPane.showMessageDialog(null, "No se pueden agregar más datos");
            }

        } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error en el dato digitado:\n" + ex);
            }
        }
        
    public void mostrar() {
        //Crear objeto para listar los datos
        DefaultListModel<Double> dlm = new DefaultListModel<>();
        //Recorrer la lista de valores
        for (int i = 0; i < totalDatos; i++) {
            //Agregar elemento a la lista
            dlm.addElement(datos[i]);
        }
        //Asignar el objeto para listar
        lstDatos.setModel(dlm);
    }

    private void btnQuitarActionPerformed(java.awt.event.ActionEvent evt) {
        if (totalDatos > 0 && lstDatos.getSelectedIndex() >= 0) {
            //Recorrer desde la posicion seleccionada hasta la penultima
            for (int i = lstDatos.getSelectedIndex(); i < totalDatos - 1; i++) {
                datos[i] = datos[i + 1];
            }
            //Disminuir el tamaño del vector
            totalDatos--;
            //actualizar los datos mostrados
            mostrar();
        } else {
            JOptionPane.showMessageDialog(null, "No hay dato seleccionado");
        }
    }

    private void btnDesviacionActionPerformed(java.awt.event.ActionEvent evt) {
        txtDesviacion.setText(String.valueOf(Desviacion()));

        
    }

    // Metodo para calcular la desviacion

    private double sumatoria() {
        double s = 0;
        for (int i = 0; i < totalDatos; i++) {
            s = s + datos[i];
        }
        return s;
    }
    private double promedio() {
        double p = 0;
        if (totalDatos > 0) {
            p = sumatoria() / totalDatos;
        }
        return p;
    }

    // Método para calcular la desviación
    private double Desviacion() {
        double d = 0;
        if (totalDatos > 1) {
            double p = promedio();
            double s = 0;
            for (int i = 0; i < totalDatos; i++) {
                s = s + Math.abs(datos[i] - p);
            }
            d = s / (totalDatos - 1);
        }
        return d;
    }

}
