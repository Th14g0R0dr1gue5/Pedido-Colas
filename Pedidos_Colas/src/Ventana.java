import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel1;
    private JTextField txtNumero;
    private JComboBox cboPlato;
    private JSpinner spiCantidad;
    private JButton btnHacerPedido;
    private JTextArea txtPedidos;
    private JTextArea txtCulminados;
    private JButton btnCulminar;
    private JButton btnPreparacion;
    private JTextField txtPlatos;
    Cola pedidos = new Cola();
    Cola culminados = new Cola();
    int contador = 1;

    public Ventana(){
        txtNumero.setText("SN: "+ contador);
        btnHacerPedido.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String plato=cboPlato.getSelectedItem().toString();
                int cantidad = Integer.parseInt(spiCantidad.getValue().toString());
                pedidos.encolar(new Pedido(txtNumero.getText(),
                                            plato,
                                            cantidad));
                txtPedidos.setText(pedidos.listarElementos());
                JOptionPane.showMessageDialog(null,
                        "Se encolo el pedido");
                txtNumero.setText("SN: "+(++contador));

            }
        });

        btnPreparacion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cont
                Pedido preparando = pedidos.frente();


            }
        });

        btnCulminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    Pedido culminado = pedidos.desencolar();
                    culminados.encolar(culminado);
                    txtPedidos.setText(pedidos.listarElementos());
                    txtCulminados.setText(culminados.listarElementos());
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null,
                            ex.getMessage());
                }
                if ()
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
